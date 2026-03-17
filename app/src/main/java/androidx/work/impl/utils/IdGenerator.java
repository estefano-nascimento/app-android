package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

/* JADX INFO: loaded from: classes2.dex */
public class IdGenerator {
    private final WorkDatabase ColorUtils;

    public IdGenerator(WorkDatabase workDatabase) {
        this.ColorUtils = workDatabase;
    }

    public final int IsEnabledMessage(int i, int i2) {
        synchronized (IdGenerator.class) {
            int iColorUtilsCompanion = ColorUtilsCompanion("next_job_scheduler_id");
            if (iColorUtilsCompanion < i || iColorUtilsCompanion > i2) {
                this.ColorUtils.Messages_gKt().insertPreference(new Preference("next_job_scheduler_id", i + 1));
            } else {
                i = iColorUtilsCompanion;
            }
        }
        return i;
    }

    public final int IsEnabledMessage() {
        int iColorUtilsCompanion;
        synchronized (IdGenerator.class) {
            iColorUtilsCompanion = ColorUtilsCompanion("next_alarm_manager_id");
        }
        return iColorUtilsCompanion;
    }

    public static void ColorUtils(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i2 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            supportSQLiteDatabase.ColorUtils();
            try {
                supportSQLiteDatabase.IsEnabledMessageCompanion("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                supportSQLiteDatabase.IsEnabledMessageCompanion("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                supportSQLiteDatabase.ToggleMessage();
            } finally {
                supportSQLiteDatabase.FlutterError();
            }
        }
    }

    private int ColorUtilsCompanion(String str) {
        WorkDatabase workDatabase = this.ColorUtils;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            Long longValue = this.ColorUtils.Messages_gKt().getLongValue(str);
            int iIntValue = longValue != null ? longValue.intValue() : 0;
            this.ColorUtils.Messages_gKt().insertPreference(new Preference(str, iIntValue != Integer.MAX_VALUE ? iIntValue + 1 : 0));
            this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iIntValue;
        } finally {
            this.ColorUtils.IsEnabledMessageCompanion();
        }
    }
}
