package kz.iitu.springlab.perf;

import java.util.concurrent.TimeUnit;
import kz.iitu.springlab.catalog.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CacheWarmupJob {

    private static final Logger log = LoggerFactory.getLogger(CacheWarmupJob.class);
    private final BookService bookService;

    public CacheWarmupJob(BookService bookService) {
        this.bookService = bookService;
    }

    @Scheduled(fixedDelay = 300, timeUnit = TimeUnit.SECONDS)
    public void warmUpCache() {
        bookService.findAll(null);
        log.info("Cache warm-up finished on thread {}", Thread.currentThread().getName());
    }
}
