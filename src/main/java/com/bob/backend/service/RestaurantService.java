package com.bob.backend.service;

import com.bob.backend.dto.CreateRestaurantRequest;
import com.bob.backend.dto.RestaurantResponse;
import com.bob.backend.dto.UpdateRestaurantRequest;
import com.bob.backend.entity.RestaurantEntity;
import com.bob.backend.entity.UserEntity;
import com.bob.backend.entity.WorkerEntity;
import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.mapper.RestaurantMapper;
import com.bob.backend.repository.RestaurantRepository;
import com.bob.backend.repository.UserRepository;
import com.bob.backend.repository.WorkerRepository;
import com.bob.backend.model.UserRole;
import com.bob.backend.model.WorkerRole;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
    private final WorkerRepository workerRepository;
    private final UserRepository userRepository;

    public List<RestaurantResponse> findAll() {
        UserEntity currentUser = getCurrentUser();

        if (currentUser.getRole() == UserRole.ADMIN) {
            return restaurantRepository.findAllByOrderByNameAsc()
                    .stream().map(restaurantMapper::toResponse).toList();
        }

        WorkerRole requiredRole = requiredWorkerRole(currentUser.getRole());
        return workerRepository.findDistinctRestaurantsByUserIdAndRoleOrderByRestaurantNameAsc(currentUser.getId(), requiredRole)
                .stream().map(restaurantMapper::toResponse).toList();
    }

    public RestaurantResponse findById(UUID id) {
        return restaurantMapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public RestaurantResponse create(CreateRestaurantRequest req) {
        UserEntity currentUser = getCurrentUser();

        RestaurantEntity entity = new RestaurantEntity();
        entity.setName(req.name());
        RestaurantEntity created = restaurantRepository.save(entity);

        if (currentUser.getRole() == UserRole.MANAGER) {
            WorkerEntity worker = new WorkerEntity();
            worker.setRestaurant(created);
            worker.setUser(currentUser);
            worker.setName(currentUser.getUsername());
            worker.setRole(WorkerRole.MANAGER);
            workerRepository.save(worker);
        }

        return restaurantMapper.toResponse(created);
    }

    @Transactional
    public RestaurantResponse update(UUID id, UpdateRestaurantRequest req) {
        RestaurantEntity entity = getOrThrow(id);
        if (req.name() != null) entity.setName(req.name());
        return restaurantMapper.toResponse(restaurantRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        getOrThrow(id);
        restaurantRepository.deleteById(id);
    }

    RestaurantEntity getOrThrow(UUID id) {
        RestaurantEntity restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Restaurant not found: " + id));
        ensureAccessible(restaurant.getId());
        return restaurant;
    }

    public void ensureAccessible(UUID restaurantId) {
        UserEntity currentUser = getCurrentUser();
        if (currentUser.getRole() == UserRole.ADMIN) {
            return;
        }

        WorkerRole requiredRole = requiredWorkerRole(currentUser.getRole());
        boolean hasAccess = workerRepository.existsByRestaurantIdAndUserIdAndRole(
                restaurantId,
                currentUser.getId(),
                requiredRole
        );

        if (!hasAccess) {
            throw new NotFoundException("Restaurant not found: " + restaurantId);
        }
    }

    private UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new NotFoundException("Authenticated user not found");
        }

        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Authenticated user not found: " + username));
    }

    private WorkerRole requiredWorkerRole(UserRole userRole) {
        return switch (userRole) {
            case MANAGER -> WorkerRole.MANAGER;
            case STAFF -> WorkerRole.STAFF;
            case ADMIN -> WorkerRole.ADMIN;
        };
    }

}
