package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.dto.CreateBookDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDto;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.model.projection.BookExtendedProjection;
import finki.ukim.mk.lab1.model.projection.BookProjection;
import finki.ukim.mk.lab1.service.application.BookApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/books")
public class BookController {
    private final BookApplicationService bookApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayBookDto>> findAll() {
        return ResponseEntity.ok(bookApplicationService.findAll());
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<DisplayBookDto>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) State state,
            @RequestParam(required = false) Long authorId,
            @RequestParam(required = false) Boolean hasAvailableCopies

    ) {
        return ResponseEntity.ok(bookApplicationService.findAll(page, size, category, state, authorId, hasAvailableCopies));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayBookDto> findById(@PathVariable Long id) {
        return bookApplicationService
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<DisplayBookDetailsDto> findWithDetailsById(@PathVariable Long id) {
        return bookApplicationService
                .findWithDetailsById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/add")
    public ResponseEntity<DisplayBookDto> create(@RequestBody CreateBookDto createBookDto) {
        return ResponseEntity.ok(bookApplicationService.create(createBookDto));
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<DisplayBookDto> update(
            @PathVariable Long id,
            @RequestBody CreateBookDto createBookDto
    ) {
        return bookApplicationService
                .update(id, createBookDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}/delete")
    public ResponseEntity<DisplayBookDto> deleteById(@PathVariable Long id) {
        return bookApplicationService
                .deleteById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("{id}/rent")
    public ResponseEntity<DisplayBookDto> rent(@PathVariable Long id) {
        return bookApplicationService
                .rent(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //Projection
    @GetMapping("/projection")
    public ResponseEntity<List<BookProjection>> findAllWithProjection() {
        return ResponseEntity.ok(bookApplicationService.findAllWithProjection());
    }

    @GetMapping("/extended-projection")
    public ResponseEntity<List<BookExtendedProjection>> findAllWithExtendedProjection() {
        return ResponseEntity.ok(bookApplicationService.findAllWithExtendedProjection());
    }

}
