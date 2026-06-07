package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.dto.DisplayBookDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookViewDto;
import finki.ukim.mk.lab1.service.application.BookViewApplicationService;
import finki.ukim.mk.lab1.service.domain.BookViewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookViewApplicationServiceImpl implements BookViewApplicationService {
    private final BookViewService bookViewService;
    @Override
    public List<DisplayBookViewDto> findAll() {
        return DisplayBookViewDto.from(bookViewService.findAll());
    }

    @Override
    public Optional<DisplayBookViewDto> findById(Long id) {
        return bookViewService.findById(id)
                .map(DisplayBookViewDto::from);
    }
}
