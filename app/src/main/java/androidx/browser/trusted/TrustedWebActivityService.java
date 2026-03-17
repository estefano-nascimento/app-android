package androidx.browser.trusted;

import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.browser.trusted.TrustedWebActivityServiceConnection;
import androidx.core.app.NotificationManagerCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TrustedWebActivityService extends Service {
    int ColorUtils = -1;
    private final ITrustedWebActivityService.Stub ColorUtilsCompanion = new ITrustedWebActivityService.Stub() { // from class: androidx.browser.trusted.TrustedWebActivityService.1
        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final Bundle ColorUtils(Bundle bundle) {
            boolean zFlutterError;
            FlutterError();
            TrustedWebActivityServiceConnection.NotificationsEnabledArgs notificationsEnabledArgsFlutterError = TrustedWebActivityServiceConnection.NotificationsEnabledArgs.FlutterError(bundle);
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            String str = notificationsEnabledArgsFlutterError.ColorUtils;
            if (trustedWebActivityService.IsEnabledMessage != null) {
                if (NotificationManagerCompat.FlutterError(trustedWebActivityService).ColorUtils()) {
                    zFlutterError = Build.VERSION.SDK_INT < 26 ? true : NotificationApiHelperForO.FlutterError(trustedWebActivityService.IsEnabledMessage, TrustedWebActivityService.FlutterError(str));
                } else {
                    zFlutterError = false;
                }
                TrustedWebActivityServiceConnection.ResultArgs resultArgs = new TrustedWebActivityServiceConnection.ResultArgs(zFlutterError);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", resultArgs.IsEnabledMessage);
                return bundle2;
            }
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[PHI: r3
          0x003a: PHI (r3v1 android.app.Notification) = (r3v0 android.app.Notification), (r3v2 android.app.Notification) binds: [B:8:0x0025, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.os.Bundle IsEnabledMessageCompanion(android.os.Bundle r8) {
            /*
                r7 = this;
                r7.FlutterError()
                androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs r8 = androidx.browser.trusted.TrustedWebActivityServiceConnection.NotifyNotificationArgs.ColorUtilsCompanion(r8)
                androidx.browser.trusted.TrustedWebActivityService r0 = androidx.browser.trusted.TrustedWebActivityService.this
                java.lang.String r1 = r8.IsEnabledMessageCompanion
                int r2 = r8.ColorUtilsCompanion
                android.app.Notification r3 = r8.FlutterError
                java.lang.String r8 = r8.IsEnabledMessage
                android.app.NotificationManager r4 = r0.IsEnabledMessage
                if (r4 == 0) goto L52
                androidx.core.app.NotificationManagerCompat r4 = androidx.core.app.NotificationManagerCompat.FlutterError(r0)
                boolean r4 = r4.ColorUtils()
                r5 = 0
                if (r4 != 0) goto L21
                goto L40
            L21:
                int r4 = android.os.Build.VERSION.SDK_INT
                r6 = 26
                if (r4 < r6) goto L3a
                java.lang.String r4 = androidx.browser.trusted.TrustedWebActivityService.FlutterError(r8)
                android.app.NotificationManager r6 = r0.IsEnabledMessage
                android.app.Notification r3 = androidx.browser.trusted.NotificationApiHelperForO.FlutterError(r0, r6, r3, r4, r8)
                android.app.NotificationManager r8 = r0.IsEnabledMessage
                boolean r8 = androidx.browser.trusted.NotificationApiHelperForO.FlutterError(r8, r4)
                if (r8 != 0) goto L3a
                goto L40
            L3a:
                android.app.NotificationManager r8 = r0.IsEnabledMessage
                r8.notify(r1, r2, r3)
                r5 = 1
            L40:
                androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs r8 = new androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs
                r8.<init>(r5)
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                boolean r8 = r8.IsEnabledMessage
                java.lang.String r1 = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS"
                r0.putBoolean(r1, r8)
                return r0
            L52:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?"
                r8.<init>(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.browser.trusted.TrustedWebActivityService.AnonymousClass1.IsEnabledMessageCompanion(android.os.Bundle):android.os.Bundle");
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final void ColorUtilsCompanion(Bundle bundle) {
            FlutterError();
            TrustedWebActivityServiceConnection.CancelNotificationArgs cancelNotificationArgsIsEnabledMessage = TrustedWebActivityServiceConnection.CancelNotificationArgs.IsEnabledMessage(bundle);
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            String str = cancelNotificationArgsIsEnabledMessage.IsEnabledMessageCompanion;
            int i = cancelNotificationArgsIsEnabledMessage.ColorUtilsCompanion;
            if (trustedWebActivityService.IsEnabledMessage != null) {
                trustedWebActivityService.IsEnabledMessage.cancel(str, i);
                return;
            }
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final Bundle ColorUtilsCompanion() {
            FlutterError();
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            if (trustedWebActivityService.IsEnabledMessage != null) {
                TrustedWebActivityServiceConnection.ActiveNotificationsArgs activeNotificationsArgs = new TrustedWebActivityServiceConnection.ActiveNotificationsArgs(NotificationApiHelperForM.FlutterError(trustedWebActivityService.IsEnabledMessage));
                Bundle bundle = new Bundle();
                bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", activeNotificationsArgs.IsEnabledMessageCompanion);
                return bundle;
            }
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final int ColorUtils() {
            FlutterError();
            return TrustedWebActivityService.this.ColorUtilsCompanion();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final Bundle IsEnabledMessage() {
            FlutterError();
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int iColorUtilsCompanion = trustedWebActivityService.ColorUtilsCompanion();
            Bundle bundle = new Bundle();
            if (iColorUtilsCompanion == -1) {
                return bundle;
            }
            bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(trustedWebActivityService.getResources(), iColorUtilsCompanion));
            return bundle;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public final Bundle IsEnabledMessage(String str, Bundle bundle, IBinder iBinder) {
            FlutterError();
            TrustedWebActivityCallbackRemote.IsEnabledMessageCompanion(iBinder);
            return TrustedWebActivityService.IsEnabledMessageCompanion();
        }

        private void FlutterError() {
            if (TrustedWebActivityService.this.ColorUtils == -1) {
                String[] packagesForUid = TrustedWebActivityService.this.getPackageManager().getPackagesForUid(getCallingUid());
                int i = 0;
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                Token tokenFlutterError = TrustedWebActivityService.this.ColorUtils().FlutterError();
                PackageManager packageManager = TrustedWebActivityService.this.getPackageManager();
                if (tokenFlutterError != null) {
                    int length = packagesForUid.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (PackageIdentityUtils.IsEnabledMessageCompanion(packagesForUid[i], packageManager, tokenFlutterError.ColorUtilsCompanion)) {
                            TrustedWebActivityService.this.ColorUtils = getCallingUid();
                            break;
                        }
                        i++;
                    }
                }
            }
            if (TrustedWebActivityService.this.ColorUtils != getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }
    };
    NotificationManager IsEnabledMessage;

    public static Bundle IsEnabledMessageCompanion() {
        return null;
    }

    public abstract TokenStore ColorUtils();

    public final int ColorUtilsCompanion() {
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128);
            if (serviceInfo.metaData == null) {
                return -1;
            }
            return serviceInfo.metaData.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    static String FlutterError(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.toLowerCase(Locale.ROOT).replace(' ', '_'));
        sb.append("_channel_id");
        return sb.toString();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
