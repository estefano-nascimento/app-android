package androidx.core.os;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes6.dex */
public class UserManagerCompat {
    private UserManagerCompat() {
    }

    public static boolean IsEnabledMessage(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Api24Impl.FlutterError(context);
        }
        return true;
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static boolean FlutterError(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }
}
