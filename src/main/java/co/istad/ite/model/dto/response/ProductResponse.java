package co.istad.ite.model.dto.response;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductResponse (
        Integer id,
        String name,
        String description,
        BigDecimal price
) {
}
