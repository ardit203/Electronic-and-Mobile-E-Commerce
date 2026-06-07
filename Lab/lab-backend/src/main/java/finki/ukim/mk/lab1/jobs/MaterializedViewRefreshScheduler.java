package finki.ukim.mk.lab1.jobs;

import finki.ukim.mk.lab1.repository.CategoryStatsViewRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class MaterializedViewRefreshScheduler {
    private final CategoryStatsViewRepository categoryStatsViewRepository;

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void refreshProductCatalogView() {
        log.info("Refreshing category_stats_view...");
        categoryStatsViewRepository.refresh();
        log.info("category_stats_view successfully refreshed.");
    }
}
