package br.com.xpinc.finance.activation.advertisement.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/DigitalAccountAdvertisementAnalytics;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/IDigitalAccountAdvertisementAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Landroidx/appcompat/app/AppCompatActivity;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Landroidx/appcompat/app/AppCompatActivity;)V", "", "", "ColorUtils", "(Ljava/lang/String;)V", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Landroidx/appcompat/app/AppCompatActivity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementAnalytics implements IDigitalAccountAdvertisementAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;
    private final AppCompatActivity IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i6) | i5 | i);
        int i8 = ~((~i5) | i6);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i6));
        int i11 = ~(i9 | i5);
        int i12 = i6 + i5 + i4 + ((-1568348280) * i3) + (1617068012 * i2);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i6) - 739508224) + (1544986862 * i5) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i4) + ((-1885339648) * i3) + (1743781888 * i2) + (858456064 * i13);
        int i15 = (i6 * (-973781596)) + 539565670 + (i5 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i4 * (-973780651)) + (i3 * 424585256) + (i2 * 537576796) + (i13 * 1078394880);
        int i16 = i14 + (i15 * i15 * 192741376);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public DigitalAccountAdvertisementAnalytics(IAnalytics iAnalytics, AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessageCompanion = appCompatActivity;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/analytics/DigitalAccountAdvertisementAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessageCompanion, p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessageCompanion, p0);
        int i3 = IsEnabledMessage + 11;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = DigitalAccountAdvertisementAnalytics.IsEnabledMessageCompanion((AnalyticsImpl.AnalyticsParams) obj);
                if (i4 != 0) {
                    int i5 = 33 / 0;
                }
                int i6 = ColorUtilsCompanion + 67;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return analyticsParamsIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("iniciar_cadastro");
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = DigitalAccountAdvertisementAnalytics.ColorUtilsCompanion((AnalyticsImpl.AnalyticsParams) obj);
                if (i4 == 0) {
                    int i5 = 57 / 0;
                }
                int i6 = ColorUtilsCompanion + 45;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return analyticsParamsColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams ToggleMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("cadastro_sucesso");
        int i4 = IsEnabledMessage + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = DigitalAccountAdvertisementAnalytics.IsEnabledMessage((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams ToggleMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("usuario_fechou");
        int i4 = IsEnabledMessage + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i3 % 2 == 0) {
                    DigitalAccountAdvertisementAnalytics.ColorUtils(analyticsParams);
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = DigitalAccountAdvertisementAnalytics.ColorUtils(analyticsParams);
                int i4 = FlutterError + 65;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return analyticsParamsColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApi(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("erro_generico");
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = DigitalAccountAdvertisementAnalytics.FlutterError((AnalyticsImpl.AnalyticsParams) obj);
                int i5 = FlutterError + 73;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsParamsFlutterError;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams Messages_gKt(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("ContaDigital_ativacao");
            analyticsParams.FlutterError("biometria");
            analyticsParams.IsEnabledMessage("ja_cadastrado");
            throw null;
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("ContaDigital_ativacao");
        analyticsParams.FlutterError("biometria");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("ja_cadastrado");
        int i3 = IsEnabledMessage + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
                if (i4 == 0) {
                    return DigitalAccountAdvertisementAnalytics.IsEnabledMessage(str, analyticsParams);
                }
                DigitalAccountAdvertisementAnalytics.IsEnabledMessage(str, analyticsParams);
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApiCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("botao_fechar");
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("botao_fechar");
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountAdvertisementAnalytics digitalAccountAdvertisementAnalytics = (DigitalAccountAdvertisementAnalytics) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(digitalAccountAdvertisementAnalytics.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {str, (AnalyticsImpl.AnalyticsParams) obj};
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) DigitalAccountAdvertisementAnalytics.IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr2, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1694556196, -1694556196);
                int i5 = ColorUtilsCompanion + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParams;
            }
        });
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("clique");
            analyticsParams.IsEnabledMessage("botao_ative_gratis");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_ative_gratis");
        int i3 = ColorUtils + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountAdvertisementAnalytics digitalAccountAdvertisementAnalytics = (DigitalAccountAdvertisementAnalytics) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(digitalAccountAdvertisementAnalytics.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.analytics.DigitalAccountAdvertisementAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {str, (AnalyticsImpl.AnalyticsParams) obj};
                AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) DigitalAccountAdvertisementAnalytics.IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr2, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1534742214, -1534742210);
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParams;
            }
        });
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("botao_possui_duvida");
        int i4 = ColorUtils + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(str, analyticsParams);
        }
        FlutterError(str, analyticsParams);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, analyticsParams);
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return analyticsParamsColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this, p0}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -1853747116, 1853747118);
    }

    @Override // br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics
    public final void FlutterError(String p0) {
        IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this, p0}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -1467599872, 1467599873);
    }

    private static final AnalyticsImpl.AnalyticsParams WakelockPlusApiCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        Object[] objArr = {analyticsParams};
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 57632205, -57632202);
    }

    static {
        int i = ColorUtilsCompanion + 33;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApi = WakelockPlusApi(analyticsParams);
        int i4 = IsEnabledMessage + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsMessages_gKt = Messages_gKt(analyticsParams);
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsMessages_gKt;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsToggleMessage = ToggleMessage(analyticsParams);
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsToggleMessage;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{analyticsParams}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 57632205, -57632202);
        int i4 = IsEnabledMessage + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParams2;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(analyticsParams);
        }
        ToggleMessageCompanion(analyticsParams);
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        Object[] objArr = {str, analyticsParams};
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1694556196, -1694556196);
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsWakelockPlusApiCompanion = WakelockPlusApiCompanion(str, analyticsParams);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return analyticsParamsWakelockPlusApiCompanion;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        Object[] objArr = {str, analyticsParams};
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1534742214, -1534742210);
    }
}
