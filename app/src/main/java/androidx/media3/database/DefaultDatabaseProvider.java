package androidx.media3.database;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultDatabaseProvider implements DatabaseProvider {
    private final SQLiteOpenHelper ColorUtilsCompanion;

    @Override // androidx.media3.database.DatabaseProvider
    public final SQLiteDatabase getWritableDatabase() {
        return this.ColorUtilsCompanion.getWritableDatabase();
    }

    @Override // androidx.media3.database.DatabaseProvider
    public final SQLiteDatabase getReadableDatabase() {
        return this.ColorUtilsCompanion.getReadableDatabase();
    }
}
