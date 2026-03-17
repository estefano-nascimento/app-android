package br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.term.domain.IFixedIncomeTermInteractor;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/presentation/viewmodel/FixedIncomeTermViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "p3", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "FlutterError", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeTermViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IFixedIncomeTermInteractor IsEnabledMessageCompanion;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FixedIncomeErrorMapper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = i2 | i9;
        int i11 = (~(i7 | i2)) | i9 | (~(i8 | i2));
        int i12 = ~((~i2) | i3 | i5);
        int i13 = i3 + i5 + i4 + ((-2027816600) * i6) + ((-1234684791) * i);
        int i14 = i13 * i13;
        int i15 = (i3 * (-132237830)) + 1711013888 + ((-132237830) * i5) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i4) + (811597824 * i6) + (1100742656 * i) + (1751056384 * i14);
        int i16 = ((i3 * 572746074) - 905264446) + (i5 * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i4 * 572745585) + (i6 * 982511336) + (i * (-774025351)) + (i14 * 1257177088);
        return i15 + ((i16 * i16) * 1874919424) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public FixedIncomeTermViewModel(IFixedIncomeTermInteractor iFixedIncomeTermInteractor, Scheduler scheduler, Scheduler scheduler2, FixedIncomeErrorMapper fixedIncomeErrorMapper) {
        Intrinsics.checkNotNullParameter(iFixedIncomeTermInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(fixedIncomeErrorMapper, "");
        this.IsEnabledMessageCompanion = iFixedIncomeTermInteractor;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = fixedIncomeErrorMapper;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = this.IsEnabledMessageCompanion.ColorUtils(p0).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeTermViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitIsEnabledMessage = FixedIncomeTermViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeTermViewModel.IsEnabledMessageCompanion(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) FixedIncomeTermViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -945093723, new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 945093724, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                int i5 = FlutterError + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeTermViewModel.IsEnabledMessage(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = FixedIncomeTermViewModel.IsEnabledMessage(function12, obj);
                int i4 = ColorUtils + 59;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = FixedIncomeTermViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.viewmodel.FixedIncomeTermViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) FixedIncomeTermViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1150283458, new Object[]{this.IsEnabledMessage, (AcquisitionScreenVO) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1150283458, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                    int i4 = 55 / 0;
                } else {
                    unit = (Unit) FixedIncomeTermViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1150283458, new Object[]{this.IsEnabledMessage, (AcquisitionScreenVO) obj}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1150283458, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
                }
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApi + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(FixedIncomeTermViewModel fixedIncomeTermViewModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermViewModel, "");
        fixedIncomeTermViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 84 / 0;
        }
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessage + 111;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessage(FixedIncomeTermViewModel fixedIncomeTermViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessage = fixedIncomeTermViewModel.ColorUtils.IsEnabledMessage(th);
        int i4 = WakelockPlusApi + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final Unit IsEnabledMessageCompanion(FixedIncomeTermViewModel fixedIncomeTermViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = fixedIncomeTermViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        fixedIncomeTermViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        fixedIncomeTermViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(FixedIncomeTermViewModel fixedIncomeTermViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeTermViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        fixedIncomeTermViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeTermViewModel fixedIncomeTermViewModel = (FixedIncomeTermViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(fixedIncomeTermViewModel, th);
        int i4 = WakelockPlusApi + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeTermViewModel fixedIncomeTermViewModel = (FixedIncomeTermViewModel) objArr[0];
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(fixedIncomeTermViewModel, acquisitionScreenVO);
        int i4 = IsEnabledMessage + 11;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessage + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource ColorUtils(FixedIncomeTermViewModel fixedIncomeTermViewModel, Throwable th) {
        return (SingleSource) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -945093723, new Object[]{fixedIncomeTermViewModel, th}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 945093724, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeTermViewModel fixedIncomeTermViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fixedIncomeTermViewModel);
        int i4 = WakelockPlusApi + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeTermViewModel fixedIncomeTermViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(fixedIncomeTermViewModel, th);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(FixedIncomeTermViewModel fixedIncomeTermViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1150283458, new Object[]{fixedIncomeTermViewModel, acquisitionScreenVO}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1150283458, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion());
    }
}
