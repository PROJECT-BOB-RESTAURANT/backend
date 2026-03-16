package com.bob.backend.service;

import com.bob.backend.dto.CreateRestaurantRequest;
import com.bob.backend.dto.RestaurantResponse;
import com.bob.backend.dto.UpdateRestaurantRequest;
import com.bob.backend.entity.RestaurantEntity;
import com.bob.backend.exception.NotFoundException;
import com.bob.backend.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public List<RestaurantResponse> findAll() {
        return restaurantRepository.findAllByOrderByNameAsc()
                .stream().map(this::toResponse).toList();
    }

    public RestaurantResponse findById(UUID id) {
        return toResponse(getOrThrow(id));
    }

    @Transactional
    public RestaurantResponse create(CreateRestaurantRequest req) {
        RestaurantEntity entity = new RestaurantEntity();
        entity.setName(req.getName());
        return toResponse(restaurantRepository.save(entity));
    }

    @Transactional
    public RestaurantResponse update(UUID id, UpdateRestaurantRequest req) {
        RestaurantEntity entity = getOrThrow(id);
        if (req.getName() != null) entity.setName(req.getName());
        return toResponse(restaurantRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        getOrThrow(id);
        restaurantRepository.deleteById(id);
    }

    // package-visible for use by child services
    RestaurantEntity getOrThrow(UUID id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Restaurant not found: " + id));
    }

    private RestaurantResponse toResponse(RestaurantEntity e) {
        return new RestaurantResponse(e.getId(), e.getName(), e.getCreatedAt(), e.getUpdatedAt());
    }
}

