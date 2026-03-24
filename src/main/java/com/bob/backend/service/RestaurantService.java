package com.bob.backend.service;

import com.bob.backend.dto.CreateRestaurantRequest;
import com.bob.backend.dto.RestaurantResponse;
import com.bob.backend.dto.UpdateRestaurantRequest;
import com.bob.backend.entity.RestaurantEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.RestaurantMapper;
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
    private final RestaurantMapper restaurantMapper;

    public List<RestaurantResponse> findAll() {
        return restaurantRepository.findAllByOrderByNameAsc()
                .stream().map(restaurantMapper::toResponse).toList();
    }

    public RestaurantResponse findById(UUID id) {
        return restaurantMapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public RestaurantResponse create(CreateRestaurantRequest req) {
        RestaurantEntity entity = new RestaurantEntity();
        entity.setName(req.getName());
        return restaurantMapper.toResponse(restaurantRepository.save(entity));
    }

    @Transactional
    public RestaurantResponse update(UUID id, UpdateRestaurantRequest req) {
        RestaurantEntity entity = getOrThrow(id);
        if (req.getName() != null) entity.setName(req.getName());
        return restaurantMapper.toResponse(restaurantRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        getOrThrow(id);
        restaurantRepository.deleteById(id);
    }

    RestaurantEntity getOrThrow(UUID id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Restaurant not found: " + id));
    }

}
