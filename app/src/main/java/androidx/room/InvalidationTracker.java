package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.view.LiveData;
import com.dynatrace.android.agent.Global;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public class InvalidationTracker {
    private static final String[] WakelockPlusApiCompanion = {"UPDATE", "DELETE", "INSERT"};
    final RoomDatabase ColorUtils;
    MultiInstanceInvalidationClient ColorUtilsCompanion;
    volatile SupportSQLiteStatement IsEnabledMessage;
    final String[] ToggleMessage;
    private Map<String, Set<String>> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ObservedTableTracker WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final InvalidationLiveDataContainer WakelockPlusApiCompanioncodec2;
    AtomicBoolean Messages_gKt = new AtomicBoolean(false);
    volatile boolean IsEnabledMessageCompanion = false;
    final SafeIterableMap<Observer, ObserverWrapper> FlutterError = new SafeIterableMap<>();
    Runnable WakelockPlusApi = new Runnable() { // from class: androidx.room.InvalidationTracker.1
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set] */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Set] */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.util.Set] */
        @Override // java.lang.Runnable
        public void run() {
            ?? FlutterError;
            InvalidationTracker invalidationTracker;
            SupportSQLiteDatabase supportSQLiteDatabase;
            ReentrantReadWriteLock.ReadLock lock = InvalidationTracker.this.ColorUtils.FlutterError.readLock();
            try {
                try {
                    lock.lock();
                    invalidationTracker = InvalidationTracker.this;
                    supportSQLiteDatabase = invalidationTracker.ColorUtils.ColorUtils;
                } finally {
                    lock.unlock();
                }
            } catch (SQLiteException | IllegalStateException unused) {
                FlutterError = 0;
            }
            if (supportSQLiteDatabase != null && supportSQLiteDatabase.ToggleMessageCompanion()) {
                boolean z = invalidationTracker.IsEnabledMessageCompanion;
                FlutterError = z;
                if (!z) {
                    SupportSQLiteOpenHelper supportSQLiteOpenHelper = invalidationTracker.ColorUtils.IsEnabledMessageCompanion;
                    supportSQLiteOpenHelper.IsEnabledMessageCompanion();
                    FlutterError = supportSQLiteOpenHelper;
                }
                if (invalidationTracker.IsEnabledMessageCompanion) {
                    if (InvalidationTracker.this.Messages_gKt.compareAndSet(true, false)) {
                        if (InvalidationTracker.this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage()) {
                            return;
                        }
                        if (InvalidationTracker.this.ColorUtils.ToggleMessage) {
                            try {
                                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = InvalidationTracker.this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                                try {
                                    FlutterError = FlutterError();
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    supportSQLiteDatabaseIsEnabledMessageCompanion.ToggleMessage();
                                    supportSQLiteDatabaseIsEnabledMessageCompanion.FlutterError();
                                } catch (Throwable th2) {
                                    th = th2;
                                    supportSQLiteDatabaseIsEnabledMessageCompanion.FlutterError();
                                    throw th;
                                }
                            } catch (SQLiteException | IllegalStateException unused2) {
                            }
                        } else {
                            FlutterError = FlutterError();
                        }
                        if (FlutterError == 0 || FlutterError.isEmpty()) {
                            return;
                        }
                        synchronized (InvalidationTracker.this.FlutterError) {
                            Iterator<Map.Entry<Observer, ObserverWrapper>> it = InvalidationTracker.this.FlutterError.iterator();
                            while (it.hasNext()) {
                                ObserverWrapper value = it.next().getValue();
                                int length = value.IsEnabledMessageCompanion.length;
                                Set<String> hashSet = null;
                                for (int i = 0; i < length; i++) {
                                    if (FlutterError.contains(Integer.valueOf(value.IsEnabledMessageCompanion[i]))) {
                                        if (length == 1) {
                                            hashSet = value.ColorUtilsCompanion;
                                        } else {
                                            if (hashSet == null) {
                                                hashSet = new HashSet<>(length);
                                            }
                                            hashSet.add(value.ColorUtils[i]);
                                        }
                                    }
                                }
                                if (hashSet != null) {
                                    value.FlutterError.FlutterError(hashSet);
                                }
                            }
                        }
                    }
                }
            }
        }

        private Set<Integer> FlutterError() {
            HashSet hashSet = new HashSet();
            RoomDatabase roomDatabase = InvalidationTracker.this.ColorUtils;
            SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;");
            roomDatabase.ColorUtilsCompanion();
            roomDatabase.FlutterError();
            Cursor cursorIsEnabledMessage = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage(simpleSQLiteQuery);
            while (cursorIsEnabledMessage.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorIsEnabledMessage.getInt(0)));
                } catch (Throwable th) {
                    cursorIsEnabledMessage.close();
                    throw th;
                }
            }
            cursorIsEnabledMessage.close();
            if (!hashSet.isEmpty()) {
                InvalidationTracker.this.IsEnabledMessage.FlutterError();
            }
            return hashSet;
        }
    };
    final HashMap<String, Integer> ToggleMessageCompanion = new HashMap<>();

    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.ColorUtils = roomDatabase;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ObservedTableTracker(strArr.length);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = map2;
        this.WakelockPlusApiCompanioncodec2 = new InvalidationLiveDataContainer(roomDatabase);
        int length = strArr.length;
        this.ToggleMessage = new String[7];
        for (int i = 0; i < 7; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.ToggleMessageCompanion.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.ToggleMessage[i] = str.toLowerCase(Locale.US);
            } else {
                this.ToggleMessage[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.ToggleMessageCompanion.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> map3 = this.ToggleMessageCompanion;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    private static void ColorUtilsCompanion(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append(Global.UNDERSCORE);
        sb.append(str2);
        sb.append("`");
    }

    private void FlutterError(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        String str = this.ToggleMessage[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : WakelockPlusApiCompanion) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            ColorUtilsCompanion(sb, str, str2);
            supportSQLiteDatabase.FlutterError(sb.toString());
        }
    }

    private void IsEnabledMessageCompanion(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        StringBuilder sb = new StringBuilder("INSERT OR IGNORE INTO room_table_modification_log VALUES(");
        sb.append(i);
        sb.append(", 0)");
        supportSQLiteDatabase.FlutterError(sb.toString());
        String str = this.ToggleMessage[i];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : WakelockPlusApiCompanion) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            ColorUtilsCompanion(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            supportSQLiteDatabase.FlutterError(sb2.toString());
        }
    }

    public final void FlutterError(Observer observer) {
        ObserverWrapper observerWrapperColorUtils;
        SupportSQLiteDatabase supportSQLiteDatabase;
        String[] strArrIsEnabledMessage = IsEnabledMessage(observer.FlutterError);
        int[] iArr = new int[strArrIsEnabledMessage.length];
        int length = strArrIsEnabledMessage.length;
        for (int i = 0; i < length; i++) {
            Integer num = this.ToggleMessageCompanion.get(strArrIsEnabledMessage[i].toLowerCase(Locale.US));
            if (num == null) {
                StringBuilder sb = new StringBuilder("There is no table with name ");
                sb.append(strArrIsEnabledMessage[i]);
                throw new IllegalArgumentException(sb.toString());
            }
            iArr[i] = num.intValue();
        }
        ObserverWrapper observerWrapper = new ObserverWrapper(observer, iArr, strArrIsEnabledMessage);
        synchronized (this.FlutterError) {
            observerWrapperColorUtils = this.FlutterError.ColorUtils(observer, observerWrapper);
        }
        if (observerWrapperColorUtils == null && this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(iArr) && (supportSQLiteDatabase = this.ColorUtils.ColorUtils) != null && supportSQLiteDatabase.ToggleMessageCompanion()) {
            ColorUtilsCompanion(this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        }
    }

    private String[] IsEnabledMessage(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.containsKey(lowerCase)) {
                hashSet.addAll(this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final void IsEnabledMessage(Observer observer) {
        ObserverWrapper observerWrapperColorUtils;
        SupportSQLiteDatabase supportSQLiteDatabase;
        synchronized (this.FlutterError) {
            observerWrapperColorUtils = this.FlutterError.ColorUtils(observer);
        }
        if (observerWrapperColorUtils == null || !this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(observerWrapperColorUtils.IsEnabledMessageCompanion) || (supportSQLiteDatabase = this.ColorUtils.ColorUtils) == null || !supportSQLiteDatabase.ToggleMessageCompanion()) {
            return;
        }
        ColorUtilsCompanion(this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
    }

    public final void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (supportSQLiteDatabase.IsEnabledMessage()) {
            return;
        }
        while (true) {
            try {
                ReentrantReadWriteLock.ReadLock lock = this.ColorUtils.FlutterError.readLock();
                lock.lock();
                try {
                    int[] iArrColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
                    if (iArrColorUtilsCompanion == null) {
                        return;
                    }
                    int length = iArrColorUtilsCompanion.length;
                    supportSQLiteDatabase.ColorUtils();
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = iArrColorUtilsCompanion[i];
                            if (i2 == 1) {
                                IsEnabledMessageCompanion(supportSQLiteDatabase, i);
                            } else if (i2 == 2) {
                                FlutterError(supportSQLiteDatabase, i);
                            }
                        } catch (Throwable th) {
                            supportSQLiteDatabase.FlutterError();
                            throw th;
                        }
                    }
                    supportSQLiteDatabase.ToggleMessage();
                    supportSQLiteDatabase.FlutterError();
                    ObservedTableTracker observedTableTracker = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    synchronized (observedTableTracker) {
                        observedTableTracker.ColorUtilsCompanion = false;
                    }
                } finally {
                    lock.unlock();
                }
            } catch (SQLiteException | IllegalStateException unused) {
                return;
            }
        }
    }

    static class ObserverWrapper {
        final String[] ColorUtils;
        final Set<String> ColorUtilsCompanion;
        final Observer FlutterError;
        final int[] IsEnabledMessageCompanion;

        ObserverWrapper(Observer observer, int[] iArr, String[] strArr) {
            Set<String> setUnmodifiableSet;
            this.FlutterError = observer;
            this.IsEnabledMessageCompanion = iArr;
            this.ColorUtils = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(strArr[0]);
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            } else {
                setUnmodifiableSet = null;
            }
            this.ColorUtilsCompanion = setUnmodifiableSet;
        }
    }

    public static abstract class Observer {
        final String[] FlutterError;

        public abstract void FlutterError(Set<String> set);

        boolean FlutterError() {
            return false;
        }

        public Observer(String[] strArr) {
            this.FlutterError = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
    }

    static class ObservedTableTracker {
        final boolean[] ColorUtils;
        boolean ColorUtilsCompanion;
        boolean FlutterError;
        final long[] IsEnabledMessage;
        final int[] IsEnabledMessageCompanion;

        ObservedTableTracker(int i) {
            long[] jArr = new long[i];
            this.IsEnabledMessage = jArr;
            boolean[] zArr = new boolean[i];
            this.ColorUtils = zArr;
            this.IsEnabledMessageCompanion = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        final boolean IsEnabledMessage(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.IsEnabledMessage;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        z = true;
                        this.FlutterError = true;
                    }
                }
            }
            return z;
        }

        final boolean IsEnabledMessageCompanion(int... iArr) {
            boolean z;
            synchronized (this) {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.IsEnabledMessage;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z = true;
                        this.FlutterError = true;
                    }
                }
            }
            return z;
        }

        final int[] ColorUtilsCompanion() {
            synchronized (this) {
                if (this.FlutterError && !this.ColorUtilsCompanion) {
                    int length = this.IsEnabledMessage.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            this.ColorUtilsCompanion = true;
                            this.FlutterError = false;
                            return this.IsEnabledMessageCompanion;
                        }
                        boolean z = this.IsEnabledMessage[i] > 0;
                        boolean[] zArr = this.ColorUtils;
                        if (z != zArr[i]) {
                            this.IsEnabledMessageCompanion[i] = z ? 1 : 2;
                        } else {
                            this.IsEnabledMessageCompanion[i] = 0;
                        }
                        zArr[i] = z;
                        i++;
                    }
                }
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class WeakObserver extends Observer {
        final WeakReference<Observer> ColorUtilsCompanion;
        final InvalidationTracker IsEnabledMessage;

        WeakObserver(InvalidationTracker invalidationTracker, Observer observer) {
            super(observer.FlutterError);
            this.IsEnabledMessage = invalidationTracker;
            this.ColorUtilsCompanion = new WeakReference<>(observer);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        public final void FlutterError(Set<String> set) {
            Observer observer = this.ColorUtilsCompanion.get();
            if (observer == null) {
                this.IsEnabledMessage.IsEnabledMessage(this);
            } else {
                observer.FlutterError(set);
            }
        }
    }

    public final <T> LiveData<T> ColorUtils(String[] strArr, boolean z, Callable<T> callable) {
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.WakelockPlusApiCompanioncodec2;
        String[] strArrIsEnabledMessage = IsEnabledMessage(strArr);
        for (String str : strArrIsEnabledMessage) {
            if (!this.ToggleMessageCompanion.containsKey(str.toLowerCase(Locale.US))) {
                StringBuilder sb = new StringBuilder("There is no table with name ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return new RoomTrackingLiveData(invalidationLiveDataContainer.ColorUtilsCompanion, invalidationLiveDataContainer, z, callable, strArrIsEnabledMessage);
    }
}
