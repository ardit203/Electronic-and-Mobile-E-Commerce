package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.dto.CreateAuthorDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDto;
import finki.ukim.mk.lab1.service.application.AuthorApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@AllArgsConstructor
public class AuthorController {
    private final AuthorApplicationService authorApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayAuthorDto>> findAll() {
        return ResponseEntity.ok(authorApplicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayAuthorDto> findById(@PathVariable Long id) {
        return authorApplicationService
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<DisplayAuthorDetailsDto> findWithDetailsById(@PathVariable Long id) {
        return authorApplicationService
                .findWithDetailsById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/add")
    public ResponseEntity<DisplayAuthorDto> create(@RequestBody CreateAuthorDto createAuthorDto) {
        return ResponseEntity.ok(authorApplicationService.create(createAuthorDto));
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<DisplayAuthorDto> update(
            @PathVariable Long id,
            @RequestBody CreateAuthorDto createAuthorDto
    ) {
        return authorApplicationService
                .update(id, createAuthorDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}/delete")
    public ResponseEntity<DisplayAuthorDto> deleteById(@PathVariable Long id) {
        return authorApplicationService
                .deleteById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
