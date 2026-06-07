package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.domain.Country;
import finki.ukim.mk.lab1.repository.CountryRepository;
import finki.ukim.mk.lab1.service.domain.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;

    @Override
    public List<Country> findAll() {
        return countryRepository.findAll();
    }

    @Override
    public Optional<Country> findById(Long id) {
        return countryRepository.findById(id);
    }

    @Override
    public Country create(Country country) {
        return countryRepository.save(country);
    }

    @Override
    public Optional<Country> update(Long id, Country country) {
        return countryRepository
                .findById(id)
                .map(existing -> {
                    existing.setName(country.getName());
                    existing.setContinent(country.getContinent());
                    return countryRepository.save(existing);
                });
    }

    @Override
    public Optional<Country> deleteById(Long id) {
        Optional<Country> country = countryRepository.findById(id);
        country.ifPresent(countryRepository::delete);
        return country;
    }
}
