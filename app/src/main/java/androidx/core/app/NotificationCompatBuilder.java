package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.collection.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {
    private final Notification.Builder ColorUtilsCompanion;
    private RemoteViews FlutterError;
    private RemoteViews IsEnabledMessage;
    private final NotificationCompat.Builder IsEnabledMessageCompanion;
    private RemoteViews ToggleMessage;
    private final Context ToggleMessageCompanion;
    private int WakelockPlusApiCompanion;
    private final List<Bundle> ColorUtils = new ArrayList();
    private final Bundle WakelockPlusApi = new Bundle();

    NotificationCompatBuilder(NotificationCompat.Builder builder) {
        List listIsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = builder;
        Context context = builder.ICustomTabsCallback;
        this.ToggleMessageCompanion = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.ColorUtilsCompanion = Api26Impl.FlutterError(builder.ICustomTabsCallback, builder.WakelockPlusApi);
        } else {
            this.ColorUtilsCompanion = new Notification.Builder(builder.ICustomTabsCallback);
        }
        Notification notification = builder.ICustomTabsServiceStubProxy;
        this.ColorUtilsCompanion.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, builder.ITrustedWebActivityService_Parcel).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.WakelockPlusApiCompanioncodec2).setContentText(builder.ArtificialStackFrames).setContentInfo(builder.WakelockPlusApiCodec).setContentIntent(builder.WakelockPlusApiCompanionExternalSyntheticLambda1).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(builder._BOUNDARY, (notification.flags & 128) != 0).setNumber(builder.IEngagementSignalsCallbackDefault).setProgress(builder.IPostMessageService_Parcel, builder.IEngagementSignalsCallback_Parcel, builder.IEngagementSignalsCallbackStub);
        Api23Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, builder.ICustomTabsService_Parcel == null ? null : builder.ICustomTabsService_Parcel.FlutterError(context));
        this.ColorUtilsCompanion.setSubText(builder.ITrustedWebActivityServiceStub).setUsesChronometer(builder.ITrustedWebActivityServiceStubProxy).setPriority(builder.IPostMessageServiceDefault);
        if (builder.ITrustedWebActivityService instanceof NotificationCompat.CallStyle) {
            Iterator<NotificationCompat.Action> it = ((NotificationCompat.CallStyle) builder.ITrustedWebActivityService).ColorUtils().iterator();
            while (it.hasNext()) {
                IsEnabledMessage(it.next());
            }
        } else {
            Iterator<NotificationCompat.Action> it2 = builder.ColorUtils.iterator();
            while (it2.hasNext()) {
                IsEnabledMessage(it2.next());
            }
        }
        if (builder._CREATION != null) {
            this.WakelockPlusApi.putAll(builder._CREATION);
        }
        this.FlutterError = builder.CoroutineDebuggingKt;
        this.IsEnabledMessage = builder.IsEnabledMessage;
        this.ColorUtilsCompanion.setShowWhen(builder.ITrustedWebActivityServiceDefault);
        Api20Impl.IsEnabledMessage(this.ColorUtilsCompanion, builder.IEngagementSignalsCallback);
        Api20Impl.IsEnabledMessage(this.ColorUtilsCompanion, builder.ICustomTabsServiceDefault);
        Api20Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, builder.ITrustedWebActivityCallback_Parcel);
        Api20Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.ICustomTabsCallback_Parcel);
        this.WakelockPlusApiCompanion = builder.ICustomTabsCallbackStubProxy;
        Api21Impl.IsEnabledMessage(this.ColorUtilsCompanion, builder.Messages_gKt);
        Api21Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.ToggleMessageCompanion);
        Api21Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, builder.INotificationSideChannel);
        Api21Impl.ColorUtils(this.ColorUtilsCompanion, builder.IPostMessageServiceStubProxy);
        Api21Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            listIsEnabledMessageCompanion = IsEnabledMessageCompanion(IsEnabledMessage(builder.IPostMessageService), builder.IEngagementSignalsCallbackStubProxy);
        } else {
            listIsEnabledMessageCompanion = builder.IEngagementSignalsCallbackStubProxy;
        }
        if (listIsEnabledMessageCompanion != null && !listIsEnabledMessageCompanion.isEmpty()) {
            Iterator it3 = listIsEnabledMessageCompanion.iterator();
            while (it3.hasNext()) {
                Api21Impl.ColorUtils(this.ColorUtilsCompanion, (String) it3.next());
            }
        }
        this.ToggleMessage = builder.ICustomTabsCallbackStub;
        if (builder.ICustomTabsService.size() > 0) {
            Bundle bundle = builder.ColorUtilsCompanion().getBundle("android.car.EXTENSIONS");
            bundle = bundle == null ? new Bundle() : bundle;
            Bundle bundle2 = new Bundle(bundle);
            Bundle bundle3 = new Bundle();
            for (int i = 0; i < builder.ICustomTabsService.size(); i++) {
                bundle3.putBundle(Integer.toString(i), NotificationCompatJellybean.FlutterError(builder.ICustomTabsService.get(i)));
            }
            bundle.putBundle("invisible_actions", bundle3);
            bundle2.putBundle("invisible_actions", bundle3);
            builder.ColorUtilsCompanion().putBundle("android.car.EXTENSIONS", bundle);
            this.WakelockPlusApi.putBundle("android.car.EXTENSIONS", bundle2);
        }
        if (builder.ITrustedWebActivityCallbackStub != null) {
            Api23Impl.ColorUtils(this.ColorUtilsCompanion, builder.ITrustedWebActivityCallbackStub);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.ColorUtilsCompanion.setExtras(builder._CREATION);
            Api24Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.ITrustedWebActivityCallbackDefault);
            if (builder.CoroutineDebuggingKt != null) {
                Api24Impl.ColorUtils(this.ColorUtilsCompanion, builder.CoroutineDebuggingKt);
            }
            if (builder.IsEnabledMessage != null) {
                Api24Impl.FlutterError(this.ColorUtilsCompanion, builder.IsEnabledMessage);
            }
            if (builder.ICustomTabsCallbackStub != null) {
                Api24Impl.IsEnabledMessage(this.ColorUtilsCompanion, builder.ICustomTabsCallbackStub);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.FlutterError(this.ColorUtilsCompanion, builder.FlutterError);
            Api26Impl.FlutterError(this.ColorUtilsCompanion, builder.ITrustedWebActivityCallback);
            Api26Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.IPostMessageServiceStub);
            Api26Impl.FlutterError(this.ColorUtilsCompanion, builder.INotificationSideChannelDefault);
            Api26Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, builder.ICustomTabsCallbackStubProxy);
            if (builder.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                Api26Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.ToggleMessage);
            }
            if (!TextUtils.isEmpty(builder.WakelockPlusApi)) {
                this.ColorUtilsCompanion.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Iterator<Person> it4 = builder.IPostMessageService.iterator();
            while (it4.hasNext()) {
                Api28Impl.ic_(this.ColorUtilsCompanion, Person.Api28Impl.ig_(it4.next()));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, builder.IsEnabledMessageCompanion);
            Api29Impl.id_(this.ColorUtilsCompanion, NotificationCompat.BubbleMetadata.hE_(builder.ColorUtilsCompanion));
            if (builder.ICustomTabsServiceStub != null) {
                Api29Impl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, builder.ICustomTabsServiceStub.ih_());
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && builder.ICustomTabsCallbackDefault != 0) {
            Api31Impl.ColorUtils(this.ColorUtilsCompanion, builder.ICustomTabsCallbackDefault);
        }
        if (builder.ITrustedWebActivityCallbackStubProxy) {
            if (this.IsEnabledMessageCompanion.ICustomTabsCallback_Parcel) {
                this.WakelockPlusApiCompanion = 2;
            } else {
                this.WakelockPlusApiCompanion = 1;
            }
            this.ColorUtilsCompanion.setVibrate(null);
            this.ColorUtilsCompanion.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.ColorUtilsCompanion.setDefaults(notification.defaults);
            if (Build.VERSION.SDK_INT >= 26) {
                if (TextUtils.isEmpty(this.IsEnabledMessageCompanion.ICustomTabsServiceDefault)) {
                    Api20Impl.IsEnabledMessage(this.ColorUtilsCompanion, "silent");
                }
                Api26Impl.ColorUtilsCompanion(this.ColorUtilsCompanion, this.WakelockPlusApiCompanion);
            }
        }
    }

    private static List<String> IsEnabledMessageCompanion(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        ArraySet arraySet = new ArraySet(list.size() + list2.size());
        arraySet.addAll(list);
        arraySet.addAll(list2);
        return new ArrayList(arraySet);
    }

    private static List<String> IsEnabledMessage(List<Person> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Person person : list) {
            String string = person.WakelockPlusApiCompanion;
            if (string == null) {
                if (person.FlutterError != null) {
                    StringBuilder sb = new StringBuilder("name:");
                    sb.append((Object) person.FlutterError);
                    string = sb.toString();
                } else {
                    string = "";
                }
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    public Notification FlutterError() {
        Bundle bundleIsEnabledMessageCompanion;
        RemoteViews remoteViewsIsEnabledMessageCompanion;
        RemoteViews remoteViewsIsEnabledMessage;
        NotificationCompat.Style style = this.IsEnabledMessageCompanion.ITrustedWebActivityService;
        if (style != null) {
            style.ColorUtils(this);
        }
        RemoteViews remoteViewsColorUtilsCompanion = style != null ? style.ColorUtilsCompanion(this) : null;
        Notification notificationColorUtils = ColorUtils();
        if (remoteViewsColorUtilsCompanion != null) {
            notificationColorUtils.contentView = remoteViewsColorUtilsCompanion;
        } else if (this.IsEnabledMessageCompanion.CoroutineDebuggingKt != null) {
            notificationColorUtils.contentView = this.IsEnabledMessageCompanion.CoroutineDebuggingKt;
        }
        if (style != null && (remoteViewsIsEnabledMessage = style.IsEnabledMessage(this)) != null) {
            notificationColorUtils.bigContentView = remoteViewsIsEnabledMessage;
        }
        if (style != null && (remoteViewsIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.ITrustedWebActivityService.IsEnabledMessageCompanion(this)) != null) {
            notificationColorUtils.headsUpContentView = remoteViewsIsEnabledMessageCompanion;
        }
        if (style != null && (bundleIsEnabledMessageCompanion = NotificationCompat.IsEnabledMessageCompanion(notificationColorUtils)) != null) {
            style.FlutterError(bundleIsEnabledMessageCompanion);
        }
        return notificationColorUtils;
    }

    private void IsEnabledMessage(NotificationCompat.Action action) {
        Bundle bundle;
        IconCompat iconCompatIsEnabledMessageCompanion = action.IsEnabledMessageCompanion();
        Notification.Action.Builder builderIsEnabledMessageCompanion = Api23Impl.IsEnabledMessageCompanion(iconCompatIsEnabledMessageCompanion != null ? iconCompatIsEnabledMessageCompanion.WakelockPlusApiCompanion() : null, action.ToggleMessageCompanion(), action.IsEnabledMessage());
        if (action.WakelockPlusApiCompanion() != null) {
            for (android.app.RemoteInput remoteInput : RemoteInput.IsEnabledMessageCompanion(action.WakelockPlusApiCompanion())) {
                Api20Impl.ColorUtilsCompanion(builderIsEnabledMessageCompanion, remoteInput);
            }
        }
        if (action.FlutterError() != null) {
            bundle = new Bundle(action.FlutterError());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.ColorUtilsCompanion());
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.IsEnabledMessageCompanion(builderIsEnabledMessageCompanion, action.ColorUtilsCompanion());
        }
        bundle.putInt("android.support.action.semanticAction", action.Messages_gKt());
        if (Build.VERSION.SDK_INT >= 28) {
            Api28Impl.ColorUtilsCompanion(builderIsEnabledMessageCompanion, action.Messages_gKt());
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.ColorUtilsCompanion(builderIsEnabledMessageCompanion, action.WakelockPlusApiCompanionExternalSyntheticLambda0());
        }
        if (Build.VERSION.SDK_INT >= 31) {
            Api31Impl.IsEnabledMessageCompanion(builderIsEnabledMessageCompanion, action.ToggleMessage());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.WakelockPlusApi());
        Api20Impl.IsEnabledMessage(builderIsEnabledMessageCompanion, bundle);
        Api20Impl.FlutterError(this.ColorUtilsCompanion, Api20Impl.FlutterError(builderIsEnabledMessageCompanion));
    }

    protected Notification ColorUtils() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.ColorUtilsCompanion.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification notificationBuild = this.ColorUtilsCompanion.build();
            if (this.WakelockPlusApiCompanion != 0) {
                if (Api20Impl.IsEnabledMessageCompanion(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.WakelockPlusApiCompanion == 2) {
                    FlutterError(notificationBuild);
                }
                if (Api20Impl.IsEnabledMessageCompanion(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.WakelockPlusApiCompanion == 1) {
                    FlutterError(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.ColorUtilsCompanion.setExtras(this.WakelockPlusApi);
        Notification notificationBuild2 = this.ColorUtilsCompanion.build();
        RemoteViews remoteViews = this.FlutterError;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.IsEnabledMessage;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.ToggleMessage;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.WakelockPlusApiCompanion != 0) {
            if (Api20Impl.IsEnabledMessageCompanion(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && this.WakelockPlusApiCompanion == 2) {
                FlutterError(notificationBuild2);
            }
            if (Api20Impl.IsEnabledMessageCompanion(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && this.WakelockPlusApiCompanion == 1) {
                FlutterError(notificationBuild2);
            }
        }
        return notificationBuild2;
    }

    private void FlutterError(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }

    static class Api20Impl {
        private Api20Impl() {
        }

        static Notification.Action.Builder ColorUtilsCompanion(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action.Builder IsEnabledMessage(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Builder FlutterError(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action FlutterError(Notification.Action.Builder builder) {
            return builder.build();
        }

        static String IsEnabledMessageCompanion(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder IsEnabledMessage(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, boolean z) {
            return builder.setGroupSummary(z);
        }

        static Notification.Builder IsEnabledMessage(Notification.Builder builder, boolean z) {
            return builder.setLocalOnly(z);
        }

        static Notification.Builder ColorUtilsCompanion(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static Notification.Builder ColorUtils(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder IsEnabledMessage(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, int i) {
            return builder.setColor(i);
        }

        static Notification.Builder ColorUtilsCompanion(Notification.Builder builder, int i) {
            return builder.setVisibility(i);
        }

        static Notification.Builder ColorUtils(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static Notification.Action.Builder IsEnabledMessageCompanion(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder ColorUtils(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }

        static Notification.Builder ColorUtilsCompanion(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static Notification.Action.Builder IsEnabledMessageCompanion(Notification.Action.Builder builder, boolean z) {
            return builder.setAllowGeneratedReplies(z);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }

        static Notification.Builder ColorUtils(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder FlutterError(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder IsEnabledMessage(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static Notification.Builder FlutterError(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder ColorUtilsCompanion(Notification.Builder builder, int i) {
            return builder.setGroupAlertBehavior(i);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, boolean z) {
            return builder.setColorized(z);
        }

        static Notification.Builder FlutterError(Notification.Builder builder, int i) {
            return builder.setBadgeIconType(i);
        }

        static Notification.Builder FlutterError(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder FlutterError(Notification.Builder builder, long j) {
            return builder.setTimeoutAfter(j);
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static Notification.Action.Builder ColorUtilsCompanion(Notification.Action.Builder builder, int i) {
            return builder.setSemanticAction(i);
        }

        static Notification.Builder ic_(Notification.Builder builder, android.app.Person person) {
            return builder.addPerson(person);
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static Notification.Action.Builder ColorUtilsCompanion(Notification.Action.Builder builder, boolean z) {
            return builder.setContextual(z);
        }

        static Notification.Builder IsEnabledMessageCompanion(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }

        static Notification.Builder id_(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Builder ColorUtilsCompanion(Notification.Builder builder, boolean z) {
            return builder.setAllowSystemGeneratedContextualActions(z);
        }
    }

    static class Api31Impl {
        private Api31Impl() {
        }

        static Notification.Action.Builder IsEnabledMessageCompanion(Notification.Action.Builder builder, boolean z) {
            return builder.setAuthenticationRequired(z);
        }

        static Notification.Builder ColorUtils(Notification.Builder builder, int i) {
            return builder.setForegroundServiceBehavior(i);
        }
    }

    Context IsEnabledMessage() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    public Notification.Builder IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
