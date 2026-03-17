package br.com.xp.push.router;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.push.approvals.presentation.ApprovalsActivity;
import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import br.com.xp.push.router.FlutterPushActivity;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.summary.domain.mapper.PushNotificationMapperKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016"}, d2 = {"Lbr/com/xp/push/router/NotificationRouter;", "Lbr/com/xp/push/router/INotificationRouter;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "Landroid/content/Context;", "", "p2", "", "ColorUtilsCompanion", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/content/Intent;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;Landroid/content/Context;)Landroid/content/Intent;", "ColorUtils", "()Landroid/content/Intent;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationRouter implements INotificationRouter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public NotificationRouter(IReporter iReporter, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = iReporter;
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/router/NotificationRouter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.push.router.INotificationRouter
    public final void ColorUtilsCompanion(XPNotification p0, Context p1, Integer p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ToggleMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                IsEnabledMessage(p0, p1);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentIsEnabledMessage = IsEnabledMessage(p0, p1);
            if (p2 != null) {
                int i3 = ToggleMessageCompanion + 63;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 != 0) {
                    Integer num = p2;
                    throw null;
                }
                Integer num2 = p2;
                if (intentIsEnabledMessage != null) {
                    int i5 = i4 + 93;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    intentIsEnabledMessage.setFlags(p2.intValue());
                }
            }
            if (intentIsEnabledMessage != null) {
                this.IsEnabledMessageCompanion.ColorUtils(p0.getContent().getUrl());
                try {
                    DeeplinkExtensionsKt.IsEnabledMessage(intentIsEnabledMessage, p1);
                } catch (ActivityNotFoundException e) {
                    this.FlutterError.FlutterError(e);
                }
            }
        } catch (Exception e2) {
            this.FlutterError.FlutterError("NotificationRouter error", String.valueOf(e2.getMessage()));
        }
    }

    private Intent IsEnabledMessage(XPNotification p0, Context p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        switch (p0.getCategory()) {
            case 0:
                ApprovalsActivity.Companion companion = ApprovalsActivity.INSTANCE;
                return ApprovalsActivity.Companion.IsEnabledMessage(p1);
            case 1:
            case 2:
            case 4:
            case 5:
                PendingItemsViewActivity.Companion companion2 = PendingItemsViewActivity.INSTANCE;
                return PendingItemsViewActivity.Companion.ColorUtilsCompanion(p1, CollectionsKt.arrayListOf(PushNotificationMapperKt.FlutterError(p0)));
            case 3:
                if (!Intrinsics.areEqual(p0.getContent().getDocumentType(), "deeplink")) {
                    if (KotlinExtensionsKt.ColorUtilsCompanion(p0.getContent().getDocumentType())) {
                        return ColorUtils();
                    }
                    int i2 = FlutterError + 1;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    FlutterPushActivity.Companion companion3 = FlutterPushActivity.INSTANCE;
                    return FlutterPushActivity.Companion.IsEnabledMessageCompanion(p1, p0.getContent().getUrl());
                }
                int i4 = ToggleMessageCompanion + 43;
                FlutterError = i4 % 128;
                try {
                    if (i4 % 2 != 0) {
                        Intrinsics.areEqual(p0.getContent().getUrl(), "/flutter/investments/advisor_choice");
                        throw null;
                    }
                    String url = p0.getContent().getUrl();
                    if (Intrinsics.areEqual(url, "/flutter/investments/advisor_choice")) {
                        FlutterPushActivity.Companion companion4 = FlutterPushActivity.INSTANCE;
                        Intent intentIsEnabledMessageCompanion = FlutterPushActivity.Companion.IsEnabledMessageCompanion(p1, "/flutter/investments/advisor_choice");
                        int i5 = ToggleMessageCompanion + 97;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        return intentIsEnabledMessageCompanion;
                    }
                    if (!Intrinsics.areEqual(url, "")) {
                        return new Intent("android.intent.action.VIEW", Uri.parse(p0.getContent().getUrl()));
                    }
                    int i7 = FlutterError + 91;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return ColorUtils();
                } catch (Exception e) {
                    this.FlutterError.FlutterError("NotificationRouter error", String.valueOf(e.getMessage()));
                    return ColorUtils();
                }
            case 6:
                ShoppingCartActivity.Companion companion5 = ShoppingCartActivity.INSTANCE;
                return ShoppingCartActivity.Companion.ColorUtilsCompanion(p1, PushNotificationMapperKt.FlutterError(p0));
            case 7:
                Uri uri = Uri.parse(p0.getContent().getUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "");
                return DeeplinkExtensionsKt.ColorUtils(uri);
            default:
                return ColorUtils();
        }
    }

    private static Intent ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Uri uri = Uri.parse("appxpinvestimentos://flutter/global_experience/inbox");
            Intrinsics.checkNotNullExpressionValue(uri, "");
            return DeeplinkExtensionsKt.ColorUtils(uri);
        }
        Uri uri2 = Uri.parse("appxpinvestimentos://flutter/global_experience/inbox");
        Intrinsics.checkNotNullExpressionValue(uri2, "");
        DeeplinkExtensionsKt.ColorUtils(uri2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
