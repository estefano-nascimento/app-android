package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
final class DefaultConnectivityMonitor implements ConnectivityMonitor {
    final ConnectivityMonitor.ConnectivityListener ColorUtils;
    private final BroadcastReceiver ColorUtilsCompanion = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.DefaultConnectivityMonitor.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = DefaultConnectivityMonitor.this.FlutterError;
            DefaultConnectivityMonitor.this.FlutterError = DefaultConnectivityMonitor.IsEnabledMessage(context);
            if (z != DefaultConnectivityMonitor.this.FlutterError) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    boolean z2 = DefaultConnectivityMonitor.this.FlutterError;
                }
                DefaultConnectivityMonitor.this.ColorUtils.ColorUtils(DefaultConnectivityMonitor.this.FlutterError);
            }
        }
    };
    boolean FlutterError;
    private boolean IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
    }

    DefaultConnectivityMonitor(Context context, ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.IsEnabledMessageCompanion = context.getApplicationContext();
        this.ColorUtils = connectivityListener;
    }

    static boolean IsEnabledMessage(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) Preconditions.IsEnabledMessage((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException unused) {
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
        if (this.IsEnabledMessage) {
            return;
        }
        this.FlutterError = IsEnabledMessage(this.IsEnabledMessageCompanion);
        try {
            this.IsEnabledMessageCompanion.registerReceiver(this.ColorUtilsCompanion, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.IsEnabledMessage = true;
        } catch (SecurityException unused) {
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
        if (this.IsEnabledMessage) {
            this.IsEnabledMessageCompanion.unregisterReceiver(this.ColorUtilsCompanion);
            this.IsEnabledMessage = false;
        }
    }
}
