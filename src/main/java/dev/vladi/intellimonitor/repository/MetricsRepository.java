package dev.vladi.intellimonitor.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import dev.vladi.intellimonitor.model.SystemMetrics;

@Repository
public class MetricsRepository {

    private final JdbcTemplate jdbcTemplate;

    public MetricsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveMetrics(SystemMetrics metrics) {

        String sql = """
        INSERT INTO SYSTEM_METRICS (
            APPLICATION_NAME,
            CPU_USAGE,
            USED_HEAP_MEMORY_MB,
            MAXIMUM_HEAP_MEMORY_MB,
            MEMORY_USAGE_PERCENTAGE,
            THREAD_COUNT,
            PEAK_THREAD_COUNT,
            GC_COLLECTION_COUNT,
            GC_COLLECTION_TIME_MS,
            RECORDED_AT
        )
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, SYSTIMESTAMP)
        """;

        jdbcTemplate.update(
                sql,
                metrics.applicationName(),
                metrics.cpuUsage(),
                metrics.usedHeapMemoryMB(),
                metrics.maximumHeapMemoryMB(),
                metrics.memoryUsagePercentage(),
                metrics.threadCount(),
                metrics.peakThreadCount(),
                metrics.gcCollectionCount(),
                metrics.gcCollectionTimeMs()
        );

    }

}