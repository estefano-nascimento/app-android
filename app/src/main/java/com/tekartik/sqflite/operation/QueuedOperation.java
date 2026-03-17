package com.tekartik.sqflite.operation;

/* JADX INFO: loaded from: classes10.dex */
public class QueuedOperation {
    public final Runnable ColorUtils;
    final Operation ColorUtilsCompanion;

    public QueuedOperation(Operation operation, Runnable runnable) {
        this.ColorUtilsCompanion = operation;
        this.ColorUtils = runnable;
    }
}
