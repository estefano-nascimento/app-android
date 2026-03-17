package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction;
import br.com.xpinc.financecomponenents.patterns.AssistanceAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 )2\u00020\u0001:\u0001)B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0014\u0010\u001cJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u0014\u0010\u001eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0016\u0010 J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020!H\u0016¢\u0006\u0004\b\u0019\u0010\"J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010#J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010("}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/DigitalAccountHomeAnalytics;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p1", "Landroidx/appcompat/app/AppCompatActivity;", "p2", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Landroidx/appcompat/app/AppCompatActivity;Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;)V", "", "WakelockPlusApi", "()V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnDisclaimer;)V", "ToggleMessage", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeAction$OnShortcut;)V", "Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;)V", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;", "(Lbr/com/xpinc/financecomponenents/patterns/AssistanceAction;)V", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V", "(Ljava/lang/String;)V", "Messages_gKt", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Landroidx/appcompat/app/AppCompatActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeAnalytics extends IDigitalAccountHomeAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final IAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AppCompatActivity IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i3 | i5));
        int i11 = ~(i2 | i5);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i5);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i3 + i5 + i6 + (1349231875 * i4) + (1735201104 * i);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i3) + 1558183936 + (237349861 * i5) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i6) + ((-1337982976) * i4) + (469762048 * i) + (1272971264 * i16);
        int i18 = ((i3 * 236314795) - 374860141) + (i5 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i6 * 236313959) + (i4 * (-66979019)) + (i * (-1872492752)) + (i16 * (-417333248));
        int i19 = i17 + (i18 * i18 * 639631360);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/DigitalAccountHomeAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DigitalAccountHomeAnalytics(IAnalytics iAnalytics, Analytics analytics, AppCompatActivity appCompatActivity, PaymentActionsAnalyticsDelegate paymentActionsAnalyticsDelegate) {
        super(paymentActionsAnalyticsDelegate);
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(paymentActionsAnalyticsDelegate, "");
        this.ColorUtils = iAnalytics;
        this.FlutterError = analytics;
        this.IsEnabledMessageCompanion = appCompatActivity;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = DigitalAccountHomeAnalytics.IsEnabledMessage(this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ToggleMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(DigitalAccountHomeAnalytics digitalAccountHomeAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeAnalytics, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        screenViewAnalyticsEventBuilder.FlutterError(digitalAccountHomeAnalytics.IsEnabledMessageCompanion);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("xp - app - lg - home conta digital - home");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("conta digital");
        screenViewAnalyticsEventBuilder.ToggleMessage("home conta digital");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("business_unit", "banking");
        int i4 = ColorUtilsCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountHomeAnalytics digitalAccountHomeAnalytics = (DigitalAccountHomeAnalytics) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeAnalytics.FlutterError("botao_configuracao");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void IsEnabledMessageCompanion(DigitalAccountHomeAction.OnDisclaimer p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof DigitalAccountHomeAction.OnDisclaimer.CloseClicked;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof DigitalAccountHomeAction.OnDisclaimer.CloseClicked) {
            str = "botao_fechar_disclaimer";
        } else {
            if (!(p0 instanceof DigitalAccountHomeAction.OnDisclaimer.KnowMoreClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = ToggleMessage + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = "botao_saiba_mais";
        }
        FlutterError(str);
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError("botao_conta_investimento");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountHomeAnalytics digitalAccountHomeAnalytics = (DigitalAccountHomeAnalytics) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountHomeAnalytics.FlutterError("botao_extrato_conta_digital");
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError("botao_eye_toggle");
        int i4 = ToggleMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void IsEnabledMessage(DigitalAccountHomeAction.OnShortcut p0) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!(p0 instanceof DigitalAccountHomeAction.OnShortcut.PaymentClicked))) {
            int i2 = ToggleMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = "botao_pagar";
        } else if (p0 instanceof DigitalAccountHomeAction.OnShortcut.PixClicked) {
            int i4 = ToggleMessage;
            int i5 = i4 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i6 = i4 + 39;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = "botao_pix";
        } else if (p0 instanceof DigitalAccountHomeAction.OnShortcut.TransferenceClicked) {
            int i8 = ToggleMessage + 101;
            int i9 = i8 % 128;
            ColorUtilsCompanion = i9;
            int i10 = i8 % 2;
            str = "botao_transferir";
            int i11 = i9 + 43;
            ToggleMessage = i11 % 128;
            int i12 = i11 % 2;
        } else {
            if (!(p0 instanceof DigitalAccountHomeAction.OnShortcut.DepositClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i13 = ColorUtilsCompanion + 91;
            ToggleMessage = i13 % 128;
            int i14 = i13 % 2;
            str = "botao_depositar";
        }
        FlutterError(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if ((r6.ColorUtilsCompanion() instanceof br.com.xpinc.finance.navigations.model.payment.ToPaymentHubNavDirection) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ColorUtilsCompanion + 87;
        br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ToggleMessage = r6 % 128;
        r2 = "botao_pagamentos";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if ((r6 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        r6 = 28 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if ((r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.Analytics) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r1 = (br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.Analytics) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        r6 = r1.FlutterError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r6 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        FlutterError(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if ((r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if ((r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        r1 = (br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4) r1;
        ColorUtils(r1.ColorUtils(), r1.IsEnabledMessageCompanion(), r1.ColorUtilsCompanion());
     */
    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ColorUtilsCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics r1 = r6.IsEnabledMessage()
            boolean r3 = r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4
            r4 = 20
            int r4 = r4 / 0
            if (r3 == 0) goto L3d
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics r1 = r6.IsEnabledMessage()
            boolean r3 = r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4
            if (r3 == 0) goto L3d
        L2b:
            br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics$AnalyticsGa4 r1 = (br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.AnalyticsGa4) r1
            java.lang.String r6 = r1.ColorUtils()
            java.lang.String r0 = r1.IsEnabledMessageCompanion()
            java.lang.String r1 = r1.ColorUtilsCompanion()
            r5.ColorUtils(r6, r0, r1)
            return
        L3d:
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r6 = r6.ColorUtilsCompanion()
            boolean r6 = r6 instanceof br.com.xpinc.finance.navigations.model.payment.ToPaymentHubNavDirection
            if (r6 == 0) goto L57
            int r6 = br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ColorUtilsCompanion
            int r6 = r6 + 87
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.ToggleMessage = r1
            int r6 = r6 % r0
            java.lang.String r2 = "botao_pagamentos"
            if (r6 != 0) goto L69
            r6 = 28
            int r6 = r6 / 0
            goto L69
        L57:
            boolean r6 = r1 instanceof br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.Analytics
            if (r6 == 0) goto L5e
            br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics$Analytics r1 = (br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics.Analytics) r1
            goto L5f
        L5e:
            r1 = 0
        L5f:
            if (r1 == 0) goto L69
            java.lang.String r6 = r1.FlutterError()
            if (r6 != 0) goto L68
            goto L69
        L68:
            r2 = r6
        L69:
            r5.FlutterError(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics.FlutterError(br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction):void");
    }

    private final void ColorUtils(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        this.FlutterError.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = DigitalAccountHomeAnalytics.ColorUtils(p0, p1, p2, (SelectContentAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = ToggleMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, String str3, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(str);
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str3);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("business_unit", "banking");
        int i4 = ToggleMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void ColorUtils(AssistanceAction p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof AssistanceAction.OnNeedHelpClicked) {
            int i4 = ToggleMessage + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            str = "botao_preciso_de_ajuda";
        } else {
            if (!(p0 instanceof AssistanceAction.OnFeedbackClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = ColorUtilsCompanion + 41;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            str = "botao_dar_feedback";
        }
        FlutterError(str);
        int i7 = ColorUtilsCompanion + 23;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void IsEnabledMessage(OnBankCardAction p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof OnBankCardAction.CopyAccountClicked) {
            str = "botao_copiar_conta";
        } else {
            if (!(p0 instanceof OnBankCardAction.CopyBranchClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            str = "botao_copiar_agencia";
        }
        FlutterError(str);
        int i4 = ToggleMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void FlutterError(TransactionItemAction p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ToggleMessage = i2 % 128;
        String str = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof TransactionItemAction.OnReceiptsMenuClicked;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof TransactionItemAction.OnReceiptsMenuClicked) {
            str = "botao_comprovantes";
        } else if (p0 instanceof TransactionItemAction.OnSchedulingMenuClicked) {
            int i3 = ColorUtilsCompanion + 13;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            str = "botao_agendamentos";
        } else if (p0 instanceof TransactionItemAction.OnStatementMenuClicked) {
            str = "botao_extrato";
        } else if (p0 instanceof TransactionItemAction.OnFetchLastTransactions) {
            str = "botao_atualizar_ultimas_transacoes";
        } else if (!(p0 instanceof TransactionItemAction.OnStatementItemClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        if (str != null) {
            FlutterError(str);
        }
    }

    private final void FlutterError(final String p0) {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = DigitalAccountHomeAnalytics.ColorUtils(p0, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsParamsColorUtils;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("xp - app - lg - home conta digital - home");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str);
        int i4 = ToggleMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void Messages_gKt() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = DigitalAccountHomeAnalytics.ColorUtils((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsParamsColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_home_ultimas_transacoes");
            analyticsParams.FlutterError("clique");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("item_extrato");
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_home_ultimas_transacoes");
            analyticsParams.FlutterError("clique");
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("item_extrato");
        }
        int i4 = ColorUtilsCompanion + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtils, new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = DigitalAccountHomeAnalytics.IsEnabledMessage((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtils + 83;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 25 / 0;
                }
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = ColorUtilsCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("xp - app - lg - home conta digital - home");
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("banner_seguro_conta_e_cartao");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("xp - app - lg - home conta digital - home");
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("banner_seguro_conta_e_cartao");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountHomeAnalytics digitalAccountHomeAnalytics = (DigitalAccountHomeAnalytics) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeAnalytics.FlutterError("botao_depositar_saldo_zero");
        int i4 = ToggleMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils("button", "app_lg_home_click_ative-limite-da-conta", "ative-limite-da-conta");
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void WakelockPlusApiCompanion() {
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, 1104094786, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1104094783, iColorUtilsCompanion2, new Object[]{this});
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, -1041130410, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1041130410, iColorUtilsCompanion2, new Object[]{this});
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics
    public final void ColorUtilsCompanion() {
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, 1380436270, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1380436269, iColorUtilsCompanion2, new Object[]{this});
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        Object[] objArr = {analyticsParams};
        return (AnalyticsImpl.AnalyticsParams) FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -169677360, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 169677364, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr);
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        Object[] objArr = {analyticsParams};
        return (AnalyticsImpl.AnalyticsParams) FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -521206174, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 521206176, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr);
    }

    static {
        int i = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(DigitalAccountHomeAnalytics digitalAccountHomeAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountHomeAnalytics, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {analyticsParams};
            return (AnalyticsImpl.AnalyticsParams) FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -169677360, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 169677364, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr);
        }
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, analyticsParams);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        int i5 = ColorUtilsCompanion + 25;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsParamsColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {analyticsParams};
            return (AnalyticsImpl.AnalyticsParams) FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -521206174, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 521206176, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr);
        }
        Object[] objArr2 = {analyticsParams};
        int i3 = 79 / 0;
        return (AnalyticsImpl.AnalyticsParams) FlutterError(ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -521206174, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 521206176, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), objArr2);
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, String str2, String str3, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, selectContentAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
