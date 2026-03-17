package com.microsoft.appcenter;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.channel.DefaultChannel;
import com.microsoft.appcenter.ingestion.models.CustomPropertiesLog;
import com.microsoft.appcenter.ingestion.models.StartServiceLog;
import com.microsoft.appcenter.ingestion.models.json.CustomPropertiesLogFactory;
import com.microsoft.appcenter.ingestion.models.json.DefaultLogSerializer;
import com.microsoft.appcenter.ingestion.models.json.LogFactory;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import com.microsoft.appcenter.ingestion.models.json.StartServiceLogFactory;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.IdHelper;
import com.microsoft.appcenter.utils.NetworkStateHelper;
import com.microsoft.appcenter.utils.ShutdownHelper;
import com.microsoft.appcenter.utils.async.DefaultAppCenterFuture;
import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class AppCenter {
    private Application ColorUtils;
    private Channel ColorUtilsCompanion;
    private HandlerThread FlutterError;
    private String IsEnabledMessage;
    private Handler IsEnabledMessageCompanion;
    private List<String> Messages_gKt;
    private LogSerializer ToggleMessage;
    private String ToggleMessageCompanion;
    private UncaughtExceptionHandler WakelockPlusApi;
    private Set<AppCenterService> WakelockPlusApiCompanion;

    static /* synthetic */ void ColorUtils(AppCenter appCenter) {
        Constants.FlutterError(appCenter.ColorUtils);
        StorageHelper.FlutterError(appCenter.ColorUtils);
        SessionContext.IsEnabledMessage();
        boolean zColorUtilsCompanion = StorageHelper.PreferencesStorage.ColorUtilsCompanion("enabled");
        UncaughtExceptionHandler uncaughtExceptionHandler = appCenter.new UncaughtExceptionHandler();
        appCenter.WakelockPlusApi = uncaughtExceptionHandler;
        if (zColorUtilsCompanion) {
            uncaughtExceptionHandler.IsEnabledMessageCompanion = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        DefaultLogSerializer defaultLogSerializer = new DefaultLogSerializer();
        appCenter.ToggleMessage = defaultLogSerializer;
        defaultLogSerializer.addLogFactory(StartServiceLog.TYPE, new StartServiceLogFactory());
        appCenter.ToggleMessage.addLogFactory(CustomPropertiesLog.TYPE, new CustomPropertiesLogFactory());
        DefaultChannel defaultChannel = new DefaultChannel(appCenter.ColorUtils, appCenter.IsEnabledMessage, appCenter.ToggleMessage, appCenter.IsEnabledMessageCompanion);
        appCenter.ColorUtilsCompanion = defaultChannel;
        defaultChannel.ColorUtils(zColorUtilsCompanion);
        appCenter.ColorUtilsCompanion.ColorUtilsCompanion("group_core", 50, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 3, null);
        String str = appCenter.ToggleMessageCompanion;
        if (str != null) {
            appCenter.ColorUtilsCompanion.ColorUtils(str);
        }
        if (!zColorUtilsCompanion) {
            NetworkStateHelper.ColorUtils(appCenter.ColorUtils).close();
        }
        AppCenterLog.FlutterError();
    }

    static /* synthetic */ void ColorUtilsCompanion(AppCenter appCenter, final Runnable runnable, final Runnable runnable2) {
        synchronized (appCenter) {
            if (appCenter.IsEnabledMessage()) {
                Runnable runnable3 = new Runnable() { // from class: com.microsoft.appcenter.AppCenter.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AppCenter.IsEnabledMessageCompanion()) {
                            runnable.run();
                            return;
                        }
                        Runnable runnable4 = runnable2;
                        if (runnable4 != null) {
                            runnable4.run();
                        } else {
                            AppCenterLog.IsEnabledMessageCompanion();
                        }
                    }
                };
                if (Thread.currentThread() == appCenter.FlutterError) {
                    runnable.run();
                } else {
                    appCenter.IsEnabledMessageCompanion.post(runnable3);
                }
            }
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(AppCenter appCenter, boolean z) {
        appCenter.ColorUtilsCompanion.ColorUtils(z);
        boolean zColorUtilsCompanion = StorageHelper.PreferencesStorage.ColorUtilsCompanion("enabled");
        boolean z2 = zColorUtilsCompanion && !z;
        boolean z3 = !zColorUtilsCompanion && z;
        if (z3) {
            UncaughtExceptionHandler uncaughtExceptionHandler = appCenter.WakelockPlusApi;
            uncaughtExceptionHandler.IsEnabledMessageCompanion = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            NetworkStateHelper.ColorUtils(appCenter.ColorUtils).ColorUtilsCompanion();
        } else if (z2) {
            Thread.setDefaultUncaughtExceptionHandler(appCenter.WakelockPlusApi.IsEnabledMessageCompanion);
            NetworkStateHelper.ColorUtils(appCenter.ColorUtils).close();
        }
        if (z) {
            StorageHelper.PreferencesStorage.IsEnabledMessageCompanion("enabled", true);
        }
        List<String> list = appCenter.Messages_gKt;
        if (list != null && z3) {
            appCenter.IsEnabledMessage(list);
            appCenter.Messages_gKt = null;
        }
        for (AppCenterService appCenterService : appCenter.WakelockPlusApiCompanion) {
            if (appCenterService.FlutterError() != z) {
                appCenterService.IsEnabledMessage(z);
            }
        }
        if (!z) {
            StorageHelper.PreferencesStorage.IsEnabledMessageCompanion("enabled", false);
        }
        if (z2) {
            AppCenterLog.IsEnabledMessage();
        } else if (z3) {
            AppCenterLog.IsEnabledMessage();
        } else {
            AppCenterLog.IsEnabledMessage();
        }
    }

    private boolean IsEnabledMessage() {
        synchronized (this) {
            if (ColorUtils()) {
                return true;
            }
            AppCenterLog.IsEnabledMessageCompanion();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ AppCenter ColorUtils;
        final /* synthetic */ Map IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            AppCenter.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage);
        }
    }

    private boolean ColorUtils() {
        boolean z;
        synchronized (this) {
            z = this.ColorUtils != null;
        }
        return z;
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$2, reason: invalid class name */
    class AnonymousClass2 implements AppCenterHandler {
        final /* synthetic */ AppCenter ColorUtilsCompanion;

        @Override // com.microsoft.appcenter.AppCenterHandler
        public final void IsEnabledMessage(Runnable runnable, Runnable runnable2) {
            AppCenter.ColorUtilsCompanion(this.ColorUtilsCompanion, runnable, runnable2);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ AppCenter IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            AppCenter.ColorUtils(this.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ AppCenter ColorUtilsCompanion;
        final /* synthetic */ Collection IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            AppCenter.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessageCompanion.FlutterError(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$7, reason: invalid class name */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture ColorUtils;

        @Override // java.lang.Runnable
        public void run() {
            this.ColorUtils.FlutterError(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$8, reason: invalid class name */
    class AnonymousClass8 implements Runnable {
        final /* synthetic */ boolean ColorUtils;
        final /* synthetic */ AppCenter ColorUtilsCompanion;
        final /* synthetic */ DefaultAppCenterFuture FlutterError;

        @Override // java.lang.Runnable
        public void run() {
            AppCenter.ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils);
            this.FlutterError.FlutterError((Object) null);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessage.FlutterError(IdHelper.ColorUtils());
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AppCenter$10, reason: invalid class name */
    class AnonymousClass10 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessageCompanion.FlutterError((Object) null);
        }
    }

    class UncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
        Thread.UncaughtExceptionHandler IsEnabledMessageCompanion;

        UncaughtExceptionHandler() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (AppCenter.IsEnabledMessageCompanion()) {
                final Semaphore semaphore = new Semaphore(0);
                AppCenter.this.IsEnabledMessageCompanion.post(new Runnable() { // from class: com.microsoft.appcenter.AppCenter.UncaughtExceptionHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AppCenter.this.ColorUtilsCompanion != null) {
                            AppCenter.this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                        }
                        AppCenterLog.FlutterError();
                        semaphore.release();
                    }
                });
                try {
                    if (!semaphore.tryAcquire(5000L, TimeUnit.MILLISECONDS)) {
                        AppCenterLog.IsEnabledMessageCompanion();
                    }
                } catch (InterruptedException unused) {
                    AppCenterLog.WakelockPlusApi();
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.IsEnabledMessageCompanion;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                ShutdownHelper.IsEnabledMessageCompanion();
            }
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(AppCenter appCenter, Map map) {
        CustomPropertiesLog customPropertiesLog = new CustomPropertiesLog();
        customPropertiesLog.setProperties(map);
        appCenter.ColorUtilsCompanion.ColorUtilsCompanion(customPropertiesLog, "group_core");
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion() {
        return StorageHelper.PreferencesStorage.ColorUtilsCompanion("enabled");
    }

    static /* synthetic */ void ColorUtils(AppCenter appCenter, Iterable iterable) {
        boolean zColorUtilsCompanion = StorageHelper.PreferencesStorage.ColorUtilsCompanion("enabled");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AppCenterService appCenterService = (AppCenterService) it.next();
            Map<String, LogFactory> mapIsEnabledMessage = appCenterService.IsEnabledMessage();
            if (mapIsEnabledMessage != null) {
                for (Map.Entry<String, LogFactory> entry : mapIsEnabledMessage.entrySet()) {
                    appCenter.ToggleMessage.addLogFactory(entry.getKey(), entry.getValue());
                }
            }
            if (!zColorUtilsCompanion && appCenterService.FlutterError()) {
                appCenterService.IsEnabledMessage(false);
            }
            Application application = appCenter.ColorUtils;
            String str = appCenter.IsEnabledMessage;
            appCenterService.ColorUtilsCompanion(appCenter.ColorUtilsCompanion);
            AppCenterLog.IsEnabledMessage();
            arrayList.add(appCenterService.ToggleMessageCompanion());
        }
        appCenter.IsEnabledMessage(arrayList);
    }

    private void IsEnabledMessage(List<String> list) {
        if (StorageHelper.PreferencesStorage.ColorUtilsCompanion("enabled")) {
            StartServiceLog startServiceLog = new StartServiceLog();
            startServiceLog.setServices(list);
            this.ColorUtilsCompanion.ColorUtilsCompanion(startServiceLog, "group_core");
        } else {
            if (this.Messages_gKt == null) {
                this.Messages_gKt = new ArrayList();
            }
            this.Messages_gKt.addAll(list);
        }
    }
}
