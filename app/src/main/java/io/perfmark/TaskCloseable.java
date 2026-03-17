package io.perfmark;

import java.io.Closeable;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskCloseable implements Closeable {
    static final TaskCloseable IsEnabledMessageCompanion = new TaskCloseable();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        PerfMark.Messages_gKt();
    }

    private TaskCloseable() {
    }
}
