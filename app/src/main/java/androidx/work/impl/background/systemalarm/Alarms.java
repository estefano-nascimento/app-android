package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.utils.IdGenerator;

/* JADX INFO: loaded from: classes6.dex */
class Alarms {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("Alarms");

    private static void FlutterError(Context context, String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.FlutterError(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        Logger.FlutterError();
        Integer.valueOf(i);
        alarmManager.cancel(service);
    }

    private static void IsEnabledMessage(Context context, String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, CommandHandler.FlutterError(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }

    private Alarms() {
    }

    public static void IsEnabledMessage(Context context, WorkManagerImpl workManagerImpl, String str) {
        SystemIdInfoDao systemIdInfoDaoWakelockPlusApiCompanion = workManagerImpl.WakelockPlusApi.WakelockPlusApiCompanion();
        SystemIdInfo systemIdInfo = systemIdInfoDaoWakelockPlusApiCompanion.getSystemIdInfo(str);
        if (systemIdInfo != null) {
            FlutterError(context, str, systemIdInfo.systemId);
            Logger.FlutterError();
            systemIdInfoDaoWakelockPlusApiCompanion.removeSystemIdInfo(str);
        }
    }

    public static void FlutterError(Context context, WorkManagerImpl workManagerImpl, String str, long j) {
        WorkDatabase workDatabase = workManagerImpl.WakelockPlusApi;
        SystemIdInfoDao systemIdInfoDaoWakelockPlusApiCompanion = workDatabase.WakelockPlusApiCompanion();
        SystemIdInfo systemIdInfo = systemIdInfoDaoWakelockPlusApiCompanion.getSystemIdInfo(str);
        if (systemIdInfo != null) {
            FlutterError(context, str, systemIdInfo.systemId);
            IsEnabledMessage(context, str, systemIdInfo.systemId, j);
        } else {
            int iIsEnabledMessage = new IdGenerator(workDatabase).IsEnabledMessage();
            systemIdInfoDaoWakelockPlusApiCompanion.insertSystemIdInfo(new SystemIdInfo(str, iIsEnabledMessage));
            IsEnabledMessage(context, str, iIsEnabledMessage, j);
        }
    }
}
