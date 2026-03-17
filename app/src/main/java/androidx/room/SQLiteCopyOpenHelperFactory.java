package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class SQLiteCopyOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
    private final File ColorUtils;
    private final String FlutterError;
    private final SupportSQLiteOpenHelper.Factory IsEnabledMessageCompanion;

    public SQLiteCopyOpenHelperFactory(String str, File file, SupportSQLiteOpenHelper.Factory factory) {
        this.FlutterError = str;
        this.ColorUtils = file;
        this.IsEnabledMessageCompanion = factory;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    public final SupportSQLiteOpenHelper ColorUtils(SupportSQLiteOpenHelper.Configuration configuration) {
        return new SQLiteCopyOpenHelper(configuration.IsEnabledMessage, this.FlutterError, this.ColorUtils, configuration.IsEnabledMessageCompanion.ColorUtils, this.IsEnabledMessageCompanion.ColorUtils(configuration));
    }
}
