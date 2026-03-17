package br.com.xp.productoperations.redemption.presentation.funds;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.Validations;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0001DBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 H\u0016¢\u0006\u0004\b\u001c\u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060$0$¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060$0'H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0014J'\u0010\u0017\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,H\u0016¢\u0006\u0004\b\u0017\u0010-J'\u0010\u001c\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,H\u0016¢\u0006\u0004\b\u001c\u0010-J/\u0010)\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010/J/\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010/J)\u0010)\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b)\u00100R\u001a\u0010\u001c\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010)\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b)\u00107\u001a\u0004\b\u0019\u00108R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u00109R\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010:R\u0014\u00105\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010:R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u00103\u001a\u00020?8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0016\u0010A\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u0010=R\u0016\u0010\"\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010=R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u00107R\u0016\u00101\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010C"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/funds/TreasuryRedemptionFlowPresenter;", "Lbr/com/xp/productoperations/redemption/presentation/BaseRedemptionPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "p6", "", "p7", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;I)V", "", "IsEnabledMessageCompanion", "()V", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "FlutterError", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "IsEnabledMessage", "(D)V", "", "ColorUtilsCompanion", "(Ljava/lang/Number;D)V", "", "(Ljava/lang/String;Z)V", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "WakelockPlusApiCompanioncodec2", "()I", "", "WakelockPlusApiCompanion", "()Ljava/util/List;", "", "ToggleMessageCompanion", "ColorUtils", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ZLjava/lang/String;I)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Z)V", "ArtificialStackFrames", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "ToggleMessage", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Messages_gKt", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Ljava/lang/String;", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "Lio/reactivex/Scheduler;", "I", "WakelockPlusApiCodec", "D", "WakelockPlusApi", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryRedemptionFlowPresenter extends BaseRedemptionPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallback = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final RedemptionFlowContract.IView ColorUtilsCompanion;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RedemptionFlowContract.IInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final OrderProductValidation IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private double WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private double WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String WakelockPlusApiCodec;
    private double WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = i7 | i6;
        int i10 = (~(i7 | i8)) | (~i9) | (~(i8 | i6));
        int i11 = (~(i3 | i6)) | (~(i7 | i3));
        int i12 = i9 | i8;
        int i13 = i6 + i + i2 + (988256597 * i5) + ((-695401848) * i4);
        int i14 = i13 * i13;
        int i15 = (((-880163897) * i6) - 1270611968) + ((-1462879173) * i) + (i10 * 291357638) + (291357638 * i11) + ((-291357638) * i12) + ((-1171521536) * i2) + (479985664 * i5) + (1063256064 * i4) + (1273561088 * i14);
        int i16 = (i6 * (-1367684995)) + 376186498 + (i * (-1367684423)) + (i10 * (-286)) + (i11 * (-286)) + (i12 * 286) + (i2 * (-1367684709)) + (i5 * 1512018807) + (i4 * 1127043160) + (i14 * (-418185216));
        int i17 = i15 + (i16 * i16 * 1903099904);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? ColorUtilsCompanion(objArr) : Messages_gKt(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TreasuryRedemptionFlowPresenter(RedemptionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, RedemptionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, String str2, int i) {
        super(iView, str, orderProductValidation);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = iView;
        this.IsEnabledMessage = orderProductValidation;
        this.ColorUtils = str;
        this.FlutterError = iInteractor;
        this.IsEnabledMessageCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApiCompanion = str2;
        this.ToggleMessageCompanion = i;
        this.ToggleMessage = new CompositeDisposable();
        this.WakelockPlusApiCodec = "";
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        OrderProductValidation orderProductValidation = this.IsEnabledMessage;
        OrderProductValidation orderProductValidationCopy$default = OrderProductValidation.copy$default(orderProductValidation, null, Validations.copy$default(orderProductValidation.getValidations(), null, null, null, null, this.IsEnabledMessage.getValidations().getMinimalRedemption(), null, Double.valueOf(1.0d), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, null, -81, null), null, null, null, null, null, null, null, 509, null);
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        Double totalRedemption = this.IsEnabledMessage.getValidations().getTotalRedemption();
        Intrinsics.checkNotNull(totalRedemption);
        iViewToggleMessage.ColorUtils(orderProductValidationCopy$default, totalRedemption.doubleValue(), "*Os valores demonstrados são uma projeção com base na última cota processada. Informamos que os valores podem sofrer alterações em função da variação do valor da cota na data de cotização.", "Valor do resgate", this.IsEnabledMessage.getValidations().getTotalRedemption().doubleValue());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter = (TreasuryRedemptionFlowPresenter) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        ValuePickerListener valuePickerListener = (ValuePickerListener) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerListener, "");
        if (!Intrinsics.areEqual(dDoubleValue, treasuryRedemptionFlowPresenter.IsEnabledMessage.getValidations().getTotalRedemption())) {
            int i2 = ICustomTabsCallback + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            Double totalRedemption = treasuryRedemptionFlowPresenter.IsEnabledMessage.getValidations().getTotalRedemption();
            Intrinsics.checkNotNull(totalRedemption);
            if (dDoubleValue > totalRedemption.doubleValue()) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
                ICustomTabsCallback = i4 % 128;
                if (i4 % 2 == 0) {
                    ValuePickerListener.DefaultImpls.FlutterError$default(valuePickerListener, "Valor maior que a saldo disponível", false, 5, null);
                    return null;
                }
                ValuePickerListener.DefaultImpls.FlutterError$default(valuePickerListener, "Valor maior que a saldo disponível", false, 2, null);
                return null;
            }
        }
        valuePickerListener.ColorUtils();
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(double p0) {
        String strColorUtils;
        int i = 2 % 2;
        Double unityPrice = this.IsEnabledMessage.getValidations().getUnityPrice();
        Intrinsics.checkNotNull(unityPrice);
        double dDoubleValue = unityPrice.doubleValue();
        this.WakelockPlusApiCompanioncodec2 = dDoubleValue;
        double d = p0 / dDoubleValue;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = d;
        if (p0 % dDoubleValue != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && !Intrinsics.areEqual(d, this.IsEnabledMessage.getValidations().getMinimalRedemption())) {
            DecimalFormat decimalFormat = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US));
            OrderProductValidation orderProductValidation = this.IsEnabledMessage;
            Validations validations = orderProductValidation.getValidations();
            Double totalRedemption = this.IsEnabledMessage.getValidations().getTotalRedemption();
            Intrinsics.checkNotNull(totalRedemption);
            double dDoubleValue2 = totalRedemption.doubleValue();
            Double minimalRedemption = this.IsEnabledMessage.getValidations().getMinimalRedemption();
            Intrinsics.checkNotNull(minimalRedemption);
            OrderProductValidation orderProductValidationCopy$default = OrderProductValidation.copy$default(orderProductValidation, null, Validations.copy$default(validations, null, null, null, null, null, null, null, Double.valueOf((dDoubleValue2 / minimalRedemption.doubleValue()) / 100.0d), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, null, -129, null), null, null, null, null, null, null, null, 509, null);
            decimalFormat.setRoundingMode(RoundingMode.UP);
            orderProductValidationCopy$default.getValidations().setFactor(100);
            RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
            double dDoubleValue3 = this.IsEnabledMessage.getValidations().getTotalRedemption().doubleValue();
            String str = decimalFormat.format(d);
            Intrinsics.checkNotNullExpressionValue(str, "");
            RedemptionFlowContract.IView.DefaultImpls.ColorUtilsCompanion$default(iViewToggleMessage, dDoubleValue3, Double.parseDouble(str), orderProductValidationCopy$default, "Posição", null, 16, null);
            return;
        }
        if (this.IsEnabledMessage.getValidations().getSchedulerDate() != null) {
            ToggleMessage().IsEnabledMessageCompanion(R.layout.ICustomTabsCallbackDefault);
            int i2 = ICustomTabsCallback + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        List<List<String>> listWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int iWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        RedemptionFlowContract.IView iViewToggleMessage2 = ToggleMessage();
        FooterInfo footerInfo = new FooterInfo(listWakelockPlusApiCompanion);
        String schedulerDate = this.IsEnabledMessage.getValidations().getSchedulerDate();
        if (schedulerDate != null) {
            strColorUtils = KotlinExtensionsKt.ColorUtils(schedulerDate);
            int i4 = ICustomTabsCallback + 81;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            strColorUtils = null;
        }
        iViewToggleMessage2.ColorUtils(footerInfo, iWakelockPlusApiCompanioncodec2, strColorUtils, "Valor do Resgate");
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(Number p0, double p1) {
        String strColorUtils;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(p1);
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.WakelockPlusApi = Double.parseDouble(str);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0.doubleValue();
        if (this.IsEnabledMessage.getValidations().getSchedulerDate() != null) {
            ToggleMessage().IsEnabledMessageCompanion(R.layout.ICustomTabsCallbackDefault);
            int i2 = ICustomTabsCallback + 47;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 14 / 0;
                return;
            }
            return;
        }
        List<List<String>> listWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int iWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        FooterInfo footerInfo = new FooterInfo(listWakelockPlusApiCompanion);
        String schedulerDate = this.IsEnabledMessage.getValidations().getSchedulerDate();
        if (schedulerDate != null) {
            strColorUtils = KotlinExtensionsKt.ColorUtils(schedulerDate);
            int i4 = ICustomTabsCallback + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            strColorUtils = null;
        }
        iViewToggleMessage.ColorUtils(footerInfo, iWakelockPlusApiCompanioncodec2, strColorUtils, "Valor do Resgate");
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError() {
        String strColorUtils;
        int i = 2 % 2;
        List<List<String>> listWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int iWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        FooterInfo footerInfo = new FooterInfo(listWakelockPlusApiCompanion);
        String schedulerDate = this.IsEnabledMessage.getValidations().getSchedulerDate();
        if (schedulerDate != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            strColorUtils = KotlinExtensionsKt.ColorUtils(schedulerDate);
        } else {
            int i4 = ICustomTabsCallback + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            strColorUtils = null;
        }
        iViewToggleMessage.ColorUtils(footerInfo, iWakelockPlusApiCompanioncodec2, strColorUtils, "Valor do Resgate");
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCodec = p0;
        this.ArtificialStackFrames = p1;
        int iFlutterError = org.koin.androidx.viewmodel.R.FlutterError();
        RedemptionFlowContract.IView.DefaultImpls.IsEnabledMessageCompanion$default(ToggleMessage(), new InvestmentSummary((List) FlutterError(-2083126608, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this}, iFlutterError, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 2083126613)), "Resumo do Resgate", null, null, 12, null);
        int i2 = ICustomTabsCallback + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DateValidatorCallback dateValidatorCallback = (DateValidatorCallback) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        ICustomTabsCallback = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallback + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallback + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(String p0, final DateValidatorCallback p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<DateValid> singleSubscribeOn = this.FlutterError.ColorUtils(p0).observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$m_89nkR0f2YowHmMuctORRyYrDo = TreasuryRedemptionFlowPresenter.$r8$lambda$m_89nkR0f2YowHmMuctORRyYrDo(p1, (Disposable) obj);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$m_89nkR0f2YowHmMuctORRyYrDo;
            }
        };
        Single<DateValid> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryRedemptionFlowPresenter.$r8$lambda$lk63FU636L9ui5ULBgKE2PvEHhs(function1, obj);
                int i5 = IsEnabledMessage + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 66 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$FrQo9zLdbkgC2cx00GbMBhyMmXk(p1, (DateValid) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$FrQo9zLdbkgC2cx00GbMBhyMmXk = TreasuryRedemptionFlowPresenter.$r8$lambda$FrQo9zLdbkgC2cx00GbMBhyMmXk(p1, (DateValid) obj);
                int i4 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$FrQo9zLdbkgC2cx00GbMBhyMmXk;
            }
        };
        Consumer<? super DateValid> consumer = new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryRedemptionFlowPresenter.m327$r8$lambda$Glh_lf2bshe8WlOqpy33Ny9xT8(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$psb8jcn1puIgEIpJVITXt2RAiho(p1, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$psb8jcn1puIgEIpJVITXt2RAiho = TreasuryRedemptionFlowPresenter.$r8$lambda$psb8jcn1puIgEIpJVITXt2RAiho(p1, (Throwable) obj);
                int i4 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$psb8jcn1puIgEIpJVITXt2RAiho;
            }
        };
        singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasuryRedemptionFlowPresenter.$r8$lambda$cP3Q0l5EgaWrzWtOaoIbU8m4ZIQ(function13, obj);
                if (i4 == 0) {
                    int i5 = 20 / 0;
                }
            }
        });
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(DateValidatorCallback dateValidatorCallback, DateValid dateValid) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.FlutterError(dateValid.isValidDate(), dateValid.getCalendarDate());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(DateValidatorCallback dateValidatorCallback) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
            dateValidatorCallback.ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private int WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.getValidations().getSchedulerDate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.IsEnabledMessage.getValidations().getSchedulerDate() != null) {
            return 4;
        }
        int i3 = ICustomTabsCallback + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return 3;
    }

    private List<List<String>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor líquido do resgate*", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.WakelockPlusApi))}));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter = (TreasuryRedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        String strIsEnabledMessage = treasuryRedemptionFlowPresenter.IsEnabledMessage();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Ativo");
        arrayList2.add(strIsEnabledMessage);
        arrayList.add(arrayList2);
        arrayList.addAll(treasuryRedemptionFlowPresenter.IsEnabledMessage.getAdditionalData());
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor líquido do resgate*", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(treasuryRedemptionFlowPresenter.WakelockPlusApi))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data do resgate", treasuryRedemptionFlowPresenter.WakelockPlusApiCodec}));
        int i2 = ICustomTabsCallback + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage().ColorUtils();
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter = (TreasuryRedemptionFlowPresenter) objArr[0];
        ArrayList<Key> arrayList = (ArrayList) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        treasuryRedemptionFlowPresenter.ColorUtilsCompanion(arrayList);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final void ColorUtilsCompanion(ArrayList<Key> p0) {
        String strToggleMessage;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TreasuryOrderRequest treasuryOrder = this.IsEnabledMessage.getTreasuryOrder();
        if (treasuryOrder != null) {
            treasuryOrder.setAssetValue(Double.valueOf(this.WakelockPlusApi));
        }
        TreasuryOrderRequest treasuryOrder2 = this.IsEnabledMessage.getTreasuryOrder();
        if (treasuryOrder2 != null) {
            if (this.ArtificialStackFrames) {
                strToggleMessage = KotlinExtensionsKt.ToggleMessage(this.WakelockPlusApiCodec);
            } else {
                int i2 = ICustomTabsCallback + 125;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                int i3 = i2 % 2;
                strToggleMessage = null;
            }
            treasuryOrder2.setInitialDateOperation(strToggleMessage);
        }
        TreasuryOrderRequest treasuryOrder3 = this.IsEnabledMessage.getTreasuryOrder();
        if (treasuryOrder3 != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
            ICustomTabsCallback = i4 % 128;
            if (i4 % 2 == 0) {
                treasuryOrder3.setQuantity(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
                throw null;
            }
            treasuryOrder3.setQuantity(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
            int i5 = ICustomTabsCallback + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 / 2;
            }
        }
        TreasuryOrderRequest treasuryOrder4 = this.IsEnabledMessage.getTreasuryOrder();
        if (treasuryOrder4 != null) {
            ArrayList<Key> arrayList = p0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            int i7 = ICustomTabsCallback + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 % 4;
            }
            while (it.hasNext()) {
                arrayList2.add(((Key) it.next()).getId());
            }
            treasuryOrder4.setSignatureKeys(arrayList2);
        }
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        TreasuryOrderRequest treasuryOrder5 = this.IsEnabledMessage.getTreasuryOrder();
        Intrinsics.checkNotNull(treasuryOrder5);
        iViewToggleMessage.ColorUtilsCompanion(treasuryOrder5, this.ArtificialStackFrames);
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtils(TreasuryOrderRequest p0, boolean p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            FlutterError(-1458404496, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this, p0, Boolean.valueOf(p1), p2, Integer.valueOf(p3)}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 1458404498);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FlutterError(-1458404496, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this, p0, Boolean.valueOf(p1), p2, Integer.valueOf(p3)}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 1458404498);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter = (TreasuryRedemptionFlowPresenter) objArr[0];
        final TreasuryOrderRequest treasuryOrderRequest = (TreasuryOrderRequest) objArr[1];
        final boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        String str = (String) objArr[3];
        int iIntValue = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = treasuryRedemptionFlowPresenter.ToggleMessage;
        Single<Pair<Integer, CreateOrderGenericResponse>> singleSubscribeOn = treasuryRedemptionFlowPresenter.FlutterError.IsEnabledMessageCompanion(treasuryOrderRequest, str, iIntValue).observeOn(treasuryRedemptionFlowPresenter.IsEnabledMessageCompanion).subscribeOn(treasuryRedemptionFlowPresenter.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$8MQV4xSjSlmAi8p8WHl8dyr87Aw(this.IsEnabledMessageCompanion, (Disposable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$8MQV4xSjSlmAi8p8WHl8dyr87Aw = TreasuryRedemptionFlowPresenter.$r8$lambda$8MQV4xSjSlmAi8p8WHl8dyr87Aw(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i4 = ColorUtils + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$8MQV4xSjSlmAi8p8WHl8dyr87Aw;
            }
        };
        Single<Pair<Integer, CreateOrderGenericResponse>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryRedemptionFlowPresenter.m325$r8$lambda$1o4bOVp56qDze9Vt01eNE5YFxw(function1, obj);
                if (i4 != 0) {
                    int i5 = 74 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$Fqr9_EwIjr2uhMciwMztdMmAgyA(this.IsEnabledMessageCompanion);
                    int i4 = 56 / 0;
                } else {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$Fqr9_EwIjr2uhMciwMztdMmAgyA(this.IsEnabledMessageCompanion);
                }
                int i5 = ColorUtilsCompanion + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$NDAvdyk0eLak0vxO0kEstXHXhKY = TreasuryRedemptionFlowPresenter.$r8$lambda$NDAvdyk0eLak0vxO0kEstXHXhKY(this.ColorUtils, treasuryOrderRequest, zBooleanValue, (Pair) obj);
                int i5 = IsEnabledMessageCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 57 / 0;
                }
                return unit$r8$lambda$NDAvdyk0eLak0vxO0kEstXHXhKY;
            }
        };
        Consumer<? super Pair<Integer, CreateOrderGenericResponse>> consumer = new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryRedemptionFlowPresenter.m326$r8$lambda$23zi3B7OYOBtRTDACDHHpF3WZU(function12, obj);
                int i5 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryRedemptionFlowPresenter.m328$r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3cEM(this.FlutterError, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM328$r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3cEM = TreasuryRedemptionFlowPresenter.m328$r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3cEM(this.FlutterError, (Throwable) obj);
                int i4 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitM328$r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3cEM;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.TreasuryRedemptionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    TreasuryRedemptionFlowPresenter.$r8$lambda$jNKw2tr9_io9gVgrvrJCF7nrTB8(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                TreasuryRedemptionFlowPresenter.$r8$lambda$jNKw2tr9_io9gVgrvrJCF7nrTB8(function13, obj);
                int i4 = IsEnabledMessageCompanion + 87;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
        treasuryRedemptionFlowPresenter.ToggleMessage().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
            treasuryRedemptionFlowPresenter.ToggleMessage().hideLoadingNow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
        treasuryRedemptionFlowPresenter.ToggleMessage().hideLoadingNow();
        int i3 = ICustomTabsCallback + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
        if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            ((CreateOrderGenericResponse) pair.getSecond()).getId();
            treasuryRedemptionFlowPresenter.ColorUtils(treasuryOrderRequest, z);
        } else {
            Object obj = null;
            if (!(!KotlinExtensionsKt.ColorUtilsCompanion(((Number) pair.getFirst()).intValue()))) {
                int i2 = ICustomTabsCallback + 103;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                if (i2 % 2 != 0) {
                    ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
                    obj.hashCode();
                    throw null;
                }
                String message = ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
                if (message != null) {
                    int i3 = ICustomTabsCallback + 17;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                    int i4 = i3 % 2;
                    treasuryRedemptionFlowPresenter.ToggleMessage().ColorUtils(message);
                }
            } else if (!(!KotlinExtensionsKt.IsEnabledMessageCompanion(((Number) pair.getFirst()).intValue()))) {
                int i5 = ICustomTabsCallback + 115;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                int i6 = i5 % 2;
                treasuryRedemptionFlowPresenter.ToggleMessage().IsEnabledMessage();
            } else {
                RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(treasuryRedemptionFlowPresenter.ToggleMessage(), null, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter) {
        RedemptionFlowContract.IView iViewToggleMessage;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
            iViewToggleMessage = treasuryRedemptionFlowPresenter.ToggleMessage();
            i = 0;
        } else {
            Intrinsics.checkNotNullParameter(treasuryRedemptionFlowPresenter, "");
            iViewToggleMessage = treasuryRedemptionFlowPresenter.ToggleMessage();
            i = 1;
        }
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(iViewToggleMessage, null, i, null);
        treasuryRedemptionFlowPresenter.ToggleMessage().hideLoadingNow();
        return Unit.INSTANCE;
    }

    private final void ColorUtils(TreasuryOrderRequest treasuryOrderRequest, boolean z) {
        String str;
        int i = 2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor do resgate", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.WakelockPlusApi))}));
        if (z) {
            arrayList2.add(new EventStatus("Solicitação", "Resgate solicitado.", true));
            arrayList2.add(new EventStatus("Resgate", "O resgate será processado até às 14:30 do dia agendado.", true));
            arrayList2.add(new EventStatus("Cotização", "A cotização de resgate acontecerá de acordo com o regulamento do fundo.", true));
            arrayList2.add(new EventStatus("Liquidação", "A liquidação financeira acontecerá de acordo com o regulamento do fundo.", true));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data de agendamento", this.WakelockPlusApiCodec}));
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            str = "Agendamento de resgate realizado com sucesso.";
        } else {
            arrayList2.add(new EventStatus("Solicitação", "O resgate será processado até às 14h.", true));
            arrayList2.add(new EventStatus("Cotização", "A cotização de resgate acontecerá de acordo com o regulamento do fundo.", true));
            arrayList2.add(new EventStatus("Liquidação", "A liquidação financeira acontecerá de acordo com o regulamento do fundo.", false));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data do resgate", this.WakelockPlusApiCodec}));
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            str = "Solicitação de resgate realizada com sucesso.";
        }
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(ToggleMessage(), new SuccessViewInfo(str, strIsEnabledMessage, arrayList, arrayList2, "Os resgates solicitados até às 14:30 (em dias úteis) serão processados no mesmo dia e, caso sejam solicitados após esse horário ou em dias não úteis, serão processados até às 14:30 do dia útil subsequente"), OrderProductValidationKt.ColorUtilsCompanion(treasuryOrderRequest.getSignatureKeys()), null, 4, null);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/funds/TreasuryRedemptionFlowPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter = (TreasuryRedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IView iView = treasuryRedemptionFlowPresenter.ColorUtilsCompanion;
        if (i3 == 0) {
            return iView;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError(double p0, ValuePickerListener p1) {
        FlutterError(-2064468751, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this, Double.valueOf(p0), p1}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 2064468754);
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError(ArrayList<Key> p0) {
        int iFlutterError = org.koin.androidx.viewmodel.R.FlutterError();
        FlutterError(375674818, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this, p0}, iFlutterError, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), -375674814);
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final RedemptionFlowContract.IView ToggleMessage() {
        return (RedemptionFlowContract.IView) FlutterError(82683737, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), -82683737);
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtils;
        int i5 = i3 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final Unit FlutterError(DateValidatorCallback dateValidatorCallback) {
        return (Unit) FlutterError(274371630, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{dateValidatorCallback}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), -274371629);
    }

    private final void FlutterError(TreasuryOrderRequest p0, boolean p1, String p2, int p3) {
        FlutterError(-1458404496, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this, p0, Boolean.valueOf(p1), p2, Integer.valueOf(p3)}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 1458404498);
    }

    private final List<List<String>> ToggleMessageCompanion() {
        return (List) FlutterError(-2083126608, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{this}, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), 2083126613);
    }

    static {
        int i = _CREATION + 25;
        _BOUNDARY = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$psb8jcn1puIgEIpJVITXt2RAiho(DateValidatorCallback dateValidatorCallback, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(dateValidatorCallback);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$m_89nkR0f2YowHmMuctORRyYrDo(DateValidatorCallback dateValidatorCallback, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = org.koin.androidx.viewmodel.R.FlutterError();
        Unit unit = (Unit) FlutterError(274371630, org.koin.androidx.viewmodel.R.FlutterError(), new Object[]{dateValidatorCallback}, iFlutterError, org.koin.androidx.viewmodel.R.FlutterError(), org.koin.androidx.viewmodel.R.FlutterError(), -274371629);
        int i4 = ICustomTabsCallback + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void $r8$lambda$lk63FU636L9ui5ULBgKE2PvEHhs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$jNKw2tr9_io9gVgrvrJCF7nrTB8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$cP3Q0l5EgaWrzWtOaoIbU8m4ZIQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$NDAvdyk0eLak0vxO0kEstXHXhKY(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryRedemptionFlowPresenter, treasuryOrderRequest, z, pair);
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        int i5 = ICustomTabsCallback + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3-cEM, reason: not valid java name */
    public static /* synthetic */ Unit m328$r8$lambda$ICRuc49ZCfI0ynTdEqB0yK3cEM(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(treasuryRedemptionFlowPresenter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$Glh_lf2bshe8WlOqp-y33Ny9xT8, reason: not valid java name */
    public static /* synthetic */ void m327$r8$lambda$Glh_lf2bshe8WlOqpy33Ny9xT8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsCallback + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$FrQo9zLdbkgC2cx00GbMBhyMmXk(DateValidatorCallback dateValidatorCallback, DateValid dateValid) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(dateValidatorCallback, dateValid);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(dateValidatorCallback, dateValid);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$Fqr9_EwIjr2uhMciwMztdMmAgyA(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(treasuryRedemptionFlowPresenter);
        int i4 = ICustomTabsCallback + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$8MQV4xSjSlmAi8p8WHl8dyr87Aw(TreasuryRedemptionFlowPresenter treasuryRedemptionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(treasuryRedemptionFlowPresenter);
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$23zi3B7OYOBtRTDACDHH-pF3WZU, reason: not valid java name */
    public static /* synthetic */ void m326$r8$lambda$23zi3B7OYOBtRTDACDHHpF3WZU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallback + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$1o4bOVp56qDze9Vt01eNE5YF-xw, reason: not valid java name */
    public static /* synthetic */ void m325$r8$lambda$1o4bOVp56qDze9Vt01eNE5YFxw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
    }
}
