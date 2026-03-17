package br.com.xp.signature.modal.data;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import com.dynatrace.android.agent.Global;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\fJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\n\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015"}, d2 = {"Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;)V", "Landroidx/appcompat/app/AppCompatActivity;", "", "IsEnabledMessage", "(Landroidx/appcompat/app/AppCompatActivity;)V", "()V", "", "ColorUtilsCompanion", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "FlutterError", "ColorUtils", "Ljava/lang/String;", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignatureAnalytics {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalyticsCache FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    @Inject
    public SignatureAnalytics(IAnalytics iAnalytics, IAnalyticsCache iAnalyticsCache) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iAnalyticsCache, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.FlutterError = iAnalyticsCache;
        this.IsEnabledMessageCompanion = "AssinaturaEletronica";
        this.ColorUtils = "esqueci_assinatura_eletronica";
        this.IsEnabledMessage = "assinatura_eletronica";
        this.WakelockPlusApi = "recuperar_assinatura";
    }

    public final void IsEnabledMessage(AppCompatActivity p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0, this.ColorUtils);
        int i4 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xp.signature.modal.data.SignatureAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsM432$r8$lambda$7qmjVQopU64aRW2ZlYPKseqfWw = SignatureAnalytics.m432$r8$lambda$7qmjVQopU64aRW2ZlYPKseqfWw(this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = FlutterError + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsM432$r8$lambda$7qmjVQopU64aRW2ZlYPKseqfWw;
            }
        });
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(SignatureAnalytics signatureAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(signatureAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(signatureAnalytics.IsEnabledMessage);
            return analyticsParams.FlutterError(signatureAnalytics.WakelockPlusApi);
        }
        Intrinsics.checkNotNullParameter(signatureAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(signatureAnalytics.IsEnabledMessage);
        analyticsParams.FlutterError(signatureAnalytics.WakelockPlusApi);
        throw null;
    }

    public final void ColorUtilsCompanion(AppCompatActivity p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtilsCompanion);
        sb.append(Global.UNDERSCORE);
        sb.append(p1);
        sb.append(Global.UNDERSCORE);
        sb.append(str);
        this.ColorUtilsCompanion.IsEnabledMessage(p0, sb.toString());
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$7qmjV-QopU64aRW2ZlYPKseqfWw, reason: not valid java name */
    public static /* synthetic */ AnalyticsImpl.AnalyticsParams m432$r8$lambda$7qmjVQopU64aRW2ZlYPKseqfWw(SignatureAnalytics signatureAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(signatureAnalytics, analyticsParams);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return analyticsParamsFlutterError;
    }
}
