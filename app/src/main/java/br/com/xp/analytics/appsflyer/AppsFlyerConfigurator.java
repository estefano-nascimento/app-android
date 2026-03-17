package br.com.xp.analytics.appsflyer;

import android.app.Application;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u000f2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u000f2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010 \u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&"}, d2 = {"Lbr/com/xp/analytics/appsflyer/AppsFlyerConfigurator;", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerConfigurator;", "Lcom/appsflyer/AppsFlyerConversionListener;", "Landroid/app/Application;", "p0", "Lcom/appsflyer/AppsFlyerLib;", "p1", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerAnalytics;", "p2", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "p3", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p4", "<init>", "(Landroid/app/Application;Lcom/appsflyer/AppsFlyerLib;Lbr/com/xp/analytics/appsflyer/IAppsFlyerAnalytics;Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "FlutterError", "()V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "", "onAppOpenAttribution", "(Ljava/util/Map;)V", "", "onConversionDataSuccess", "onConversionDataFail", "(Ljava/lang/String;)V", "onAttributionFailure", "Landroid/app/Application;", "ColorUtilsCompanion", "Lcom/appsflyer/AppsFlyerLib;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xp/analytics/appsflyer/IAppsFlyerAnalytics;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Ljava/lang/String;", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppsFlyerConfigurator implements IAppsFlyerConfigurator, AppsFlyerConversionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAppsFlyerAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AppsFlyerLib IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Application FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IDeeplinkCache ColorUtilsCompanion;

    @Inject
    public AppsFlyerConfigurator(Application application, AppsFlyerLib appsFlyerLib, IAppsFlyerAnalytics iAppsFlyerAnalytics, IDeeplinkCache iDeeplinkCache, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(appsFlyerLib, "");
        Intrinsics.checkNotNullParameter(iAppsFlyerAnalytics, "");
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = application;
        this.IsEnabledMessage = appsFlyerLib;
        this.IsEnabledMessageCompanion = iAppsFlyerAnalytics;
        this.ColorUtilsCompanion = iDeeplinkCache;
        this.ColorUtils = customerCache;
        this.ToggleMessageCompanion = "";
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/analytics/appsflyer/AppsFlyerConfigurator$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.analytics.appsflyer.IAppsFlyerConfigurator
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessage.setLogLevel(AFLogger.LogLevel.NONE);
        this.IsEnabledMessage.setHost("", "af-sdk.net");
        this.IsEnabledMessage.init("ffYiimXyZkdYhhm6riwMrE", this, this.FlutterError);
        this.IsEnabledMessage.start(this.FlutterError);
        this.IsEnabledMessageCompanion.ColorUtils(IsEnabledMessageCompanion());
        this.IsEnabledMessage.subscribeForDeepLink(new DeepLinkListener() { // from class: br.com.xp.analytics.appsflyer.AppsFlyerConfigurator$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.appsflyer.deeplink.DeepLinkListener
            public final void onDeepLinking(DeepLinkResult deepLinkResult) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AppsFlyerConfigurator.m69$r8$lambda$gKiqwgx5ep6wLl3gffIt3OGs0(this.ColorUtilsCompanion, deepLinkResult);
                int i5 = FlutterError + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ToggleMessageCompanion + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(AppsFlyerConfigurator appsFlyerConfigurator, DeepLinkResult deepLinkResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appsFlyerConfigurator, "");
        Intrinsics.checkNotNullParameter(deepLinkResult, "");
        if (deepLinkResult.getStatus() == DeepLinkResult.Status.FOUND) {
            int i4 = ToggleMessageCompanion + 19;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 10 / 0;
                if (!KotlinExtensionsKt.ColorUtilsCompanion(deepLinkResult.getDeepLink().getDeepLinkValue())) {
                    return;
                }
            } else if (!KotlinExtensionsKt.ColorUtilsCompanion(deepLinkResult.getDeepLink().getDeepLinkValue())) {
                return;
            }
            int i6 = Messages_gKt + 27;
            ToggleMessageCompanion = i6 % 128;
            Object obj = null;
            if (i6 % 2 != 0) {
                deepLinkResult.getDeepLink().getDeepLinkValue();
                throw null;
            }
            String deepLinkValue = deepLinkResult.getDeepLink().getDeepLinkValue();
            String str = deepLinkValue != null ? deepLinkValue : "";
            if (appsFlyerConfigurator.ColorUtils.WakelockPlusApiCompanion()) {
                return;
            }
            int i7 = ToggleMessageCompanion + 29;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            appsFlyerConfigurator.ColorUtilsCompanion.ColorUtils(str);
            if (i8 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String appsFlyerUID = this.IsEnabledMessage.getAppsFlyerUID(this.FlutterError);
        if (appsFlyerUID != null) {
            return appsFlyerUID;
        }
        int i4 = Messages_gKt + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return "";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0025  */
    @Override // com.appsflyer.AppsFlyerConversionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onConversionDataSuccess(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.analytics.appsflyer.AppsFlyerConfigurator.ToggleMessageCompanion
            int r2 = r1 + 17
            int r3 = r2 % 128
            br.com.xp.analytics.appsflyer.AppsFlyerConfigurator.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L15
            r2 = 13
            int r2 = r2 / 0
            if (r5 == 0) goto L25
            goto L17
        L15:
            if (r5 == 0) goto L25
        L17:
            int r3 = r3 + 27
            int r1 = r3 % 128
            br.com.xp.analytics.appsflyer.AppsFlyerConfigurator.ToggleMessageCompanion = r1
            int r3 = r3 % r0
            java.lang.String r0 = "campaign"
            java.lang.Object r5 = r5.get(r0)
            goto L2d
        L25:
            int r1 = r1 + 33
            int r5 = r1 % 128
            br.com.xp.analytics.appsflyer.AppsFlyerConfigurator.Messages_gKt = r5
            int r1 = r1 % r0
            r5 = 0
        L2d:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r4.ToggleMessageCompanion = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.analytics.appsflyer.AppsFlyerConfigurator.onConversionDataSuccess(java.util.Map):void");
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onConversionDataFail(String p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(new AppsFlyerException(String.valueOf(p0)));
        int i2 = Messages_gKt + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAttributionFailure(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(new AppsFlyerException(p0));
        int i2 = Messages_gKt + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAppOpenAttribution(Map<String, String> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            throw null;
        }
    }

    static {
        int i = WakelockPlusApi + 121;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$gKiqwgx5e-p6wLl3gffIt3-OGs0 */
    public static /* synthetic */ void m69$r8$lambda$gKiqwgx5ep6wLl3gffIt3OGs0(AppsFlyerConfigurator appsFlyerConfigurator, DeepLinkResult deepLinkResult) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(appsFlyerConfigurator, deepLinkResult);
        int i4 = ToggleMessageCompanion + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
