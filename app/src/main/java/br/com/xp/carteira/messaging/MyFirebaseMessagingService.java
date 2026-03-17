package br.com.xp.carteira.messaging;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import br.com.rico.mobile.R;
import br.com.xp.carteira.CustomApplication;
import br.com.xp.carteira.splash.domain.SplashIteractor;
import br.com.xp.carteira.splash.presentation.SplashActivity;
import br.com.xp.notificationcenter.domain.model.NotInitializedException;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.messaging.MessagingService;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import dagger.android.AndroidInjection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ3\u0010\u0013\u001a\u00020\u00122\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u000f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000f\u0010\u0015J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\tR\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108"}, d2 = {"Lbr/com/xp/carteira/messaging/MyFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "", "onCreate", "Lcom/google/firebase/messaging/RemoteMessage;", "p0", "onMessageReceived", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "", "IsEnabledMessageCompanion", "(Lcom/google/firebase/messaging/RemoteMessage;)Ljava/lang/String;", "onNewToken", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "", "FlutterError", "(Ljava/util/HashMap;)Z", "()Z", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "getCustomerCache", "()Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "setCustomerCache", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "getRemoteConfig", "()Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "setRemoteConfig", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", MessagingConstants.ContentCard.UIKeys.ADOBE, "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "getAdobe", "()Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "setAdobe", "(Lbr/com/xpinc/mobile/commons/adobe/IAdobe;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public IAdobe adobe;

    @Inject
    public CustomerCache customerCache;

    @Inject
    public RemoteConfig remoteConfig;

    @Inject
    public IReporter reporter;

    @Inject
    public SharedPreferences sharedPreferences;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/carteira/messaging/MyFirebaseMessagingService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SharedPreferences getSharedPreferences() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return sharedPreferences;
    }

    public final CustomerCache getCustomerCache() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CustomerCache customerCache = this.customerCache;
        if (customerCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 103;
        int i6 = i5 % 128;
        IsEnabledMessageCompanion = i6;
        if (i5 % 2 == 0) {
            throw null;
        }
        int i7 = i6 + 87;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 39 / 0;
        }
        return customerCache;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 23 / 0;
            }
            return null;
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 23;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return iReporter;
    }

    public final RemoteConfig getRemoteConfig() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return remoteConfig;
        }
        throw null;
    }

    public final IAdobe getAdobe() {
        int i = 2 % 2;
        IAdobe iAdobe = this.adobe;
        if (iAdobe != null) {
            int i2 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return iAdobe;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AndroidInjection.IsEnabledMessage(this);
        super.onCreate();
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage p0) {
        PendingIntent broadcast;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getData().containsKey(SplashIteractor.KEY_CONST_CONFIG_STALE)) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
            Intrinsics.checkNotNull(defaultSharedPreferences);
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            editorEdit.putBoolean(SplashIteractor.KEY_CONST_CONFIG_STALE, true);
            editorEdit.apply();
            return;
        }
        Map<String, String> data = p0.getData();
        Intrinsics.checkNotNullExpressionValue(data, "");
        Pair[] pairArr = new Pair[6];
        String str = data.get("status");
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("status", str);
        String str2 = data.get("category");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("category", str2);
        String str3 = data.get("notificationId");
        Object obj = null;
        if (str3 == null) {
            int i2 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("notificationId", str3);
        String str4 = data.get("content");
        if (str4 == null) {
            int i3 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str4 = "";
        }
        pairArr[3] = TuplesKt.to("content", str4);
        String str5 = data.get("customerId");
        if (str5 == null) {
            int i5 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str5 = "";
        }
        pairArr[4] = TuplesKt.to("customerId", str5);
        String str6 = data.get("isTransactional");
        if (str6 == null) {
            int i7 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str6 = "";
        }
        pairArr[5] = TuplesKt.to("isTransactional", str6);
        HashMap mapHashMapOf = MapsKt.hashMapOf(pairArr);
        MyFirebaseMessagingService myFirebaseMessagingService = this;
        if (MessagingService.handleRemoteMessage(myFirebaseMessagingService, p0)) {
            return;
        }
        if (IsEnabledMessage() && FlutterError((HashMap<String, String>) mapHashMapOf)) {
            FlutterError(p0);
            getReporter().FlutterError("empty_notification_data", data.toString());
            getReporter().FlutterError(new Throwable("empty_push_notification"));
            int i9 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return;
        }
        if (getCustomerCache().ColorUtils() == null) {
            Intent intentPutExtra = new Intent(myFirebaseMessagingService, (Class<?>) SplashActivity.class).putExtra("bundle_notification_extra", mapHashMapOf);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            broadcast = PendingIntent.getActivity(myFirebaseMessagingService, 0, intentPutExtra, 201326592);
        } else {
            Intent intentAddFlags = new Intent(myFirebaseMessagingService, (Class<?>) NotificationClickReceiver.class).putExtra("bundle_notification_extra", mapHashMapOf).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "");
            broadcast = PendingIntent.getBroadcast(myFirebaseMessagingService, 0, intentAddFlags, 201326592);
        }
        CustomApplication.Companion companion = CustomApplication.INSTANCE;
        NotificationCompat.Builder builderColorUtils = new NotificationCompat.Builder(myFirebaseMessagingService, CustomApplication.Companion.FlutterError(data.get("category"))).ColorUtils(R.drawable.ic_notification);
        String title = p0.getData().get("title");
        if (title == null) {
            RemoteMessage.Notification notification = p0.getNotification();
            title = notification != null ? notification.getTitle() : null;
        }
        NotificationCompat.Builder builderColorUtilsCompanion = builderColorUtils.ColorUtils((CharSequence) title).FlutterError((CharSequence) IsEnabledMessageCompanion(p0)).FlutterError(true).ColorUtilsCompanion(new NotificationCompat.BigTextStyle());
        String str7 = p0.getData().get("thread");
        if (str7 == null) {
            int i11 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str7 = "";
        }
        NotificationCompat.Builder builderIsEnabledMessageCompanion = builderColorUtilsCompanion.IsEnabledMessageCompanion(str7).ColorUtilsCompanion(new NotificationCompat.BigTextStyle()).IsEnabledMessage(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{myFirebaseMessagingService, Integer.valueOf(R.color.black_xp)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()).IsEnabledMessageCompanion(-1);
        String str8 = p0.getData().get("priority");
        Notification notificationFlutterError = builderIsEnabledMessageCompanion.FlutterError(str8 != null ? Integer.parseInt(str8) : 1).ColorUtilsCompanion(broadcast).FlutterError();
        Intrinsics.checkNotNullExpressionValue(notificationFlutterError, "");
        NotificationManagerCompat.FlutterError(myFirebaseMessagingService).FlutterError(new Random().nextInt(), notificationFlutterError);
    }

    private static String IsEnabledMessageCompanion(RemoteMessage p0) {
        String body;
        int i = 2 % 2;
        String str = p0.getData().get("body");
        if (str != null) {
            return str;
        }
        RemoteMessage.Notification notification = p0.getNotification();
        if (notification != null) {
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                body = notification.getBody();
            } else {
                notification.getBody();
                throw null;
            }
        } else {
            body = null;
        }
        if (body != null) {
            return body;
        }
        String str2 = p0.getData().get("alert");
        if (str2 != null) {
            return str2;
        }
        int i3 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return "";
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String p0) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onNewToken(p0);
        IsEnabledMessage(p0);
        getAdobe().IsEnabledMessage(p0);
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(java.lang.String r9) throws br.com.xp.notificationcenter.domain.model.NotInitializedException {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.messaging.MyFirebaseMessagingService.IsEnabledMessage(java.lang.String):void");
    }

    private static final Unit IsEnabledMessage(MyFirebaseMessagingService myFirebaseMessagingService, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(myFirebaseMessagingService, "");
            Intrinsics.checkNotNullParameter(exc, "");
            myFirebaseMessagingService.getReporter().FlutterError(exc);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(myFirebaseMessagingService, "");
        Intrinsics.checkNotNullParameter(exc, "");
        myFirebaseMessagingService.getReporter().FlutterError(exc);
        int i3 = 3 / 0;
        return Unit.INSTANCE;
    }

    private static boolean FlutterError(HashMap<String, String> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        HashMap<String, String> map = p0;
        if (map.isEmpty()) {
            int i4 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            int i6 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 82 / 0;
                if (it.next().getValue().length() == 0) {
                    return true;
                }
            } else if (it.next().getValue().length() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e A[PHI: r1 r4
      0x004e: PHI (r1v6 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r1v4 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r1v15 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:8:0x003e, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r4v2 kotlin.reflect.KClass) = (r4v1 kotlin.reflect.KClass), (r4v7 kotlin.reflect.KClass) binds: [B:8:0x003e, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040 A[PHI: r1
      0x0040: PHI (r1v5 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r1v4 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r1v15 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:8:0x003e, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessage() {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.messaging.MyFirebaseMessagingService.IsEnabledMessage():boolean");
    }

    private final void FlutterError(RemoteMessage p0) {
        String clickAction;
        String sound;
        Uri link;
        Integer notificationPriority;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RemoteMessage.Notification notification = p0.getNotification();
        Pair[] pairArr = new Pair[18];
        pairArr[0] = TuplesKt.to("title", notification != null ? notification.getTitle() : null);
        pairArr[1] = TuplesKt.to("body", notification != null ? notification.getBody() : null);
        if (notification != null) {
            int i4 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                notification.getClickAction();
                throw null;
            }
            clickAction = notification.getClickAction();
        } else {
            clickAction = null;
        }
        pairArr[2] = TuplesKt.to("click_action", clickAction);
        pairArr[3] = TuplesKt.to("tag", notification != null ? notification.getTag() : null);
        pairArr[4] = TuplesKt.to(TtmlNode.ATTR_TTS_COLOR, notification != null ? notification.getColor() : null);
        pairArr[5] = TuplesKt.to("icon", notification != null ? notification.getIcon() : null);
        if (notification != null) {
            int i5 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                notification.getSound();
                throw null;
            }
            sound = notification.getSound();
        } else {
            sound = null;
        }
        pairArr[6] = TuplesKt.to("sound", sound);
        pairArr[7] = TuplesKt.to("channel_id", notification != null ? notification.getChannelId() : null);
        pairArr[8] = TuplesKt.to("image", notification != null ? notification.getImageUrl() : null);
        if (notification != null) {
            int i6 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            link = notification.getLink();
        } else {
            link = null;
        }
        pairArr[9] = TuplesKt.to(DynamicLink.Builder.KEY_LINK, String.valueOf(link));
        if (notification != null) {
            int i8 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            notificationPriority = notification.getNotificationPriority();
        } else {
            notificationPriority = null;
        }
        pairArr[10] = TuplesKt.to("priority", notificationPriority);
        pairArr[11] = TuplesKt.to("visibility", notification != null ? notification.getVisibility() : null);
        pairArr[12] = TuplesKt.to("light", notification != null ? notification.getLightSettings() : null);
        pairArr[13] = TuplesKt.to("ticker", notification != null ? notification.getTicker() : null);
        pairArr[14] = TuplesKt.to("local_only", notification != null ? Boolean.valueOf(notification.getLocalOnly()) : null);
        pairArr[15] = TuplesKt.to("default_sound", notification != null ? Boolean.valueOf(notification.getDefaultSound()) : null);
        pairArr[16] = TuplesKt.to("default_light_settings", notification != null ? Boolean.valueOf(notification.getDefaultLightSettings()) : null);
        pairArr[17] = TuplesKt.to("notification_count", notification != null ? notification.getNotificationCount() : null);
        for (Map.Entry entry : MapsKt.mapOf(pairArr).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            IReporter reporter = getReporter();
            StringBuilder sb = new StringBuilder("notification_info_");
            sb.append(str);
            reporter.FlutterError(sb.toString(), String.valueOf(value));
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void setSharedPreferences(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.sharedPreferences = sharedPreferences;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        int i5 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.remoteConfig = remoteConfig;
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCustomerCache(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.customerCache = customerCache;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAdobe(IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAdobe, "");
        this.adobe = iAdobe;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    static {
        int i = FlutterError + 83;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$4af0K15xBYBGDI25gjqrDAnZ_QQ(MyFirebaseMessagingService myFirebaseMessagingService, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(myFirebaseMessagingService, exc);
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
