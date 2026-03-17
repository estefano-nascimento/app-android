package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction;
import br.com.xpinc.financecomponenents.patterns.AssistanceAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0006H&J\b\u0010\u0017\u001a\u00020\u0006H&J\b\u0010\u0018\u001a\u00020\u0006H&J\b\u0010\u0019\u001a\u00020\u0006H&J\b\u0010\u001a\u001a\u00020\u0006H&J\b\u0010\u001b\u001a\u00020\u0006H&J\b\u0010\u001c\u001a\u00020\u0006H&J\t\u0010\u001d\u001a\u00020\u0006H\u0096\u0001J\u0011\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0096\u0001J\u0019\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0096\u0001J\t\u0010$\u001a\u00020\u0006H\u0096\u0001J\u0011\u0010%\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0096\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0096\u0001J)\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020 2\u0006\u0010'\u001a\u00020 2\u0006\u0010\b\u001a\u00020 2\u0006\u0010(\u001a\u00020 H\u0096\u0001R\t\u0010)\u001a\u00020*X\u0096\u0005R\t\u0010+\u001a\u00020 X\u0096\u0005¨\u0006,"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "delegate", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;)V", "sendScreenView", "", "logInteractionOnBank", "action", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "logInteractionOnSettings", "logInteractionOnTransaction", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "logInteractionOnAssistance", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "logInteractionOnService", "serviceNavigation", "Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "logInteractionOnShortcut", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "logInteractionOnDisclaimer", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "logInteractionOnInvestmentWidget", "logInteractionOnDigitalAccountWidget", "logInteractionOnEyeToggle", "logInteractionOnStatementItemFromLastTransactions", "logInsuranceAccountAndCardBanner", "logInteractionOnDigitalAccountDepositButton", "logInteractionOnActivateOverdraftButton", "sendClipboardAction", "sendClipboardScreenView", InternalConst.EXTRA_CLASS_NAME, "", "sendErrorEvent", "screenViewTag", "errorType", "sendHubAction", "sendHubScreenView", "sendSelectContent", "itemLabel", "contentType", "analytics", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "flow", "digitalaccount_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class IDigitalAccountHomeAnalytics implements PaymentActionsAnalyticsDelegate {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ PaymentActionsAnalyticsDelegate ColorUtils;

    public abstract void ColorUtils();

    public abstract void ColorUtils(AssistanceAction assistanceAction);

    public abstract void ColorUtilsCompanion();

    public abstract void FlutterError();

    public abstract void FlutterError(ServiceNavigationAction serviceNavigationAction);

    public abstract void FlutterError(TransactionItemAction transactionItemAction);

    public abstract void IsEnabledMessage();

    public abstract void IsEnabledMessage(DigitalAccountHomeAction.OnShortcut onShortcut);

    public abstract void IsEnabledMessage(OnBankCardAction onBankCardAction);

    public abstract void IsEnabledMessageCompanion();

    public abstract void IsEnabledMessageCompanion(DigitalAccountHomeAction.OnDisclaimer onDisclaimer);

    public abstract void Messages_gKt();

    public abstract void ToggleMessage();

    public abstract void WakelockPlusApi();

    public abstract void WakelockPlusApiCompanion();

    public IDigitalAccountHomeAnalytics(PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate) {
        Intrinsics.checkNotNullParameter(paymentActionsAnalyticsDelegate, "");
        this.ColorUtils = paymentActionsAnalyticsDelegate;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final void ColorUtils(String str, String str2, String str3, String str4) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ColorUtils.ColorUtils(str, str2, str3, str4);
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final void ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (i3 == 0) {
            this.ColorUtils.ColorUtilsCompanion(str, str2);
            throw null;
        }
        this.ColorUtils.ColorUtilsCompanion(str, str2);
        int i4 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate = this.ColorUtils;
        if (i3 != 0) {
            paymentActionsAnalyticsDelegate.IsEnabledMessageCompanion(str);
            return;
        }
        paymentActionsAnalyticsDelegate.IsEnabledMessageCompanion(str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils.ColorUtils(str);
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate
    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.WakelockPlusApiCompanioncodec2();
            int i3 = 43 / 0;
        } else {
            this.ColorUtils.WakelockPlusApiCompanioncodec2();
        }
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate, br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final String WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCodec = this.ColorUtils.WakelockPlusApiCodec();
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strWakelockPlusApiCodec;
    }

    @Override // br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics
    public final Analytics ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate = this.ColorUtils;
        if (i3 != 0) {
            return paymentActionsAnalyticsDelegate.ToggleMessageCompanion();
        }
        paymentActionsAnalyticsDelegate.ToggleMessageCompanion();
        throw null;
    }
}
