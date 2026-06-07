package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.dto.DisplayCategoryStatsViewDto;
import finki.ukim.mk.lab1.service.application.CategoryStatsViewApplicationService;
import finki.ukim.mk.lab1.service.domain.CategoryStatsViewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryStatsViewApplicationServiceImpl implements CategoryStatsViewApplicationService {
    private final CategoryStatsViewService categoryStatsViewService;

    @Override
    public List<DisplayCategoryStatsViewDto> findAll() {
        return DisplayCategoryStatsViewDto.from(categoryStatsViewService.findAll());
    }
}
