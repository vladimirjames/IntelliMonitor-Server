package dev.vladi.intellimonitor.model;

public record SystemMetrics(
        String applicationName,
        double cpuUsage,
        double usedHeapMemoryMB,
        double maximumHeapMemoryMB,
        double memoryUsagePercentage,
        int threadCount,
        int peakThreadCount,
        long gcCollectionCount,
        long gcCollectionTimeMs
) {


}
