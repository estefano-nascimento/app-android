package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate;
import br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegateImpl;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "()V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentActionsAnalyticsDelegateImpl implements PaymentActionsAnalyticsDelegate {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics ColorUtils;

    @Inject
    public PaymentActionsAnalyticsDelegateImpl(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = analytics;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final void ColorUtils(String str, String str2, String str3, String str4) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PaymentActionsAnalyticsDelegate.DefaultImpls.IsEnabledMessage(this, str, str2, str3, str4);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final void ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PaymentActionsAnalyticsDelegate.DefaultImpls.IsEnabledMessageCompanion(this, str, str2);
        int i4 = ColorUtils + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate, br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final String WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = PaymentActionsAnalyticsDelegate.DefaultImpls.ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0, "subhome conta digital");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0, "subhome conta digital");
            int i3 = 75 / 0;
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0, "hub pagamentos");
        int i4 = IsEnabledMessage + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseAnalytics.DefaultImpls.IsEnabledMessage(this, "subhome-conta-digital", "pagar-copiaecola");
        int i4 = ColorUtils + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            BaseAnalytics.DefaultImpls.IsEnabledMessage(this, "subhome-conta-digital", "pagar");
            int i3 = 94 / 0;
        } else {
            BaseAnalytics.DefaultImpls.IsEnabledMessage(this, "subhome-conta-digital", "pagar");
        }
        int i4 = ColorUtils + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final Analytics ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Analytics analytics = this.ColorUtils;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analytics;
        }
        throw null;
    }
}
