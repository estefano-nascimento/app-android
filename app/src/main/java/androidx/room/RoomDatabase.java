package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RoomDatabase {

    @Deprecated
    public volatile SupportSQLiteDatabase ColorUtils;

    @Deprecated
    public List<Callback> IsEnabledMessage;
    public SupportSQLiteOpenHelper IsEnabledMessageCompanion;
    Executor Messages_gKt;
    boolean ToggleMessage;
    private boolean ToggleMessageCompanion;
    Executor WakelockPlusApiCompanion;
    final ReentrantReadWriteLock FlutterError = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> WakelockPlusApiCompanionExternalSyntheticLambda1 = new ThreadLocal<>();
    private final Map<String, Object> WakelockPlusApi = new ConcurrentHashMap();
    public final InvalidationTracker ColorUtilsCompanion = ColorUtils();

    public static abstract class Callback {
        public void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }

    public static class MigrationContainer {
        HashMap<Integer, TreeMap<Integer, Migration>> FlutterError = new HashMap<>();
    }

    protected abstract InvalidationTracker ColorUtils();

    protected abstract SupportSQLiteOpenHelper FlutterError(DatabaseConfiguration databaseConfiguration);

    public final void IsEnabledMessageCompanion(DatabaseConfiguration databaseConfiguration) {
        SupportSQLiteOpenHelper supportSQLiteOpenHelperFlutterError = FlutterError(databaseConfiguration);
        this.IsEnabledMessageCompanion = supportSQLiteOpenHelperFlutterError;
        if (supportSQLiteOpenHelperFlutterError instanceof SQLiteCopyOpenHelper) {
            ((SQLiteCopyOpenHelper) supportSQLiteOpenHelperFlutterError).IsEnabledMessageCompanion = databaseConfiguration;
        }
        boolean z = databaseConfiguration.ToggleMessageCompanion == JournalMode.WRITE_AHEAD_LOGGING;
        this.IsEnabledMessageCompanion.IsEnabledMessage(z);
        this.IsEnabledMessage = databaseConfiguration.FlutterError;
        this.WakelockPlusApiCompanion = databaseConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.Messages_gKt = new TransactionExecutor(databaseConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.ToggleMessageCompanion = databaseConfiguration.IsEnabledMessageCompanion;
        this.ToggleMessage = z;
        if (databaseConfiguration.Messages_gKt) {
            InvalidationTracker invalidationTracker = this.ColorUtilsCompanion;
            invalidationTracker.ColorUtilsCompanion = new MultiInstanceInvalidationClient(databaseConfiguration.ColorUtils, databaseConfiguration.WakelockPlusApi, invalidationTracker, invalidationTracker.ColorUtils.WakelockPlusApiCompanion);
        }
    }

    public final void FlutterError() {
        if (!this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage() && this.WakelockPlusApiCompanionExternalSyntheticLambda1.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().FlutterError();
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage()) {
            return;
        }
        InvalidationTracker invalidationTracker = this.ColorUtilsCompanion;
        if (invalidationTracker.Messages_gKt.compareAndSet(false, true)) {
            invalidationTracker.ColorUtils.WakelockPlusApiCompanion.execute(invalidationTracker.WakelockPlusApi);
        }
    }

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        public static boolean IsEnabledMessageCompanion(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }
    }

    public static class Builder<T extends RoomDatabase> {
        public Executor ArtificialStackFrames;
        public String ColorUtils;
        public ArrayList<Callback> ColorUtilsCompanion;
        public final Context FlutterError;
        public Executor ICustomTabsCallbackDefault;
        public boolean IsEnabledMessage;
        public boolean IsEnabledMessageCompanion;
        public SupportSQLiteOpenHelper.Factory Messages_gKt;
        public final Class<T> ToggleMessage;
        public Set<Integer> WakelockPlusApiCodec;
        public File WakelockPlusApiCompanion;
        public final String WakelockPlusApiCompanionExternalSyntheticLambda0;
        public boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        public Set<Integer> WakelockPlusApiCompanioncodec2;
        public JournalMode ToggleMessageCompanion = JournalMode.AUTOMATIC;
        public boolean _BOUNDARY = true;
        public final MigrationContainer WakelockPlusApi = new MigrationContainer();

        Builder(Context context, Class<T> cls, String str) {
            this.FlutterError = context;
            this.ToggleMessage = cls;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str;
        }

        public final Builder<T> FlutterError(Migration... migrationArr) {
            if (this.WakelockPlusApiCompanioncodec2 == null) {
                this.WakelockPlusApiCompanioncodec2 = new HashSet();
            }
            int length = migrationArr.length;
            for (int i = 0; i <= 0; i++) {
                Migration migration = migrationArr[0];
                this.WakelockPlusApiCompanioncodec2.add(Integer.valueOf(migration.FlutterError));
                this.WakelockPlusApiCompanioncodec2.add(Integer.valueOf(migration.IsEnabledMessageCompanion));
            }
            MigrationContainer migrationContainer = this.WakelockPlusApi;
            int length2 = migrationArr.length;
            for (int i2 = 0; i2 <= 0; i2++) {
                Migration migration2 = migrationArr[0];
                int i3 = migration2.FlutterError;
                int i4 = migration2.IsEnabledMessageCompanion;
                TreeMap<Integer, Migration> treeMap = migrationContainer.FlutterError.get(Integer.valueOf(i3));
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    migrationContainer.FlutterError.put(Integer.valueOf(i3), treeMap);
                }
                treeMap.get(Integer.valueOf(i4));
                treeMap.put(Integer.valueOf(i4), migration2);
            }
            return this;
        }
    }

    public final void ColorUtilsCompanion() {
        if (!this.ToggleMessageCompanion && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void IsEnabledMessage(SupportSQLiteDatabase supportSQLiteDatabase) {
        InvalidationTracker invalidationTracker = this.ColorUtilsCompanion;
        synchronized (invalidationTracker) {
            if (invalidationTracker.IsEnabledMessageCompanion) {
                return;
            }
            supportSQLiteDatabase.FlutterError("PRAGMA temp_store = MEMORY;");
            supportSQLiteDatabase.FlutterError("PRAGMA recursive_triggers='ON';");
            supportSQLiteDatabase.FlutterError("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            invalidationTracker.ColorUtilsCompanion(supportSQLiteDatabase);
            invalidationTracker.IsEnabledMessage = supportSQLiteDatabase.IsEnabledMessage("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
            invalidationTracker.IsEnabledMessageCompanion = true;
        }
    }
}
