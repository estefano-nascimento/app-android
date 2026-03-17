package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.view.LiveData;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.model.WorkSpec;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<WorkSpec> __insertionAdapterOfWorkSpec;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfIncrementWorkSpecRunAttemptCount;
    private final SharedSQLiteStatement __preparedStmtOfMarkWorkSpecScheduled;
    private final SharedSQLiteStatement __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
    private final SharedSQLiteStatement __preparedStmtOfResetScheduledState;
    private final SharedSQLiteStatement __preparedStmtOfResetWorkSpecRunAttemptCount;
    private final SharedSQLiteStatement __preparedStmtOfSetOutput;
    private final SharedSQLiteStatement __preparedStmtOfSetPeriodStartTime;

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkSpec = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.1
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkSpec workSpec) throws Throwable {
                if (workSpec.id == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(1);
                } else {
                    supportSQLiteStatement.ColorUtils(1, workSpec.id);
                }
                supportSQLiteStatement.ColorUtils(2, WorkTypeConverters.IsEnabledMessage(workSpec.state));
                if (workSpec.workerClassName == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(3);
                } else {
                    supportSQLiteStatement.ColorUtils(3, workSpec.workerClassName);
                }
                if (workSpec.inputMergerClassName == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(4);
                } else {
                    supportSQLiteStatement.ColorUtils(4, workSpec.inputMergerClassName);
                }
                byte[] bArrIsEnabledMessage = Data.IsEnabledMessage(workSpec.input);
                if (bArrIsEnabledMessage == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(5);
                } else {
                    supportSQLiteStatement.IsEnabledMessage(5, bArrIsEnabledMessage);
                }
                byte[] bArrIsEnabledMessage2 = Data.IsEnabledMessage(workSpec.output);
                if (bArrIsEnabledMessage2 == null) {
                    supportSQLiteStatement.ColorUtilsCompanion(6);
                } else {
                    supportSQLiteStatement.IsEnabledMessage(6, bArrIsEnabledMessage2);
                }
                supportSQLiteStatement.ColorUtils(7, workSpec.initialDelay);
                supportSQLiteStatement.ColorUtils(8, workSpec.intervalDuration);
                supportSQLiteStatement.ColorUtils(9, workSpec.flexDuration);
                supportSQLiteStatement.ColorUtils(10, workSpec.runAttemptCount);
                supportSQLiteStatement.ColorUtils(11, WorkTypeConverters.IsEnabledMessage(workSpec.backoffPolicy));
                supportSQLiteStatement.ColorUtils(12, workSpec.backoffDelayDuration);
                supportSQLiteStatement.ColorUtils(13, workSpec.periodStartTime);
                supportSQLiteStatement.ColorUtils(14, workSpec.minimumRetentionDuration);
                supportSQLiteStatement.ColorUtils(15, workSpec.scheduleRequestedAt);
                supportSQLiteStatement.ColorUtils(16, workSpec.expedited ? 1L : 0L);
                supportSQLiteStatement.ColorUtils(17, WorkTypeConverters.ColorUtils(workSpec.outOfQuotaPolicy));
                Constraints constraints = workSpec.constraints;
                if (constraints != null) {
                    supportSQLiteStatement.ColorUtils(18, WorkTypeConverters.IsEnabledMessageCompanion(constraints.IsEnabledMessage));
                    supportSQLiteStatement.ColorUtils(19, constraints.IsEnabledMessageCompanion ? 1L : 0L);
                    supportSQLiteStatement.ColorUtils(20, constraints.WakelockPlusApi ? 1L : 0L);
                    supportSQLiteStatement.ColorUtils(21, constraints.FlutterError ? 1L : 0L);
                    supportSQLiteStatement.ColorUtils(22, constraints.ToggleMessageCompanion ? 1L : 0L);
                    supportSQLiteStatement.ColorUtils(23, constraints.ToggleMessage);
                    supportSQLiteStatement.ColorUtils(24, constraints.WakelockPlusApiCompanion);
                    byte[] bArrFlutterError = WorkTypeConverters.FlutterError(constraints.ColorUtilsCompanion);
                    if (bArrFlutterError == null) {
                        supportSQLiteStatement.ColorUtilsCompanion(25);
                        return;
                    } else {
                        supportSQLiteStatement.IsEnabledMessage(25, bArrFlutterError);
                        return;
                    }
                }
                supportSQLiteStatement.ColorUtilsCompanion(18);
                supportSQLiteStatement.ColorUtilsCompanion(19);
                supportSQLiteStatement.ColorUtilsCompanion(20);
                supportSQLiteStatement.ColorUtilsCompanion(21);
                supportSQLiteStatement.ColorUtilsCompanion(22);
                supportSQLiteStatement.ColorUtilsCompanion(23);
                supportSQLiteStatement.ColorUtilsCompanion(24);
                supportSQLiteStatement.ColorUtilsCompanion(25);
            }

            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.__preparedStmtOfSetOutput = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.__preparedStmtOfSetPeriodStartTime = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET period_start_time=? WHERE id=?";
            }
        };
        this.__preparedStmtOfIncrementWorkSpecRunAttemptCount = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.__preparedStmtOfResetWorkSpecRunAttemptCount = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.__preparedStmtOfMarkWorkSpecScheduled = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.__preparedStmtOfResetScheduledState = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void insertWorkSpec(WorkSpec workSpec) {
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.__insertionAdapterOfWorkSpec.insert(workSpec);
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void delete(String str) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDelete.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(1);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(1, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setOutput(String str, Data data) throws Throwable {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetOutput.acquire();
        byte[] bArrIsEnabledMessage = Data.IsEnabledMessage(data);
        if (bArrIsEnabledMessage == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(1);
        } else {
            supportSQLiteStatementAcquire.IsEnabledMessage(1, bArrIsEnabledMessage);
        }
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(2);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(2, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfSetOutput.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setPeriodStartTime(String str, long j) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetPeriodStartTime.acquire();
        supportSQLiteStatementAcquire.ColorUtils(1, j);
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(2);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(2, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfSetPeriodStartTime.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int incrementWorkSpecRunAttemptCount(String str) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(1);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(1, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            int iFlutterError = supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iFlutterError;
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int resetWorkSpecRunAttemptCount(String str) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(1);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(1, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            int iFlutterError = supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iFlutterError;
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfResetWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int markWorkSpecScheduled(String str, long j) {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfMarkWorkSpecScheduled.acquire();
        supportSQLiteStatementAcquire.ColorUtils(1, j);
        if (str == null) {
            supportSQLiteStatementAcquire.ColorUtilsCompanion(2);
        } else {
            supportSQLiteStatementAcquire.ColorUtils(2, str);
        }
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            int iFlutterError = supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iFlutterError;
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfMarkWorkSpecScheduled.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int resetScheduledState() {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetScheduledState.acquire();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            int iFlutterError = supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iFlutterError;
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfResetScheduledState.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        this.__db.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.acquire();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            supportSQLiteStatementAcquire.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this.__db.IsEnabledMessageCompanion();
            this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkSpec getWorkSpec(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        WorkSpec workSpec;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            if (cursorIsEnabledMessage.moveToFirst()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                Constraints constraints = new Constraints();
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils14));
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(iColorUtils15);
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(iColorUtils16);
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(iColorUtils17);
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils18);
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(iColorUtils19));
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(iColorUtils20);
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(iColorUtils21);
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(iColorUtils22);
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(iColorUtils23);
                workSpec.expedited = cursorIsEnabledMessage.getInt(iColorUtils24) != 0;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(iColorUtils25));
                workSpec.constraints = constraints;
            } else {
                workSpec = null;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return workSpec;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    public final WorkSpec[] getWorkSpecs(List<String> list) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
        sbColorUtilsCompanion.append("SELECT ");
        sbColorUtilsCompanion.append("*");
        sbColorUtilsCompanion.append(" FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.ColorUtils(sbColorUtilsCompanion, size);
        sbColorUtilsCompanion.append(")");
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 1;
            } else {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 4;
                roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i] = str;
            }
            i++;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            WorkSpec[] workSpecArr = new WorkSpec[cursorIsEnabledMessage.getCount()];
            int i2 = 0;
            while (cursorIsEnabledMessage.moveToNext()) {
                WorkSpec[] workSpecArr2 = workSpecArr;
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i3 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i4 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i5 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i6 = iColorUtils2;
                int i7 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils14));
                int i8 = iColorUtils14;
                int i9 = iColorUtils15;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i9);
                iColorUtils15 = i9;
                int i10 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i10);
                int i11 = iColorUtils12;
                int i12 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i12);
                int i13 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i13);
                int i14 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i14));
                iColorUtils17 = i12;
                int i15 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i15);
                int i16 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i16);
                iColorUtils21 = i16;
                int i17 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i17);
                iColorUtils22 = i17;
                int i18 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i19) != 0;
                int i20 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i20));
                workSpec.constraints = constraints;
                workSpecArr2[i2] = workSpec;
                i2++;
                iColorUtils25 = i20;
                iColorUtils2 = i6;
                iColorUtils23 = i18;
                workSpecArr = workSpecArr2;
                iColorUtils9 = i3;
                iColorUtils11 = i4;
                iColorUtils = i5;
                iColorUtils24 = i19;
                iColorUtils14 = i8;
                iColorUtils3 = i7;
                iColorUtils20 = i15;
                iColorUtils12 = i11;
                iColorUtils16 = i10;
                iColorUtils18 = i13;
                iColorUtils19 = i14;
            }
            WorkSpec[] workSpecArr3 = workSpecArr;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return workSpecArr3;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec.IdAndState> getWorkSpecIdAndStatesForName(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                WorkSpec.IdAndState idAndState = new WorkSpec.IdAndState();
                idAndState.id = cursorIsEnabledMessage.getString(iColorUtils);
                idAndState.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                arrayList.add(idAndState);
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public final List<String> getAllWorkSpecIds() {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id FROM workspec", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(cursorIsEnabledMessage.getString(0));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public final LiveData<List<String>> getAllWorkSpecIdsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id FROM workspec", 0);
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"workspec"}, true, new Callable<List<String>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.10
            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                RoomDatabase roomDatabase = WorkSpecDao_Impl.this.__db;
                roomDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(WorkSpecDao_Impl.this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                    try {
                        ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                        while (cursorIsEnabledMessage.moveToNext()) {
                            arrayList.add(cursorIsEnabledMessage.getString(0));
                        }
                        WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                        return arrayList;
                    } finally {
                        cursorIsEnabledMessage.close();
                    }
                } finally {
                    WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion();
                }
            }

            protected void finalize() {
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkInfo.State getState(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            return cursorIsEnabledMessage.moveToFirst() ? WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(0)) : null;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, true);
            try {
                int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
                while (cursorIsEnabledMessage.moveToNext()) {
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap.get(string) == null) {
                            arrayMap.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap2.get(string2) == null) {
                            arrayMap2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorIsEnabledMessage.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                WorkSpec.WorkInfoPojo workInfoPojo = null;
                if (cursorIsEnabledMessage.moveToFirst()) {
                    ArrayList<String> arrayList = !cursorIsEnabledMessage.isNull(iColorUtils) ? arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList2 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo2 = new WorkSpec.WorkInfoPojo();
                    workInfoPojo2.id = cursorIsEnabledMessage.getString(iColorUtils);
                    workInfoPojo2.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                    workInfoPojo2.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                    workInfoPojo2.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                    workInfoPojo2.tags = arrayList;
                    workInfoPojo2.progress = arrayList2;
                    workInfoPojo = workInfoPojo2;
                }
                this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                return workInfoPojo;
            } finally {
                cursorIsEnabledMessage.close();
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForIds(List<String> list) {
        StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
        sbColorUtilsCompanion.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.ColorUtils(sbColorUtilsCompanion, size);
        sbColorUtilsCompanion.append(")");
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 1;
            } else {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 4;
                roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i] = str;
            }
            i++;
        }
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, true);
            try {
                int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
                while (cursorIsEnabledMessage.moveToNext()) {
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap.get(string) == null) {
                            arrayMap.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap2.get(string2) == null) {
                            arrayMap2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorIsEnabledMessage.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                while (cursorIsEnabledMessage.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                    workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                    workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                    workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                return arrayList;
            } finally {
                cursorIsEnabledMessage.close();
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    public final LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForIds(List<String> list) {
        StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
        sbColorUtilsCompanion.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.ColorUtils(sbColorUtilsCompanion, size);
        sbColorUtilsCompanion.append(")");
        final RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 1;
            } else {
                roomSQLiteQueryColorUtilsCompanion.FlutterError[i] = 4;
                roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i] = str;
            }
            i++;
        }
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                RoomDatabase roomDatabase = WorkSpecDao_Impl.this.__db;
                roomDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(WorkSpecDao_Impl.this.__db, roomSQLiteQueryColorUtilsCompanion, true);
                    try {
                        int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                        int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                        int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                        int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        while (cursorIsEnabledMessage.moveToNext()) {
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap.get(string)) == null) {
                                    arrayMap.put(string, new ArrayList());
                                }
                            }
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap2.get(string2)) == null) {
                                    arrayMap2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorIsEnabledMessage.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                        ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                        while (cursorIsEnabledMessage.moveToNext()) {
                            ArrayList arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? (ArrayList) arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : (ArrayList) arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                            workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                            workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                            workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                        return arrayList;
                    } finally {
                        cursorIsEnabledMessage.close();
                    }
                } finally {
                    WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion();
                }
            }

            protected void finalize() {
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForTag(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, true);
            try {
                int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
                while (cursorIsEnabledMessage.moveToNext()) {
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap.get(string) == null) {
                            arrayMap.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap2.get(string2) == null) {
                            arrayMap2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorIsEnabledMessage.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                while (cursorIsEnabledMessage.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                    workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                    workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                    workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                return arrayList;
            } finally {
                cursorIsEnabledMessage.close();
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    public final LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForTag(String str) {
        final RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                RoomDatabase roomDatabase = WorkSpecDao_Impl.this.__db;
                roomDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(WorkSpecDao_Impl.this.__db, roomSQLiteQueryColorUtilsCompanion, true);
                    try {
                        int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                        int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                        int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                        int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        while (cursorIsEnabledMessage.moveToNext()) {
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap.get(string)) == null) {
                                    arrayMap.put(string, new ArrayList());
                                }
                            }
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap2.get(string2)) == null) {
                                    arrayMap2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorIsEnabledMessage.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                        ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                        while (cursorIsEnabledMessage.moveToNext()) {
                            ArrayList arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? (ArrayList) arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : (ArrayList) arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                            workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                            workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                            workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                        return arrayList;
                    } finally {
                        cursorIsEnabledMessage.close();
                    }
                } finally {
                    WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion();
                }
            }

            protected void finalize() {
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForName(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, true);
            try {
                int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
                while (cursorIsEnabledMessage.moveToNext()) {
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap.get(string) == null) {
                            arrayMap.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                        String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                        if (arrayMap2.get(string2) == null) {
                            arrayMap2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorIsEnabledMessage.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                while (cursorIsEnabledMessage.moveToNext()) {
                    ArrayList<String> arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                    workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                    workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                    workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                return arrayList;
            } finally {
                cursorIsEnabledMessage.close();
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    public final LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForName(String str) {
        final RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                RoomDatabase roomDatabase = WorkSpecDao_Impl.this.__db;
                roomDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                roomDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(WorkSpecDao_Impl.this.__db, roomSQLiteQueryColorUtilsCompanion, true);
                    try {
                        int iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
                        int iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
                        int iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
                        int iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
                        ArrayMap arrayMap = new ArrayMap();
                        ArrayMap arrayMap2 = new ArrayMap();
                        while (cursorIsEnabledMessage.moveToNext()) {
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap.get(string)) == null) {
                                    arrayMap.put(string, new ArrayList());
                                }
                            }
                            if (!cursorIsEnabledMessage.isNull(iColorUtils)) {
                                String string2 = cursorIsEnabledMessage.getString(iColorUtils);
                                if (((ArrayList) arrayMap2.get(string2)) == null) {
                                    arrayMap2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorIsEnabledMessage.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                        ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
                        while (cursorIsEnabledMessage.moveToNext()) {
                            ArrayList arrayList2 = !cursorIsEnabledMessage.isNull(iColorUtils) ? (ArrayList) arrayMap.get(cursorIsEnabledMessage.getString(iColorUtils)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorIsEnabledMessage.isNull(iColorUtils) ? null : (ArrayList) arrayMap2.get(cursorIsEnabledMessage.getString(iColorUtils));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorIsEnabledMessage.getString(iColorUtils);
                            workInfoPojo.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils2));
                            workInfoPojo.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils3));
                            workInfoPojo.runAttemptCount = cursorIsEnabledMessage.getInt(iColorUtils4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                        return arrayList;
                    } finally {
                        cursorIsEnabledMessage.close();
                    }
                } finally {
                    WorkSpecDao_Impl.this.__db.IsEnabledMessageCompanion();
                }
            }

            protected void finalize() {
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<Data> getInputsFromPrerequisites(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<String> getUnfinishedWorkWithTag(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(cursorIsEnabledMessage.getString(0));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<String> getUnfinishedWorkWithName(String str) {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(cursorIsEnabledMessage.getString(0));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<String> getAllUnfinishedWork() {
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                arrayList.add(cursorIsEnabledMessage.getString(0));
            }
            return arrayList;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final boolean hasUnfinishedWork() {
        boolean z = false;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            if (cursorIsEnabledMessage.moveToFirst()) {
                if (cursorIsEnabledMessage.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorIsEnabledMessage.close();
            roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public final LiveData<Long> getScheduleRequestedAtLiveData(String str) {
        final RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT schedule_requested_at FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 1;
        } else {
            roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 4;
            roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[1] = str;
        }
        return this.__db.ColorUtilsCompanion.ColorUtils(new String[]{"workspec"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(WorkSpecDao_Impl.this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                try {
                    Long lValueOf = null;
                    if (cursorIsEnabledMessage.moveToFirst() && !cursorIsEnabledMessage.isNull(0)) {
                        lValueOf = Long.valueOf(cursorIsEnabledMessage.getLong(0));
                    }
                    return lValueOf;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryColorUtilsCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec> getEligibleWorkForScheduling(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 2;
        roomSQLiteQueryColorUtilsCompanion.ToggleMessage[1] = i;
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            int i2 = iColorUtils14;
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i3 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i4 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i5 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i6 = iColorUtils2;
                int i7 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                int i8 = i2;
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(i8));
                i2 = i8;
                int i9 = iColorUtils15;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i9);
                int i10 = iColorUtils12;
                int i11 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i11);
                int i12 = iColorUtils4;
                int i13 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i13);
                int i14 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i14);
                int i15 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i15));
                iColorUtils17 = i13;
                int i16 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i16);
                int i17 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i17);
                iColorUtils21 = i17;
                int i18 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i19);
                int i20 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i20) != 0;
                int i21 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i21));
                workSpec.constraints = constraints;
                arrayList.add(workSpec);
                iColorUtils25 = i21;
                iColorUtils2 = i6;
                iColorUtils12 = i10;
                iColorUtils15 = i9;
                iColorUtils16 = i11;
                iColorUtils18 = i14;
                iColorUtils23 = i19;
                iColorUtils9 = i3;
                iColorUtils11 = i4;
                iColorUtils = i5;
                iColorUtils24 = i20;
                iColorUtils22 = i18;
                iColorUtils3 = i7;
                iColorUtils20 = i16;
                iColorUtils4 = i12;
                iColorUtils19 = i15;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec> getAllEligibleWorkSpecsForScheduling(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 2;
        roomSQLiteQueryColorUtilsCompanion.ToggleMessage[1] = i;
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            int i2 = iColorUtils14;
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i3 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i4 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i5 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i6 = iColorUtils2;
                int i7 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                int i8 = i2;
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(i8));
                i2 = i8;
                int i9 = iColorUtils15;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i9);
                int i10 = iColorUtils12;
                int i11 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i11);
                int i12 = iColorUtils4;
                int i13 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i13);
                int i14 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i14);
                int i15 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i15));
                iColorUtils17 = i13;
                int i16 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i16);
                int i17 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i17);
                iColorUtils21 = i17;
                int i18 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i19);
                int i20 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i20) != 0;
                int i21 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i21));
                workSpec.constraints = constraints;
                arrayList.add(workSpec);
                iColorUtils25 = i21;
                iColorUtils2 = i6;
                iColorUtils12 = i10;
                iColorUtils15 = i9;
                iColorUtils16 = i11;
                iColorUtils18 = i14;
                iColorUtils23 = i19;
                iColorUtils9 = i3;
                iColorUtils11 = i4;
                iColorUtils = i5;
                iColorUtils24 = i20;
                iColorUtils22 = i18;
                iColorUtils3 = i7;
                iColorUtils20 = i16;
                iColorUtils4 = i12;
                iColorUtils19 = i15;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec> getScheduledWork() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            int i = iColorUtils14;
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i2 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i3 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i4 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i5 = iColorUtils2;
                int i6 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                int i7 = i;
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(i7));
                i = i7;
                int i8 = iColorUtils15;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i8);
                int i9 = iColorUtils13;
                int i10 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i10);
                int i11 = iColorUtils4;
                int i12 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i12);
                int i13 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i13);
                int i14 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i14));
                iColorUtils17 = i12;
                int i15 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i15);
                int i16 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i16);
                iColorUtils21 = i16;
                int i17 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i17);
                int i18 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i19) != 0;
                int i20 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i20));
                workSpec.constraints = constraints;
                arrayList.add(workSpec);
                iColorUtils25 = i20;
                iColorUtils2 = i5;
                iColorUtils13 = i9;
                iColorUtils15 = i8;
                iColorUtils16 = i10;
                iColorUtils18 = i13;
                iColorUtils23 = i18;
                iColorUtils9 = i2;
                iColorUtils11 = i3;
                iColorUtils = i4;
                iColorUtils24 = i19;
                iColorUtils22 = i17;
                iColorUtils3 = i6;
                iColorUtils20 = i15;
                iColorUtils4 = i11;
                iColorUtils19 = i14;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec> getRunningWork() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            int i = iColorUtils14;
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i2 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i3 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i4 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i5 = iColorUtils2;
                int i6 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                int i7 = i;
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(i7));
                i = i7;
                int i8 = iColorUtils15;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i8);
                int i9 = iColorUtils13;
                int i10 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i10);
                int i11 = iColorUtils4;
                int i12 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i12);
                int i13 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i13);
                int i14 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i14));
                iColorUtils17 = i12;
                int i15 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i15);
                int i16 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i16);
                iColorUtils21 = i16;
                int i17 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i17);
                int i18 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i19) != 0;
                int i20 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i20));
                workSpec.constraints = constraints;
                arrayList.add(workSpec);
                iColorUtils25 = i20;
                iColorUtils2 = i5;
                iColorUtils13 = i9;
                iColorUtils15 = i8;
                iColorUtils16 = i10;
                iColorUtils18 = i13;
                iColorUtils23 = i18;
                iColorUtils9 = i2;
                iColorUtils11 = i3;
                iColorUtils = i4;
                iColorUtils24 = i19;
                iColorUtils22 = i17;
                iColorUtils3 = i6;
                iColorUtils20 = i15;
                iColorUtils4 = i11;
                iColorUtils19 = i14;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List<WorkSpec> getRecentlyCompletedWork(long j) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int iColorUtils;
        int iColorUtils2;
        int iColorUtils3;
        int iColorUtils4;
        int iColorUtils5;
        int iColorUtils6;
        int iColorUtils7;
        int iColorUtils8;
        int iColorUtils9;
        int iColorUtils10;
        int iColorUtils11;
        int iColorUtils12;
        int iColorUtils13;
        int iColorUtils14;
        RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        roomSQLiteQueryColorUtilsCompanion.FlutterError[1] = 2;
        roomSQLiteQueryColorUtilsCompanion.ToggleMessage[1] = j;
        this.__db.FlutterError();
        Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
        try {
            iColorUtils = CursorUtil.ColorUtils(cursorIsEnabledMessage, "required_network_type");
            iColorUtils2 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_charging");
            iColorUtils3 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_device_idle");
            iColorUtils4 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_battery_not_low");
            iColorUtils5 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "requires_storage_not_low");
            iColorUtils6 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_content_update_delay");
            iColorUtils7 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "trigger_max_content_delay");
            iColorUtils8 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "content_uri_triggers");
            iColorUtils9 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "id");
            iColorUtils10 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "state");
            iColorUtils11 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "worker_class_name");
            iColorUtils12 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input_merger_class_name");
            iColorUtils13 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "input");
            iColorUtils14 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "output");
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryColorUtilsCompanion;
        }
        try {
            int iColorUtils15 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "initial_delay");
            int iColorUtils16 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "interval_duration");
            int iColorUtils17 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "flex_duration");
            int iColorUtils18 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_attempt_count");
            int iColorUtils19 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_policy");
            int iColorUtils20 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "backoff_delay_duration");
            int iColorUtils21 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "period_start_time");
            int iColorUtils22 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "minimum_retention_duration");
            int iColorUtils23 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "schedule_requested_at");
            int iColorUtils24 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "run_in_foreground");
            int iColorUtils25 = CursorUtil.ColorUtils(cursorIsEnabledMessage, "out_of_quota_policy");
            int i = iColorUtils14;
            ArrayList arrayList = new ArrayList(cursorIsEnabledMessage.getCount());
            while (cursorIsEnabledMessage.moveToNext()) {
                String string = cursorIsEnabledMessage.getString(iColorUtils9);
                int i2 = iColorUtils9;
                String string2 = cursorIsEnabledMessage.getString(iColorUtils11);
                int i3 = iColorUtils11;
                Constraints constraints = new Constraints();
                int i4 = iColorUtils;
                constraints.IsEnabledMessage = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getInt(iColorUtils));
                constraints.IsEnabledMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils2) != 0;
                constraints.WakelockPlusApi = cursorIsEnabledMessage.getInt(iColorUtils3) != 0;
                constraints.FlutterError = cursorIsEnabledMessage.getInt(iColorUtils4) != 0;
                constraints.ToggleMessageCompanion = cursorIsEnabledMessage.getInt(iColorUtils5) != 0;
                int i5 = iColorUtils2;
                int i6 = iColorUtils3;
                constraints.ToggleMessage = cursorIsEnabledMessage.getLong(iColorUtils6);
                constraints.WakelockPlusApiCompanion = cursorIsEnabledMessage.getLong(iColorUtils7);
                constraints.ColorUtilsCompanion = WorkTypeConverters.ColorUtilsCompanion(cursorIsEnabledMessage.getBlob(iColorUtils8));
                WorkSpec workSpec = new WorkSpec(string, string2);
                workSpec.state = WorkTypeConverters.ColorUtils(cursorIsEnabledMessage.getInt(iColorUtils10));
                workSpec.inputMergerClassName = cursorIsEnabledMessage.getString(iColorUtils12);
                workSpec.input = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(iColorUtils13));
                int i7 = i;
                workSpec.output = Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(i7));
                int i8 = iColorUtils15;
                i = i7;
                workSpec.initialDelay = cursorIsEnabledMessage.getLong(i8);
                int i9 = iColorUtils12;
                int i10 = iColorUtils16;
                workSpec.intervalDuration = cursorIsEnabledMessage.getLong(i10);
                int i11 = iColorUtils4;
                int i12 = iColorUtils17;
                workSpec.flexDuration = cursorIsEnabledMessage.getLong(i12);
                int i13 = iColorUtils18;
                workSpec.runAttemptCount = cursorIsEnabledMessage.getInt(i13);
                int i14 = iColorUtils19;
                workSpec.backoffPolicy = WorkTypeConverters.IsEnabledMessageCompanion(cursorIsEnabledMessage.getInt(i14));
                iColorUtils17 = i12;
                int i15 = iColorUtils20;
                workSpec.backoffDelayDuration = cursorIsEnabledMessage.getLong(i15);
                int i16 = iColorUtils21;
                workSpec.periodStartTime = cursorIsEnabledMessage.getLong(i16);
                iColorUtils21 = i16;
                int i17 = iColorUtils22;
                workSpec.minimumRetentionDuration = cursorIsEnabledMessage.getLong(i17);
                int i18 = iColorUtils23;
                workSpec.scheduleRequestedAt = cursorIsEnabledMessage.getLong(i18);
                int i19 = iColorUtils24;
                workSpec.expedited = cursorIsEnabledMessage.getInt(i19) != 0;
                int i20 = iColorUtils25;
                workSpec.outOfQuotaPolicy = WorkTypeConverters.IsEnabledMessage(cursorIsEnabledMessage.getInt(i20));
                workSpec.constraints = constraints;
                arrayList.add(workSpec);
                iColorUtils2 = i5;
                iColorUtils25 = i20;
                iColorUtils12 = i9;
                iColorUtils15 = i8;
                iColorUtils16 = i10;
                iColorUtils18 = i13;
                iColorUtils23 = i18;
                iColorUtils9 = i2;
                iColorUtils11 = i3;
                iColorUtils = i4;
                iColorUtils24 = i19;
                iColorUtils22 = i17;
                iColorUtils3 = i6;
                iColorUtils20 = i15;
                iColorUtils4 = i11;
                iColorUtils19 = i14;
            }
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorIsEnabledMessage.close();
            roomSQLiteQuery.IsEnabledMessageCompanion();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int setState(WorkInfo.State state, String... strArr) {
        this.__db.FlutterError();
        StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
        sbColorUtilsCompanion.append("UPDATE workspec SET state=");
        sbColorUtilsCompanion.append(Global.QUESTION);
        sbColorUtilsCompanion.append(" WHERE id IN (");
        StringUtil.ColorUtils(sbColorUtilsCompanion, strArr.length);
        sbColorUtilsCompanion.append(")");
        String string = sbColorUtilsCompanion.toString();
        RoomDatabase roomDatabase = this.__db;
        roomDatabase.ColorUtilsCompanion();
        roomDatabase.FlutterError();
        SupportSQLiteStatement supportSQLiteStatementIsEnabledMessage = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage(string);
        supportSQLiteStatementIsEnabledMessage.ColorUtils(1, WorkTypeConverters.IsEnabledMessage(state));
        int i = 2;
        for (String str : strArr) {
            if (str == null) {
                supportSQLiteStatementIsEnabledMessage.ColorUtilsCompanion(i);
            } else {
                supportSQLiteStatementIsEnabledMessage.ColorUtils(i, str);
            }
            i++;
        }
        RoomDatabase roomDatabase2 = this.__db;
        roomDatabase2.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = roomDatabase2.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        roomDatabase2.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            int iFlutterError = supportSQLiteStatementIsEnabledMessage.FlutterError();
            this.__db.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return iFlutterError;
        } finally {
            this.__db.IsEnabledMessageCompanion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(ArrayMap<String, ArrayList<String>> arrayMap) {
        ArrayList<String> arrayList;
        while (true) {
            Set<String> setKeySet = arrayMap.keySet();
            if (setKeySet.isEmpty()) {
                return;
            }
            if (arrayMap.getSize() > 999) {
                ArrayMap<String, ArrayList<String>> arrayMap2 = new ArrayMap<>(999);
                int size = arrayMap.getSize();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put(arrayMap.keyAt(i), arrayMap.valueAt(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        __fetchRelationshipWorkTagAsjavaLangString(arrayMap2);
                        arrayMap2 = new ArrayMap<>(999);
                        i2 = 0;
                    }
                }
                if (i2 <= 0) {
                    return;
                } else {
                    arrayMap = arrayMap2;
                }
            } else {
                StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
                sbColorUtilsCompanion.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
                int size2 = setKeySet.size();
                StringUtil.ColorUtils(sbColorUtilsCompanion, size2);
                sbColorUtilsCompanion.append(")");
                RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size2);
                int i3 = 1;
                for (String str : setKeySet) {
                    if (str == null) {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 1;
                    } else {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 4;
                        roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i3] = str;
                    }
                    i3++;
                }
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                try {
                    int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "work_spec_id");
                    if (iFlutterError == -1) {
                        return;
                    }
                    while (cursorIsEnabledMessage.moveToNext()) {
                        if (!cursorIsEnabledMessage.isNull(iFlutterError) && (arrayList = arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError))) != null) {
                            arrayList.add(cursorIsEnabledMessage.getString(0));
                        }
                    }
                    return;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(ArrayMap<String, ArrayList<Data>> arrayMap) {
        ArrayList<Data> arrayList;
        while (true) {
            Set<String> setKeySet = arrayMap.keySet();
            if (setKeySet.isEmpty()) {
                return;
            }
            if (arrayMap.getSize() > 999) {
                ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>(999);
                int size = arrayMap.getSize();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put(arrayMap.keyAt(i), arrayMap.valueAt(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                        arrayMap2 = new ArrayMap<>(999);
                        i2 = 0;
                    }
                }
                if (i2 <= 0) {
                    return;
                } else {
                    arrayMap = arrayMap2;
                }
            } else {
                StringBuilder sbColorUtilsCompanion = StringUtil.ColorUtilsCompanion();
                sbColorUtilsCompanion.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
                int size2 = setKeySet.size();
                StringUtil.ColorUtils(sbColorUtilsCompanion, size2);
                sbColorUtilsCompanion.append(")");
                RoomSQLiteQuery roomSQLiteQueryColorUtilsCompanion = RoomSQLiteQuery.ColorUtilsCompanion(sbColorUtilsCompanion.toString(), size2);
                int i3 = 1;
                for (String str : setKeySet) {
                    if (str == null) {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 1;
                    } else {
                        roomSQLiteQueryColorUtilsCompanion.FlutterError[i3] = 4;
                        roomSQLiteQueryColorUtilsCompanion.WakelockPlusApi[i3] = str;
                    }
                    i3++;
                }
                Cursor cursorIsEnabledMessage = DBUtil.IsEnabledMessage(this.__db, roomSQLiteQueryColorUtilsCompanion, false);
                try {
                    int iFlutterError = CursorUtil.FlutterError(cursorIsEnabledMessage, "work_spec_id");
                    if (iFlutterError == -1) {
                        return;
                    }
                    while (cursorIsEnabledMessage.moveToNext()) {
                        if (!cursorIsEnabledMessage.isNull(iFlutterError) && (arrayList = arrayMap.get(cursorIsEnabledMessage.getString(iFlutterError))) != null) {
                            arrayList.add(Data.IsEnabledMessageCompanion(cursorIsEnabledMessage.getBlob(0)));
                        }
                    }
                    return;
                } finally {
                    cursorIsEnabledMessage.close();
                }
            }
        }
    }
}
