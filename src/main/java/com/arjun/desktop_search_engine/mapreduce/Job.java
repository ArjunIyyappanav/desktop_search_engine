package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public class Job<K1, V1, K2, V2, K3, V3> {
    private final JobContext<K1, V1, K2, V2, K3, V3> context;

    public Job(JobContext<K1, V1, K2, V2, K3, V3> context) {
        this.context = context;
    }

    public List<Pair<K3, V3>> run() throws InterruptedException {
        JobScheduler<K1, V1, K2, V2, K3, V3> scheduler = new JobScheduler<>(context);
        return scheduler.schedule();
    }
}
