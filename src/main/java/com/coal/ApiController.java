package com.coal;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final ReadingRepo readings;
    private final TaskRepo tasks;
    private final RiskModel model;

    public ApiController(ReadingRepo readings, TaskRepo tasks, RiskModel model) {
        this.readings = readings; this.tasks = tasks; this.model = model;
    }

    @GetMapping("/readings") public List<Reading> readings() { return readings.findAll(); }

    @PostMapping("/readings") public Reading add(@RequestBody Reading r) {
        r.id = null;
        r.risk = model.score(r);
        return readings.save(r);
    }

    @GetMapping("/tasks") public List<Task> tasks() { return tasks.findAll(); }

    @PostMapping("/tasks") public Task add(@RequestBody Task t) {
        t.id = null;
        return tasks.save(t);
    }

    @PutMapping("/tasks/{id}/done") public Task done(@PathVariable Long id) {
        Task t = tasks.findById(id).orElseThrow();
        t.done = true;
        return tasks.save(t);
    }
}
