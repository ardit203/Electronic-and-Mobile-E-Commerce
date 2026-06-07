package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.dto.DisplayBookViewDto;
import finki.ukim.mk.lab1.service.application.BookViewApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/book-view")
public class BookViewController {
    private final BookViewApplicationService bookViewApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayBookViewDto>> findAll() {
        return ResponseEntity.ok(bookViewApplicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayBookViewDto> findById(@PathVariable Long id) {
        return bookViewApplicationService
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}