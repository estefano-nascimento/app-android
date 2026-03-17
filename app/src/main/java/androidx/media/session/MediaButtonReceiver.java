package androidx.media.session;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MediaButtonReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            ComponentName componentNameColorUtilsCompanion = ColorUtilsCompanion(context, "android.intent.action.MEDIA_BUTTON");
            if (componentNameColorUtilsCompanion != null) {
                intent.setComponent(componentNameColorUtilsCompanion);
                try {
                    ContextCompat.startForegroundService(context, intent);
                    return;
                } catch (IllegalStateException e) {
                    if (Build.VERSION.SDK_INT < 31 || !Api31.ColorUtils(e)) {
                        throw e;
                    }
                    Api31.kE_(e).getMessage();
                    return;
                }
            }
            ComponentName componentNameColorUtilsCompanion2 = ColorUtilsCompanion(context, "android.media.browse.MediaBrowserService");
            if (componentNameColorUtilsCompanion2 != null) {
                BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                Context applicationContext = context.getApplicationContext();
                MediaButtonConnectionCallback mediaButtonConnectionCallback = new MediaButtonConnectionCallback(applicationContext, intent, pendingResultGoAsync);
                MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, componentNameColorUtilsCompanion2, mediaButtonConnectionCallback, null);
                mediaButtonConnectionCallback.IsEnabledMessage = mediaBrowserCompat;
                mediaBrowserCompat.IsEnabledMessage();
                return;
            }
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
    }

    static class MediaButtonConnectionCallback extends MediaBrowserCompat.ConnectionCallback {
        private final Context ColorUtilsCompanion;
        MediaBrowserCompat IsEnabledMessage;
        private final Intent IsEnabledMessageCompanion;
        private final BroadcastReceiver.PendingResult WakelockPlusApi;

        MediaButtonConnectionCallback(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.ColorUtilsCompanion = context;
            this.IsEnabledMessageCompanion = intent;
            this.WakelockPlusApi = pendingResult;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void IsEnabledMessageCompanion() {
            new MediaControllerCompat(this.ColorUtilsCompanion, this.IsEnabledMessage.IsEnabledMessageCompanion()).ColorUtilsCompanion((KeyEvent) this.IsEnabledMessageCompanion.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            this.IsEnabledMessage.FlutterError();
            this.WakelockPlusApi.finish();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void ColorUtils() {
            this.IsEnabledMessage.FlutterError();
            this.WakelockPlusApi.finish();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void FlutterError() {
            this.IsEnabledMessage.FlutterError();
            this.WakelockPlusApi.finish();
        }
    }

    private static ComponentName ColorUtilsCompanion(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(0);
            return new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Expected 1 service that handles ");
        sb.append(str);
        sb.append(", found ");
        sb.append(listQueryIntentServices.size());
        throw new IllegalStateException(sb.toString());
    }

    static final class Api31 {
        private Api31() {
        }

        public static boolean ColorUtils(IllegalStateException illegalStateException) {
            return Util$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion(illegalStateException);
        }

        public static ForegroundServiceStartNotAllowedException kE_(IllegalStateException illegalStateException) {
            return Util$$ExternalSyntheticApiModelOutline0.kH_(illegalStateException);
        }
    }
}
