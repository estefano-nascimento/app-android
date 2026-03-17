package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import androidx.media.R;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationCompat {
    private NotificationCompat() {
    }

    public static class MediaStyle extends NotificationCompat.Style {
        MediaSessionCompat.Token ArtificialStackFrames;
        PendingIntent Messages_gKt;
        PendingIntent ToggleMessage;
        boolean ToggleMessageCompanion;
        int WakelockPlusApi;
        CharSequence WakelockPlusApiCompanion;
        int[] IsEnabledMessage = null;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = false;

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews ColorUtilsCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews IsEnabledMessage(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 34) {
                Api21Impl.ColorUtilsCompanion(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion(), Api21Impl.ColorUtils(Api34Impl.ColorUtilsCompanion(Api21Impl.ColorUtils(), this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.Messages_gKt, Boolean.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1)), this.IsEnabledMessage, this.ArtificialStackFrames));
            } else {
                Api21Impl.ColorUtilsCompanion(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion(), Api21Impl.ColorUtils(Api21Impl.ColorUtils(), this.IsEnabledMessage, this.ArtificialStackFrames));
            }
        }

        RemoteViews FlutterError() {
            RemoteViews remoteViewsFlutterError = FlutterError(false, IsEnabledMessage(), true);
            int size = this.FlutterError.ColorUtils.size();
            int[] iArr = this.IsEnabledMessage;
            int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
            remoteViewsFlutterError.removeAllViews(R.id.IsEnabledMessage);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    if (i >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                    remoteViewsFlutterError.addView(R.id.IsEnabledMessage, FlutterError(this.FlutterError.ColorUtils.get(this.IsEnabledMessage[i])));
                }
            }
            if (this.ToggleMessageCompanion) {
                remoteViewsFlutterError.setViewVisibility(R.id.IsEnabledMessageCompanion, 8);
                remoteViewsFlutterError.setViewVisibility(R.id.ColorUtilsCompanion, 0);
                remoteViewsFlutterError.setOnClickPendingIntent(R.id.ColorUtilsCompanion, this.ToggleMessage);
                remoteViewsFlutterError.setInt(R.id.ColorUtilsCompanion, "setAlpha", this.FlutterError.ICustomTabsCallback.getResources().getInteger(R.integer.IsEnabledMessageCompanion));
            } else {
                remoteViewsFlutterError.setViewVisibility(R.id.IsEnabledMessageCompanion, 0);
                remoteViewsFlutterError.setViewVisibility(R.id.ColorUtilsCompanion, 8);
            }
            return remoteViewsFlutterError;
        }

        private RemoteViews FlutterError(NotificationCompat.Action action) {
            boolean z = action.IsEnabledMessage() == null;
            RemoteViews remoteViews = new RemoteViews(this.FlutterError.ICustomTabsCallback.getPackageName(), R.layout.IsEnabledMessageCompanion);
            remoteViews.setImageViewResource(R.id.ColorUtils, action.ColorUtils());
            if (!z) {
                remoteViews.setOnClickPendingIntent(R.id.ColorUtils, action.IsEnabledMessage());
            }
            Api15Impl.ColorUtilsCompanion(remoteViews, R.id.ColorUtils, action.ToggleMessageCompanion());
            return remoteViews;
        }

        int IsEnabledMessage() {
            return R.layout.WakelockPlusApi;
        }

        RemoteViews ColorUtilsCompanion() {
            int iMin = Math.min(this.FlutterError.ColorUtils.size(), 5);
            RemoteViews remoteViewsFlutterError = FlutterError(false, FlutterError(iMin), false);
            remoteViewsFlutterError.removeAllViews(R.id.IsEnabledMessage);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    remoteViewsFlutterError.addView(R.id.IsEnabledMessage, FlutterError(this.FlutterError.ColorUtils.get(i)));
                }
            }
            if (this.ToggleMessageCompanion) {
                remoteViewsFlutterError.setViewVisibility(R.id.ColorUtilsCompanion, 0);
                remoteViewsFlutterError.setInt(R.id.ColorUtilsCompanion, "setAlpha", this.FlutterError.ICustomTabsCallback.getResources().getInteger(R.integer.IsEnabledMessageCompanion));
                remoteViewsFlutterError.setOnClickPendingIntent(R.id.ColorUtilsCompanion, this.ToggleMessage);
            } else {
                remoteViewsFlutterError.setViewVisibility(R.id.ColorUtilsCompanion, 8);
            }
            return remoteViewsFlutterError;
        }

        int FlutterError(int i) {
            if (i <= 3) {
                return R.layout.ColorUtilsCompanion;
            }
            return R.layout.IsEnabledMessage;
        }
    }

    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 34) {
                Api21Impl.ColorUtilsCompanion(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion(), Api21Impl.ColorUtils(Api34Impl.ColorUtilsCompanion(Api24Impl.IsEnabledMessageCompanion(), this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.Messages_gKt, Boolean.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1)), this.IsEnabledMessage, this.ArtificialStackFrames));
            } else if (Build.VERSION.SDK_INT >= 24) {
                Api21Impl.ColorUtilsCompanion(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion(), Api21Impl.ColorUtils(Api24Impl.IsEnabledMessageCompanion(), this.IsEnabledMessage, this.ArtificialStackFrames));
            } else {
                super.ColorUtils(notificationBuilderWithBuilderAccessor);
            }
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public RemoteViews ColorUtilsCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            boolean z = this.FlutterError.IsEnabledMessageCompanion() != null;
            if (!z && this.FlutterError.IsEnabledMessage() == null) {
                return null;
            }
            RemoteViews remoteViewsFlutterError = FlutterError();
            if (z) {
                ColorUtils(remoteViewsFlutterError, this.FlutterError.IsEnabledMessageCompanion());
            }
            FlutterError(remoteViewsFlutterError);
            return remoteViewsFlutterError;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        int IsEnabledMessage() {
            if (this.FlutterError.IsEnabledMessageCompanion() != null) {
                return R.layout.ToggleMessage;
            }
            return super.IsEnabledMessage();
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle, androidx.core.app.NotificationCompat.Style
        public RemoteViews IsEnabledMessage(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews remoteViewsIsEnabledMessageCompanion;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.FlutterError.IsEnabledMessage() != null) {
                remoteViewsIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessage();
            } else {
                remoteViewsIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
            }
            if (remoteViewsIsEnabledMessageCompanion == null) {
                return null;
            }
            RemoteViews remoteViewsColorUtilsCompanion = ColorUtilsCompanion();
            ColorUtils(remoteViewsColorUtilsCompanion, remoteViewsIsEnabledMessageCompanion);
            FlutterError(remoteViewsColorUtilsCompanion);
            return remoteViewsColorUtilsCompanion;
        }

        @Override // androidx.media.app.NotificationCompat.MediaStyle
        int FlutterError(int i) {
            if (i <= 3) {
                return R.layout.ColorUtils;
            }
            return R.layout.FlutterError;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews IsEnabledMessageCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            RemoteViews remoteViewsIsEnabledMessageCompanion;
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            if (this.FlutterError.WakelockPlusApi() != null) {
                remoteViewsIsEnabledMessageCompanion = this.FlutterError.WakelockPlusApi();
            } else {
                remoteViewsIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
            }
            if (remoteViewsIsEnabledMessageCompanion == null) {
                return null;
            }
            RemoteViews remoteViewsColorUtilsCompanion = ColorUtilsCompanion();
            ColorUtils(remoteViewsColorUtilsCompanion, remoteViewsIsEnabledMessageCompanion);
            FlutterError(remoteViewsColorUtilsCompanion);
            return remoteViewsColorUtilsCompanion;
        }

        private void FlutterError(RemoteViews remoteViews) {
            int color;
            if (this.FlutterError.ColorUtils() != 0) {
                color = this.FlutterError.ColorUtils();
            } else {
                color = this.FlutterError.ICustomTabsCallback.getResources().getColor(R.color.FlutterError);
            }
            remoteViews.setInt(R.id.FlutterError, "setBackgroundColor", color);
        }
    }

    static class Api15Impl {
        private Api15Impl() {
        }

        static void ColorUtilsCompanion(RemoteViews remoteViews, int i, CharSequence charSequence) {
            remoteViews.setContentDescription(i, charSequence);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static void ColorUtilsCompanion(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
            builder.setStyle(mediaStyle);
        }

        static Notification.MediaStyle ColorUtils() {
            return new Notification.MediaStyle();
        }

        static Notification.MediaStyle ColorUtils(Notification.MediaStyle mediaStyle, int[] iArr, MediaSessionCompat.Token token) {
            if (iArr != null) {
                ColorUtils(mediaStyle, iArr);
            }
            if (token != null) {
                IsEnabledMessage(mediaStyle, (MediaSession.Token) token.IsEnabledMessageCompanion());
            }
            return mediaStyle;
        }

        static void ColorUtils(Notification.MediaStyle mediaStyle, int... iArr) {
            mediaStyle.setShowActionsInCompactView(iArr);
        }

        static void IsEnabledMessage(Notification.MediaStyle mediaStyle, MediaSession.Token token) {
            mediaStyle.setMediaSession(token);
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static Notification.MediaStyle IsEnabledMessageCompanion() {
            return new Notification.DecoratedMediaCustomViewStyle();
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        static Notification.MediaStyle ColorUtilsCompanion(Notification.MediaStyle mediaStyle, CharSequence charSequence, int i, PendingIntent pendingIntent, Boolean bool) {
            if (bool.booleanValue()) {
                mediaStyle.setRemotePlaybackInfo(charSequence, i, pendingIntent);
            }
            return mediaStyle;
        }
    }
}
