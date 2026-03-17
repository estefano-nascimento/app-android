package br.com.xp.productoperations.redemption.presentation.funds;

import br.com.topaz.g0.f;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DoubleExtKt;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0 ¢\u0006\u0004\b!\u0010\"J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020#H\u0016¢\u0006\u0004\b\u001b\u0010$J\u001b\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0%H\u0002¢\u0006\u0004\b&\u0010\"J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010\u0014J'\u0010\u0019\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*H\u0016¢\u0006\u0004\b\u0019\u0010+J'\u0010\u0015\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020)0(j\b\u0012\u0004\u0012\u00020)`*H\u0016¢\u0006\u0004\b\u0015\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J/\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010/J)\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020#2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u00100R\u001a\u0010'\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u00105R\u001a\u0010\u0019\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b\u001b\u0010-R\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u00107R\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u001f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u00109R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010:R\u0014\u00108\u001a\u00020\u00178\u0002X\u0083D¢\u0006\u0006\n\u0004\b'\u0010;R\u0016\u0010,\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010;R\u0016\u0010=\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010@\u001a\u00020>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u0016\u0010A\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010;R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u00106R\u0016\u0010!\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010;R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u00106R\u0016\u0010D\u001a\u00020#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u0010C"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/funds/FixedIncomeRedemptionFlowPresenter;", "Lbr/com/xp/productoperations/redemption/presentation/BaseRedemptionPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "p6", "", "p7", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;I)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "ArtificialStackFrames", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "FlutterError", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "IsEnabledMessage", "(D)V", "", "(Ljava/lang/Number;D)V", "ToggleMessageCompanion", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/util/List;", "", "(Ljava/lang/String;Z)V", "", "WakelockPlusApiCompanion", "ColorUtils", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Messages_gKt", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ZLjava/lang/String;I)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Z)V", "_BOUNDARY", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "ToggleMessage", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Ljava/lang/String;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "WakelockPlusApi", "Lio/reactivex/Scheduler;", "I", "D", "ICustomTabsCallback", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "ICustomTabsCallbackDefault", "Z", "_CREATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeRedemptionFlowPresenter extends BaseRedemptionPresenter {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private double Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final double WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private double WakelockPlusApiCompanioncodec2;
    private final RedemptionFlowContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean _CREATION;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private String ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final OrderProductValidation ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private double WakelockPlusApiCodec;
    private double WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private String ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final RedemptionFlowContract.IView ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8 | i3);
        int i10 = ~i3;
        int i11 = (~(i7 | i10)) | (~(i8 | i6 | i3));
        int i12 = (~(i3 | i7)) | (~(i8 | i10));
        int i13 = i6 + i + i4 + ((-1255669517) * i2) + (533247121 * i5);
        int i14 = i13 * i13;
        int i15 = ((i6 * (-1895547823)) - 858849280) + ((-1895547823) * i) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i4) + (760610816 * i2) + ((-1057882112) * i5) + (1344208896 * i14);
        int i16 = ((i6 * (-122328301)) - 2132886715) + (i * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i4 * (-122328029)) + (i2 * (-1196579527)) + (i5 * 656595923) + (i14 * 138215424);
        int i17 = i15 + (i16 * i16 * (-833028096));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedIncomeRedemptionFlowPresenter(RedemptionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, RedemptionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, String str2, int i) {
        super(iView, str, orderProductValidation);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtils = iView;
        this.ColorUtilsCompanion = orderProductValidation;
        this.FlutterError = str;
        this.IsEnabledMessage = iInteractor;
        this.IsEnabledMessageCompanion = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.WakelockPlusApiCompanion = str2;
        this.ToggleMessage = i;
        double d = this.WakelockPlusApi;
        this.Messages_gKt = d;
        this.WakelockPlusApiCompanioncodec2 = d;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new CompositeDisposable();
        this.WakelockPlusApiCodec = this.WakelockPlusApi;
        this.ArtificialStackFrames = "";
        this.ICustomTabsCallbackDefault = "";
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter = (FixedIncomeRedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            fixedIncomeRedemptionFlowPresenter.WakelockPlusApi().getValidations().getDuplicateOrder();
            obj.hashCode();
            throw null;
        }
        String duplicateOrder = fixedIncomeRedemptionFlowPresenter.WakelockPlusApi().getValidations().getDuplicateOrder();
        if (duplicateOrder != null) {
            int i3 = CoroutineDebuggingKt + 93;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
            fixedIncomeRedemptionFlowPresenter.ToggleMessage().IsEnabledMessage(duplicateOrder);
        } else {
            fixedIncomeRedemptionFlowPresenter.ArtificialStackFrames();
            int i5 = CoroutineDebuggingKt + 49;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
        }
        String schedulerDate = fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion.getValidations().getSchedulerDate();
        if (schedulerDate == null) {
            schedulerDate = "";
        }
        fixedIncomeRedemptionFlowPresenter.ArtificialStackFrames = schedulerDate;
        int i7 = CoroutineDebuggingKt + 17;
        ICustomTabsCallbackDefault = i7 % 128;
        if (i7 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 95;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames();
        int i4 = ICustomTabsCallbackDefault + 119;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Double maximumQuantity = this.ColorUtilsCompanion.getValidations().getMaximumQuantity();
        Intrinsics.checkNotNull(maximumQuantity);
        double dDoubleValue = maximumQuantity.doubleValue();
        Double unityPrice = this.ColorUtilsCompanion.getValidations().getUnityPrice();
        Intrinsics.checkNotNull(unityPrice);
        this.WakelockPlusApiCompanioncodec2 = dDoubleValue * unityPrice.doubleValue();
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        OrderProductValidation orderProductValidation = this.ColorUtilsCompanion;
        Double totalRedemption = orderProductValidation.getValidations().getTotalRedemption();
        Intrinsics.checkNotNull(totalRedemption);
        iViewToggleMessage.ColorUtils(orderProductValidation, totalRedemption.doubleValue(), "", "Valor do resgate:", this.WakelockPlusApiCompanioncodec2);
        int i4 = ICustomTabsCallbackDefault + 79;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError(double p0, ValuePickerListener p1) {
        double dDoubleValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.ColorUtilsCompanion.getValidations().getUnityPrice() == null || WakelockPlusApi().getValidations().getMinimumQuantity() == null) {
            throw null;
        }
        int i2 = CoroutineDebuggingKt + 109;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtilsCompanion.getValidations().getShouldTruncateValue()) {
            int i4 = ICustomTabsCallbackDefault + 7;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            Double unityPrice = this.ColorUtilsCompanion.getValidations().getUnityPrice();
            Double dValueOf = unityPrice != null ? Double.valueOf(DoubleExtKt.IsEnabledMessage(unityPrice.doubleValue())) : null;
            Intrinsics.checkNotNull(dValueOf);
            dDoubleValue = dValueOf.doubleValue();
            int i6 = ICustomTabsCallbackDefault + 49;
            CoroutineDebuggingKt = i6 % 128;
            int i7 = i6 % 2;
        } else {
            Double unityPrice2 = this.ColorUtilsCompanion.getValidations().getUnityPrice();
            Intrinsics.checkNotNull(unityPrice2);
            dDoubleValue = unityPrice2.doubleValue();
        }
        if (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion.getValidations().getTotalRedemption())) {
            int i8 = CoroutineDebuggingKt + 75;
            ICustomTabsCallbackDefault = i8 % 128;
            if (i8 % 2 != 0) {
                throw null;
            }
            if (p0 < dDoubleValue) {
                ValuePickerListener.DefaultImpls.FlutterError$default(p1, "Valor menor que a movimentação mínima", false, 2, null);
                return;
            }
            Double totalRedemption = this.ColorUtilsCompanion.getValidations().getTotalRedemption();
            Intrinsics.checkNotNull(totalRedemption);
            if (p0 > totalRedemption.doubleValue()) {
                ValuePickerListener.DefaultImpls.FlutterError$default(p1, "Valor maior que a saldo disponível", false, 2, null);
                return;
            }
        }
        p1.ColorUtils();
        int i9 = CoroutineDebuggingKt + 97;
        ICustomTabsCallbackDefault = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 51 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter = (FixedIncomeRedemptionFlowPresenter) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        if (fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion.getValidations().getUnityPrice() == null || fixedIncomeRedemptionFlowPresenter.WakelockPlusApi().getValidations().getMinimumQuantity() == null) {
            throw null;
        }
        int i2 = ICustomTabsCallbackDefault + 79;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Double unityPrice = fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion.getValidations().getUnityPrice();
        Intrinsics.checkNotNull(unityPrice);
        double dDoubleValue2 = unityPrice.doubleValue();
        fixedIncomeRedemptionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1 = dDoubleValue2;
        double d = dDoubleValue / dDoubleValue2;
        fixedIncomeRedemptionFlowPresenter.WakelockPlusApiCodec = KotlinExtensionsKt.ColorUtils(d, 0);
        if (dDoubleValue % fixedIncomeRedemptionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Double minimumQuantity = fixedIncomeRedemptionFlowPresenter.WakelockPlusApi().getValidations().getMinimumQuantity();
            Intrinsics.checkNotNull(minimumQuantity);
            if (d != minimumQuantity.doubleValue()) {
                Double totalRedemption = fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion.getValidations().getTotalRedemption();
                Intrinsics.checkNotNull(totalRedemption);
                if (dDoubleValue <= totalRedemption.doubleValue()) {
                    int i4 = CoroutineDebuggingKt + 103;
                    ICustomTabsCallbackDefault = i4 % 128;
                    int i5 = i4 % 2;
                    fixedIncomeRedemptionFlowPresenter.Messages_gKt = dDoubleValue;
                    RedemptionFlowContract.IView iViewToggleMessage = fixedIncomeRedemptionFlowPresenter.ToggleMessage();
                    Double totalRedemption2 = fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion.getValidations().getTotalRedemption();
                    Intrinsics.checkNotNull(totalRedemption2);
                    iViewToggleMessage.ColorUtilsCompanion(totalRedemption2.doubleValue(), fixedIncomeRedemptionFlowPresenter.WakelockPlusApiCodec, fixedIncomeRedemptionFlowPresenter.ColorUtilsCompanion, "Posição", Double.valueOf(dDoubleValue));
                    return null;
                }
            }
        }
        String str = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(dDoubleValue);
        Intrinsics.checkNotNullExpressionValue(str, "");
        fixedIncomeRedemptionFlowPresenter.Messages_gKt = Double.parseDouble(str);
        fixedIncomeRedemptionFlowPresenter.ToggleMessageCompanion();
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        DecimalFormat decimalFormat = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US));
        this.WakelockPlusApiCodec = p0.doubleValue();
        Double unityPrice = this.ColorUtilsCompanion.getValidations().getUnityPrice();
        Intrinsics.checkNotNull(unityPrice);
        String str = decimalFormat.format(unityPrice.doubleValue() * this.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.Messages_gKt = Double.parseDouble(str);
        ToggleMessageCompanion();
        int i2 = ICustomTabsCallbackDefault + 45;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 35;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        if (!StringsKt.isBlank(this.ArtificialStackFrames)) {
            this.ICustomTabsCallbackDefault = this.ArtificialStackFrames;
            ToggleMessage().ColorUtils(new FooterInfo(WakelockPlusApiCompanionExternalSyntheticLambda1()), 1, this.ArtificialStackFrames, "Resumo do resgate");
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "");
        this.ICustomTabsCallbackDefault = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar});
        RedemptionFlowContract.IView.DefaultImpls.IsEnabledMessageCompanion$default(ToggleMessage(), new InvestmentSummary(WakelockPlusApiCompanion()), "Resumo do resgate", null, null, 12, null);
        int i4 = ICustomTabsCallbackDefault + 105;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private List<List<String>> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor bruto do resgate", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.Messages_gKt))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf((int) this.WakelockPlusApiCodec)}));
        int i2 = CoroutineDebuggingKt + 95;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ICustomTabsCallbackDefault = p0;
        this._CREATION = p1;
        RedemptionFlowContract.IView.DefaultImpls.IsEnabledMessageCompanion$default(ToggleMessage(), new InvestmentSummary(WakelockPlusApiCompanion()), "Resumo do resgate", null, null, 12, null);
        int i2 = ICustomTabsCallbackDefault + 63;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final List<List<String>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        String strIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Ativo");
        arrayList2.add(strIsEnabledMessage);
        arrayList.add(arrayList2);
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor bruto do resgate", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.Messages_gKt))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade a ser resgatada", String.valueOf((int) this.WakelockPlusApiCodec)}));
        Double unityPrice = this.ColorUtilsCompanion.getValidations().getUnityPrice();
        Intrinsics.checkNotNull(unityPrice);
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Preço unitário", String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(KotlinExtensionsKt.IsEnabledMessage(unityPrice.doubleValue()))))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da solicitação", this.ICustomTabsCallbackDefault}));
        int i2 = CoroutineDebuggingKt + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 87;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage().ColorUtils();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 125;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0);
        int i3 = ICustomTabsCallbackDefault + 35;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final void ColorUtilsCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FixedIncomeOrderRequest fixedIncomeOrder = WakelockPlusApi().getFixedIncomeOrder();
        if (fixedIncomeOrder != null) {
            int i2 = CoroutineDebuggingKt + 93;
            ICustomTabsCallbackDefault = i2 % 128;
            if (i2 % 2 != 0) {
                fixedIncomeOrder.setAssetQuantity(Integer.valueOf((int) this.WakelockPlusApiCodec));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fixedIncomeOrder.setAssetQuantity(Integer.valueOf((int) this.WakelockPlusApiCodec));
            int i3 = ICustomTabsCallbackDefault + 5;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
        }
        FixedIncomeOrderRequest fixedIncomeOrder2 = WakelockPlusApi().getFixedIncomeOrder();
        if (fixedIncomeOrder2 != null) {
            ArrayList<Key> arrayList = p0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                int i5 = CoroutineDebuggingKt + 109;
                ICustomTabsCallbackDefault = i5 % 128;
                int i6 = i5 % 2;
                arrayList2.add(((Key) it.next()).getId());
            }
            fixedIncomeOrder2.setSignatureKeys(arrayList2);
        }
        FixedIncomeOrderRequest fixedIncomeOrder3 = WakelockPlusApi().getFixedIncomeOrder();
        if (fixedIncomeOrder3 != null) {
            int i7 = CoroutineDebuggingKt + 11;
            ICustomTabsCallbackDefault = i7 % 128;
            int i8 = i7 % 2;
            fixedIncomeOrder3.setOrderTrackId(WakelockPlusApi().getOrderTrackId());
        }
        RedemptionFlowContract.IView iViewToggleMessage = ToggleMessage();
        FixedIncomeOrderRequest fixedIncomeOrder4 = this.ColorUtilsCompanion.getFixedIncomeOrder();
        Intrinsics.checkNotNull(fixedIncomeOrder4);
        iViewToggleMessage.ColorUtils(fixedIncomeOrder4, this._CREATION);
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final String Messages_gKt() {
        String str;
        int i = 2 % 2;
        double d = this.Messages_gKt;
        Double maximumQuantity = this.ColorUtilsCompanion.getValidations().getMaximumQuantity();
        Intrinsics.checkNotNull(maximumQuantity);
        if (d == maximumQuantity.doubleValue()) {
            int i2 = CoroutineDebuggingKt + 91;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            str = "T";
        } else {
            int i4 = CoroutineDebuggingKt + 29;
            ICustomTabsCallbackDefault = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 4;
            }
            str = CoreConstants.Wrapper.Type.REACT_NATIVE;
        }
        int i6 = CoroutineDebuggingKt + 121;
        ICustomTabsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(final FixedIncomeOrderRequest p0, final boolean p1, final String p2, final int p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object obj2 = null;
                boolean z$r8$lambda$l74rPjDWSv88WqTu46_8nfpOMRg = FixedIncomeRedemptionFlowPresenter.$r8$lambda$l74rPjDWSv88WqTu46_8nfpOMRg((Pair) obj);
                if (i4 == 0) {
                    Boolean.valueOf(z$r8$lambda$l74rPjDWSv88WqTu46_8nfpOMRg);
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(z$r8$lambda$l74rPjDWSv88WqTu46_8nfpOMRg);
                int i5 = ColorUtils + 57;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolValueOf;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Maybe<Pair<Boolean, Customer>> maybeFilter = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return FixedIncomeRedemptionFlowPresenter.$r8$lambda$H9sx9VnUGoA8PXavS5xyY2VOC2k(function12, obj);
                }
                FixedIncomeRedemptionFlowPresenter.$r8$lambda$H9sx9VnUGoA8PXavS5xyY2VOC2k(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$3iNVhNTNzmv0i_buJa5p_qLNEBQ = FixedIncomeRedemptionFlowPresenter.$r8$lambda$3iNVhNTNzmv0i_buJa5p_qLNEBQ(this.IsEnabledMessage, p0, p2, p3, (Pair) obj);
                int i5 = WakelockPlusApiCompanion + 7;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSource$r8$lambda$3iNVhNTNzmv0i_buJa5p_qLNEBQ;
                }
                throw null;
            }
        };
        Single singleSubscribeOn = maybeFilter.flatMapSingle(new Function() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceM319$r8$lambda$0qEmdrEUsy6Tw6R1dQN3BEZ0UI = FixedIncomeRedemptionFlowPresenter.m319$r8$lambda$0qEmdrEUsy6Tw6R1dQN3BEZ0UI(function12, obj);
                int i5 = FlutterError + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceM319$r8$lambda$0qEmdrEUsy6Tw6R1dQN3BEZ0UI;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeRedemptionFlowPresenter.$r8$lambda$UfrhEW1bz3usHQiaNCezufDYac4(this.IsEnabledMessageCompanion, (Disposable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$UfrhEW1bz3usHQiaNCezufDYac4 = FixedIncomeRedemptionFlowPresenter.$r8$lambda$UfrhEW1bz3usHQiaNCezufDYac4(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i4 = IsEnabledMessage + 59;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$UfrhEW1bz3usHQiaNCezufDYac4;
            }
        };
        Single singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeRedemptionFlowPresenter.m321$r8$lambda$NUq9L7ahyFHDxEXxWAYrqy7RHY(function13, obj);
                int i5 = IsEnabledMessageCompanion + 7;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeRedemptionFlowPresenter.m320$r8$lambda$BTQpS_DEkgH72c8HMBnMkzKqUg(this.ColorUtilsCompanion);
                int i5 = FlutterError + 83;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$k5orCTlAtumPQxPNghTPZE4CYTo = FixedIncomeRedemptionFlowPresenter.$r8$lambda$k5orCTlAtumPQxPNghTPZE4CYTo(this.ColorUtils, p0, p1, (Pair) obj);
                int i5 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$k5orCTlAtumPQxPNghTPZE4CYTo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeRedemptionFlowPresenter.m323$r8$lambda$pwo7quY_DR_pdVMdeWt5wtTcs(function14, obj);
                    int i4 = 36 / 0;
                } else {
                    FixedIncomeRedemptionFlowPresenter.m323$r8$lambda$pwo7quY_DR_pdVMdeWt5wtTcs(function14, obj);
                }
                int i5 = ColorUtilsCompanion + 109;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$cgElEzOyQ36rAIiT3omhNaaIqtg = FixedIncomeRedemptionFlowPresenter.$r8$lambda$cgElEzOyQ36rAIiT3omhNaaIqtg(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$cgElEzOyQ36rAIiT3omhNaaIqtg;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeRedemptionFlowPresenter.m322$r8$lambda$UHCiekwL0GE9LeLda1DhjTDGRE(function15, obj);
                int i5 = FlutterError + 81;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = CoroutineDebuggingKt + 97;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final boolean ColorUtils(Pair pair) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 21;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i4 = ICustomTabsCallbackDefault + 93;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ICustomTabsCallbackDefault + 49;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 97;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtils(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, String str, int i, Pair pair) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 29;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeRedemptionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, BaseOrderResponse>> singleIsEnabledMessage = fixedIncomeRedemptionFlowPresenter.IsEnabledMessage.IsEnabledMessage(fixedIncomeOrderRequest, (Customer) pair.getSecond(), str, i);
        int i5 = ICustomTabsCallbackDefault + 113;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    private static final Unit ColorUtils(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 117;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeRedemptionFlowPresenter, "");
            fixedIncomeRedemptionFlowPresenter.ToggleMessage().showLoading();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeRedemptionFlowPresenter, "");
        fixedIncomeRedemptionFlowPresenter.ToggleMessage().showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = CoroutineDebuggingKt + 55;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 123;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 21 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsCallbackDefault + 23;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeRedemptionFlowPresenter, "");
        fixedIncomeRedemptionFlowPresenter.ToggleMessage().hideLoadingNow();
        int i4 = ICustomTabsCallbackDefault + 107;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 45;
        ICustomTabsCallbackDefault = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 69;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 17;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3 A[PHI: r1 r15
      0x00c3: PHI (r1v4 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView) = 
      (r1v3 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView)
      (r1v7 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView)
     binds: [B:20:0x00c1, B:17:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r15v14 br.com.xp.base.ResponseStatus) = (r15v13 br.com.xp.base.ResponseStatus), (r15v20 br.com.xp.base.ResponseStatus) binds: [B:20:0x00c1, B:17:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9 A[PHI: r1
      0x00c9: PHI (r1v6 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView) = 
      (r1v3 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView)
      (r1v4 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView)
      (r1v7 br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView)
     binds: [B:20:0x00c1, B:22:0x00c7, B:17:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.funds.FixedIncomeRedemptionFlowPresenter.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit IsEnabledMessage(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 85;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeRedemptionFlowPresenter, "");
        th.printStackTrace();
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(fixedIncomeRedemptionFlowPresenter.ToggleMessage(), null, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 83;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z) {
        String str;
        int i = 2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor do resgate", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.Messages_gKt))}));
        if (z) {
            arrayList2.add(new EventStatus("Solicitação", "Resgate solicitado.", true));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data de solicitação", this.ICustomTabsCallbackDefault}));
            str = "Agendamento de resgate realizado com sucesso.";
        } else {
            arrayList2.add(new EventStatus("Solicitação", "O resgate será processado.", true));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da solicitação", this.ICustomTabsCallbackDefault}));
            str = "Solicitação de resgate realizada com sucesso.";
        }
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(ToggleMessage(), new SuccessViewInfo(str, strIsEnabledMessage, arrayList, arrayList2, "As informações sobre seu saldo e posição serão atualizadas após a liquidação do resgate."), OrderProductValidationKt.ColorUtilsCompanion(fixedIncomeOrderRequest.getSignatureKeys()), null, 4, null);
        int i2 = ICustomTabsCallbackDefault + 63;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter = (FixedIncomeRedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 55;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        String str = fixedIncomeRedemptionFlowPresenter.FlutterError;
        if (i3 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(double p0) {
        ColorUtilsCompanion(-555673029, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 555673033, new Object[]{this, Double.valueOf(p0)});
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(-67299223, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 67299223, new Object[]{this});
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final RedemptionFlowContract.IView ToggleMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IView iView = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return iView;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final String IsEnabledMessage() {
        return (String) ColorUtilsCompanion(-1783097536, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 1783097538, new Object[]{this});
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        ColorUtilsCompanion(1568239153, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -1568239150, new Object[]{function1, obj});
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Pair pair) {
        return (Unit) ColorUtilsCompanion(-1690156028, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 1690156029, new Object[]{fixedIncomeRedemptionFlowPresenter, fixedIncomeOrderRequest, Boolean.valueOf(z), pair});
    }

    /* JADX INFO: renamed from: $r8$lambda$pwo7quY_D-R_pdVMdeWt5w-tTcs, reason: not valid java name */
    public static /* synthetic */ void m323$r8$lambda$pwo7quY_DR_pdVMdeWt5wtTcs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 47;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(1568239153, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -1568239150, new Object[]{function1, obj});
        } else {
            ColorUtilsCompanion(1568239153, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -1568239150, new Object[]{function1, obj});
            int i3 = 34 / 0;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$l74rPjDWSv88WqTu46_8nfpOMRg(Pair pair) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 71;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(pair);
        int i4 = CoroutineDebuggingKt + 119;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$k5orCTlAtumPQxPNghTPZE4CYTo(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Pair pair) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 25;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) ColorUtilsCompanion(-1690156028, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 1690156029, new Object[]{fixedIncomeRedemptionFlowPresenter, fixedIncomeOrderRequest, Boolean.valueOf(z), pair});
            int i3 = 79 / 0;
        } else {
            unit = (Unit) ColorUtilsCompanion(-1690156028, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), 1690156029, new Object[]{fixedIncomeRedemptionFlowPresenter, fixedIncomeOrderRequest, Boolean.valueOf(z), pair});
        }
        int i4 = CoroutineDebuggingKt + 111;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$cgElEzOyQ36rAIiT3omhNaaIqtg(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fixedIncomeRedemptionFlowPresenter, th);
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$UfrhEW1bz3usHQiaNCezufDYac4(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeRedemptionFlowPresenter);
        int i4 = CoroutineDebuggingKt + 15;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$UHCiekwL0GE9L-eLda1DhjTDGRE, reason: not valid java name */
    public static /* synthetic */ void m322$r8$lambda$UHCiekwL0GE9LeLda1DhjTDGRE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 17;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = CoroutineDebuggingKt + 13;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$NUq-9L7ahyFHDxEXxWAYrqy7RHY, reason: not valid java name */
    public static /* synthetic */ void m321$r8$lambda$NUq9L7ahyFHDxEXxWAYrqy7RHY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 73;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$H9sx9VnUGoA8PXavS5xyY2VOC2k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$B-TQpS_DEkgH72c8HMBnMkzKqUg, reason: not valid java name */
    public static /* synthetic */ void m320$r8$lambda$BTQpS_DEkgH72c8HMBnMkzKqUg(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(fixedIncomeRedemptionFlowPresenter);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
    }

    public static /* synthetic */ SingleSource $r8$lambda$3iNVhNTNzmv0i_buJa5p_qLNEBQ(FixedIncomeRedemptionFlowPresenter fixedIncomeRedemptionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, String str, int i, Pair pair) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 41;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(fixedIncomeRedemptionFlowPresenter, fixedIncomeOrderRequest, str, i, pair);
        int i5 = ICustomTabsCallbackDefault + 105;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$0qEmdrEUsy6-Tw6R1dQN3BEZ0UI, reason: not valid java name */
    public static /* synthetic */ SingleSource m319$r8$lambda$0qEmdrEUsy6Tw6R1dQN3BEZ0UI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 23;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 81;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }
}
