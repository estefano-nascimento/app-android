package br.com.xpinc.acquisition.components.inputquantity;

import android.content.Context;
import br.com.xpinc.acquisition.components.AcquisitionInputQuantityValidator;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityRulesVO;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import com.xpinc.soma.inputs.SomaUnits;
import com.xpinc.soma.inputs.listener.MinMaxQuantityListener;
import com.xpinc.soma.inputs.listener.QuantityErrorEnum;
import com.xpinc.soma.inputs.vo.SomaUnitsVO;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u0018\u001a\u00020\u00132\u0019\u0010\u0004\u001a\u0015\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u001b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\r\u0010\u0015J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\r\u0010\u001eR\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010\u0018\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0014\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010\u0010\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0016\u0010)R\u0018\u0010'\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0016\u0010\"\u001a\u00020+8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0014\u0010,R \u00100\u001a\b\u0012\u0004\u0012\u00020$0-8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b\u0010\u0010/"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputquantity/InputQuantityBuilder;", "Lcom/xpinc/soma/inputs/listener/MinMaxQuantityListener;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;)V", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "Lcom/xpinc/soma/inputs/SomaUnits;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;)Lcom/xpinc/soma/inputs/SomaUnits;", "Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;)Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "", "", "ColorUtils", "(D)V", "ColorUtilsCompanion", "(DLjava/lang/Double;)V", "IsEnabledMessage", "()D", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/xpinc/soma/inputs/listener/QuantityErrorEnum;", "(Lcom/xpinc/soma/inputs/listener/QuantityErrorEnum;)V", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "Lbr/com/xpinc/acquisition/components/AcquisitionInputQuantityValidator;", "", "WakelockPlusApi", "Z", "", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ToggleMessage", "Lkotlin/Lazy;", "()Lcom/xpinc/soma/inputs/SomaUnits;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityVO;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "Lbr/com/xpinc/acquisition/components/inputquantity/model/AcquisitionInputQuantityRulesVO;", "", "Ljava/util/List;", "()Ljava/util/List;", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputQuantityBuilder implements MinMaxQuantityListener, ComponentDependencyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public AcquisitionInputQuantityRulesVO WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private AcquisitionInputQuantityVO ToggleMessage;
    private final AcquisitionInputQuantityValidator FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NotifyChangeListener ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~(i5 | i6);
        int i10 = i7 | (~i6);
        int i11 = i9 | (~(i10 | i4));
        int i12 = (~i4) | i10;
        int i13 = i5 + i6 + i + (770105990 * i3) + ((-157043368) * i2);
        int i14 = i13 * i13;
        int i15 = ((315592168 * i5) - 1432092672) + ((-1000312294) * i6) + ((-1315904462) * i8) + ((-657952231) * i11) + (657952231 * i12) + ((-342360064) * i) + ((-2121269248) * i3) + (1950351360 * i2) + ((-66846720) * i14);
        int i16 = (i5 * 105828664) + 1394048361 + (i6 * 105827886) + (i8 * (-778)) + (i11 * (-389)) + (i12 * 389) + (i * 105828275) + (i3 * (-227623502)) + (i2 * 619312264) + (i14 * 1925971968);
        return i15 + ((i16 * i16) * 261881856) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    public InputQuantityBuilder(final Context context, NotifyChangeListener notifyChangeListener, AcquisitionInputQuantityValidator acquisitionInputQuantityValidator) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.ColorUtilsCompanion = notifyChangeListener;
        this.FlutterError = acquisitionInputQuantityValidator;
        this.ColorUtils = "";
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.components.inputquantity.InputQuantityBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 81;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SomaUnits somaUnitsIsEnabledMessage = InputQuantityBuilder.IsEnabledMessage(context);
                int i4 = ColorUtilsCompanion + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return somaUnitsIsEnabledMessage;
            }
        });
        this.WakelockPlusApi = new AcquisitionInputQuantityRulesVO(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, "%.0f", 1.0d);
        this.ToggleMessageCompanion = new ArrayList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputquantity/InputQuantityBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InputQuantityBuilder inputQuantityBuilder = (InputQuantityBuilder) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SomaUnits somaUnits = (SomaUnits) inputQuantityBuilder.IsEnabledMessageCompanion.getValue();
        int i3 = Messages_gKt + 41;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return somaUnits;
        }
        throw null;
    }

    private static final SomaUnits IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaUnits somaUnits = new SomaUnits(context, null, 0, 0, 14, null);
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return somaUnits;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InputQuantityBuilder inputQuantityBuilder = (InputQuantityBuilder) objArr[0];
        AcquisitionInputQuantityVO acquisitionInputQuantityVO = (AcquisitionInputQuantityVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionInputQuantityVO, "");
        int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
        SomaUnits somaUnits = (SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError, -234086385, 234086386, new Object[]{inputQuantityBuilder});
        somaUnits.setTag(acquisitionInputQuantityVO.getUniqueId());
        inputQuantityBuilder.WakelockPlusApi = acquisitionInputQuantityVO.getRules();
        somaUnits.setMinMaxListener(inputQuantityBuilder);
        somaUnits.setViewObject(IsEnabledMessageCompanion(acquisitionInputQuantityVO));
        inputQuantityBuilder.ColorUtils = acquisitionInputQuantityVO.getUniqueId();
        inputQuantityBuilder.ToggleMessage = acquisitionInputQuantityVO;
        inputQuantityBuilder.IsEnabledMessageCompanion().addAll(acquisitionInputQuantityVO.getNotifyIds());
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(somaUnits, new AcquisitionComponentSpacingVO(0, 0, R.dimen.ICustomTabsCallback, R.dimen.ICustomTabsCallback, 3, null));
        inputQuantityBuilder.ColorUtilsCompanion.ColorUtilsCompanion(acquisitionInputQuantityVO.getInitialValue());
        int i2 = ToggleMessageCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return somaUnits;
    }

    private static SomaUnitsVO IsEnabledMessageCompanion(AcquisitionInputQuantityVO p0) {
        int i = 2 % 2;
        int i2 = R.drawable.ColorUtilsCompanion;
        int i3 = R.drawable.FlutterError;
        SomaUnitsVO somaUnitsVO = new SomaUnitsVO(Integer.valueOf(i2), Integer.valueOf(i3), p0.getLabel(), null, null, p0.getInitialValue(), p0.getRules().getMinimumQuantity(), p0.getRules().getMaximumQuantity(), p0.getRules().getStepQuantity(), p0.getRules().getMaskFormatter(), null, null, true, p0.getDisabled(), 3096, null);
        int i4 = Messages_gKt + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return somaUnitsVO;
    }

    @Override // com.xpinc.soma.inputs.listener.MinMaxQuantityListener
    public final void ColorUtils(double p0) {
        int i = 2 % 2;
        if (!this.IsEnabledMessage) {
            int i2 = Messages_gKt + 123;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(p0);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, this.ColorUtils, Double.valueOf(IsEnabledMessage()));
            int i4 = Messages_gKt + 69;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 4;
            }
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage = false;
        } else {
            this.IsEnabledMessage = true;
        }
        ColorUtilsCompanion(p0);
        FlutterError(p0);
    }

    private final double IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionInputQuantityVO acquisitionInputQuantityVO = this.ToggleMessage;
        if (acquisitionInputQuantityVO != null) {
            int i2 = ToggleMessageCompanion + 85;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                acquisitionInputQuantityVO.getRules();
                throw null;
            }
            AcquisitionInputQuantityRulesVO rules = acquisitionInputQuantityVO.getRules();
            if (rules != null) {
                int i3 = ToggleMessageCompanion + 123;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                return rules.getUnitValue();
            }
        }
        int i5 = Messages_gKt + 49;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage = true;
            FlutterError(this.WakelockPlusApi.getMaximumQuantity());
            int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
            ColorUtilsCompanion(((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError, -234086385, 234086386, new Object[]{this})).getViewObject().WakelockPlusApi);
            if (p0 == null) {
                return;
            }
        } else {
            this.IsEnabledMessage = true;
            FlutterError(this.WakelockPlusApi.getMaximumQuantity());
            int iFlutterError2 = AiLogConfig.AiLogConfigBuilder.FlutterError();
            ColorUtilsCompanion(((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError2, -234086385, 234086386, new Object[]{this})).getViewObject().WakelockPlusApi);
            if (p0 == null) {
                return;
            }
        }
        int iFlutterError3 = AiLogConfig.AiLogConfigBuilder.FlutterError();
        p0.invoke(Double.valueOf(((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError3, -234086385, 234086386, new Object[]{this})).getViewObject().WakelockPlusApi));
        int i3 = Messages_gKt + 1;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion(double p0) {
        boolean zIsEnabledMessage;
        int i = 2 % 2;
        NotifyChangeListener notifyChangeListener = this.ColorUtilsCompanion;
        AcquisitionInputQuantityValidator acquisitionInputQuantityValidator = this.FlutterError;
        if (acquisitionInputQuantityValidator != null) {
            int i2 = Messages_gKt + 77;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                acquisitionInputQuantityValidator.IsEnabledMessage(p0, this.WakelockPlusApi);
                throw null;
            }
            zIsEnabledMessage = acquisitionInputQuantityValidator.IsEnabledMessage(p0, this.WakelockPlusApi);
            int i3 = ToggleMessageCompanion + 53;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        } else {
            zIsEnabledMessage = false;
        }
        notifyChangeListener.IsEnabledMessageCompanion(zIsEnabledMessage, this.ColorUtils);
    }

    private final void FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessageCompanion = i2 % 128;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = this;
            int iFlutterError = AiLogConfig.AiLogConfigBuilder.FlutterError();
            int iFlutterError2 = AiLogConfig.AiLogConfigBuilder.FlutterError();
            ((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError, -234086385, 234086386, objArr)).setViewObject(SomaUnitsVO.IsEnabledMessageCompanion(((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError2, -234086385, 234086386, new Object[]{this})).getViewObject(), p0));
            this.IsEnabledMessage = true;
            return;
        }
        objArr[0] = this;
        int iFlutterError3 = AiLogConfig.AiLogConfigBuilder.FlutterError();
        int iFlutterError4 = AiLogConfig.AiLogConfigBuilder.FlutterError();
        ((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError3, -234086385, 234086386, objArr)).setViewObject(SomaUnitsVO.IsEnabledMessageCompanion(((SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), iFlutterError4, -234086385, 234086386, new Object[]{this})).getViewObject(), p0));
        this.IsEnabledMessage = false;
    }

    @Override // com.xpinc.soma.inputs.listener.MinMaxQuantityListener
    public final void FlutterError(QuantityErrorEnum p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessageCompanion + 81;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 39;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.ToggleMessageCompanion;
        int i5 = i2 + 61;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaUnits FlutterError(AcquisitionInputQuantityVO p0) {
        Object[] objArr = {this, p0};
        return (SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -1062171705, 1062171705, objArr);
    }

    private final SomaUnits ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (SomaUnits) IsEnabledMessage(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -234086385, 234086386, objArr);
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            int i2 = 3 / 0;
        }
    }

    public static /* synthetic */ SomaUnits IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaUnits somaUnitsIsEnabledMessageCompanion = IsEnabledMessageCompanion(context);
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return somaUnitsIsEnabledMessageCompanion;
    }
}
