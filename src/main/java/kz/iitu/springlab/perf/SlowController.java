package kz.iitu.springlab.perf;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SlowController {

    private static final Logger log = LoggerFactory.getLogger(SlowController.class);
    private final SearchIndexService searchIndexService;

    public SlowController(SearchIndexService searchIndexService) {
        this.searchIndexService = searchIndexService;
    }

    @GetMapping("/slow")
    public Map<String, Object> slow() throws InterruptedException {
        Thread.sleep(350);
        return Map.of(
                "ok", true,
                "thread", Thread.currentThread().toString()
        );
    }

    @PostMapping("/books/{id}/reindex")
    public Map<String, Object> reindex(@PathVariable long id) {
        log.info("Caller thread for reindex({}): {}", id, Thread.currentThread().getName());
        searchIndexService.updateIndex(id);
        return Map.of("queued", true, "bookId", id, "callerThread", Thread.currentThread().getName());
    }
}
