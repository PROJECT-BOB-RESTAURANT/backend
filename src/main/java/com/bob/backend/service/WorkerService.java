package com.bob.backend.service;

import com.bob.backend.dto.CreateWorkerRequest;
import com.bob.backend.dto.UpdateWorkerRequest;
import com.bob.backend.dto.WorkerResponse;
import com.bob.backend.entity.WorkerEntity;
import com.bob.backend.exception.NotFoundException;
import com.bob.backend.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkerService {

    private final WorkerRepository workerRepository;
    private final RestaurantService restaurantService;

    public List<WorkerResponse> findByRestaurant(UUID restaurantId) {
        return workerRepository.findByRestaurantIdOrderByNameAsc(restaurantId)
                .stream().map(this::toResponse).toList();
    }

    public WorkerResponse findById(UUID restaurantId, UUID workerId) {
        return toResponse(getOrThrow(restaurantId, workerId));
    }

    @Transactional
    public WorkerResponse create(CreateWorkerRequest req) {
        var restaurant = restaurantService.getOrThrow(req.getRestaurantId());
        WorkerEntity entity = new WorkerEntity();
        entity.setRestaurant(restaurant);
        entity.setName(req.getName());
        entity.setRole(req.getRole());
        return toResponse(workerRepository.save(entity));
    }

    @Transactional
    public WorkerResponse update(UUID restaurantId, UUID workerId, UpdateWorkerRequest req) {
        WorkerEntity entity = getOrThrow(restaurantId, workerId);
        if (req.getName() != null) entity.setName(req.getName());
        if (req.getRole() != null) entity.setRole(req.getRole());
        return toResponse(workerRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID workerId) {
        getOrThrow(restaurantId, workerId);
        workerRepository.deleteById(workerId);
    }

    // package-visible for use by child services
    WorkerEntity getOrThrow(UUID restaurantId, UUID workerId) {
        return workerRepository.findByIdAndRestaurantId(workerId, restaurantId)
                .orElseThrow(() -> new NotFoundException("Worker not found: " + workerId));
    }

    WorkerEntity getOrThrow(UUID workerId) {
        return workerRepository.findById(workerId)
                .orElseThrow(() -> new NotFoundException("Worker not found: " + workerId));
    }

    private WorkerResponse toResponse(WorkerEntity e) {
        return new WorkerResponse(e.getId(), e.getRestaurant().getId(), e.getName(), e.getRole(), e.getCreatedAt());
    }
}

