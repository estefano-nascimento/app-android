package com.appsamurai.storyly.exoplayer2.core.scheduler;

/* JADX INFO: loaded from: classes9.dex */
public interface Scheduler {
    boolean cancel();

    Requirements getSupportedRequirements(Requirements requirements);

    boolean schedule(Requirements requirements, String str, String str2);
}
