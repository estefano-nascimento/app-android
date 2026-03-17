package br.com.xp.carteira.splash.data;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.dynamiclinks.DynamicLink;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d"}, d2 = {"Lbr/com/xp/carteira/splash/data/SplashAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "analytics", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "", "screenName", "", "sendScreenName", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "category", "action", "label", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", DynamicLink.Builder.KEY_LINK, "sendUTMEvent", "(Ljava/lang/String;)V", "", "e", "sendCrashReport", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashAnalytics {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final IAnalytics analytics;
    private final IReporter reporter;

    @Inject
    public SplashAnalytics(IAnalytics iAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.analytics = iAnalytics;
        this.reporter = iReporter;
    }

    public final void sendScreenName(AppCompatActivity appCompatActivity, String screenName) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(screenName, "");
        this.analytics.IsEnabledMessage(appCompatActivity, screenName);
        int i4 = FlutterError + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void sendEvent(final String category, final String action, final String label) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(label, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.analytics, new Function1() { // from class: br.com.xp.carteira.splash.data.SplashAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParams$r8$lambda$qZkp0dp4yUawYTS5cgQpR3PFw3E = SplashAnalytics.$r8$lambda$qZkp0dp4yUawYTS5cgQpR3PFw3E(category, action, label, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = FlutterError + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParams$r8$lambda$qZkp0dp4yUawYTS5cgQpR3PFw3E;
            }
        });
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 83 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams sendEvent$lambda$0(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError(str2);
            analyticsParams.IsEnabledMessage(str3);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError(str2);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str3);
        int i3 = ColorUtilsCompanion + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    public final void sendEvent(final String category, final String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(action, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.analytics, new Function1() { // from class: br.com.xp.carteira.splash.data.SplashAnalytics$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String str = category;
                if (i4 == 0) {
                    return SplashAnalytics.m87$r8$lambda$3XnlQROidEMwsfo99kC7geDqOE(str, action, (AnalyticsImpl.AnalyticsParams) obj);
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsM87$r8$lambda$3XnlQROidEMwsfo99kC7geDqOE = SplashAnalytics.m87$r8$lambda$3XnlQROidEMwsfo99kC7geDqOE(str, action, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = 65 / 0;
                return analyticsParamsM87$r8$lambda$3XnlQROidEMwsfo99kC7geDqOE;
            }
        });
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams sendEvent$lambda$1(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError(str2);
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = analyticsParams.FlutterError(str2);
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsFlutterError;
    }

    public final void sendUTMEvent(String link) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(link, "");
            this.analytics.ColorUtils(link);
            throw null;
        }
        Intrinsics.checkNotNullParameter(link, "");
        this.analytics.ColorUtils(link);
        int i3 = ColorUtilsCompanion + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void sendCrashReport(Throwable e) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(e, "");
            this.reporter.FlutterError(e);
            throw null;
        }
        Intrinsics.checkNotNullParameter(e, "");
        this.reporter.FlutterError(e);
        int i3 = FlutterError + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams $r8$lambda$qZkp0dp4yUawYTS5cgQpR3PFw3E(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsSendEvent$lambda$0 = sendEvent$lambda$0(str, str2, str3, analyticsParams);
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsSendEvent$lambda$0;
    }

    /* JADX INFO: renamed from: $r8$lambda$3XnlQRO-idEMwsfo99kC7geDqOE, reason: not valid java name */
    public static /* synthetic */ AnalyticsImpl.AnalyticsParams m87$r8$lambda$3XnlQROidEMwsfo99kC7geDqOE(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsSendEvent$lambda$1 = sendEvent$lambda$1(str, str2, analyticsParams);
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsSendEvent$lambda$1;
    }
}
