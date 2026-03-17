package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import androidx.view.LiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorActionState;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorUseCase;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewState;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import x.u;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0014J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020!0$8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010%R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020&0 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0$8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010%R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020(0 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0$8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010%R\u0016\u0010+\u001a\u00020\u00138\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b'\u0010*"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;", "p1", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "FlutterError", "()V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewAction;", "WakelockPlusApi", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonComponentState;", "ArtificialStackFrames", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Option;", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanDeactivationReasonAnalytics FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanDeactivationReasonComponentState> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanDeactivationReasonViewState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanDeactivationReasonViewAction> Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RotativeLoanDeactivationReasonErrorUseCase IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RotativeLoanDeactivationReasonRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private RotativeLoanDeactivationReasonModel.Option WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~((~i5) | i7);
        int i9 = ~(i | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i5;
        int i12 = ~(i7 | i5);
        int i13 = i3 + i5 + i2 + (1577873432 * i6) + (977123338 * i4);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i3) - 865599488) + ((-647756440) * i5) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i2) + ((-767557632) * i6) + (1290797056 * i4) + ((-539361280) * i14);
        int i16 = (i3 * (-1177406726)) + 1326046462 + (i5 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i2 * (-1177406223)) + (i6 * 1546282648) + (i4 * (-1884272278)) + (i14 * 70909952);
        int i17 = i15 + (i16 * i16 * 451280896);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? IsEnabledMessageCompanion(objArr) : WakelockPlusApiCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public RotativeLoanDeactivationReasonViewModel(RotativeLoanDeactivationReasonAnalytics rotativeLoanDeactivationReasonAnalytics, RotativeLoanDeactivationReasonRepository rotativeLoanDeactivationReasonRepository, RotativeLoanDeactivationReasonErrorUseCase rotativeLoanDeactivationReasonErrorUseCase, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonAnalytics, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonErrorUseCase, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = rotativeLoanDeactivationReasonAnalytics;
        this.ColorUtilsCompanion = rotativeLoanDeactivationReasonRepository;
        this.IsEnabledMessage = rotativeLoanDeactivationReasonErrorUseCase;
        this.ColorUtils = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ToggleMessageCompanion = new SingleLiveEvent<>();
        this.Messages_gKt = new SingleLiveEvent<>();
        this.ToggleMessage = new SingleLiveEvent<>();
        FlutterError();
    }

    public final LiveData<RotativeLoanDeactivationReasonViewState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 103;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanDeactivationReasonViewState> singleLiveEvent = this.ToggleMessageCompanion;
        int i5 = i2 + 27;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return singleLiveEvent;
    }

    public final LiveData<RotativeLoanDeactivationReasonViewAction> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            SingleLiveEvent<RotativeLoanDeactivationReasonViewAction> singleLiveEvent = this.Messages_gKt;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<RotativeLoanDeactivationReasonViewAction> singleLiveEvent2 = this.Messages_gKt;
        int i4 = i3 + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent2;
    }

    public final LiveData<RotativeLoanDeactivationReasonComponentState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 5;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanDeactivationReasonComponentState> singleLiveEvent = this.ToggleMessage;
        int i5 = i2 + 61;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return singleLiveEvent;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = (RotativeLoanDeactivationReasonViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
            rotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion.setValue(RotativeLoanDeactivationReasonViewState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        rotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion.setValue(RotativeLoanDeactivationReasonViewState.Loading.INSTANCE);
        int i3 = 61 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        SingleLiveEvent<RotativeLoanDeactivationReasonViewState> singleLiveEvent = rotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(rotativeLoanDeactivationReasonModel);
        singleLiveEvent.setValue(new RotativeLoanDeactivationReasonViewState.Success(rotativeLoanDeactivationReasonModel));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        RotativeLoanDeactivationReasonErrorUseCase rotativeLoanDeactivationReasonErrorUseCase = rotativeLoanDeactivationReasonViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        RotativeLoanDeactivationReasonErrorActionState rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion = rotativeLoanDeactivationReasonErrorUseCase.ColorUtilsCompanion(th);
        if (rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion instanceof RotativeLoanDeactivationReasonErrorActionState.OpenContractsError) {
            rotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion.setValue(new RotativeLoanDeactivationReasonViewState.DeactivationError(((RotativeLoanDeactivationReasonErrorActionState.OpenContractsError) rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion).IsEnabledMessage()));
        } else {
            if (!(rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion instanceof RotativeLoanDeactivationReasonErrorActionState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            rotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion.setValue(new RotativeLoanDeactivationReasonViewState.Error(((RotativeLoanDeactivationReasonErrorActionState.Error) rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion).IsEnabledMessage()));
            int i4 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        Single<RotativeLoanDeactivationReasonModel> singleObserveOn = this.ColorUtilsCompanion.ColorUtils().subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = RotativeLoanDeactivationReasonViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<RotativeLoanDeactivationReasonModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanDeactivationReasonViewModel.FlutterError(function1, obj);
                if (i4 != 0) {
                    int i5 = 3 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (RotativeLoanDeactivationReasonModel) obj);
                if (i4 == 0) {
                    int i5 = 58 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super RotativeLoanDeactivationReasonModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanDeactivationReasonViewModel.FlutterError(u.IsEnabledMessageCompanion(), new Object[]{function12, obj}, u.IsEnabledMessageCompanion(), 1246949663, u.IsEnabledMessageCompanion(), -1246949663, u.IsEnabledMessageCompanion());
                } else {
                    RotativeLoanDeactivationReasonViewModel.FlutterError(u.IsEnabledMessageCompanion(), new Object[]{function12, obj}, u.IsEnabledMessageCompanion(), 1246949663, u.IsEnabledMessageCompanion(), -1246949663, u.IsEnabledMessageCompanion());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanDeactivationReasonViewModel.FlutterError(u.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (Throwable) obj}, u.IsEnabledMessageCompanion(), -2127018573, u.IsEnabledMessageCompanion(), 2127018577, u.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(function13, obj);
                    int i4 = 4 / 0;
                } else {
                    RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(function13, obj);
                }
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessageCompanion(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if ((r4 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r3.ToggleMessage.setValue(new br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState.ShowTextField(r4.getHint()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r4.getHint() == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r4.getHint() == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r3.ToggleMessage.setValue(br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState.HideTextField.INSTANCE);
        r4 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion + 25;
        br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.WakelockPlusApiCompanioncodec2 = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel.Option r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            java.lang.String r1 = r4.getHint()
            r2 = 0
            int r2 = r2 / r2
            if (r1 != 0) goto L3e
            goto L29
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r3.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            java.lang.String r1 = r4.getHint()
            if (r1 != 0) goto L3e
        L29:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState> r4 = r3.ToggleMessage
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState$HideTextField r1 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState.HideTextField.INSTANCE
            r4.setValue(r1)
            int r4 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.ToggleMessageCompanion
            int r4 = r4 + 25
            int r1 = r4 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.WakelockPlusApiCompanioncodec2 = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L3c
            return
        L3c:
            r4 = 0
            throw r4
        L3e:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState> r0 = r3.ToggleMessage
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState$ShowTextField r1 = new br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonComponentState$ShowTextField
            java.lang.String r4 = r4.getHint()
            r1.<init>(r4)
            r0.setValue(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel$Option):void");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = (RotativeLoanDeactivationReasonViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
            rotativeLoanDeactivationReasonViewModel.Messages_gKt.setValue(RotativeLoanDeactivationReasonViewAction.FeedbackLoading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        rotativeLoanDeactivationReasonViewModel.Messages_gKt.setValue(RotativeLoanDeactivationReasonViewAction.FeedbackLoading.INSTANCE);
        int i3 = 27 / 0;
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit FlutterError(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        SingleLiveEvent<RotativeLoanDeactivationReasonViewAction> singleLiveEvent = rotativeLoanDeactivationReasonViewModel.Messages_gKt;
        RotativeLoanFeedbackVO rotativeLoanFeedbackVO = new RotativeLoanFeedbackVO(null, null, null, null, 15, null);
        Intrinsics.checkNotNull(rotativeLoanFeedbackModel);
        singleLiveEvent.setValue(new RotativeLoanDeactivationReasonViewAction.FeedbackSuccess(rotativeLoanFeedbackVO.map(rotativeLoanFeedbackModel, RotativeLoanFeedbackVO.AnalyticsType.DEACTIVATION)));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonViewModel, "");
        SingleLiveEvent<RotativeLoanDeactivationReasonViewAction> singleLiveEvent = rotativeLoanDeactivationReasonViewModel.Messages_gKt;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanDeactivationReasonViewAction.FeedbackError(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError(p0);
        RotativeLoanDeactivationReasonRepository rotativeLoanDeactivationReasonRepository = this.ColorUtilsCompanion;
        RotativeLoanDeactivationReasonModel.Option option = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        RotativeLoanDeactivationReasonModel.Option option2 = null;
        if (option == null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 53;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                option2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            option = null;
        }
        int id = option.getId();
        RotativeLoanDeactivationReasonModel.Option option3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (option3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            option2 = option3;
        }
        Single<RotativeLoanFeedbackModel> singleObserveOn = rotativeLoanDeactivationReasonRepository.IsEnabledMessage(id, option2.getText(), p1).subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 5;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    unit = (Unit) RotativeLoanDeactivationReasonViewModel.FlutterError(u.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, u.IsEnabledMessageCompanion(), 619416319, u.IsEnabledMessageCompanion(), -619416316, u.IsEnabledMessageCompanion());
                    int i7 = 70 / 0;
                } else {
                    unit = (Unit) RotativeLoanDeactivationReasonViewModel.FlutterError(u.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, u.IsEnabledMessageCompanion(), 619416319, u.IsEnabledMessageCompanion(), -619416316, u.IsEnabledMessageCompanion());
                }
                int i8 = ColorUtils + 63;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        Single<RotativeLoanFeedbackModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 25;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanDeactivationReasonViewModel.IsEnabledMessageCompanion(function1, obj);
                if (i7 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 15;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = this.ColorUtilsCompanion;
                RotativeLoanFeedbackModel rotativeLoanFeedbackModel = (RotativeLoanFeedbackModel) obj;
                if (i7 == 0) {
                    return RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(rotativeLoanDeactivationReasonViewModel, rotativeLoanFeedbackModel);
                }
                RotativeLoanDeactivationReasonViewModel.IsEnabledMessage(rotativeLoanDeactivationReasonViewModel, rotativeLoanFeedbackModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super RotativeLoanFeedbackModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 99;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanDeactivationReasonViewModel.ColorUtilsCompanion(function12, obj);
                int i8 = IsEnabledMessageCompanion + 121;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 13;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i7 == 0) {
                    return RotativeLoanDeactivationReasonViewModel.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonViewModel, th);
                }
                RotativeLoanDeactivationReasonViewModel.IsEnabledMessageCompanion(rotativeLoanDeactivationReasonViewModel, th);
                throw null;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanDeactivationReasonViewModel.ColorUtils(function13, obj);
                int i8 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        }));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = (RotativeLoanDeactivationReasonViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(rotativeLoanDeactivationReasonViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanDeactivationReasonViewModel, th);
        int i3 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel = (RotativeLoanDeactivationReasonViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel}, u.IsEnabledMessageCompanion(), 1955671326, u.IsEnabledMessageCompanion(), -1955671321, u.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 == 0) {
            objArr2[0] = function1;
            objArr2[1] = obj;
            FlutterError(u.IsEnabledMessageCompanion(), objArr2, u.IsEnabledMessageCompanion(), 257698160, u.IsEnabledMessageCompanion(), -257698158, u.IsEnabledMessageCompanion());
            obj2.hashCode();
            throw null;
        }
        objArr2[0] = function1;
        objArr2[1] = obj;
        FlutterError(u.IsEnabledMessageCompanion(), objArr2, u.IsEnabledMessageCompanion(), 257698160, u.IsEnabledMessageCompanion(), -257698158, u.IsEnabledMessageCompanion());
        int i3 = WakelockPlusApiCompanioncodec2 + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel}, u.IsEnabledMessageCompanion(), 1955671326, u.IsEnabledMessageCompanion(), -1955671321, u.IsEnabledMessageCompanion());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        FlutterError(u.IsEnabledMessageCompanion(), new Object[]{function1, obj}, u.IsEnabledMessageCompanion(), 257698160, u.IsEnabledMessageCompanion(), -257698158, u.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessage(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel}, u.IsEnabledMessageCompanion(), 504322800, u.IsEnabledMessageCompanion(), -504322799, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel}, u.IsEnabledMessageCompanion(), 504322800, u.IsEnabledMessageCompanion(), -504322799, u.IsEnabledMessageCompanion());
        int i3 = WakelockPlusApiCompanioncodec2 + 35;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, Throwable th) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel, th}, u.IsEnabledMessageCompanion(), -2127018573, u.IsEnabledMessageCompanion(), 2127018577, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanDeactivationReasonViewModel, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(rotativeLoanDeactivationReasonViewModel, rotativeLoanFeedbackModel);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        int i5 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel, RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanDeactivationReasonViewModel, rotativeLoanDeactivationReasonModel);
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanDeactivationReasonViewModel rotativeLoanDeactivationReasonViewModel) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanDeactivationReasonViewModel}, u.IsEnabledMessageCompanion(), 619416319, u.IsEnabledMessageCompanion(), -619416316, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
    }
}
