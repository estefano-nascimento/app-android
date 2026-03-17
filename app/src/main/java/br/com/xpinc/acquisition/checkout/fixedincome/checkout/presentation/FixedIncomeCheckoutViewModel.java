package br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseStateHandleViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.IFixedIncomeCheckoutInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u001c\u0010\u000f\u001a\u00020\u001d8\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001e\"\u0004\b\u0017\u0010\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "p3", "Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;", "p4", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;)V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "", "FlutterError", "(Ljava/lang/String;)V", "", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "(DLbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)V", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "", "J", "(J)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeCheckoutViewModel extends AcquisitionBaseStateHandleViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final IFixedIncomeCheckoutInteractor ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private long IsEnabledMessageCompanion;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FixedIncomeErrorMapper IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i4);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i6 | i3));
        int i11 = ~(i7 | i9);
        int i12 = (~i3) | i9;
        int i13 = i11 | (~i12);
        int i14 = ~(i12 | i6);
        int i15 = i6 + i4 + i + ((-1261570137) * i2) + (2040842291 * i5);
        int i16 = i15 * i15;
        int i17 = ((i6 * (-750812765)) - 1471086592) + ((-750812765) * i4) + (1493335646 * i10) + ((-1308296004) * i13) + ((-1493335646) * i14) + (742522880 * i) + ((-1928462336) * i2) + (1629880320 * i5) + (2096168960 * i16);
        int i18 = ((i6 * 1408203179) - 1033136887) + (i4 * 1408203179) + (i10 * (-338)) + (i13 * (-676)) + (i14 * 338) + (i * 1408202841) + (i2 * (-1046847217)) + (i5 * (-121732677)) + (i16 * 1741225984);
        int i19 = i17 + (i18 * i18 * 838795264);
        if (i19 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        final FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel = (FixedIncomeCheckoutViewModel) objArr[0];
        String str = (String) objArr[1];
        int i20 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        CompositeDisposable compositeDisposable = fixedIncomeCheckoutViewModel.getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = fixedIncomeCheckoutViewModel.ColorUtils.FlutterError(str).subscribeOn(fixedIncomeCheckoutViewModel.ColorUtilsCompanion).observeOn(fixedIncomeCheckoutViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i21 = 2 % 2;
                int i22 = FlutterError + 67;
                ColorUtils = i22 % 128;
                if (i22 % 2 == 0) {
                    unitIsEnabledMessage = FixedIncomeCheckoutViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    int i23 = 20 / 0;
                } else {
                    unitIsEnabledMessage = FixedIncomeCheckoutViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                }
                int i24 = FlutterError + 117;
                ColorUtils = i24 % 128;
                int i25 = i24 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 37;
                ColorUtils = i22 % 128;
                int i23 = i22 % 2;
                FixedIncomeCheckoutViewModel.ColorUtilsCompanion(function1, obj);
                int i24 = IsEnabledMessageCompanion + 65;
                ColorUtils = i24 % 128;
                int i25 = i24 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i22 % 128;
                int i23 = i22 % 2;
                SingleSource singleSourceIsEnabledMessage = FixedIncomeCheckoutViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i24 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i24 % 128;
                int i25 = i24 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i21 = 2 % 2;
                int i22 = FlutterError + 123;
                ColorUtilsCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    return (SingleSource) FixedIncomeCheckoutViewModel.FlutterError(d.g.ColorUtils(), new Object[]{function12, obj}, d.g.ColorUtils(), d.g.ColorUtils(), 96474147, d.g.ColorUtils(), -96474146);
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        fixedIncomeCheckoutViewModel.plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 3;
                FlutterError = i22 % 128;
                int i23 = i22 % 2;
                Unit unitIsEnabledMessageCompanion = FixedIncomeCheckoutViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i24 = FlutterError + 97;
                IsEnabledMessageCompanion = i24 % 128;
                if (i24 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = FlutterError + 81;
                ColorUtils = i22 % 128;
                Object obj2 = null;
                if (i22 % 2 != 0) {
                    FixedIncomeCheckoutViewModel.FlutterError(this.ColorUtilsCompanion, (AcquisitionScreenVO) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = FixedIncomeCheckoutViewModel.FlutterError(this.ColorUtilsCompanion, (AcquisitionScreenVO) obj);
                int i23 = ColorUtils + 45;
                FlutterError = i23 % 128;
                if (i23 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        int i21 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FixedIncomeCheckoutViewModel(IFixedIncomeCheckoutInteractor iFixedIncomeCheckoutInteractor, Scheduler scheduler, Scheduler scheduler2, FixedIncomeErrorMapper fixedIncomeErrorMapper, AcquisitionSaveStateHandle acquisitionSaveStateHandle) {
        super(acquisitionSaveStateHandle);
        Intrinsics.checkNotNullParameter(iFixedIncomeCheckoutInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(fixedIncomeErrorMapper, "");
        Intrinsics.checkNotNullParameter(acquisitionSaveStateHandle, "");
        this.ColorUtils = iFixedIncomeCheckoutInteractor;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessage = fixedIncomeErrorMapper;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel = (FixedIncomeCheckoutViewModel) objArr[0];
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (acquisitionActionVO != null) {
            fixedIncomeCheckoutViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(AcquisitionActionVO.copy$default(acquisitionActionVO, null, StringsKt.replace$default(acquisitionActionVO.getPath(), "{quantityOrdered}", String.valueOf(fixedIncomeCheckoutViewModel.IsEnabledMessageCompanion), false, 4, (Object) null), null, null, null, false, null, 125, null)));
        }
        int i4 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
    }

    private static final Unit FlutterError(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
        fixedIncomeCheckoutViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return unit;
    }

    private static final SingleSource ColorUtils(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            return fixedIncomeCheckoutViewModel.IsEnabledMessage.IsEnabledMessage(th);
        }
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessage = fixedIncomeCheckoutViewModel.IsEnabledMessage.IsEnabledMessage(th);
        int i3 = 54 / 0;
        return singleIsEnabledMessage;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = fixedIncomeCheckoutViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        fixedIncomeCheckoutViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        fixedIncomeCheckoutViewModel.IsEnabledMessage().setValue(AcquisitionEvent.Analytics.BeginCheckout.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            fixedIncomeCheckoutViewModel.IsEnabledMessage(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        fixedIncomeCheckoutViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(double p0, AcquisitionRiskGeniusBottomSheetVO p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ColorUtils(p0, p1);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public final void ColorUtils(long j) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 65;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = j;
        int i5 = i2 + 37;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessageCompanion(AcquisitionActionVO p0) {
        FlutterError(d.g.ColorUtils(), new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), 951086289, d.g.ColorUtils(), -951086287);
    }

    public final void FlutterError(String p0) {
        FlutterError(d.g.ColorUtils(), new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), -319759094, d.g.ColorUtils(), 319759094);
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(d.g.ColorUtils(), new Object[]{function1, obj}, d.g.ColorUtils(), d.g.ColorUtils(), 96474147, d.g.ColorUtils(), -96474146);
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(fixedIncomeCheckoutViewModel);
            throw null;
        }
        Unit unitFlutterError = FlutterError(fixedIncomeCheckoutViewModel);
        int i3 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeCheckoutViewModel, acquisitionScreenVO);
        int i4 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(fixedIncomeCheckoutViewModel, th);
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeCheckoutViewModel fixedIncomeCheckoutViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeCheckoutViewModel, th);
        int i4 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
