package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.RawWorkInfoDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WorkDatabase extends RoomDatabase {
    private static final long WakelockPlusApi = TimeUnit.DAYS.toMillis(1);

    public abstract PreferenceDao Messages_gKt();

    public abstract WorkNameDao ToggleMessage();

    public abstract RawWorkInfoDao ToggleMessageCompanion();

    public abstract DependencyDao WakelockPlusApi();

    public abstract SystemIdInfoDao WakelockPlusApiCompanion();

    public abstract WorkProgressDao WakelockPlusApiCompanionExternalSyntheticLambda0();

    public abstract WorkSpecDao WakelockPlusApiCompanionExternalSyntheticLambda1();

    public abstract WorkTagDao WakelockPlusApiCompanioncodec2();

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.impl.WorkDatabase IsEnabledMessageCompanion(android.content.Context r21, java.util.concurrent.Executor r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkDatabase.IsEnabledMessageCompanion(android.content.Context, java.util.concurrent.Executor, boolean):androidx.work.impl.WorkDatabase");
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$1 */
    class AnonymousClass1 implements SupportSQLiteOpenHelper.Factory {
        final /* synthetic */ Context IsEnabledMessageCompanion;

        AnonymousClass1(Context context) {
            context = context;
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
        public final SupportSQLiteOpenHelper ColorUtils(SupportSQLiteOpenHelper.Configuration configuration) {
            SupportSQLiteOpenHelper.Configuration.Builder builderColorUtilsCompanion = SupportSQLiteOpenHelper.Configuration.ColorUtilsCompanion(context);
            builderColorUtilsCompanion.ColorUtilsCompanion = configuration.FlutterError;
            builderColorUtilsCompanion.IsEnabledMessage = configuration.IsEnabledMessageCompanion;
            builderColorUtilsCompanion.ColorUtils = true;
            new FrameworkSQLiteOpenHelperFactory();
            SupportSQLiteOpenHelper.Configuration configurationIsEnabledMessageCompanion = builderColorUtilsCompanion.IsEnabledMessageCompanion();
            return new FrameworkSQLiteOpenHelper(configurationIsEnabledMessageCompanion.IsEnabledMessage, configurationIsEnabledMessageCompanion.FlutterError, configurationIsEnabledMessageCompanion.IsEnabledMessageCompanion, configurationIsEnabledMessageCompanion.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$2 */
    class AnonymousClass2 extends RoomDatabase.Callback {
        AnonymousClass2() {
        }

        @Override // androidx.room.RoomDatabase.Callback
        public final void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
            super.ColorUtilsCompanion(supportSQLiteDatabase);
            supportSQLiteDatabase.ColorUtils();
            try {
                supportSQLiteDatabase.FlutterError(WorkDatabase.IsEnabledMessage());
                supportSQLiteDatabase.ToggleMessage();
            } finally {
                supportSQLiteDatabase.FlutterError();
            }
        }
    }

    static String IsEnabledMessage() {
        StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ");
        sb.append(System.currentTimeMillis() - WakelockPlusApi);
        sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
        return sb.toString();
    }
}
