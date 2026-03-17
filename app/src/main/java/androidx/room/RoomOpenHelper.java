package androidx.room;

import android.database.Cursor;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

/* JADX INFO: loaded from: classes6.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
    private DatabaseConfiguration ColorUtilsCompanion;
    private final Delegate FlutterError;
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str, String str2) {
        super(delegate.IsEnabledMessageCompanion);
        this.ColorUtilsCompanion = databaseConfiguration;
        this.FlutterError = delegate;
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = str2;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
        boolean zIsEnabledMessage = IsEnabledMessage(supportSQLiteDatabase);
        this.FlutterError.IsEnabledMessageCompanion(supportSQLiteDatabase);
        if (!zIsEnabledMessage) {
            ValidationResult validationResultColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(supportSQLiteDatabase);
            if (!validationResultColorUtilsCompanion.FlutterError) {
                StringBuilder sb = new StringBuilder("Pre-packaged database has an invalid schema: ");
                sb.append(validationResultColorUtilsCompanion.IsEnabledMessage);
                throw new IllegalStateException(sb.toString());
            }
        }
        supportSQLiteDatabase.FlutterError("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        supportSQLiteDatabase.FlutterError(RoomMasterTable.ColorUtils(this.IsEnabledMessageCompanion));
        this.FlutterError.FlutterError();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0031 A[EDGE_INSN: B:60:0x0031->B:18:0x0031 BREAK  A[LOOP:1: B:12:0x001b->B:63:?], SYNTHETIC] */
    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(androidx.sqlite.db.SupportSQLiteDatabase r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomOpenHelper.IsEnabledMessageCompanion(androidx.sqlite.db.SupportSQLiteDatabase, int, int):void");
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        IsEnabledMessageCompanion(supportSQLiteDatabase, i, i2);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public final void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.ColorUtilsCompanion(supportSQLiteDatabase);
        if (IsEnabledMessageCompanion(supportSQLiteDatabase)) {
            Cursor cursorIsEnabledMessage = supportSQLiteDatabase.IsEnabledMessage(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                String string = cursorIsEnabledMessage.moveToFirst() ? cursorIsEnabledMessage.getString(0) : null;
                cursorIsEnabledMessage.close();
                if (!this.IsEnabledMessageCompanion.equals(string) && !this.IsEnabledMessage.equals(string)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
            } catch (Throwable th) {
                cursorIsEnabledMessage.close();
                throw th;
            }
        } else {
            ValidationResult validationResultColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(supportSQLiteDatabase);
            if (!validationResultColorUtilsCompanion.FlutterError) {
                StringBuilder sb = new StringBuilder("Pre-packaged database has an invalid schema: ");
                sb.append(validationResultColorUtilsCompanion.IsEnabledMessage);
                throw new IllegalStateException(sb.toString());
            }
            supportSQLiteDatabase.FlutterError("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            supportSQLiteDatabase.FlutterError(RoomMasterTable.ColorUtils(this.IsEnabledMessageCompanion));
        }
        this.FlutterError.ColorUtils(supportSQLiteDatabase);
        this.ColorUtilsCompanion = null;
    }

    private static boolean IsEnabledMessageCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorIsEnabledMessageCompanion.moveToFirst()) {
                if (cursorIsEnabledMessageCompanion.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    private static boolean IsEnabledMessage(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorIsEnabledMessageCompanion.moveToFirst()) {
                if (cursorIsEnabledMessageCompanion.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    public static abstract class Delegate {
        public final int IsEnabledMessageCompanion = 12;

        protected abstract void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void FlutterError();

        protected abstract void FlutterError(SupportSQLiteDatabase supportSQLiteDatabase);

        protected void IsEnabledMessage(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        protected abstract void IsEnabledMessageCompanion(SupportSQLiteDatabase supportSQLiteDatabase);

        public Delegate(int i) {
        }

        protected ValidationResult ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    public static class ValidationResult {
        public final boolean FlutterError;
        public final String IsEnabledMessage;

        public ValidationResult(boolean z, String str) {
            this.FlutterError = z;
            this.IsEnabledMessage = str;
        }
    }
}
