package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.R;
import androidx.core.app.Person;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.BidiFormatter;
import com.dynatrace.android.agent.Global;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeIconType {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface Extender {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupAlertBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceNotificationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class TvExtender implements Extender {
        private int ColorUtilsCompanion = 1;
    }

    public static class Builder {
        CharSequence ArtificialStackFrames;
        public ArrayList<Action> ColorUtils;
        BubbleMetadata ColorUtilsCompanion;
        RemoteViews CoroutineDebuggingKt;
        int FlutterError;
        public Context ICustomTabsCallback;
        int ICustomTabsCallbackDefault;
        RemoteViews ICustomTabsCallbackStub;
        int ICustomTabsCallbackStubProxy;
        boolean ICustomTabsCallback_Parcel;
        ArrayList<Action> ICustomTabsService;
        String ICustomTabsServiceDefault;
        LocusIdCompat ICustomTabsServiceStub;
        Notification ICustomTabsServiceStubProxy;
        IconCompat ICustomTabsService_Parcel;
        boolean IEngagementSignalsCallback;
        int IEngagementSignalsCallbackDefault;
        boolean IEngagementSignalsCallbackStub;

        @Deprecated
        public ArrayList<String> IEngagementSignalsCallbackStubProxy;
        int IEngagementSignalsCallback_Parcel;
        int INotificationSideChannel;
        long INotificationSideChannelDefault;
        public ArrayList<Person> IPostMessageService;
        int IPostMessageServiceDefault;
        String IPostMessageServiceStub;
        Notification IPostMessageServiceStubProxy;
        int IPostMessageService_Parcel;
        CharSequence ITrustedWebActivityCallback;
        CharSequence[] ITrustedWebActivityCallbackDefault;
        Object ITrustedWebActivityCallbackStub;
        boolean ITrustedWebActivityCallbackStubProxy;
        String ITrustedWebActivityCallback_Parcel;
        Style ITrustedWebActivityService;
        boolean ITrustedWebActivityServiceDefault;
        CharSequence ITrustedWebActivityServiceStub;
        boolean ITrustedWebActivityServiceStubProxy;
        RemoteViews ITrustedWebActivityService_Parcel;
        RemoteViews IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        String Messages_gKt;
        boolean ToggleMessage;
        int ToggleMessageCompanion;
        String WakelockPlusApi;
        CharSequence WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        PendingIntent WakelockPlusApiCompanionExternalSyntheticLambda1;
        CharSequence WakelockPlusApiCompanioncodec2;
        PendingIntent _BOUNDARY;
        Bundle _CREATION;

        public Builder(Context context, String str) {
            this.ColorUtils = new ArrayList<>();
            this.IPostMessageService = new ArrayList<>();
            this.ICustomTabsService = new ArrayList<>();
            this.ITrustedWebActivityServiceDefault = true;
            this.IEngagementSignalsCallback = false;
            this.ToggleMessageCompanion = 0;
            this.INotificationSideChannel = 0;
            this.FlutterError = 0;
            this.ICustomTabsCallbackStubProxy = 0;
            this.ICustomTabsCallbackDefault = 0;
            Notification notification = new Notification();
            this.ICustomTabsServiceStubProxy = notification;
            this.ICustomTabsCallback = context;
            this.WakelockPlusApi = str;
            notification.when = System.currentTimeMillis();
            this.ICustomTabsServiceStubProxy.audioStreamType = -1;
            this.IPostMessageServiceDefault = 0;
            this.IEngagementSignalsCallbackStubProxy = new ArrayList<>();
            this.IsEnabledMessageCompanion = true;
        }

        @Deprecated
        public Builder(Context context) {
            this(context, null);
        }

        public Builder IsEnabledMessageCompanion(long j) {
            this.ICustomTabsServiceStubProxy.when = j;
            return this;
        }

        public Builder ColorUtils(int i) {
            this.ICustomTabsServiceStubProxy.icon = i;
            return this;
        }

        public Builder ColorUtils(CharSequence charSequence) {
            this.WakelockPlusApiCompanioncodec2 = IsEnabledMessage(charSequence);
            return this;
        }

        public Builder FlutterError(CharSequence charSequence) {
            this.ArtificialStackFrames = IsEnabledMessage(charSequence);
            return this;
        }

        public Builder IsEnabledMessage(PendingIntent pendingIntent) {
            this.ICustomTabsServiceStubProxy.deleteIntent = pendingIntent;
            return this;
        }

        public Builder IsEnabledMessageCompanion(CharSequence charSequence) {
            this.ICustomTabsServiceStubProxy.tickerText = IsEnabledMessage(charSequence);
            return this;
        }

        public Builder IsEnabledMessage(Bitmap bitmap) {
            this.ICustomTabsService_Parcel = bitmap == null ? null : IconCompat.FlutterError(NotificationCompat.IsEnabledMessage(this.ICustomTabsCallback, bitmap));
            return this;
        }

        public Builder IsEnabledMessage(Uri uri) {
            this.ICustomTabsServiceStubProxy.sound = uri;
            this.ICustomTabsServiceStubProxy.audioStreamType = -1;
            AudioAttributes.Builder builderIsEnabledMessageCompanion = Api21Impl.IsEnabledMessageCompanion(Api21Impl.FlutterError(Api21Impl.IsEnabledMessage(), 4), 5);
            this.ICustomTabsServiceStubProxy.audioAttributes = Api21Impl.IsEnabledMessageCompanion(builderIsEnabledMessageCompanion);
            return this;
        }

        public Builder IsEnabledMessage(long[] jArr) {
            this.ICustomTabsServiceStubProxy.vibrate = jArr;
            return this;
        }

        public Builder IsEnabledMessage(int i, int i2, int i3) {
            this.ICustomTabsServiceStubProxy.ledARGB = i;
            this.ICustomTabsServiceStubProxy.ledOnMS = i2;
            this.ICustomTabsServiceStubProxy.ledOffMS = i3;
            int i4 = (this.ICustomTabsServiceStubProxy.ledOnMS == 0 || this.ICustomTabsServiceStubProxy.ledOffMS == 0) ? 0 : 1;
            Notification notification = this.ICustomTabsServiceStubProxy;
            notification.flags = i4 | (notification.flags & (-2));
            return this;
        }

        public Builder IsEnabledMessage(boolean z) {
            ColorUtilsCompanion(2, z);
            return this;
        }

        public Builder FlutterError(boolean z) {
            ColorUtilsCompanion(16, z);
            return this;
        }

        public Builder IsEnabledMessageCompanion(int i) {
            this.ICustomTabsServiceStubProxy.defaults = i;
            if ((i & 4) != 0) {
                this.ICustomTabsServiceStubProxy.flags |= 1;
            }
            return this;
        }

        private void ColorUtilsCompanion(int i, boolean z) {
            if (z) {
                Notification notification = this.ICustomTabsServiceStubProxy;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.ICustomTabsServiceStubProxy;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        public Bundle ColorUtilsCompanion() {
            if (this._CREATION == null) {
                this._CREATION = new Bundle();
            }
            return this._CREATION;
        }

        public Builder FlutterError(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.ColorUtils.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        public Builder ColorUtilsCompanion(Style style) {
            if (this.ITrustedWebActivityService != style) {
                this.ITrustedWebActivityService = style;
                if (style != null) {
                    style.IsEnabledMessageCompanion(this);
                }
            }
            return this;
        }

        public Notification FlutterError() {
            return new NotificationCompatBuilder(this).FlutterError();
        }

        protected static CharSequence IsEnabledMessage(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        public long ToggleMessageCompanion() {
            if (this.ITrustedWebActivityServiceDefault) {
                return this.ICustomTabsServiceStubProxy.when;
            }
            return 0L;
        }

        static class Api21Impl {
            private Api21Impl() {
            }

            static AudioAttributes.Builder IsEnabledMessage() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder FlutterError(AudioAttributes.Builder builder, int i) {
                return builder.setContentType(i);
            }

            static AudioAttributes.Builder IsEnabledMessageCompanion(AudioAttributes.Builder builder, int i) {
                return builder.setUsage(i);
            }

            static AudioAttributes IsEnabledMessageCompanion(AudioAttributes.Builder builder) {
                return builder.build();
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class Api23Impl {
            private Api23Impl() {
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class Api24Impl {
            private Api24Impl() {
            }
        }

        public Builder Messages_gKt(int i) {
            this.INotificationSideChannel = i;
            return this;
        }

        public Builder ColorUtilsCompanion(boolean z) {
            this.ITrustedWebActivityServiceDefault = z;
            return this;
        }

        public Builder IsEnabledMessageCompanion(int i, int i2, boolean z) {
            this.IPostMessageService_Parcel = i;
            this.IEngagementSignalsCallback_Parcel = i2;
            this.IEngagementSignalsCallbackStub = z;
            return this;
        }

        public Builder FlutterError(int i) {
            this.IPostMessageServiceDefault = i;
            return this;
        }

        public Builder ColorUtilsCompanion(int i) {
            this.IEngagementSignalsCallbackDefault = i;
            return this;
        }

        public Builder ColorUtils(boolean z) {
            this.IEngagementSignalsCallback = z;
            return this;
        }

        public Builder IsEnabledMessageCompanion(String str) {
            this.ICustomTabsServiceDefault = str;
            return this;
        }

        public Builder ColorUtilsCompanion(PendingIntent pendingIntent) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = pendingIntent;
            return this;
        }

        public Builder IsEnabledMessage(int i) {
            this.ToggleMessageCompanion = i;
            return this;
        }

        public Builder ColorUtils(String str) {
            this.WakelockPlusApi = str;
            return this;
        }

        public Builder FlutterError(String str) {
            this.Messages_gKt = str;
            return this;
        }

        public int ToggleMessage() {
            return this.IPostMessageServiceDefault;
        }

        public RemoteViews WakelockPlusApi() {
            return this.ICustomTabsCallbackStub;
        }

        public RemoteViews IsEnabledMessageCompanion() {
            return this.CoroutineDebuggingKt;
        }

        public int ColorUtils() {
            return this.ToggleMessageCompanion;
        }

        public RemoteViews IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    public static abstract class Style {
        CharSequence ColorUtils;
        CharSequence ColorUtilsCompanion;
        protected Builder FlutterError;
        boolean IsEnabledMessageCompanion = false;

        private static float FlutterError(float f, float f2, float f3) {
            return f >= f2 ? f > f3 ? f3 : f : f2;
        }

        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        }

        public RemoteViews ColorUtilsCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        public RemoteViews IsEnabledMessage(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        public RemoteViews IsEnabledMessageCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        protected String IsEnabledMessageCompanion() {
            return null;
        }

        public void IsEnabledMessageCompanion(Builder builder) {
            if (this.FlutterError != builder) {
                this.FlutterError = builder;
                if (builder != null) {
                    builder.ColorUtilsCompanion(this);
                }
            }
        }

        public void FlutterError(Bundle bundle) {
            if (this.IsEnabledMessageCompanion) {
                bundle.putCharSequence("android.summaryText", this.ColorUtilsCompanion);
            }
            CharSequence charSequence = this.ColorUtils;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (strIsEnabledMessageCompanion != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strIsEnabledMessageCompanion);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01bc  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01c5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews FlutterError(boolean r12, int r13, boolean r14) {
            /*
                Method dump skipped, instruction units count: 458
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.Style.FlutterError(boolean, int, boolean):android.widget.RemoteViews");
        }

        Bitmap IsEnabledMessageCompanion(IconCompat iconCompat, int i) {
            return ColorUtilsCompanion(iconCompat, i, 0);
        }

        private Bitmap IsEnabledMessageCompanion(int i, int i2, int i3) {
            return ColorUtilsCompanion(IconCompat.IsEnabledMessage(this.FlutterError.ICustomTabsCallback, i), i2, i3);
        }

        private Bitmap ColorUtilsCompanion(IconCompat iconCompat, int i, int i2) {
            Drawable drawableIsEnabledMessageCompanion = iconCompat.IsEnabledMessageCompanion(this.FlutterError.ICustomTabsCallback);
            int intrinsicWidth = i2 == 0 ? drawableIsEnabledMessageCompanion.getIntrinsicWidth() : i2;
            if (i2 == 0) {
                i2 = drawableIsEnabledMessageCompanion.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            drawableIsEnabledMessageCompanion.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                drawableIsEnabledMessageCompanion.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            drawableIsEnabledMessageCompanion.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private Bitmap IsEnabledMessage(int i, int i2, int i3, int i4) {
            int i5 = R.drawable.Messages_gKt;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap bitmapIsEnabledMessageCompanion = IsEnabledMessageCompanion(i5, i4, i2);
            Canvas canvas = new Canvas(bitmapIsEnabledMessageCompanion);
            Drawable drawableMutate = this.FlutterError.ICustomTabsCallback.getResources().getDrawable(i).mutate();
            drawableMutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            drawableMutate.setBounds(i6, i6, i7, i7);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapIsEnabledMessageCompanion;
        }

        public void ColorUtils(RemoteViews remoteViews, RemoteViews remoteViews2) {
            FlutterError(remoteViews);
            remoteViews.removeAllViews(R.id.ITrustedWebActivityServiceDefault);
            remoteViews.addView(R.id.ITrustedWebActivityServiceDefault, remoteViews2.clone());
            remoteViews.setViewVisibility(R.id.ITrustedWebActivityServiceDefault, 0);
            remoteViews.setViewPadding(R.id.ITrustedWebActivityCallbackStubProxy, 0, ColorUtils(), 0, 0);
        }

        private void FlutterError(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(R.id.MediaBrowserCompat, 8);
            remoteViews.setViewVisibility(R.id.AudioAttributesImplBaseParcelizer, 8);
            remoteViews.setViewVisibility(R.id.AudioAttributesImplApi21Parcelizer, 8);
        }

        private int ColorUtils() {
            Resources resources = this.FlutterError.ICustomTabsCallback.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.WakelockPlusApi);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ToggleMessage);
            float fFlutterError = (FlutterError(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - fFlutterError) * dimensionPixelSize) + (fFlutterError * dimensionPixelSize2));
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class Api24Impl {
            private Api24Impl() {
            }

            static void ColorUtils(RemoteViews remoteViews, int i, boolean z) {
                remoteViews.setChronometerCountDown(i, z);
            }
        }
    }

    public static class BigPictureStyle extends Style {
        private IconCompat IsEnabledMessage;
        private boolean Messages_gKt;
        private CharSequence ToggleMessage;
        private boolean WakelockPlusApi;
        private IconCompat WakelockPlusApiCompanion;

        public BigPictureStyle ColorUtils(Bitmap bitmap) {
            this.WakelockPlusApiCompanion = bitmap == null ? null : IconCompat.FlutterError(bitmap);
            return this;
        }

        public BigPictureStyle ColorUtils(Icon icon) {
            this.WakelockPlusApiCompanion = IconCompat.ColorUtils(icon);
            return this;
        }

        public BigPictureStyle ColorUtilsCompanion(Bitmap bitmap) {
            this.IsEnabledMessage = bitmap == null ? null : IconCompat.FlutterError(bitmap);
            this.Messages_gKt = true;
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion()).setBigContentTitle(this.ColorUtils);
            if (this.WakelockPlusApiCompanion != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Api31Impl.IsEnabledMessageCompanion(bigContentTitle, this.WakelockPlusApiCompanion.FlutterError(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).IsEnabledMessage() : null));
                } else if (this.WakelockPlusApiCompanion.IsEnabledMessage() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.WakelockPlusApiCompanion.FlutterError());
                }
            }
            if (this.Messages_gKt) {
                if (this.IsEnabledMessage == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    Api23Impl.FlutterError(bigContentTitle, this.IsEnabledMessage.FlutterError(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).IsEnabledMessage() : null));
                }
            }
            if (this.IsEnabledMessageCompanion) {
                bigContentTitle.setSummaryText(this.ColorUtilsCompanion);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                Api31Impl.ColorUtils(bigContentTitle, this.WakelockPlusApi);
                Api31Impl.IsEnabledMessage(bigContentTitle, this.ToggleMessage);
            }
        }

        static class Api23Impl {
            private Api23Impl() {
            }

            static void FlutterError(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        static class Api31Impl {
            private Api31Impl() {
            }

            static void ColorUtils(Notification.BigPictureStyle bigPictureStyle, boolean z) {
                bigPictureStyle.showBigPictureWhenCollapsed(z);
            }

            static void IsEnabledMessage(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void IsEnabledMessageCompanion(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }
    }

    public static class BigTextStyle extends Style {
        private CharSequence IsEnabledMessage;

        public BigTextStyle ColorUtils(CharSequence charSequence) {
            this.IsEnabledMessage = Builder.IsEnabledMessage(charSequence);
            return this;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion()).setBigContentTitle(this.ColorUtils).bigText(this.IsEnabledMessage);
            if (this.IsEnabledMessageCompanion) {
                bigTextStyleBigText.setSummaryText(this.ColorUtilsCompanion);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void FlutterError(Bundle bundle) {
            super.FlutterError(bundle);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class MessagingStyle extends Style {
        private CharSequence IsEnabledMessage;
        private Boolean ToggleMessageCompanion;
        private Person WakelockPlusApiCompanion;
        private final List<Message> Messages_gKt = new ArrayList();
        private final List<Message> WakelockPlusApi = new ArrayList();

        MessagingStyle() {
        }

        public MessagingStyle FlutterError(boolean z) {
            this.ToggleMessageCompanion = Boolean.valueOf(z);
            return this;
        }

        public boolean ColorUtilsCompanion() {
            if (this.FlutterError != null && this.FlutterError.ICustomTabsCallback.getApplicationInfo().targetSdkVersion < 28 && this.ToggleMessageCompanion == null) {
                return this.IsEnabledMessage != null;
            }
            Boolean bool = this.ToggleMessageCompanion;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            CharSequence charSequenceFlutterError;
            Notification.MessagingStyle messagingStyleHS_;
            FlutterError(ColorUtilsCompanion());
            if (Build.VERSION.SDK_INT >= 24) {
                if (Build.VERSION.SDK_INT >= 28) {
                    messagingStyleHS_ = Api28Impl.hV_(Person.Api28Impl.ig_(this.WakelockPlusApiCompanion));
                } else {
                    messagingStyleHS_ = Api24Impl.hS_(this.WakelockPlusApiCompanion.FlutterError);
                }
                Iterator<Message> it = this.Messages_gKt.iterator();
                while (it.hasNext()) {
                    Api24Impl.hR_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gF_(messagingStyleHS_), it.next().hX_());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator<Message> it2 = this.WakelockPlusApi.iterator();
                    while (it2.hasNext()) {
                        Api26Impl.hU_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gF_(messagingStyleHS_), it2.next().hX_());
                    }
                }
                if (this.ToggleMessageCompanion.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    Api24Impl.hT_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gF_(messagingStyleHS_), this.IsEnabledMessage);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    Api28Impl.hW_(NotificationCompat$$ExternalSyntheticApiModelOutline0.gF_(messagingStyleHS_), this.ToggleMessageCompanion.booleanValue());
                }
                messagingStyleHS_.setBuilder(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion());
                return;
            }
            Message messageFlutterError = FlutterError();
            if (this.IsEnabledMessage != null && this.ToggleMessageCompanion.booleanValue()) {
                notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion().setContentTitle(this.IsEnabledMessage);
            } else if (messageFlutterError != null) {
                notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion().setContentTitle("");
                if (messageFlutterError.IsEnabledMessage() != null) {
                    notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion().setContentTitle(messageFlutterError.IsEnabledMessage().FlutterError);
                }
            }
            if (messageFlutterError != null) {
                Notification.Builder builderIsEnabledMessageCompanion = notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion();
                if (this.IsEnabledMessage != null) {
                    charSequenceFlutterError = IsEnabledMessage(messageFlutterError);
                } else {
                    charSequenceFlutterError = messageFlutterError.FlutterError();
                }
                builderIsEnabledMessageCompanion.setContentText(charSequenceFlutterError);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = this.IsEnabledMessage != null || ColorUtils();
            for (int size = this.Messages_gKt.size() - 1; size >= 0; size--) {
                Message message = this.Messages_gKt.get(size);
                CharSequence charSequenceIsEnabledMessage = z ? IsEnabledMessage(message) : message.FlutterError();
                if (size != this.Messages_gKt.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) Global.NEWLINE);
                }
                spannableStringBuilder.insert(0, charSequenceIsEnabledMessage);
            }
            new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion()).setBigContentTitle(null).bigText(spannableStringBuilder);
        }

        private Message FlutterError() {
            for (int size = this.Messages_gKt.size() - 1; size >= 0; size--) {
                Message message = this.Messages_gKt.get(size);
                if (message.IsEnabledMessage() != null && !TextUtils.isEmpty(message.IsEnabledMessage().FlutterError)) {
                    return message;
                }
            }
            if (this.Messages_gKt.isEmpty()) {
                return null;
            }
            return this.Messages_gKt.get(r0.size() - 1);
        }

        private boolean ColorUtils() {
            for (int size = this.Messages_gKt.size() - 1; size >= 0; size--) {
                Message message = this.Messages_gKt.get(size);
                if (message.IsEnabledMessage() != null && message.IsEnabledMessage().FlutterError == null) {
                    return true;
                }
            }
            return false;
        }

        private CharSequence IsEnabledMessage(Message message) {
            BidiFormatter bidiFormatterIsEnabledMessageCompanion = BidiFormatter.IsEnabledMessageCompanion();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequence = message.IsEnabledMessage() == null ? "" : message.IsEnabledMessage().FlutterError;
            int iColorUtils = -16777216;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = this.WakelockPlusApiCompanion.FlutterError;
                if (this.FlutterError.ColorUtils() != 0) {
                    iColorUtils = this.FlutterError.ColorUtils();
                }
            }
            CharSequence charSequenceFlutterError = bidiFormatterIsEnabledMessageCompanion.FlutterError(charSequence, bidiFormatterIsEnabledMessageCompanion.IsEnabledMessageCompanion, true);
            spannableStringBuilder.append(charSequenceFlutterError);
            spannableStringBuilder.setSpan(IsEnabledMessageCompanion(iColorUtils), spannableStringBuilder.length() - charSequenceFlutterError.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(bidiFormatterIsEnabledMessageCompanion.FlutterError(message.FlutterError() != null ? message.FlutterError() : "", bidiFormatterIsEnabledMessageCompanion.IsEnabledMessageCompanion, true));
            return spannableStringBuilder;
        }

        private TextAppearanceSpan IsEnabledMessageCompanion(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void FlutterError(Bundle bundle) {
            super.FlutterError(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.WakelockPlusApiCompanion.FlutterError);
            bundle.putBundle("android.messagingStyleUser", this.WakelockPlusApiCompanion.ColorUtilsCompanion());
            bundle.putCharSequence("android.hiddenConversationTitle", this.IsEnabledMessage);
            if (this.IsEnabledMessage != null && this.ToggleMessageCompanion.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.IsEnabledMessage);
            }
            if (!this.Messages_gKt.isEmpty()) {
                bundle.putParcelableArray("android.messages", Message.ColorUtils(this.Messages_gKt));
            }
            if (!this.WakelockPlusApi.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", Message.ColorUtils(this.WakelockPlusApi));
            }
            Boolean bool = this.ToggleMessageCompanion;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        public static final class Message {
            private String ColorUtils;
            private Bundle ColorUtilsCompanion;
            private Uri FlutterError;
            private final CharSequence IsEnabledMessage;
            private final Person IsEnabledMessageCompanion;
            private final long ToggleMessageCompanion;

            private Bundle ToggleMessageCompanion() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.IsEnabledMessage;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.ToggleMessageCompanion);
                Person person = this.IsEnabledMessageCompanion;
                if (person != null) {
                    bundle.putCharSequence("sender", person.FlutterError);
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", Api28Impl.ia_(Person.Api28Impl.ig_(this.IsEnabledMessageCompanion)));
                    } else {
                        bundle.putBundle("person", this.IsEnabledMessageCompanion.ColorUtilsCompanion());
                    }
                }
                String str = this.ColorUtils;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.FlutterError;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.ColorUtilsCompanion;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            static Bundle[] ColorUtils(List<Message> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).ToggleMessageCompanion();
                }
                return bundleArr;
            }

            final Notification.MessagingStyle.Message hX_() {
                Notification.MessagingStyle.Message messageHY_;
                Person personIsEnabledMessage = IsEnabledMessage();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageHY_ = Api28Impl.ib_(FlutterError(), IsEnabledMessageCompanion(), personIsEnabledMessage != null ? Person.Api28Impl.ig_(personIsEnabledMessage) : null);
                } else {
                    messageHY_ = Api24Impl.hY_(FlutterError(), IsEnabledMessageCompanion(), personIsEnabledMessage != null ? personIsEnabledMessage.FlutterError : null);
                }
                if (ColorUtilsCompanion() != null) {
                    Api24Impl.hZ_(messageHY_, ColorUtilsCompanion(), ColorUtils());
                }
                return messageHY_;
            }

            static class Api24Impl {
                private Api24Impl() {
                }

                static Notification.MessagingStyle.Message hY_(CharSequence charSequence, long j, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j, charSequence2);
                }

                static Notification.MessagingStyle.Message hZ_(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            static class Api28Impl {
                static Parcelable ia_(android.app.Person person) {
                    return person;
                }

                private Api28Impl() {
                }

                static Notification.MessagingStyle.Message ib_(CharSequence charSequence, long j, android.app.Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j, person);
                }
            }

            public final long IsEnabledMessageCompanion() {
                return this.ToggleMessageCompanion;
            }

            public final CharSequence FlutterError() {
                return this.IsEnabledMessage;
            }

            public final Person IsEnabledMessage() {
                return this.IsEnabledMessageCompanion;
            }

            public final Uri ColorUtils() {
                return this.FlutterError;
            }

            public final String ColorUtilsCompanion() {
                return this.ColorUtils;
            }
        }

        static class Api24Impl {
            private Api24Impl() {
            }

            static Notification.MessagingStyle hS_(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            static Notification.MessagingStyle hR_(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle hT_(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        static class Api26Impl {
            private Api26Impl() {
            }

            static Notification.MessagingStyle hU_(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        static class Api28Impl {
            private Api28Impl() {
            }

            static Notification.MessagingStyle hV_(android.app.Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle hW_(Notification.MessagingStyle messagingStyle, boolean z) {
                return messagingStyle.setGroupConversation(z);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }
    }

    public static class CallStyle extends Style {
        private boolean ArtificialStackFrames;
        private Integer IsEnabledMessage;
        private PendingIntent Messages_gKt;
        private Integer ToggleMessage;
        private int ToggleMessageCompanion;
        private PendingIntent WakelockPlusApi;
        private CharSequence WakelockPlusApiCodec;
        private PendingIntent WakelockPlusApiCompanion;
        private IconCompat WakelockPlusApiCompanionExternalSyntheticLambda0;
        private Person WakelockPlusApiCompanioncodec2;

        @Retention(RetentionPolicy.SOURCE)
        public @interface CallType {
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void FlutterError(Bundle bundle) {
            super.FlutterError(bundle);
            bundle.putInt("android.callType", this.ToggleMessageCompanion);
            bundle.putBoolean("android.callIsVideo", this.ArtificialStackFrames);
            if (this.WakelockPlusApiCompanioncodec2 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", Api28Impl.hI_(Person.Api28Impl.ig_(this.WakelockPlusApiCompanioncodec2)));
                } else {
                    bundle.putParcelable("android.callPersonCompat", this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion());
                }
            }
            IconCompat iconCompat = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", Api23Impl.IsEnabledMessageCompanion(iconCompat.FlutterError(this.FlutterError.ICustomTabsCallback)));
            }
            bundle.putCharSequence("android.verificationText", this.WakelockPlusApiCodec);
            bundle.putParcelable("android.answerIntent", this.WakelockPlusApiCompanion);
            bundle.putParcelable("android.declineIntent", this.WakelockPlusApi);
            bundle.putParcelable("android.hangUpIntent", this.Messages_gKt);
            Integer num = this.IsEnabledMessage;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.ToggleMessage;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            CharSequence charSequenceIsEnabledMessage = null;
            Notification.CallStyle callStyleHJ_ = null;
            charSequenceIsEnabledMessage = null;
            if (Build.VERSION.SDK_INT < 31) {
                Notification.Builder builderIsEnabledMessageCompanion = notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion();
                Person person = this.WakelockPlusApiCompanioncodec2;
                builderIsEnabledMessageCompanion.setContentTitle(person != null ? person.FlutterError : null);
                if (this.FlutterError._CREATION != null && this.FlutterError._CREATION.containsKey("android.text")) {
                    charSequenceIsEnabledMessage = this.FlutterError._CREATION.getCharSequence("android.text");
                }
                if (charSequenceIsEnabledMessage == null) {
                    charSequenceIsEnabledMessage = IsEnabledMessage();
                }
                builderIsEnabledMessageCompanion.setContentText(charSequenceIsEnabledMessage);
                Person person2 = this.WakelockPlusApiCompanioncodec2;
                if (person2 != null) {
                    if (person2.ColorUtilsCompanion != null) {
                        Api23Impl.IsEnabledMessageCompanion(builderIsEnabledMessageCompanion, this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError(this.FlutterError.ICustomTabsCallback));
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        Api28Impl.hH_(builderIsEnabledMessageCompanion, Person.Api28Impl.ig_(this.WakelockPlusApiCompanioncodec2));
                    } else {
                        Api21Impl.ColorUtils(builderIsEnabledMessageCompanion, this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion);
                    }
                }
                Api21Impl.IsEnabledMessageCompanion(builderIsEnabledMessageCompanion, "call");
                return;
            }
            int i = this.ToggleMessageCompanion;
            if (i == 1) {
                callStyleHJ_ = Api31Impl.hJ_(Person.Api28Impl.ig_(this.WakelockPlusApiCompanioncodec2), this.WakelockPlusApi, this.WakelockPlusApiCompanion);
            } else if (i == 2) {
                callStyleHJ_ = Api31Impl.hK_(Person.Api28Impl.ig_(this.WakelockPlusApiCompanioncodec2), this.Messages_gKt);
            } else if (i == 3) {
                callStyleHJ_ = Api31Impl.hL_(Person.Api28Impl.ig_(this.WakelockPlusApiCompanioncodec2), this.Messages_gKt, this.WakelockPlusApiCompanion);
            } else {
                Log.isLoggable("NotifCompat", 3);
            }
            if (callStyleHJ_ != null) {
                callStyleHJ_.setBuilder(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion());
                Integer num = this.IsEnabledMessage;
                if (num != null) {
                    Api31Impl.hM_(callStyleHJ_, num.intValue());
                }
                Integer num2 = this.ToggleMessage;
                if (num2 != null) {
                    Api31Impl.hN_(callStyleHJ_, num2.intValue());
                }
                Api31Impl.hQ_(callStyleHJ_, this.WakelockPlusApiCodec);
                IconCompat iconCompat = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (iconCompat != null) {
                    Api31Impl.hP_(callStyleHJ_, iconCompat.FlutterError(this.FlutterError.ICustomTabsCallback));
                }
                Api31Impl.hO_(callStyleHJ_, this.ArtificialStackFrames);
            }
        }

        private String IsEnabledMessage() {
            int i = this.ToggleMessageCompanion;
            if (i == 1) {
                return this.FlutterError.ICustomTabsCallback.getResources().getString(R.string.ColorUtilsCompanion);
            }
            if (i == 2) {
                return this.FlutterError.ICustomTabsCallback.getResources().getString(R.string.ToggleMessageCompanion);
            }
            if (i != 3) {
                return null;
            }
            return this.FlutterError.ICustomTabsCallback.getResources().getString(R.string.WakelockPlusApiCompanion);
        }

        private Action ColorUtilsCompanion() {
            int i = R.drawable.WakelockPlusApiCompanion;
            int i2 = R.drawable.FlutterError;
            if (this.WakelockPlusApi == null) {
                return ColorUtilsCompanion(i2, R.string.FlutterError, this.ToggleMessage, R.color.ColorUtils, this.Messages_gKt);
            }
            return ColorUtilsCompanion(i2, R.string.IsEnabledMessage, this.ToggleMessage, R.color.ColorUtils, this.WakelockPlusApi);
        }

        private Action FlutterError() {
            int i;
            int i2 = R.drawable.ColorUtils;
            int i3 = R.drawable.ColorUtilsCompanion;
            int i4 = R.drawable.IsEnabledMessageCompanion;
            int i5 = R.drawable.IsEnabledMessage;
            if (this.WakelockPlusApiCompanion == null) {
                return null;
            }
            boolean z = this.ArtificialStackFrames;
            int i6 = !z ? i5 : i4;
            if (z) {
                i = R.string.IsEnabledMessageCompanion;
            } else {
                i = R.string.ColorUtils;
            }
            return ColorUtilsCompanion(i6, i, this.IsEnabledMessage, R.color.IsEnabledMessage, this.WakelockPlusApiCompanion);
        }

        private Action ColorUtilsCompanion(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(ContextCompat.getColor(this.FlutterError.ICustomTabsCallback, i3));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.FlutterError.ICustomTabsCallback.getResources().getString(i2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            Action actionIsEnabledMessage = new Action.Builder(IconCompat.IsEnabledMessage(this.FlutterError.ICustomTabsCallback, i), spannableStringBuilder, pendingIntent).IsEnabledMessage();
            actionIsEnabledMessage.FlutterError().putBoolean("key_action_priority", true);
            return actionIsEnabledMessage;
        }

        private boolean ColorUtils(Action action) {
            return action != null && action.FlutterError().getBoolean("key_action_priority");
        }

        public ArrayList<Action> ColorUtils() {
            Action actionColorUtilsCompanion = ColorUtilsCompanion();
            Action actionFlutterError = FlutterError();
            ArrayList<Action> arrayList = new ArrayList<>(3);
            arrayList.add(actionColorUtilsCompanion);
            ArrayList<Action> arrayList2 = this.FlutterError.ColorUtils;
            int i = 2;
            if (arrayList2 != null) {
                for (Action action : arrayList2) {
                    if (action.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                        arrayList.add(action);
                    } else if (!ColorUtils(action) && i > 1) {
                        arrayList.add(action);
                        i--;
                    }
                    if (actionFlutterError != null && i == 1) {
                        arrayList.add(actionFlutterError);
                        i--;
                    }
                }
            }
            if (actionFlutterError != null && i > 0) {
                arrayList.add(actionFlutterError);
            }
            return arrayList;
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class Api20Impl {
            private Api20Impl() {
            }
        }

        static class Api21Impl {
            private Api21Impl() {
            }

            static Notification.Builder ColorUtils(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        static class Api23Impl {
            static Parcelable IsEnabledMessageCompanion(Icon icon) {
                return icon;
            }

            private Api23Impl() {
            }

            static void IsEnabledMessageCompanion(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class Api24Impl {
            private Api24Impl() {
            }
        }

        static class Api28Impl {
            static Parcelable hI_(android.app.Person person) {
                return person;
            }

            private Api28Impl() {
            }

            static Notification.Builder hH_(Notification.Builder builder, android.app.Person person) {
                return builder.addPerson(person);
            }
        }

        static class Api31Impl {
            private Api31Impl() {
            }

            static Notification.CallStyle hJ_(android.app.Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle hK_(android.app.Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle hL_(android.app.Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle hO_(Notification.CallStyle callStyle, boolean z) {
                return callStyle.setIsVideo(z);
            }

            static Notification.CallStyle hP_(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle hQ_(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }

            static Notification.CallStyle hM_(Notification.CallStyle callStyle, int i) {
                return callStyle.setAnswerButtonColorHint(i);
            }

            static Notification.CallStyle hN_(Notification.CallStyle callStyle, int i) {
                return callStyle.setDeclineButtonColorHint(i);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class InboxStyle extends Style {
        private ArrayList<CharSequence> IsEnabledMessage = new ArrayList<>();

        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion()).setBigContentTitle(this.ColorUtils);
            if (this.IsEnabledMessageCompanion) {
                bigContentTitle.setSummaryText(this.ColorUtilsCompanion);
            }
            Iterator<CharSequence> it = this.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine(it.next());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class DecoratedCustomViewStyle extends Style {
        @Override // androidx.core.app.NotificationCompat.Style
        public void ColorUtils(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor.IsEnabledMessageCompanion().setStyle(Api24Impl.FlutterError());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews ColorUtilsCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT < 24 && this.FlutterError.IsEnabledMessageCompanion() != null) {
                return ColorUtils(this.FlutterError.IsEnabledMessageCompanion(), false);
            }
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews IsEnabledMessage(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsIsEnabledMessage = this.FlutterError.IsEnabledMessage();
            if (remoteViewsIsEnabledMessage == null) {
                remoteViewsIsEnabledMessage = this.FlutterError.IsEnabledMessageCompanion();
            }
            if (remoteViewsIsEnabledMessage == null) {
                return null;
            }
            return ColorUtils(remoteViewsIsEnabledMessage, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public RemoteViews IsEnabledMessageCompanion(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsWakelockPlusApi = this.FlutterError.WakelockPlusApi();
            RemoteViews remoteViewsIsEnabledMessageCompanion = remoteViewsWakelockPlusApi != null ? remoteViewsWakelockPlusApi : this.FlutterError.IsEnabledMessageCompanion();
            if (remoteViewsWakelockPlusApi == null) {
                return null;
            }
            return ColorUtils(remoteViewsIsEnabledMessageCompanion, true);
        }

        private RemoteViews ColorUtils(RemoteViews remoteViews, boolean z) {
            int iMin;
            int i = 0;
            RemoteViews remoteViewsFlutterError = FlutterError(true, R.layout.IsEnabledMessageCompanion, false);
            remoteViewsFlutterError.removeAllViews(R.id.IPostMessageService_Parcel);
            List<Action> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.ColorUtils);
            if (!z || listIsEnabledMessageCompanion == null || (iMin = Math.min(listIsEnabledMessageCompanion.size(), 3)) <= 0) {
                i = 8;
            } else {
                for (int i2 = 0; i2 < iMin; i2++) {
                    remoteViewsFlutterError.addView(R.id.IPostMessageService_Parcel, ColorUtils(listIsEnabledMessageCompanion.get(i2)));
                }
            }
            remoteViewsFlutterError.setViewVisibility(R.id.IPostMessageService_Parcel, i);
            remoteViewsFlutterError.setViewVisibility(R.id.IPostMessageService, i);
            ColorUtils(remoteViewsFlutterError, remoteViews);
            return remoteViewsFlutterError;
        }

        private static List<Action> IsEnabledMessageCompanion(List<Action> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Action action : list) {
                if (!action.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        private RemoteViews ColorUtils(Action action) {
            int i;
            boolean z = action.FlutterError == null;
            String packageName = this.FlutterError.ICustomTabsCallback.getPackageName();
            if (z) {
                i = R.layout.FlutterError;
            } else {
                i = R.layout.IsEnabledMessage;
            }
            RemoteViews remoteViews = new RemoteViews(packageName, i);
            IconCompat iconCompatIsEnabledMessageCompanion = action.IsEnabledMessageCompanion();
            if (iconCompatIsEnabledMessageCompanion != null) {
                remoteViews.setImageViewBitmap(R.id.ITrustedWebActivityCallbackDefault, IsEnabledMessageCompanion(iconCompatIsEnabledMessageCompanion, R.color.FlutterError));
            }
            remoteViews.setTextViewText(R.id.IPostMessageServiceStubProxy, action.IsEnabledMessageCompanion);
            if (!z) {
                remoteViews.setOnClickPendingIntent(R.id.IEngagementSignalsCallbackStub, action.FlutterError);
            }
            remoteViews.setContentDescription(R.id.IEngagementSignalsCallbackStub, action.IsEnabledMessageCompanion);
            return remoteViews;
        }

        static class Api24Impl {
            private Api24Impl() {
            }

            static Notification.Style FlutterError() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        protected String IsEnabledMessageCompanion() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }
    }

    public static class Action {
        private final int ArtificialStackFrames;
        final Bundle ColorUtils;

        @Deprecated
        public int ColorUtilsCompanion;
        public PendingIntent FlutterError;
        boolean IsEnabledMessage;
        public CharSequence IsEnabledMessageCompanion;
        private IconCompat Messages_gKt;
        private boolean ToggleMessage;
        private boolean ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final RemoteInput[] WakelockPlusApiCompanion;
        private final RemoteInput[] WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX INFO: loaded from: classes6.dex */
        public interface Extender {
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.ColorUtilsCompanion(null, "", i) : null, charSequence, pendingIntent);
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this.IsEnabledMessage = true;
            this.Messages_gKt = iconCompat;
            if (iconCompat != null && iconCompat.IsEnabledMessage() == 2) {
                this.ColorUtilsCompanion = iconCompat.ColorUtils();
            }
            this.IsEnabledMessageCompanion = Builder.IsEnabledMessage(charSequence);
            this.FlutterError = pendingIntent;
            this.ColorUtils = bundle == null ? new Bundle() : bundle;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = remoteInputArr;
            this.WakelockPlusApiCompanion = remoteInputArr2;
            this.ToggleMessageCompanion = z;
            this.ArtificialStackFrames = i;
            this.IsEnabledMessage = z2;
            this.WakelockPlusApi = z3;
            this.ToggleMessage = z4;
        }

        public IconCompat IsEnabledMessageCompanion() {
            int i;
            if (this.Messages_gKt == null && (i = this.ColorUtilsCompanion) != 0) {
                this.Messages_gKt = IconCompat.ColorUtilsCompanion(null, "", i);
            }
            return this.Messages_gKt;
        }

        public static final class Builder {
            private final IconCompat ColorUtils;
            private boolean ColorUtilsCompanion;
            private boolean FlutterError;
            private final PendingIntent IsEnabledMessage;
            private final Bundle IsEnabledMessageCompanion;
            private ArrayList<RemoteInput> Messages_gKt;
            private final CharSequence ToggleMessage;
            private int ToggleMessageCompanion;
            private boolean WakelockPlusApi;
            private boolean WakelockPlusApiCompanion;

            public Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z, int i, boolean z2, boolean z3, boolean z4) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApi = true;
                this.ColorUtils = iconCompat;
                this.ToggleMessage = Builder.IsEnabledMessage(charSequence);
                this.IsEnabledMessage = pendingIntent;
                this.IsEnabledMessageCompanion = bundle;
                this.Messages_gKt = remoteInputArr == null ? null : new ArrayList<>(Arrays.asList(remoteInputArr));
                this.ColorUtilsCompanion = z;
                this.ToggleMessageCompanion = i;
                this.WakelockPlusApi = z2;
                this.WakelockPlusApiCompanion = z3;
                this.FlutterError = z4;
            }

            private void ColorUtilsCompanion() {
                if (this.WakelockPlusApiCompanion && this.IsEnabledMessage == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public final Action IsEnabledMessage() {
                ColorUtilsCompanion();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<RemoteInput> arrayList3 = this.Messages_gKt;
                if (arrayList3 != null) {
                    for (RemoteInput remoteInput : arrayList3) {
                        if (!remoteInput.ColorUtils && ((remoteInput.IsEnabledMessageCompanion == null || remoteInput.IsEnabledMessageCompanion.length == 0) && remoteInput.ColorUtilsCompanion != null && !remoteInput.ColorUtilsCompanion.isEmpty())) {
                            arrayList.add(remoteInput);
                        } else {
                            arrayList2.add(remoteInput);
                        }
                    }
                }
                RemoteInput[] remoteInputArr = arrayList.isEmpty() ? null : (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]);
                return new Action(this.ColorUtils, this.ToggleMessage, this.IsEnabledMessage, this.IsEnabledMessageCompanion, arrayList2.isEmpty() ? null : (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]), remoteInputArr, this.ColorUtilsCompanion, this.ToggleMessageCompanion, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.FlutterError);
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api20Impl {
                private Api20Impl() {
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api23Impl {
                private Api23Impl() {
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api24Impl {
                private Api24Impl() {
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api28Impl {
                private Api28Impl() {
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api29Impl {
                private Api29Impl() {
                }
            }

            /* JADX INFO: loaded from: classes6.dex */
            static class Api31Impl {
                private Api31Impl() {
                }
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        public static final class WearableExtender implements Extender {
            private int ColorUtilsCompanion = 1;
            private CharSequence FlutterError;
            private CharSequence IsEnabledMessage;
            private CharSequence IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final WearableExtender clone() {
                WearableExtender wearableExtender = new WearableExtender();
                wearableExtender.ColorUtilsCompanion = this.ColorUtilsCompanion;
                wearableExtender.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
                wearableExtender.IsEnabledMessage = this.IsEnabledMessage;
                wearableExtender.FlutterError = this.FlutterError;
                return wearableExtender;
            }
        }

        public boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
            return this.WakelockPlusApi;
        }

        public boolean ToggleMessage() {
            return this.ToggleMessage;
        }

        public CharSequence ToggleMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public boolean WakelockPlusApi() {
            return this.IsEnabledMessage;
        }

        public int Messages_gKt() {
            return this.ArtificialStackFrames;
        }

        public RemoteInput[] WakelockPlusApiCompanion() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        @Deprecated
        public int ColorUtils() {
            return this.ColorUtilsCompanion;
        }

        public Bundle FlutterError() {
            return this.ColorUtils;
        }

        public boolean ColorUtilsCompanion() {
            return this.ToggleMessageCompanion;
        }

        public PendingIntent IsEnabledMessage() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class WearableExtender implements Extender {
        private String ColorUtils;
        private int ColorUtilsCompanion;
        private Bitmap IsEnabledMessage;
        private PendingIntent Messages_gKt;
        private int ToggleMessage;
        private String ToggleMessageCompanion;
        private int WakelockPlusApiCompanioncodec2;
        private ArrayList<Action> FlutterError = new ArrayList<>();
        private int WakelockPlusApiCodec = 1;
        private ArrayList<Notification> WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList<>();
        private int WakelockPlusApiCompanion = 8388613;
        private int IsEnabledMessageCompanion = -1;
        private int WakelockPlusApi = 0;
        private int ArtificialStackFrames = 80;

        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final WearableExtender clone() {
            WearableExtender wearableExtender = new WearableExtender();
            wearableExtender.FlutterError = new ArrayList<>(this.FlutterError);
            wearableExtender.WakelockPlusApiCodec = this.WakelockPlusApiCodec;
            wearableExtender.Messages_gKt = this.Messages_gKt;
            wearableExtender.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList<>(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            wearableExtender.IsEnabledMessage = this.IsEnabledMessage;
            wearableExtender.ColorUtilsCompanion = this.ColorUtilsCompanion;
            wearableExtender.WakelockPlusApiCompanion = this.WakelockPlusApiCompanion;
            wearableExtender.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
            wearableExtender.WakelockPlusApi = this.WakelockPlusApi;
            wearableExtender.ToggleMessage = this.ToggleMessage;
            wearableExtender.ArtificialStackFrames = this.ArtificialStackFrames;
            wearableExtender.WakelockPlusApiCompanioncodec2 = this.WakelockPlusApiCompanioncodec2;
            wearableExtender.ToggleMessageCompanion = this.ToggleMessageCompanion;
            wearableExtender.ColorUtils = this.ColorUtils;
            return wearableExtender;
        }

        static class Api20Impl {
            private Api20Impl() {
            }
        }

        static class Api23Impl {
            private Api23Impl() {
            }
        }

        static class Api24Impl {
            private Api24Impl() {
            }
        }

        static class Api31Impl {
            private Api31Impl() {
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CarExtender implements Extender {
        private int ColorUtils = 0;

        @Deprecated
        public static class UnreadConversation {

            public static class Builder {
            }
        }

        static class Api20Impl {
            private Api20Impl() {
            }
        }

        static class Api29Impl {
            private Api29Impl() {
            }
        }
    }

    public static final class BubbleMetadata {
        private int ColorUtils;
        private PendingIntent ColorUtilsCompanion;
        private IconCompat FlutterError;
        private int IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private PendingIntent ToggleMessageCompanion;
        private String WakelockPlusApi;

        public static Notification.BubbleMetadata hE_(BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                return Api30Impl.hG_(bubbleMetadata);
            }
            if (Build.VERSION.SDK_INT == 29) {
                return Api29Impl.hF_(bubbleMetadata);
            }
            return null;
        }

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {
            @Deprecated
            public Builder() {
            }
        }

        static class Api29Impl {
            private Api29Impl() {
            }

            static Notification.BubbleMetadata hF_(BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.WakelockPlusApi() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(bubbleMetadata.IsEnabledMessageCompanion().WakelockPlusApiCompanion()).setIntent(bubbleMetadata.WakelockPlusApi()).setDeleteIntent(bubbleMetadata.IsEnabledMessage()).setAutoExpandBubble(bubbleMetadata.ColorUtils()).setSuppressNotification(bubbleMetadata.ToggleMessageCompanion());
                if (bubbleMetadata.FlutterError() != 0) {
                    suppressNotification.setDesiredHeight(bubbleMetadata.FlutterError());
                }
                if (bubbleMetadata.ColorUtilsCompanion() != 0) {
                    suppressNotification.setDesiredHeightResId(bubbleMetadata.ColorUtilsCompanion());
                }
                return suppressNotification.build();
            }
        }

        static class Api30Impl {
            private Api30Impl() {
            }

            static Notification.BubbleMetadata hG_(BubbleMetadata bubbleMetadata) {
                Notification.BubbleMetadata.Builder builder;
                if (bubbleMetadata == null) {
                    return null;
                }
                if (bubbleMetadata.ToggleMessage() != null) {
                    builder = new Notification.BubbleMetadata.Builder(bubbleMetadata.ToggleMessage());
                } else {
                    builder = new Notification.BubbleMetadata.Builder(bubbleMetadata.WakelockPlusApi(), bubbleMetadata.IsEnabledMessageCompanion().WakelockPlusApiCompanion());
                }
                builder.setDeleteIntent(bubbleMetadata.IsEnabledMessage()).setAutoExpandBubble(bubbleMetadata.ColorUtils()).setSuppressNotification(bubbleMetadata.ToggleMessageCompanion());
                if (bubbleMetadata.FlutterError() != 0) {
                    builder.setDesiredHeight(bubbleMetadata.FlutterError());
                }
                if (bubbleMetadata.ColorUtilsCompanion() != 0) {
                    builder.setDesiredHeightResId(bubbleMetadata.ColorUtilsCompanion());
                }
                return builder.build();
            }
        }

        public final boolean ToggleMessageCompanion() {
            return (this.ColorUtils & 2) != 0;
        }

        public final String ToggleMessage() {
            return this.WakelockPlusApi;
        }

        public final PendingIntent WakelockPlusApi() {
            return this.ToggleMessageCompanion;
        }

        public final IconCompat IsEnabledMessageCompanion() {
            return this.FlutterError;
        }

        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final int FlutterError() {
            return this.IsEnabledMessage;
        }

        public final PendingIntent IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }

        public final boolean ColorUtils() {
            return (this.ColorUtils & 1) != 0;
        }
    }

    public static Bundle IsEnabledMessageCompanion(Notification notification) {
        return notification.extras;
    }

    public static Bitmap IsEnabledMessage(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ColorUtils);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ColorUtilsCompanion);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    @Deprecated
    public NotificationCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api20Impl {
        private Api20Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api23Impl {
        private Api23Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api24Impl {
        private Api24Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api26Impl {
        private Api26Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api28Impl {
        private Api28Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api29Impl {
        private Api29Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api31Impl {
        private Api31Impl() {
        }
    }
}
