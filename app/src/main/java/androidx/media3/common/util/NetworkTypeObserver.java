package androidx.media3.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkTypeObserver {
    private static NetworkTypeObserver IsEnabledMessageCompanion;
    public final Handler IsEnabledMessage = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList<WeakReference<Listener>> ColorUtils = new CopyOnWriteArrayList<>();
    private final Object FlutterError = new Object();
    private int ColorUtilsCompanion = 0;

    public interface Listener {
        void IsEnabledMessageCompanion(int i);
    }

    static /* synthetic */ void ColorUtilsCompanion(NetworkTypeObserver networkTypeObserver, int i) {
        synchronized (networkTypeObserver.FlutterError) {
            if (networkTypeObserver.ColorUtilsCompanion == i) {
                return;
            }
            networkTypeObserver.ColorUtilsCompanion = i;
            for (WeakReference<Listener> weakReference : networkTypeObserver.ColorUtils) {
                Listener listener = weakReference.get();
                if (listener != null) {
                    listener.IsEnabledMessageCompanion(i);
                } else {
                    networkTypeObserver.ColorUtils.remove(weakReference);
                }
            }
        }
    }

    public static NetworkTypeObserver IsEnabledMessageCompanion(Context context) {
        NetworkTypeObserver networkTypeObserver;
        synchronized (NetworkTypeObserver.class) {
            if (IsEnabledMessageCompanion == null) {
                IsEnabledMessageCompanion = new NetworkTypeObserver(context);
            }
            networkTypeObserver = IsEnabledMessageCompanion;
        }
        return networkTypeObserver;
    }

    private NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new Receiver(this, (byte) 0), intentFilter);
    }

    public final int ColorUtils() {
        int i;
        synchronized (this.FlutterError) {
            i = this.ColorUtilsCompanion;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int FlutterError(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return 1;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                if (type == 1) {
                    return 2;
                }
                if (type != 4 && type != 5) {
                    if (type != 6) {
                        return type != 9 ? 8 : 7;
                    }
                    return 5;
                }
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                    return 3;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 14:
                case 15:
                case 17:
                    return 4;
                case 13:
                    return 5;
                case 16:
                case 19:
                default:
                    return 6;
                case 18:
                    return 2;
                case 20:
                    return Util.ToggleMessage >= 29 ? 9 : 0;
            }
        } catch (SecurityException unused) {
            return 0;
        }
    }

    final class Receiver extends BroadcastReceiver {
        private Receiver() {
        }

        /* synthetic */ Receiver(NetworkTypeObserver networkTypeObserver, byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int iFlutterError = NetworkTypeObserver.FlutterError(context);
            if (Util.ToggleMessage >= 31 && iFlutterError == 5) {
                Api31.FlutterError(context, NetworkTypeObserver.this);
            } else {
                NetworkTypeObserver.ColorUtilsCompanion(NetworkTypeObserver.this, iFlutterError);
            }
        }
    }

    static final class Api31 {
        private Api31() {
        }

        public static void FlutterError(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) Assertions.FlutterError((TelephonyManager) context.getSystemService("phone"));
                DisplayInfoCallback displayInfoCallback = new DisplayInfoCallback(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), displayInfoCallback);
                telephonyManager.unregisterTelephonyCallback(displayInfoCallback);
            } catch (RuntimeException unused) {
                NetworkTypeObserver.ColorUtilsCompanion(networkTypeObserver, 5);
            }
        }

        static final class DisplayInfoCallback extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
            private final NetworkTypeObserver ColorUtilsCompanion;

            public DisplayInfoCallback(NetworkTypeObserver networkTypeObserver) {
                this.ColorUtilsCompanion = networkTypeObserver;
            }

            public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                NetworkTypeObserver.ColorUtilsCompanion(this.ColorUtilsCompanion, overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }
    }
}
