package com.tekartik.sqflite;

/* JADX INFO: loaded from: classes10.dex */
public interface DatabaseWorkerPool {
    void ColorUtilsCompanion(Database database, Runnable runnable);

    void FlutterError();

    void FlutterError(DatabaseTask databaseTask);

    void IsEnabledMessage();

    /* JADX INFO: renamed from: com.tekartik.sqflite.DatabaseWorkerPool$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void FlutterError(final DatabaseWorkerPool databaseWorkerPool, final Database database, Runnable runnable) {
            databaseWorkerPool.FlutterError(new DatabaseTask(database == null ? null : new DatabaseDelegate() { // from class: com.tekartik.sqflite.DatabaseWorkerPool.1
                @Override // com.tekartik.sqflite.DatabaseDelegate
                public final int ColorUtils() {
                    return database.WakelockPlusApi;
                }

                @Override // com.tekartik.sqflite.DatabaseDelegate
                public final boolean ColorUtilsCompanion() {
                    return database.IsEnabledMessageCompanion();
                }
            }, runnable));
        }

        public static DatabaseWorkerPool FlutterError(String str, int i, int i2) {
            if (i == 1) {
                return new SingleDatabaseWorkerPoolImpl(str, i2);
            }
            return new DatabaseWorkerPoolImpl(str, i, i2);
        }
    }
}
