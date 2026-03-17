package androidx.sqlite.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    public interface Factory {
        SupportSQLiteOpenHelper ColorUtils(Configuration configuration);
    }

    String ColorUtilsCompanion();

    void IsEnabledMessage(boolean z);

    SupportSQLiteDatabase IsEnabledMessageCompanion();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class Callback {
        public final int ColorUtils;

        public abstract void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase);

        public void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public abstract void IsEnabledMessageCompanion(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2);

        public Callback(int i) {
            this.ColorUtils = i;
        }

        public void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
            StringBuilder sb = new StringBuilder("Can't downgrade database from version ");
            sb.append(i);
            sb.append(" to ");
            sb.append(i2);
            throw new SQLiteException(sb.toString());
        }

        public static void IsEnabledMessage(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class Configuration {
        public final boolean ColorUtilsCompanion;
        public final String FlutterError;
        public final Context IsEnabledMessage;
        public final Callback IsEnabledMessageCompanion;

        Configuration(Context context, String str, Callback callback, boolean z) {
            this.IsEnabledMessage = context;
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = callback;
            this.ColorUtilsCompanion = z;
        }

        public static Builder ColorUtilsCompanion(Context context) {
            return new Builder(context);
        }

        public static class Builder {
            public boolean ColorUtils;
            public String ColorUtilsCompanion;
            Context FlutterError;
            public Callback IsEnabledMessage;

            public final Configuration IsEnabledMessageCompanion() {
                if (this.IsEnabledMessage == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.FlutterError == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.ColorUtils && TextUtils.isEmpty(this.ColorUtilsCompanion)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new Configuration(this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils);
            }

            Builder(Context context) {
                this.FlutterError = context;
            }
        }
    }
}
