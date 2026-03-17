package androidx.media3.exoplayer.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.Scheduler;
import java.util.HashMap;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DownloadService extends Service {
    private static final HashMap<Class<? extends DownloadService>, DownloadManagerHelper> ColorUtils = new HashMap<>();
    private DownloadManagerHelper ColorUtilsCompanion;
    private final ForegroundNotificationUpdater FlutterError;
    private boolean IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private boolean ToggleMessageCompanion;

    static /* synthetic */ boolean IsEnabledMessage(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    protected abstract Notification IsEnabledMessage();

    static /* synthetic */ void ColorUtilsCompanion(DownloadService downloadService) {
        ForegroundNotificationUpdater foregroundNotificationUpdater = downloadService.FlutterError;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.FlutterError = false;
            foregroundNotificationUpdater.ColorUtilsCompanion.removeCallbacksAndMessages(null);
        }
        if (((DownloadManagerHelper) Assertions.FlutterError(downloadService.ColorUtilsCompanion)).IsEnabledMessage()) {
            if (Util.ToggleMessage < 28 && downloadService.ToggleMessageCompanion) {
                downloadService.stopSelf();
                downloadService.IsEnabledMessage = true;
            } else {
                downloadService.IsEnabledMessage |= downloadService.stopSelfResult(downloadService.IsEnabledMessageCompanion);
            }
        }
    }

    static /* synthetic */ void FlutterError(DownloadService downloadService, Download download) {
        if (downloadService.FlutterError != null) {
            int i = download.ToggleMessageCompanion;
            if (i == 2 || i == 5 || i == 7) {
                downloadService.FlutterError.ColorUtils();
            } else {
                downloadService.FlutterError.FlutterError();
            }
        }
    }

    static /* synthetic */ void FlutterError(DownloadService downloadService, List list) {
        if (downloadService.FlutterError != null) {
            for (int i = 0; i < list.size(); i++) {
                int i2 = ((Download) list.get(i)).ToggleMessageCompanion;
                if (i2 == 2 || i2 == 5 || i2 == 7) {
                    downloadService.FlutterError.ColorUtils();
                    return;
                }
            }
        }
    }

    static /* synthetic */ void IsEnabledMessage(DownloadService downloadService) {
        ForegroundNotificationUpdater foregroundNotificationUpdater = downloadService.FlutterError;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.FlutterError();
        }
    }

    final class ForegroundNotificationUpdater {
        final /* synthetic */ DownloadService ColorUtils;
        final Handler ColorUtilsCompanion;
        boolean FlutterError;
        private boolean IsEnabledMessage;
        private final int IsEnabledMessageCompanion;
        private final long WakelockPlusApi;

        public final void ColorUtils() {
            this.FlutterError = true;
            ColorUtilsCompanion();
        }

        public final void FlutterError() {
            if (this.IsEnabledMessage) {
                ColorUtilsCompanion();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtilsCompanion() {
            DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.FlutterError(this.ColorUtils.ColorUtilsCompanion)).FlutterError;
            List<Download> list = downloadManager.IsEnabledMessageCompanion;
            int i = downloadManager.IsEnabledMessage;
            Notification notificationIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
            if (!this.IsEnabledMessage) {
                Util.FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion, notificationIsEnabledMessage, "dataSync");
                this.IsEnabledMessage = true;
            } else {
                ((NotificationManager) this.ColorUtils.getSystemService("notification")).notify(this.IsEnabledMessageCompanion, notificationIsEnabledMessage);
            }
            if (this.FlutterError) {
                this.ColorUtilsCompanion.removeCallbacksAndMessages(null);
                this.ColorUtilsCompanion.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.offline.DownloadService$ForegroundNotificationUpdater$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.ColorUtils.ColorUtilsCompanion();
                    }
                }, this.WakelockPlusApi);
            }
        }
    }

    static final class DownloadManagerHelper implements DownloadManager.Listener {
        private Requirements ColorUtils;
        private DownloadService ColorUtilsCompanion;
        final DownloadManager FlutterError;
        private final Context IsEnabledMessage;
        private final boolean IsEnabledMessageCompanion;
        private final Scheduler Messages_gKt;
        private final Class<? extends DownloadService> ToggleMessageCompanion;

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void IsEnabledMessage(Download download) {
            DownloadService downloadService = this.ColorUtilsCompanion;
            if (downloadService != null) {
                DownloadService.FlutterError(downloadService, download);
            }
            DownloadService downloadService2 = this.ColorUtilsCompanion;
            if ((downloadService2 == null || downloadService2.IsEnabledMessage) && DownloadService.IsEnabledMessage(download.ToggleMessageCompanion)) {
                Log.ColorUtils("DownloadService", "DownloadService wasn't running. Restarting.");
                Messages_gKt();
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void ColorUtils() {
            DownloadService downloadService = this.ColorUtilsCompanion;
            if (downloadService != null) {
                DownloadService.IsEnabledMessage(downloadService);
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void ColorUtilsCompanion() {
            DownloadService downloadService = this.ColorUtilsCompanion;
            if (downloadService != null) {
                DownloadService.ColorUtilsCompanion(downloadService);
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void FlutterError() {
            IsEnabledMessage();
        }

        @RequiresNonNull
        private void IsEnabledMessageCompanion() {
            Requirements requirements = new Requirements(0);
            if (!Util.IsEnabledMessageCompanion(this.ColorUtils, requirements)) {
                this.Messages_gKt.ColorUtilsCompanion();
                this.ColorUtils = requirements;
            }
        }

        private void Messages_gKt() {
            if (this.IsEnabledMessageCompanion) {
                try {
                    Util.ColorUtils(this.IsEnabledMessage, DownloadService.ColorUtilsCompanion(this.IsEnabledMessage, this.ToggleMessageCompanion, "androidx.media3.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.ColorUtils("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.IsEnabledMessage.startService(DownloadService.ColorUtilsCompanion(this.IsEnabledMessage, this.ToggleMessageCompanion, "androidx.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                Log.ColorUtils("DownloadService", "Failed to restart (process is idle)");
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void IsEnabledMessage(DownloadManager downloadManager) {
            DownloadService downloadService = this.ColorUtilsCompanion;
            if (downloadService != null) {
                DownloadService.FlutterError(downloadService, downloadManager.IsEnabledMessageCompanion);
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        public final void IsEnabledMessageCompanion(DownloadManager downloadManager, boolean z) {
            if (z || downloadManager.ColorUtilsCompanion) {
                return;
            }
            DownloadService downloadService = this.ColorUtilsCompanion;
            if (downloadService == null || downloadService.IsEnabledMessage) {
                List<Download> list = downloadManager.IsEnabledMessageCompanion;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).ToggleMessageCompanion == 0) {
                        Messages_gKt();
                        return;
                    }
                }
            }
        }

        public final boolean IsEnabledMessage() {
            boolean z = this.FlutterError.ToggleMessage;
            if (this.Messages_gKt == null) {
                return !z;
            }
            if (!z) {
                IsEnabledMessageCompanion();
                return true;
            }
            Requirements requirements = this.FlutterError.FlutterError.IsEnabledMessage;
            if (!this.Messages_gKt.IsEnabledMessage(requirements).equals(requirements)) {
                IsEnabledMessageCompanion();
                return false;
            }
            if (!(!Util.IsEnabledMessageCompanion(this.ColorUtils, requirements))) {
                return true;
            }
            if (this.Messages_gKt.FlutterError(requirements, this.IsEnabledMessage.getPackageName(), "androidx.media3.exoplayer.downloadService.action.RESTART")) {
                this.ColorUtils = requirements;
                return true;
            }
            Log.ColorUtils("DownloadService", "Failed to schedule restart");
            IsEnabledMessageCompanion();
            return false;
        }
    }

    static /* synthetic */ Intent ColorUtilsCompanion(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
