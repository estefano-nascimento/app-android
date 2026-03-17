package com.microsoft.appcenter;

import android.app.Activity;
import android.os.Bundle;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.models.json.LogFactory;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.HandlerUtils;
import com.microsoft.appcenter.utils.async.DefaultAppCenterFuture;
import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractAppCenterService implements AppCenterService {
    public Channel ColorUtils;
    private AppCenterHandler ColorUtilsCompanion;

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$8, reason: invalid class name */
    class AnonymousClass8 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    protected abstract String ColorUtils();

    protected abstract String ColorUtilsCompanion();

    @Override // com.microsoft.appcenter.AppCenterService
    public Map<String, LogFactory> IsEnabledMessage() {
        return null;
    }

    protected Channel.GroupListener IsEnabledMessageCompanion() {
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    static /* synthetic */ void ColorUtils(AbstractAppCenterService abstractAppCenterService, Runnable runnable) {
        synchronized (abstractAppCenterService) {
            if (abstractAppCenterService.FlutterError()) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessage.FlutterError(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture FlutterError;

        @Override // java.lang.Runnable
        public void run() {
            AppCenterLog.IsEnabledMessageCompanion();
            this.FlutterError.FlutterError((Object) null);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture FlutterError;
        final /* synthetic */ boolean IsEnabledMessage;
        final /* synthetic */ AbstractAppCenterService IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.IsEnabledMessage);
            this.FlutterError.FlutterError((Object) null);
        }
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public final void IsEnabledMessage(boolean z) {
        synchronized (this) {
            if (z == FlutterError()) {
                ColorUtils();
                ToggleMessageCompanion();
                AppCenterLog.IsEnabledMessage();
                return;
            }
            String strColorUtilsCompanion = ColorUtilsCompanion();
            Channel channel = this.ColorUtils;
            if (channel != null) {
                if (z) {
                    channel.ColorUtilsCompanion(strColorUtilsCompanion, 50, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 3, IsEnabledMessageCompanion());
                } else {
                    channel.IsEnabledMessage(strColorUtilsCompanion);
                    this.ColorUtils.FlutterError(strColorUtilsCompanion);
                }
            }
            StringBuilder sb = new StringBuilder("enabled_");
            sb.append(ToggleMessageCompanion());
            StorageHelper.PreferencesStorage.IsEnabledMessageCompanion(sb.toString(), z);
            ColorUtils();
            ToggleMessageCompanion();
            AppCenterLog.IsEnabledMessage();
            if (this.ColorUtils != null) {
                FlutterError(z);
            }
        }
    }

    protected void FlutterError(boolean z) {
        synchronized (this) {
        }
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public final void ColorUtilsCompanion(Channel channel) {
        synchronized (this) {
            String strColorUtilsCompanion = ColorUtilsCompanion();
            boolean zFlutterError = FlutterError();
            channel.FlutterError(strColorUtilsCompanion);
            if (zFlutterError) {
                channel.ColorUtilsCompanion(strColorUtilsCompanion, 50, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 3, IsEnabledMessageCompanion());
            } else {
                channel.IsEnabledMessage(strColorUtilsCompanion);
            }
            this.ColorUtils = channel;
            FlutterError(zFlutterError);
        }
    }

    protected final boolean IsEnabledMessage(final Runnable runnable, Runnable runnable2, final Runnable runnable3) {
        synchronized (this) {
            AppCenterHandler appCenterHandler = this.ColorUtilsCompanion;
            if (appCenterHandler == null) {
                ToggleMessageCompanion();
                AppCenterLog.IsEnabledMessageCompanion();
                return false;
            }
            appCenterHandler.IsEnabledMessage(new Runnable() { // from class: com.microsoft.appcenter.AbstractAppCenterService.4
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractAppCenterService.this.FlutterError()) {
                        runnable.run();
                        return;
                    }
                    Runnable runnable4 = runnable3;
                    if (runnable4 != null) {
                        runnable4.run();
                    } else {
                        AbstractAppCenterService.this.ToggleMessageCompanion();
                        AppCenterLog.IsEnabledMessage();
                    }
                }
            }, runnable2);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ DefaultAppCenterFuture ColorUtils;
        final /* synthetic */ Object IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            this.ColorUtils.FlutterError(this.IsEnabledMessage);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ Runnable IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessage.run();
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.AbstractAppCenterService$7, reason: invalid class name */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ AbstractAppCenterService FlutterError;
        final /* synthetic */ Runnable IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            HandlerUtils.ColorUtils(new Runnable() { // from class: com.microsoft.appcenter.AbstractAppCenterService.7.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractAppCenterService.ColorUtils(AnonymousClass7.this.FlutterError, AnonymousClass7.this.IsEnabledMessage);
                }
            });
        }
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public final boolean FlutterError() {
        boolean zColorUtilsCompanion;
        synchronized (this) {
            StringBuilder sb = new StringBuilder("enabled_");
            sb.append(ToggleMessageCompanion());
            zColorUtilsCompanion = StorageHelper.PreferencesStorage.ColorUtilsCompanion(sb.toString());
        }
        return zColorUtilsCompanion;
    }
}
