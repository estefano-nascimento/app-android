package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {
    private final Context ColorUtils;
    private final Object ColorUtilsCompanion = new Object();
    private final SupportSQLiteOpenHelper.Callback FlutterError;
    private final String IsEnabledMessage;
    private OpenHelper IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    private final boolean ToggleMessageCompanion;

    public FrameworkSQLiteOpenHelper(Context context, String str, SupportSQLiteOpenHelper.Callback callback, boolean z) {
        this.ColorUtils = context;
        this.IsEnabledMessage = str;
        this.FlutterError = callback;
        this.ToggleMessageCompanion = z;
    }

    private OpenHelper IsEnabledMessage() {
        OpenHelper openHelper;
        synchronized (this.ColorUtilsCompanion) {
            if (this.IsEnabledMessageCompanion == null) {
                FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr = new FrameworkSQLiteDatabase[1];
                if (this.IsEnabledMessage != null && this.ToggleMessageCompanion) {
                    this.IsEnabledMessageCompanion = new OpenHelper(this.ColorUtils, new File(this.ColorUtils.getNoBackupFilesDir(), this.IsEnabledMessage).getAbsolutePath(), frameworkSQLiteDatabaseArr, this.FlutterError);
                } else {
                    this.IsEnabledMessageCompanion = new OpenHelper(this.ColorUtils, this.IsEnabledMessage, frameworkSQLiteDatabaseArr, this.FlutterError);
                }
                this.IsEnabledMessageCompanion.setWriteAheadLoggingEnabled(this.ToggleMessage);
            }
            openHelper = this.IsEnabledMessageCompanion;
        }
        return openHelper;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final void IsEnabledMessage(boolean z) {
        synchronized (this.ColorUtilsCompanion) {
            OpenHelper openHelper = this.IsEnabledMessageCompanion;
            if (openHelper != null) {
                openHelper.setWriteAheadLoggingEnabled(z);
            }
            this.ToggleMessage = z;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final SupportSQLiteDatabase IsEnabledMessageCompanion() {
        return IsEnabledMessage().IsEnabledMessage();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IsEnabledMessage().close();
    }

    static class OpenHelper extends SQLiteOpenHelper {
        private boolean ColorUtils;
        final SupportSQLiteOpenHelper.Callback ColorUtilsCompanion;
        final FrameworkSQLiteDatabase[] IsEnabledMessage;

        OpenHelper(Context context, String str, final FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr, final SupportSQLiteOpenHelper.Callback callback) {
            super(context, str, null, callback.ColorUtils, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.1
                @Override // android.database.DatabaseErrorHandler
                public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    FrameworkSQLiteDatabase frameworkSQLiteDatabaseIsEnabledMessageCompanion = OpenHelper.IsEnabledMessageCompanion(frameworkSQLiteDatabaseArr, sQLiteDatabase);
                    frameworkSQLiteDatabaseIsEnabledMessageCompanion.ColorUtilsCompanion();
                    if (!frameworkSQLiteDatabaseIsEnabledMessageCompanion.ToggleMessageCompanion()) {
                        SupportSQLiteOpenHelper.Callback.IsEnabledMessage(frameworkSQLiteDatabaseIsEnabledMessageCompanion.ColorUtilsCompanion());
                        return;
                    }
                    List<Pair<String, String>> listIsEnabledMessageCompanion = null;
                    try {
                        try {
                            listIsEnabledMessageCompanion = frameworkSQLiteDatabaseIsEnabledMessageCompanion.IsEnabledMessageCompanion();
                        } finally {
                            if (listIsEnabledMessageCompanion != null) {
                                Iterator<Pair<String, String>> it = listIsEnabledMessageCompanion.iterator();
                                while (it.hasNext()) {
                                    SupportSQLiteOpenHelper.Callback.IsEnabledMessage((String) it.next().second);
                                }
                            } else {
                                SupportSQLiteOpenHelper.Callback.IsEnabledMessage(frameworkSQLiteDatabaseIsEnabledMessageCompanion.ColorUtilsCompanion());
                            }
                        }
                    } catch (SQLiteException unused) {
                    }
                    try {
                        frameworkSQLiteDatabaseIsEnabledMessageCompanion.close();
                    } catch (IOException unused2) {
                    }
                }
            });
            this.ColorUtilsCompanion = callback;
            this.IsEnabledMessage = frameworkSQLiteDatabaseArr;
        }

        final SupportSQLiteDatabase IsEnabledMessage() {
            synchronized (this) {
                this.ColorUtils = false;
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                if (this.ColorUtils) {
                    close();
                    return IsEnabledMessage();
                }
                return IsEnabledMessageCompanion(this.IsEnabledMessage, writableDatabase);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.ColorUtilsCompanion.ColorUtils(IsEnabledMessageCompanion(this.IsEnabledMessage, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.ColorUtils = true;
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(IsEnabledMessageCompanion(this.IsEnabledMessage, sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            IsEnabledMessageCompanion(this.IsEnabledMessage, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.ColorUtils = true;
            this.ColorUtilsCompanion.ColorUtils(IsEnabledMessageCompanion(this.IsEnabledMessage, sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtilsCompanion.ColorUtilsCompanion(IsEnabledMessageCompanion(this.IsEnabledMessage, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            synchronized (this) {
                super.close();
                this.IsEnabledMessage[0] = null;
            }
        }

        static FrameworkSQLiteDatabase IsEnabledMessageCompanion(FrameworkSQLiteDatabase[] frameworkSQLiteDatabaseArr, SQLiteDatabase sQLiteDatabase) {
            FrameworkSQLiteDatabase frameworkSQLiteDatabase = frameworkSQLiteDatabaseArr[0];
            if (frameworkSQLiteDatabase == null || frameworkSQLiteDatabase.IsEnabledMessage != sQLiteDatabase) {
                frameworkSQLiteDatabaseArr[0] = new FrameworkSQLiteDatabase(sQLiteDatabase);
            }
            return frameworkSQLiteDatabaseArr[0];
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final String ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
