package com.tekartik.sqflite;

/* JADX INFO: loaded from: classes10.dex */
final class DatabaseTask {
    final Runnable FlutterError;
    final DatabaseDelegate IsEnabledMessageCompanion;

    DatabaseTask(DatabaseDelegate databaseDelegate, Runnable runnable) {
        this.IsEnabledMessageCompanion = databaseDelegate;
        this.FlutterError = runnable;
    }
}
