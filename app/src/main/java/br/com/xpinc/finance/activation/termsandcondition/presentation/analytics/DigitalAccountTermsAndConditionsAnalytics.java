package br.com.xpinc.finance.activation.termsandcondition.presentation.analytics;

import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity;
import br.com.xpinc.financecomponenents.biometric.base.IBiometryAnalytics;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/DigitalAccountTermsAndConditionsAnalytics;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/IDigitalAccountTermsAndConditionsAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "", "FlutterError", "", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsAnalytics implements IDigitalAccountTermsAndConditionsAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IBiometryAnalytics IsEnabledMessage;
    private final DigitalAccountTermsAndConditionsActivity FlutterError;
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountTermsAndConditionsAnalytics(IAnalytics iAnalytics, IBiometryAnalytics iBiometryAnalytics, DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iBiometryAnalytics, "");
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        this.IsEnabledMessageCompanion = iAnalytics;
        this.IsEnabledMessage = iBiometryAnalytics;
        this.FlutterError = digitalAccountTermsAndConditionsActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/DigitalAccountTermsAndConditionsAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError, "ContaDigital_contratos");
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 == 0) {
                    DigitalAccountTermsAndConditionsAnalytics.ColorUtils(analyticsParams);
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = DigitalAccountTermsAndConditionsAnalytics.ColorUtils(analyticsParams);
                int i4 = IsEnabledMessageCompanion + 15;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsParamsColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("iniciar_validacao");
        int i4 = IsEnabledMessage + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessage((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = FlutterError + 115;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApi(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("sucesso_validacao");
        int i4 = ColorUtils + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 != 0) {
                    DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(analyticsParams);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(analyticsParams);
                int i4 = FlutterError + 63;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return analyticsParamsIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApiCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_ativacao");
            analyticsParams.FlutterError("biometria");
            return analyticsParams.IsEnabledMessage("erro_validacao");
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        analyticsParams.IsEnabledMessage("erro_validacao");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        final boolean z = false;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1(z) { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;
            public final /* synthetic */ boolean IsEnabledMessage = false;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean z2 = this.IsEnabledMessage;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i4 == 0) {
                    return DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(z2, analyticsParams);
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(z2, analyticsParams);
                int i5 = 20 / 0;
                return analyticsParamsIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(boolean z, AnalyticsImpl.AnalyticsParams analyticsParams) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        if (z) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 77;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i6 = i4 + 79;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 3;
            }
            str = "ativacao_com_biometria";
        } else {
            str = "ativacao_com_otp";
        }
        return analyticsParams.IsEnabledMessage(str);
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i4 == 0) {
                    return DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(str, analyticsParams);
                }
                DigitalAccountTermsAndConditionsAnalytics.IsEnabledMessageCompanion(str, analyticsParams);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_contratos");
        analyticsParams.FlutterError("clique");
        StringBuilder sb = new StringBuilder("botao_aceitar_termo_");
        sb.append(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb.toString());
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics
    public final void ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessageCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) DigitalAccountTermsAndConditionsAnalytics.ColorUtilsCompanion(new Object[]{p0, (AnalyticsImpl.AnalyticsParams) obj}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 61664884, x.b.ColorUtilsCompanion(), -61664881);
                int i4 = FlutterError + 117;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return analyticsParams;
            }
        });
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_contratos");
        analyticsParams.FlutterError("clique");
        StringBuilder sb = new StringBuilder("botao_contato_");
        sb.append(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb.toString());
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams ToggleMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_contratos");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_concordo_com_os_termos");
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams Messages_gKt(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_contratos");
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_continuar_para_ativacao");
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = ~(i9 | i4);
        int i11 = ~((~i3) | i6);
        int i12 = i10 | i11;
        int i13 = i11 | (~(i7 | i9));
        int i14 = i6 + i4 + i2 + ((-1232316077) * i5) + ((-263306238) * i);
        int i15 = i14 * i14;
        int i16 = (((-69115011) * i6) - 1785593856) + (933837065 * i4) + (763021048 * i8) + (1765973124 * i12) + ((-1765973124) * i13) + (1696858112 * i2) + (1319895040 * i5) + (1514668032 * i) + (1334968320 * i15);
        int i17 = ((i6 * (-2046307327)) - 1888090795) + (i4 * (-2046308995)) + (i8 * 1112) + (i12 * (-556)) + (i13 * 556) + (i2 * (-2046307883)) + (i5 * 1526207759) + (i * (-1095616598)) + (i15 * 1719271424);
        int i18 = i16 + (i17 * i17 * 2111700992);
        if (i18 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i18 == 2) {
            return FlutterError(objArr);
        }
        if (i18 == 3) {
            return ColorUtils(objArr);
        }
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i19 = 2 % 2;
        int i20 = ColorUtils + 73;
        IsEnabledMessage = i20 % 128;
        int i21 = i20 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsMessages_gKt = Messages_gKt(analyticsParams);
        int i22 = ColorUtils + 25;
        IsEnabledMessage = i22 % 128;
        int i23 = i22 % 2;
        return analyticsParamsMessages_gKt;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams;
        String str = (String) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            analyticsParams = (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{str, analyticsParams2}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -304573292, x.b.ColorUtilsCompanion(), 304573294);
            int i3 = 44 / 0;
        } else {
            analyticsParams = (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{str, analyticsParams2}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -304573292, x.b.ColorUtilsCompanion(), 304573294);
        }
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParams;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{str, analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -304573292, x.b.ColorUtilsCompanion(), 304573294);
    }

    private static final AnalyticsImpl.AnalyticsParams ToggleMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -866922577, x.b.ColorUtilsCompanion(), 866922578);
    }

    static {
        int i = Messages_gKt + 85;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        AnalyticsImpl.AnalyticsParams analyticsParams2;
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            analyticsParams2 = (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -866922577, x.b.ColorUtilsCompanion(), 866922578);
            int i3 = 19 / 0;
        } else {
            analyticsParams2 = (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -866922577, x.b.ColorUtilsCompanion(), 866922578);
        }
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParams2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(analyticsParams);
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsToggleMessageCompanion = ToggleMessageCompanion(analyticsParams);
        int i3 = ColorUtils + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsParamsToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{str, analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 61664884, x.b.ColorUtilsCompanion(), -61664881);
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(str, analyticsParams);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(boolean z, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(z, analyticsParams);
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return analyticsParamsFlutterError;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApi = WakelockPlusApi(analyticsParams);
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) ColorUtilsCompanion(new Object[]{analyticsParams}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1923130246, x.b.ColorUtilsCompanion(), 1923130246);
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApiCompanion = WakelockPlusApiCompanion(analyticsParams);
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsWakelockPlusApiCompanion;
    }
}
