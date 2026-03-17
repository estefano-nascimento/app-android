package androidx.room.migration;

import androidx.sqlite.db.SupportSQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Migration {
    public final int FlutterError;
    public final int IsEnabledMessageCompanion;

    public abstract void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase);

    public Migration(int i, int i2) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = i2;
    }
}
