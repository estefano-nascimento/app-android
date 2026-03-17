package br.com.xp.signature.screen.data;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.utils.AnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/xp/signature/screen/data/ElectronicSignatureAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "p1", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/appcompat/app/AppCompatActivity;", "ColorUtilsCompanion", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureAnalytics {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String IsEnabledMessage;
    private final Analytics IsEnabledMessageCompanion;

    @Inject
    public ElectronicSignatureAnalytics(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.IsEnabledMessageCompanion = analytics;
        this.IsEnabledMessage = "assinatura eletronica";
    }

    public final void IsEnabledMessageCompanion(String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Analytics analytics = this.IsEnabledMessageCompanion;
        AnalyticsUtils analyticsUtils = AnalyticsUtils.INSTANCE;
        final String strColorUtils = analytics.ColorUtils(AnalyticsUtils.IsEnabledMessage(p0), "button", p1);
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xp.signature.screen.data.ElectronicSignatureAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = strColorUtils;
                if (i4 != 0) {
                    return ElectronicSignatureAnalytics.$r8$lambda$BtZaA6IxkBgbOAx8Wue_x53V2cI(str, p1, (SelectContentAnalyticsEventBuilder) obj);
                }
                ElectronicSignatureAnalytics.$r8$lambda$BtZaA6IxkBgbOAx8Wue_x53V2cI(str, p1, (SelectContentAnalyticsEventBuilder) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str);
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(final AppCompatActivity p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p1);
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xp.signature.screen.data.ElectronicSignatureAnalytics$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM438$r8$lambda$2pyMnto6GOulF4BvVu27lAH3EA = ElectronicSignatureAnalytics.m438$r8$lambda$2pyMnto6GOulF4BvVu27lAH3EA(this.ColorUtils, p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 69;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderM438$r8$lambda$2pyMnto6GOulF4BvVu27lAH3EA;
            }
        });
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(ElectronicSignatureAnalytics electronicSignatureAnalytics, AppCompatActivity appCompatActivity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignatureAnalytics, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage(electronicSignatureAnalytics.IsEnabledMessage);
        String simpleName = appCompatActivity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        screenViewAnalyticsEventBuilder.FlutterError(simpleName);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$BtZaA6IxkBgbOAx8Wue_x53V2cI(String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(str, str2, selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$2pyMnto6GO-ulF4BvVu27lAH3EA, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m438$r8$lambda$2pyMnto6GOulF4BvVu27lAH3EA(ElectronicSignatureAnalytics electronicSignatureAnalytics, AppCompatActivity appCompatActivity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(electronicSignatureAnalytics, appCompatActivity, screenViewAnalyticsEventBuilder);
        }
        ColorUtilsCompanion(electronicSignatureAnalytics, appCompatActivity, screenViewAnalyticsEventBuilder);
        throw null;
    }
}
