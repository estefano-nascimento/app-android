package androidx.room;

import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {
    static final TreeMap<Integer, RoomSQLiteQuery> IsEnabledMessageCompanion = new TreeMap<>();
    int ColorUtils;
    final int ColorUtilsCompanion;
    public final int[] FlutterError;
    final byte[][] IsEnabledMessage;
    private volatile String Messages_gKt;
    public final long[] ToggleMessage;
    public final String[] WakelockPlusApi;
    final double[] WakelockPlusApiCompanion;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: androidx.room.RoomSQLiteQuery$1, reason: invalid class name */
    static final class AnonymousClass1 implements SupportSQLiteProgram {
        final /* synthetic */ RoomSQLiteQuery FlutterError;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // androidx.sqlite.db.SupportSQLiteProgram
        public final void ColorUtilsCompanion(int i) {
            this.FlutterError.FlutterError[i] = 1;
        }

        @Override // androidx.sqlite.db.SupportSQLiteProgram
        public final void ColorUtils(int i, long j) {
            RoomSQLiteQuery roomSQLiteQuery = this.FlutterError;
            roomSQLiteQuery.FlutterError[i] = 2;
            roomSQLiteQuery.ToggleMessage[i] = j;
        }

        @Override // androidx.sqlite.db.SupportSQLiteProgram
        public final void IsEnabledMessageCompanion(int i, double d) {
            RoomSQLiteQuery roomSQLiteQuery = this.FlutterError;
            roomSQLiteQuery.FlutterError[i] = 3;
            roomSQLiteQuery.WakelockPlusApiCompanion[i] = d;
        }

        @Override // androidx.sqlite.db.SupportSQLiteProgram
        public final void ColorUtils(int i, String str) {
            RoomSQLiteQuery roomSQLiteQuery = this.FlutterError;
            roomSQLiteQuery.FlutterError[i] = 4;
            roomSQLiteQuery.WakelockPlusApi[i] = str;
        }

        @Override // androidx.sqlite.db.SupportSQLiteProgram
        public final void IsEnabledMessage(int i, byte[] bArr) {
            RoomSQLiteQuery roomSQLiteQuery = this.FlutterError;
            roomSQLiteQuery.FlutterError[i] = 5;
            roomSQLiteQuery.IsEnabledMessage[i] = bArr;
        }
    }

    public static RoomSQLiteQuery ColorUtilsCompanion(String str, int i) {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = IsEnabledMessageCompanion;
        synchronized (treeMap) {
            Map.Entry<Integer, RoomSQLiteQuery> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry != null) {
                treeMap.remove(entryCeilingEntry.getKey());
                RoomSQLiteQuery value = entryCeilingEntry.getValue();
                value.Messages_gKt = str;
                value.ColorUtils = i;
                return value;
            }
            RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i);
            roomSQLiteQuery.Messages_gKt = str;
            roomSQLiteQuery.ColorUtils = i;
            return roomSQLiteQuery;
        }
    }

    private RoomSQLiteQuery(int i) {
        this.ColorUtilsCompanion = i;
        int i2 = i + 1;
        this.FlutterError = new int[i2];
        this.ToggleMessage = new long[i2];
        this.WakelockPlusApiCompanion = new double[i2];
        this.WakelockPlusApi = new String[i2];
        this.IsEnabledMessage = new byte[i2][];
    }

    public final void IsEnabledMessageCompanion() {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = IsEnabledMessageCompanion;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.ColorUtilsCompanion), this);
            if (treeMap.size() > 15) {
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                for (int size = treeMap.size() - 10; size > 0; size--) {
                    it.next();
                    it.remove();
                }
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final void ColorUtilsCompanion(SupportSQLiteProgram supportSQLiteProgram) {
        for (int i = 1; i <= this.ColorUtils; i++) {
            int i2 = this.FlutterError[i];
            if (i2 == 1) {
                supportSQLiteProgram.ColorUtilsCompanion(i);
            } else if (i2 == 2) {
                supportSQLiteProgram.ColorUtils(i, this.ToggleMessage[i]);
            } else if (i2 == 3) {
                supportSQLiteProgram.IsEnabledMessageCompanion(i, this.WakelockPlusApiCompanion[i]);
            } else if (i2 == 4) {
                supportSQLiteProgram.ColorUtils(i, this.WakelockPlusApi[i]);
            } else if (i2 == 5) {
                supportSQLiteProgram.IsEnabledMessage(i, this.IsEnabledMessage[i]);
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtilsCompanion(int i) {
        this.FlutterError[i] = 1;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtils(int i, long j) {
        this.FlutterError[i] = 2;
        this.ToggleMessage[i] = j;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void IsEnabledMessageCompanion(int i, double d) {
        this.FlutterError[i] = 3;
        this.WakelockPlusApiCompanion[i] = d;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtils(int i, String str) {
        this.FlutterError[i] = 4;
        this.WakelockPlusApi[i] = str;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void IsEnabledMessage(int i, byte[] bArr) {
        this.FlutterError[i] = 5;
        this.IsEnabledMessage[i] = bArr;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final String ColorUtils() {
        return this.Messages_gKt;
    }
}
