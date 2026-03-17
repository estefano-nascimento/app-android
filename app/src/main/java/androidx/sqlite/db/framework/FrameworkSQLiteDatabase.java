package androidx.sqlite.db.framework;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.util.Pair;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {
    final SQLiteDatabase IsEnabledMessage;
    private static final String[] IsEnabledMessageCompanion = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] FlutterError = new String[0];

    FrameworkSQLiteDatabase(SQLiteDatabase sQLiteDatabase) {
        this.IsEnabledMessage = sQLiteDatabase;
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final SupportSQLiteStatement IsEnabledMessage(String str) {
        return new FrameworkSQLiteStatement(this.IsEnabledMessage.compileStatement(str));
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void ColorUtils() {
        this.IsEnabledMessage.beginTransaction();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void FlutterError() {
        this.IsEnabledMessage.endTransaction();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void ToggleMessage() {
        this.IsEnabledMessage.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean IsEnabledMessage() {
        return this.IsEnabledMessage.inTransaction();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor IsEnabledMessageCompanion(String str) {
        return IsEnabledMessage(new SimpleSQLiteQuery(str));
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final Cursor IsEnabledMessage(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.IsEnabledMessage.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase.1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                supportSQLiteQuery.ColorUtilsCompanion(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, supportSQLiteQuery.ColorUtils(), FlutterError, null);
    }

    /* JADX INFO: renamed from: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$2, reason: invalid class name */
    class AnonymousClass2 implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ SupportSQLiteQuery IsEnabledMessage;

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.IsEnabledMessage.ColorUtilsCompanion(new FrameworkSQLiteProgram(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void FlutterError(String str) throws SQLException {
        this.IsEnabledMessage.execSQL(str);
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final void IsEnabledMessageCompanion(String str, Object[] objArr) throws SQLException {
        this.IsEnabledMessage.execSQL(str, objArr);
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final boolean ToggleMessageCompanion() {
        return this.IsEnabledMessage.isOpen();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final String ColorUtilsCompanion() {
        return this.IsEnabledMessage.getPath();
    }

    @Override // androidx.sqlite.db.SupportSQLiteDatabase
    public final List<Pair<String, String>> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.getAttachedDbs();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.IsEnabledMessage.close();
    }
}
