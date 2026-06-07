package mk.ukim.finki.traveltoursbackend.dto.domain;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import mk.ukim.finki.traveltoursbackend.model.domain.Tour;
import mk.ukim.finki.traveltoursbackend.model.domain.TourSchedule;
import mk.ukim.finki.traveltoursbackend.model.domain.Destination;

public record CreateOrUpdateTourRequestDto(
        @NotBlank
        String title,
        @NotBlank
        String description,
        @Positive
        Long destinationId,
        @Positive
        BigDecimal price,
        @Positive
        Integer capacity,
        @Future
        LocalDate startDate,
        @Future
        LocalDate endDate
) {
    public Tour toTour(Destination destination) {
        return new Tour(
                title,
                description,
                destination,
                price,
                capacity,
                new TourSchedule(startDate, endDate)
        );
    }
}
