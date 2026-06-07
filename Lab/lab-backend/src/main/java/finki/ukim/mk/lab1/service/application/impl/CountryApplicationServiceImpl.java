package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.dto.CreateCountryDto;
import finki.ukim.mk.lab1.model.dto.DisplayCountryDto;
import finki.ukim.mk.lab1.service.application.CountryApplicationService;
import finki.ukim.mk.lab1.service.domain.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CountryApplicationServiceImpl implements CountryApplicationService {
    private final CountryService countryService;

    @Override
    public List<DisplayCountryDto> findAll() {
        return DisplayCountryDto.from(countryService.findAll());
    }

    @Override
    public Optional<DisplayCountryDto> findById(Long id) {
        return countryService
                .findById(id)
                .map(DisplayCountryDto::from);
    }

    @Override
    public DisplayCountryDto create(CreateCountryDto createCountryDto) {
        return DisplayCountryDto.from(countryService.create(createCountryDto.toCountry()));
    }

    @Override
    public Optional<DisplayCountryDto> update(Long id, CreateCountryDto createCountryDto) {
        return countryService
                .update(id, createCountryDto.toCountry())
                .map(DisplayCountryDto::from);
    }

    @Override
    public Optional<DisplayCountryDto> deleteById(Long id) {
        return countryService
                .deleteById(id)
                .map(DisplayCountryDto::from);

    }
}
