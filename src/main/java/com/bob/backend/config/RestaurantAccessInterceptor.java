package com.bob.backend.config;

import com.bob.backend.exception.custom.NotFoundException;
import com.bob.backend.service.RestaurantService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RestaurantAccessInterceptor implements HandlerInterceptor {

    private final RestaurantService restaurantService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Object variablesAttr = request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
        if (!(variablesAttr instanceof Map<?, ?> variables)) {
            return true;
        }

        Object rawRestaurantId = variables.get("restaurantId");
        if (rawRestaurantId == null) {
            return true;
        }

        UUID restaurantId;
        try {
            restaurantId = UUID.fromString(rawRestaurantId.toString());
        } catch (IllegalArgumentException ex) {
            throw new NotFoundException("Restaurant not found: " + rawRestaurantId);
        }

        restaurantService.ensureAccessible(restaurantId);
        return true;
    }
}
