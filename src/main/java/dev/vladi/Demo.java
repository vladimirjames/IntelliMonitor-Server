package dev.vladi;

import com.sun.management.OperatingSystemMXBean;
import dev.vladi.intellimonitor.model.SystemMetrics;
import tools.jackson.databind.ObjectMapper;

import java.lang.management.ManagementFactory;

public class Demo {

    public static void main(String[] args) {

        ObjectMapper objectMapper = new ObjectMapper();

        var memoryBean = ManagementFactory.getMemoryMXBean();

        var heapMemory = memoryBean.getHeapMemoryUsage();

        var usedHeapMemory = heapMemory.getUsed();
        var maximumHeapMemory = heapMemory.getMax();


        double usedHeapMemoryMB = usedHeapMemory / (1024.0 * 1024.0);
        double usedMaximumHeapMB = maximumHeapMemory / (1024.0 * 1024.0);

        double memoryUsagePercentage = (usedHeapMemoryMB / usedMaximumHeapMB) * 100;


        System.out.println("---------Heap Memory Info---------");
        System.out.printf("Heap Memory Usage: %.2f MB \n", usedHeapMemoryMB);
        System.out.printf("Maximum Heap Memory Usage: %.2f MB \n", usedMaximumHeapMB);
        System.out.printf("Memory Usage: %.2f%% \n\n", memoryUsagePercentage);



        var osBean = ManagementFactory.getOperatingSystemMXBean();

        OperatingSystemMXBean sunOsBean =  (OperatingSystemMXBean) osBean;

        var cpuLoad = sunOsBean.getProcessCpuLoad();

        System.out.println("---------CPU Info---------");
        System.out.printf("CPU Load: %.2f%% \n\n", (cpuLoad * 100));


        var threadBean = ManagementFactory.getThreadMXBean();
        var threadCount = threadBean.getThreadCount();
        var peakThreadCount = threadBean.getPeakThreadCount();
        System.out.println("---------Thread Info---------");
        System.out.println("Current Thread Count: " + threadCount);
        System.out.println("Peak Thread Count: " + peakThreadCount);


        System.out.println("\n---------GarbageCollection Info---------");
        var gcBeans = ManagementFactory.getGarbageCollectorMXBeans();

        long totalGcCount = 0;
        long totalGcTime = 0;

        for(var gcBean : gcBeans) {

            totalGcCount += gcBean.getCollectionCount();
            totalGcTime += gcBean.getCollectionTime();

        }

//        System.out.println("GC Name: " + gcBean.getName());
        System.out.println("GC Count: " + totalGcCount);
        System.out.println("GC Time: " + totalGcTime + " ms \n\n");



        SystemMetrics metrics = new SystemMetrics("Todo Application", cpuLoad, usedHeapMemoryMB, usedMaximumHeapMB, memoryUsagePercentage, threadCount, peakThreadCount, totalGcCount, totalGcTime);

        String json = objectMapper.writeValueAsString(metrics);

        System.out.println("---------JSON Response---------");
        System.out.println(json);




    }

}
