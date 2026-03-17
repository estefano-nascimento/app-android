package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;

/* JADX INFO: loaded from: classes6.dex */
public final class TrustedWebActivityServiceConnection {
    private final ComponentName ColorUtilsCompanion;
    private final ITrustedWebActivityService FlutterError;

    /* JADX INFO: renamed from: androidx.browser.trusted.TrustedWebActivityServiceConnection$1, reason: invalid class name */
    class AnonymousClass1 extends ITrustedWebActivityCallback.Stub {
        final /* synthetic */ TrustedWebActivityCallback ColorUtils;

        @Override // android.support.customtabs.trusted.ITrustedWebActivityCallback
        public final void ColorUtils(String str, Bundle bundle) throws RemoteException {
        }
    }

    TrustedWebActivityServiceConnection(ITrustedWebActivityService iTrustedWebActivityService, ComponentName componentName) {
        this.FlutterError = iTrustedWebActivityService;
        this.ColorUtilsCompanion = componentName;
    }

    static class NotifyNotificationArgs {
        public final int ColorUtilsCompanion;
        public final Notification FlutterError;
        public final String IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        private NotifyNotificationArgs(String str, int i, Notification notification, String str2) {
            this.IsEnabledMessageCompanion = str;
            this.ColorUtilsCompanion = i;
            this.FlutterError = notification;
            this.IsEnabledMessage = str2;
        }

        public static NotifyNotificationArgs ColorUtilsCompanion(Bundle bundle) {
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.NOTIFICATION");
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new NotifyNotificationArgs(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    static class CancelNotificationArgs {
        public final int ColorUtilsCompanion;
        public final String IsEnabledMessageCompanion;

        private CancelNotificationArgs(String str, int i) {
            this.IsEnabledMessageCompanion = str;
            this.ColorUtilsCompanion = i;
        }

        public static CancelNotificationArgs IsEnabledMessage(Bundle bundle) {
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            return new CancelNotificationArgs(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    static class ResultArgs {
        public final boolean IsEnabledMessage;

        ResultArgs(boolean z) {
            this.IsEnabledMessage = z;
        }
    }

    static class ActiveNotificationsArgs {
        public final Parcelable[] IsEnabledMessageCompanion;

        ActiveNotificationsArgs(Parcelable[] parcelableArr) {
            this.IsEnabledMessageCompanion = parcelableArr;
        }
    }

    static class NotificationsEnabledArgs {
        public final String ColorUtils;

        private NotificationsEnabledArgs(String str) {
            this.ColorUtils = str;
        }

        public static NotificationsEnabledArgs FlutterError(Bundle bundle) {
            TrustedWebActivityServiceConnection.ColorUtilsCompanion(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new NotificationsEnabledArgs(bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    static void ColorUtilsCompanion(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Bundle must contain ");
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }
}
