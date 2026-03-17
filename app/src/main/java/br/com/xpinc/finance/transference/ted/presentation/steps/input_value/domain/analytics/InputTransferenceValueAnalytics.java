package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.android.gms.internal.measurement.zzbd;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "", "WakelockPlusApi", "()V", "ColorUtils", "ToggleMessage", "IsEnabledMessage", "FlutterError", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Messages_gKt", "Lbr/com/xpinc/finance/transference/ted/presentation/TransferenceUsingAgencyAndAccountActivity;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueAnalytics implements IInputTransferenceValueAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TransferenceUsingAgencyAndAccountActivity ColorUtils;
    private final Analytics IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = ~i5;
        int i10 = ~i6;
        int i11 = i8 | (~(i9 | i10 | i));
        int i12 = (~(i6 | i9 | i)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i5 + i + i3 + (762713021 * i2) + (1579510587 * i4);
        int i15 = i14 * i14;
        int i16 = ((i5 * (-1846875272)) - 1480523776) + ((-1846875272) * i) + (i11 * (-1613556599)) + (i12 * (-1613556599)) + ((-1613556599) * i13) + (834535424 * i3) + ((-750387200) * i2) + ((-523632640) * i4) + ((-1971257344) * i15);
        int i17 = ((i5 * (-1364308824)) - 1074288667) + (i * (-1364308824)) + (i11 * 659) + (i12 * 659) + (i13 * 659) + (i3 * (-1364308165)) + (i2 * (-893132913)) + (i4 * 986770329) + (i15 * (-1162149888));
        int i18 = i16 + (i17 * i17 * (-1529413632));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public InputTransferenceValueAnalytics(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, Analytics analytics) {
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountActivity, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        this.ColorUtils = transferenceUsingAgencyAndAccountActivity;
        this.IsEnabledMessageCompanion = analytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    InputTransferenceValueAnalytics.FlutterError(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderFlutterError = InputTransferenceValueAnalytics.FlutterError(this.IsEnabledMessageCompanion, (ScreenViewAnalyticsEventBuilder) obj);
                int i4 = ColorUtils + 41;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderFlutterError;
            }
        });
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(InputTransferenceValueAnalytics inputTransferenceValueAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(inputTransferenceValueAnalytics, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.IsEnabledMessage("ContaDigital_transferir_agencia_conta_informar_valor");
        String simpleName = Reflection.getOrCreateKotlinClass(inputTransferenceValueAnalytics.ColorUtils.getClass()).getSimpleName();
        if (simpleName == null) {
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } else {
            str = simpleName;
        }
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.ToggleMessage("transferir");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i3 = ColorUtils + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        ((InputTransferenceValueAnalytics) objArr[0]).IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                FlutterError = i3 % 128;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i3 % 2 == 0) {
                    return InputTransferenceValueAnalytics.FlutterError(selectContentAnalyticsEventBuilder);
                }
                InputTransferenceValueAnalytics.FlutterError(selectContentAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanioncodec2(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
            analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_continuar");
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
            analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_continuar");
        }
        int i4 = ColorUtils + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ToggleMessage() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = InputTransferenceValueAnalytics.ColorUtilsCompanion((SelectContentAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanionExternalSyntheticLambda0(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
            return selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_continuar_mesmo_assim");
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_continuar_mesmo_assim");
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        ((InputTransferenceValueAnalytics) objArr[0]).IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i3 % 2 == 0) {
                    return InputTransferenceValueAnalytics.ToggleMessage(selectContentAnalyticsEventBuilder);
                }
                InputTransferenceValueAnalytics.ToggleMessage(selectContentAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return null;
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanionExternalSyntheticLambda1(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix-alterar-limite");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("alterar-limite");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = ColorUtils + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        ((InputTransferenceValueAnalytics) objArr[0]).IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilder;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i3 % 128;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                Object[] objArr2 = new Object[1];
                if (i3 % 2 == 0) {
                    objArr2[0] = selectContentAnalyticsEventBuilder;
                    int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
                    analyticsEventBuilder = (AnalyticsEventBuilder) InputTransferenceValueAnalytics.ColorUtils(-1455830387, zzbd.IsEnabledMessageCompanion(), objArr2, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1455830389, iIsEnabledMessageCompanion);
                    int i4 = 83 / 0;
                } else {
                    objArr2[0] = selectContentAnalyticsEventBuilder;
                    int iIsEnabledMessageCompanion2 = zzbd.IsEnabledMessageCompanion();
                    analyticsEventBuilder = (AnalyticsEventBuilder) InputTransferenceValueAnalytics.ColorUtils(-1455830387, zzbd.IsEnabledMessageCompanion(), objArr2, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1455830389, iIsEnabledMessageCompanion2);
                }
                int i5 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder;
            }
        });
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCodec(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix-consultar-limite");
            selectContentAnalyticsEventBuilder.IsEnabledMessage("consultar-limite");
            selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix-consultar-limite");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("consultar-limite");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i3 = ColorUtils + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 80 / 0;
        }
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtils = i3 % 128;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i3 % 2 == 0) {
                    return InputTransferenceValueAnalytics.ColorUtils(selectContentAnalyticsEventBuilder);
                }
                InputTransferenceValueAnalytics.ColorUtils(selectContentAnalyticsEventBuilder);
                throw null;
            }
        });
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder ArtificialStackFrames(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_cancelar_duplicidade");
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = InputTransferenceValueAnalytics.IsEnabledMessage((SelectContentAnalyticsEventBuilder) obj);
                if (i4 != 0) {
                    int i5 = 60 / 0;
                }
                int i6 = IsEnabledMessage + 95;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder WakelockPlusApi(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix-ajustar_valor");
            selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuste-valor-limite");
            selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("transferir_pix-ajustar_valor");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("ajuste-valor-limite");
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) InputTransferenceValueAnalytics.ColorUtils(-773820038, zzbd.IsEnabledMessageCompanion(), new Object[]{(SelectContentAnalyticsEventBuilder) obj}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 773820038, zzbd.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 97;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder;
            }
        });
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder WakelockPlusApiCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
            selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
            return selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_aletar_data");
        }
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_aletar_data");
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void Messages_gKt() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i3 % 2 == 0) {
                    return InputTransferenceValueAnalytics.ToggleMessageCompanion(selectContentAnalyticsEventBuilder);
                }
                InputTransferenceValueAnalytics.ToggleMessageCompanion(selectContentAnalyticsEventBuilder);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
    }

    private static final AnalyticsEventBuilder ICustomTabsCallbackDefault(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Category", "ContaDigital_transferir_agencia_conta_informar_valor");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Action", "clique");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("Label", "botao_aumentar_valor");
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCodec = WakelockPlusApiCodec(selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanion = WakelockPlusApiCompanion(selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void ColorUtils() {
        ColorUtils(-896663515, zzbd.IsEnabledMessageCompanion(), new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 896663519, zzbd.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void FlutterError() {
        ColorUtils(-1954053165, zzbd.IsEnabledMessageCompanion(), new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1954053166, zzbd.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics
    public final void IsEnabledMessage() {
        ColorUtils(1731796234, zzbd.IsEnabledMessageCompanion(), new Object[]{this}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1731796231, zzbd.IsEnabledMessageCompanion());
    }

    static {
        int i = ColorUtilsCompanion + 113;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder Messages_gKt(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(-773820038, zzbd.IsEnabledMessageCompanion(), new Object[]{selectContentAnalyticsEventBuilder}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 773820038, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder ToggleMessageCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderICustomTabsCallbackDefault = ICustomTabsCallbackDefault(selectContentAnalyticsEventBuilder);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderICustomTabsCallbackDefault;
    }

    public static /* synthetic */ AnalyticsEventBuilder ToggleMessage(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(selectContentAnalyticsEventBuilder);
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApi(selectContentAnalyticsEventBuilder);
        }
        WakelockPlusApi(selectContentAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ArtificialStackFrames(selectContentAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderArtificialStackFrames = ArtificialStackFrames(selectContentAnalyticsEventBuilder);
        int i3 = ColorUtils + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderArtificialStackFrames;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(selectContentAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(selectContentAnalyticsEventBuilder);
        int i3 = ColorUtils + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(-1455830387, zzbd.IsEnabledMessageCompanion(), new Object[]{selectContentAnalyticsEventBuilder}, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1455830389, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(InputTransferenceValueAnalytics inputTransferenceValueAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(inputTransferenceValueAnalytics, screenViewAnalyticsEventBuilder);
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }
}
