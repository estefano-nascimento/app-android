package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.Logger;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkStateTracker extends ConstraintTracker<NetworkState> {
    static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("NetworkStateTracker");
    private NetworkStateBroadcastReceiver IsEnabledMessageCompanion;
    private final ConnectivityManager Messages_gKt;
    private NetworkStateCallback WakelockPlusApiCompanion;

    public NetworkStateTracker(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        this.Messages_gKt = (ConnectivityManager) this.FlutterError.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 24) {
            this.WakelockPlusApiCompanion = new NetworkStateCallback();
        } else {
            this.IsEnabledMessageCompanion = new NetworkStateBroadcastReceiver();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final NetworkState IsEnabledMessage() {
        NetworkInfo activeNetworkInfo = this.Messages_gKt.getActiveNetworkInfo();
        boolean z = false;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zColorUtils = ColorUtils();
        boolean zColorUtilsCompanion = ConnectivityManagerCompat.ColorUtilsCompanion(this.Messages_gKt);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z = true;
        }
        return new NetworkState(z2, zColorUtils, zColorUtilsCompanion, z);
    }

    private boolean ColorUtils() {
        try {
            NetworkCapabilities networkCapabilities = this.Messages_gKt.getNetworkCapabilities(this.Messages_gKt.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e) {
            Logger.FlutterError();
            new Throwable[1][0] = e;
            return false;
        }
    }

    class NetworkStateCallback extends ConnectivityManager.NetworkCallback {
        NetworkStateCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Logger.FlutterError();
            String str = NetworkStateTracker.ColorUtilsCompanion;
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.ColorUtilsCompanion(networkStateTracker.IsEnabledMessage());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Logger.FlutterError();
            String str = NetworkStateTracker.ColorUtilsCompanion;
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.ColorUtilsCompanion(networkStateTracker.IsEnabledMessage());
        }
    }

    class NetworkStateBroadcastReceiver extends BroadcastReceiver {
        NetworkStateBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            Logger.FlutterError();
            String str = NetworkStateTracker.ColorUtilsCompanion;
            NetworkStateTracker networkStateTracker = NetworkStateTracker.this;
            networkStateTracker.ColorUtilsCompanion(networkStateTracker.IsEnabledMessage());
        }
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    public final void FlutterError() {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Logger.FlutterError();
                this.Messages_gKt.registerDefaultNetworkCallback(this.WakelockPlusApiCompanion);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                Logger.FlutterError();
                new Throwable[1][0] = e;
                return;
            }
        }
        Logger.FlutterError();
        this.FlutterError.registerReceiver(this.IsEnabledMessageCompanion, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    public final void IsEnabledMessageCompanion() {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Logger.FlutterError();
                this.Messages_gKt.unregisterNetworkCallback(this.WakelockPlusApiCompanion);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                Logger.FlutterError();
                new Throwable[1][0] = e;
                return;
            }
        }
        Logger.FlutterError();
        this.FlutterError.unregisterReceiver(this.IsEnabledMessageCompanion);
    }
}
