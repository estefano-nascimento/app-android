package com.tekartik.sqflite;

import com.tekartik.sqflite.DatabaseWorkerPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class DatabaseWorkerPoolImpl implements DatabaseWorkerPool {
    final String ColorUtilsCompanion;
    final int IsEnabledMessage;
    final int ToggleMessageCompanion;
    private final LinkedList<DatabaseTask> WakelockPlusApi = new LinkedList<>();
    final Set<DatabaseWorker> IsEnabledMessageCompanion = new HashSet();
    final Set<DatabaseWorker> FlutterError = new HashSet();
    final Map<Integer, DatabaseWorker> ColorUtils = new HashMap();

    DatabaseWorkerPoolImpl(String str, int i, int i2) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = i;
        this.ToggleMessageCompanion = i2;
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void FlutterError() {
        synchronized (this) {
            for (int i = 0; i < this.IsEnabledMessage; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.ColorUtilsCompanion);
                sb.append(i);
                final DatabaseWorker databaseWorker = new DatabaseWorker(sb.toString(), this.ToggleMessageCompanion);
                databaseWorker.FlutterError(new Runnable() { // from class: com.tekartik.sqflite.DatabaseWorkerPoolImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DatabaseDelegate databaseDelegate;
                        DatabaseWorkerPoolImpl databaseWorkerPoolImpl = this.IsEnabledMessage;
                        DatabaseWorker databaseWorker2 = databaseWorker;
                        synchronized (databaseWorkerPoolImpl) {
                            HashSet hashSet = new HashSet(databaseWorkerPoolImpl.IsEnabledMessageCompanion);
                            databaseWorkerPoolImpl.FlutterError.remove(databaseWorker2);
                            databaseWorkerPoolImpl.IsEnabledMessageCompanion.add(databaseWorker2);
                            DatabaseTask databaseTask = databaseWorker2.IsEnabledMessage;
                            if ((databaseTask == null || (databaseDelegate = databaseTask.IsEnabledMessageCompanion) == null || !databaseDelegate.ColorUtilsCompanion()) && databaseWorker2.IsEnabledMessage() != null) {
                                databaseWorkerPoolImpl.ColorUtils.remove(databaseWorker2.IsEnabledMessage());
                            }
                            databaseWorkerPoolImpl.ColorUtils(databaseWorker2);
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                databaseWorkerPoolImpl.ColorUtils((DatabaseWorker) it.next());
                            }
                        }
                    }
                });
                this.IsEnabledMessageCompanion.add(databaseWorker);
            }
        }
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void IsEnabledMessage() {
        synchronized (this) {
            Iterator<DatabaseWorker> it = this.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                it.next().ColorUtils();
            }
            Iterator<DatabaseWorker> it2 = this.FlutterError.iterator();
            while (it2.hasNext()) {
                it2.next().ColorUtils();
            }
        }
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void FlutterError(DatabaseTask databaseTask) {
        synchronized (this) {
            this.WakelockPlusApi.add(databaseTask);
            Iterator it = new HashSet(this.IsEnabledMessageCompanion).iterator();
            while (it.hasNext()) {
                ColorUtils((DatabaseWorker) it.next());
            }
        }
    }

    final void ColorUtils(final DatabaseWorker databaseWorker) {
        synchronized (this) {
            final DatabaseTask databaseTaskIsEnabledMessageCompanion = IsEnabledMessageCompanion(databaseWorker);
            if (databaseTaskIsEnabledMessageCompanion != null) {
                this.FlutterError.add(databaseWorker);
                this.IsEnabledMessageCompanion.remove(databaseWorker);
                DatabaseDelegate databaseDelegate = databaseTaskIsEnabledMessageCompanion.IsEnabledMessageCompanion;
                if ((databaseDelegate != null ? Integer.valueOf(databaseDelegate.ColorUtils()) : null) != null) {
                    Map<Integer, DatabaseWorker> map = this.ColorUtils;
                    DatabaseDelegate databaseDelegate2 = databaseTaskIsEnabledMessageCompanion.IsEnabledMessageCompanion;
                    map.put(databaseDelegate2 != null ? Integer.valueOf(databaseDelegate2.ColorUtils()) : null, databaseWorker);
                }
                databaseWorker.FlutterError.post(new Runnable() { // from class: com.tekartik.sqflite.DatabaseWorker$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        databaseWorker.ColorUtils(databaseTaskIsEnabledMessageCompanion);
                    }
                });
            }
        }
    }

    private DatabaseTask IsEnabledMessageCompanion(DatabaseWorker databaseWorker) {
        DatabaseWorker databaseWorker2;
        DatabaseTask next;
        synchronized (this) {
            ListIterator<DatabaseTask> listIterator = this.WakelockPlusApi.listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                next = listIterator.next();
                DatabaseDelegate databaseDelegate = next.IsEnabledMessageCompanion;
                if ((databaseDelegate != null ? Integer.valueOf(databaseDelegate.ColorUtils()) : null) != null) {
                    Map<Integer, DatabaseWorker> map = this.ColorUtils;
                    DatabaseDelegate databaseDelegate2 = next.IsEnabledMessageCompanion;
                    databaseWorker2 = map.get(databaseDelegate2 != null ? Integer.valueOf(databaseDelegate2.ColorUtils()) : null);
                }
                if (databaseWorker2 == null) {
                    break;
                }
            } while (databaseWorker2 != databaseWorker);
            listIterator.remove();
            return next;
        }
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final /* synthetic */ void ColorUtilsCompanion(Database database, Runnable runnable) {
        DatabaseWorkerPool.CC.FlutterError(this, database, runnable);
    }
}
