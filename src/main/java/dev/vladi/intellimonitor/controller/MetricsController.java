package dev.vladi.intellimonitor.controller;
import dev.vladi.intellimonitor.repository.MetricsRepository;

import dev.vladi.intellimonitor.model.SystemMetrics;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class MetricsController {

    private final MetricsRepository metricsRepository;


    public MetricsController(MetricsRepository metricsRepository) {
        this.metricsRepository = metricsRepository;
    }

    @PostMapping("/api/metrics")
    public void receiveMetrics(@RequestBody SystemMetrics metrics) {

        metricsRepository.saveMetrics(metrics);

    }

}
