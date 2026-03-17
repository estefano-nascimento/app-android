package androidx.work.impl;

import android.content.Context;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.utils.IdGenerator;
import androidx.work.impl.utils.PreferenceUtils;

/* JADX INFO: loaded from: classes2.dex */
public class WorkDatabaseMigrations {
    public static Migration ColorUtils = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.1
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.FlutterError("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            supportSQLiteDatabase.FlutterError("DROP TABLE IF EXISTS alarmInfo");
            supportSQLiteDatabase.FlutterError("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    };
    public static Migration FlutterError = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.2
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    };
    public static Migration IsEnabledMessageCompanion = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.3
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            supportSQLiteDatabase.FlutterError("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    };
    public static Migration ColorUtilsCompanion = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.4
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    };
    public static Migration WakelockPlusApi = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.5
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    };
    public static Migration Messages_gKt = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.6
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    };
    public static Migration IsEnabledMessage = new Migration() { // from class: androidx.work.impl.WorkDatabaseMigrations.7
        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    };

    private WorkDatabaseMigrations() {
    }

    public static class RescheduleMigration extends Migration {
        final Context IsEnabledMessage;

        public RescheduleMigration(Context context, int i, int i2) {
            super(i, i2);
            this.IsEnabledMessage = context;
        }

        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (this.IsEnabledMessageCompanion >= 10) {
                supportSQLiteDatabase.IsEnabledMessageCompanion("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.IsEnabledMessage.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    public static class WorkMigration9To10 extends Migration {
        final Context IsEnabledMessage;

        public WorkMigration9To10(Context context) {
            super(9, 10);
            this.IsEnabledMessage = context;
        }

        @Override // androidx.room.migration.Migration
        public final void ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.FlutterError("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            PreferenceUtils.ColorUtils(this.IsEnabledMessage, supportSQLiteDatabase);
            IdGenerator.ColorUtils(this.IsEnabledMessage, supportSQLiteDatabase);
        }
    }
}
