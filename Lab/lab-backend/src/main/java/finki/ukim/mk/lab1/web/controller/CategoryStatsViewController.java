package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.dto.DisplayCategoryStatsViewDto;
import finki.ukim.mk.lab1.service.application.CategoryStatsViewApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/category-stats-view")
public class CategoryStatsViewController {
    private final CategoryStatsViewApplicationService categoryStatsViewApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayCategoryStatsViewDto>> findAll() {
        return ResponseEntity.ok(categoryStatsViewApplicationService.findAll());
    }
}