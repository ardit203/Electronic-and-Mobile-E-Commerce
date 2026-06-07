package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.views.CategoryStatsView;
import finki.ukim.mk.lab1.repository.CategoryStatsViewRepository;
import finki.ukim.mk.lab1.service.domain.CategoryStatsViewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryStatsViewServiceImpl implements CategoryStatsViewService {
    private final CategoryStatsViewRepository categoryStatsViewRepository;
    @Override
    public List<CategoryStatsView> findAll() {
        return categoryStatsViewRepository.findAll();
    }
}
