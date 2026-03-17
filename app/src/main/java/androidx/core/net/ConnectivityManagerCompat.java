package androidx.core.net;

import android.net.ConnectivityManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class ConnectivityManagerCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface RestrictBackgroundStatus {
    }

    public static boolean ColorUtilsCompanion(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }

    private ConnectivityManagerCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api24Impl {
        private Api24Impl() {
        }
    }
}
