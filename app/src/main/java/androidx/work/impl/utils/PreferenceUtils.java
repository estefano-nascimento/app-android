package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class PreferenceUtils {
    public final WorkDatabase ColorUtils;

    public PreferenceUtils(WorkDatabase workDatabase) {
        this.ColorUtils = workDatabase;
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.PreferenceUtils$1, reason: invalid class name */
    class AnonymousClass1 implements Function<Long, Long> {
        @Override // androidx.arch.core.util.Function
        public /* synthetic */ Long FlutterError(Long l) {
            Long l2 = l;
            return Long.valueOf(l2 != null ? l2.longValue() : 0L);
        }
    }

    public static void ColorUtils(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            supportSQLiteDatabase.ColorUtils();
            try {
                supportSQLiteDatabase.IsEnabledMessageCompanion("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                supportSQLiteDatabase.IsEnabledMessageCompanion("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j2)});
                sharedPreferences.edit().clear().apply();
                supportSQLiteDatabase.ToggleMessage();
            } finally {
                supportSQLiteDatabase.FlutterError();
            }
        }
    }
}
