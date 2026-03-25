package com.bob.backend.service;

import com.bob.backend.dto.CreateWorkerRequest;
import com.bob.backend.dto.UpdateWorkerRequest;
import com.bob.backend.dto.WorkerResponse;
import com.bob.backend.entity.WorkerEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.WorkerMapper;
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
    private final UserService userService;
    private final WorkerMapper workerMapper;

    public List<WorkerResponse> findByRestaurant(UUID restaurantId) {
        return workerRepository.findByRestaurantIdOrderByNameAsc(restaurantId)
                .stream().map(workerMapper::toResponse).toList();
    }

    public WorkerResponse findById(UUID restaurantId, UUID workerId) {
        return workerMapper.toResponse(getOrThrow(restaurantId, workerId));
    }

    @Transactional
    public WorkerResponse create(UUID restaurantId, CreateWorkerRequest req) {
        var restaurant = restaurantService.getOrThrow(restaurantId);
        var user = userService.findByIdEntity(req.userId());

        WorkerEntity entity = new WorkerEntity();
        entity.setRestaurant(restaurant);
        entity.setUser(user);
        entity.setName(req.name());
        entity.setRole(req.role());
        return workerMapper.toResponse(workerRepository.save(entity));
    }

    @Transactional
    public WorkerResponse update(UUID restaurantId, UUID workerId, UpdateWorkerRequest req) {
        WorkerEntity entity = getOrThrow(restaurantId, workerId);
        if (req.name() != null) entity.setName(req.name());
        if (req.role() != null) entity.setRole(req.role());
        return workerMapper.toResponse(workerRepository.save(entity));
    }

    @Transactional
    public void delete(UUID restaurantId, UUID workerId) {
        getOrThrow(restaurantId, workerId);
        workerRepository.deleteById(workerId);
    }

    WorkerEntity getOrThrow(UUID restaurantId, UUID workerId) {
        return workerRepository.findByIdAndRestaurantId(workerId, restaurantId)
                .orElseThrow(() -> new NotFoundException("Worker not found: " + workerId));
    }

    WorkerEntity getOrThrow(UUID workerId) {
        return workerRepository.findById(workerId)
                .orElseThrow(() -> new NotFoundException("Worker not found: " + workerId));
    }

}
