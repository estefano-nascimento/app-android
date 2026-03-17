package androidx.media3.exoplayer.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;

/* JADX INFO: loaded from: classes6.dex */
public final class RequirementsWatcher {
    private final Listener ColorUtils;
    private final Handler ColorUtilsCompanion;
    private NetworkCallback FlutterError;
    public final Requirements IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;
    private int WakelockPlusApiCompanion;

    public interface Listener {
        void FlutterError(RequirementsWatcher requirementsWatcher, int i);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(RequirementsWatcher requirementsWatcher) {
        if ((requirementsWatcher.WakelockPlusApiCompanion & 3) != 0) {
            requirementsWatcher.IsEnabledMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessage() {
        int iFlutterError = this.IsEnabledMessage.FlutterError(this.IsEnabledMessageCompanion);
        if (this.WakelockPlusApiCompanion != iFlutterError) {
            this.WakelockPlusApiCompanion = iFlutterError;
            this.ColorUtils.FlutterError(this, iFlutterError);
        }
    }

    class DeviceStatusChangeReceiver extends BroadcastReceiver {
        final /* synthetic */ RequirementsWatcher ColorUtilsCompanion;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessage();
        }
    }

    final class NetworkCallback extends ConnectivityManager.NetworkCallback {
        private boolean ColorUtils;
        final /* synthetic */ RequirementsWatcher FlutterError;
        private boolean IsEnabledMessage;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            this.FlutterError.ColorUtilsCompanion.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda1(this));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            this.FlutterError.ColorUtilsCompanion.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda1(this));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onBlockedStatusChanged(Network network, boolean z) {
            if (z) {
                return;
            }
            this.FlutterError.ColorUtilsCompanion.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0(this));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.ColorUtils && this.IsEnabledMessage == zHasCapability) {
                if (zHasCapability) {
                    this.FlutterError.ColorUtilsCompanion.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0(this));
                }
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessage = zHasCapability;
                this.FlutterError.ColorUtilsCompanion.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda1(this));
            }
        }
    }
}
