package br.com.xpinc.treasury.checkout.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.treasury.checkout.domain.ITreasuryCheckoutInteractor;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u000f\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u00020\u00148\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u001c\u0010\u001e"}, d2 = {"Lbr/com/xpinc/treasury/checkout/presentation/TreasuryCheckoutViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;", "Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "p3", "Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;", "p4", "<init>", "(Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;)V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "", "FlutterError", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;", "Lio/reactivex/Scheduler;", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "IsEnabledMessageCompanion", "D", "(D)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryCheckoutViewModel extends AcquisitionBaseStateHandleViewModel {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TreasuryErrorMapper ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITreasuryCheckoutInteractor FlutterError;
    private double IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = (~(i7 | i4)) | (~(i7 | i8));
        int i10 = ~i4;
        int i11 = (~(i3 | i10 | i5)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i4 + i5 + i2 + ((-1228711472) * i) + ((-141981132) * i6);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i4) - 2072313856) + (1118068377 * i5) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i2) + ((-287309824) * i) + ((-1573388288) * i6) + ((-2138374144) * i14);
        int i16 = ((i4 * (-646461497)) - 273503129) + (i5 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i2 * (-646461009)) + (i * 1623110960) + (i6 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        if (i17 != 1) {
            return i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
        }
        TreasuryCheckoutViewModel treasuryCheckoutViewModel = (TreasuryCheckoutViewModel) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i18 = 2 % 2;
        int i19 = WakelockPlusApiCompanion;
        int i20 = i19 + 49;
        WakelockPlusApi = i20 % 128;
        int i21 = i20 % 2;
        treasuryCheckoutViewModel.IsEnabledMessageCompanion = dDoubleValue;
        int i22 = i19 + 111;
        WakelockPlusApi = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public TreasuryCheckoutViewModel(ITreasuryCheckoutInteractor iTreasuryCheckoutInteractor, Scheduler scheduler, Scheduler scheduler2, TreasuryErrorMapper treasuryErrorMapper, AcquisitionSaveStateHandle acquisitionSaveStateHandle) {
        super(acquisitionSaveStateHandle);
        Intrinsics.checkNotNullParameter(iTreasuryCheckoutInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(treasuryErrorMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionSaveStateHandle, "");
        this.FlutterError = iTreasuryCheckoutInteractor;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = treasuryErrorMapper;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasuryCheckoutViewModel treasuryCheckoutViewModel = (TreasuryCheckoutViewModel) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (acquisitionActionVO != null) {
            treasuryCheckoutViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(AcquisitionActionVO.copy$default(acquisitionActionVO, null, null, null, null, new AcquisitionRequestBodyVO(null, null, String.valueOf(treasuryCheckoutViewModel.IsEnabledMessageCompanion), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435451, null), false, null, 111, null)));
            int i4 = WakelockPlusApi + 29;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = this.FlutterError.IsEnabledMessage(p0).subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtilsCompanion = TreasuryCheckoutViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    int i4 = 66 / 0;
                } else {
                    unitColorUtilsCompanion = TreasuryCheckoutViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                }
                int i5 = ColorUtils + 111;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryCheckoutViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = TreasuryCheckoutViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 29 / 0;
                }
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryCheckoutViewModel.IsEnabledMessage(function12, obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = TreasuryCheckoutViewModel.IsEnabledMessage(function12, obj);
                int i4 = FlutterError + 51;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 82 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = TreasuryCheckoutViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryCheckoutViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (AcquisitionScreenVO) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = TreasuryCheckoutViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (AcquisitionScreenVO) obj);
                int i4 = FlutterError + 101;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(TreasuryCheckoutViewModel treasuryCheckoutViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutViewModel, "");
        treasuryCheckoutViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 65 / 0;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessage(TreasuryCheckoutViewModel treasuryCheckoutViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessageCompanion = treasuryCheckoutViewModel.ColorUtils.IsEnabledMessageCompanion(th);
        int i4 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(TreasuryCheckoutViewModel treasuryCheckoutViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = treasuryCheckoutViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        treasuryCheckoutViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        treasuryCheckoutViewModel.IsEnabledMessage().setValue(AcquisitionEvent.Analytics.BeginCheckout.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return unit;
    }

    private static final Unit FlutterError(TreasuryCheckoutViewModel treasuryCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryCheckoutViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasuryCheckoutViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void FlutterError(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.IsEnabledMessageCompanion(p0, p1);
        int i4 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(double d) {
        Object[] objArr = {this, Double.valueOf(d)};
        IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), objArr, 1578554105, -1578554104, BuildersKt.IsEnabledMessage());
    }

    public final void FlutterError(AcquisitionActionVO p0) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, p0}, 1006159626, -1006159624, BuildersKt.IsEnabledMessage());
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function1, obj}, -979899266, 979899266, BuildersKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasuryCheckoutViewModel treasuryCheckoutViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(treasuryCheckoutViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(treasuryCheckoutViewModel);
        int i3 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function1, obj}, -979899266, 979899266, BuildersKt.IsEnabledMessage());
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(TreasuryCheckoutViewModel treasuryCheckoutViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(treasuryCheckoutViewModel, th);
        int i4 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasuryCheckoutViewModel treasuryCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(treasuryCheckoutViewModel, th);
        }
        FlutterError(treasuryCheckoutViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasuryCheckoutViewModel treasuryCheckoutViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(treasuryCheckoutViewModel, acquisitionScreenVO);
        }
        IsEnabledMessage(treasuryCheckoutViewModel, acquisitionScreenVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
