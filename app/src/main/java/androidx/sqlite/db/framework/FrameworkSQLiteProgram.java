package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.db.SupportSQLiteProgram;

/* JADX INFO: loaded from: classes6.dex */
class FrameworkSQLiteProgram implements SupportSQLiteProgram {
    private final SQLiteProgram ColorUtils;

    FrameworkSQLiteProgram(SQLiteProgram sQLiteProgram) {
        this.ColorUtils = sQLiteProgram;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtilsCompanion(int i) {
        this.ColorUtils.bindNull(i);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtils(int i, long j) {
        this.ColorUtils.bindLong(i, j);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void IsEnabledMessageCompanion(int i, double d) {
        this.ColorUtils.bindDouble(i, d);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void ColorUtils(int i, String str) {
        this.ColorUtils.bindString(i, str);
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public final void IsEnabledMessage(int i, byte[] bArr) {
        this.ColorUtils.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.ColorUtils.close();
    }
}
