package br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.IFixedIncomeSummaryInteractor;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import com.google.android.gms.internal.gtm.zznx;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "p3", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;", "ColorUtils", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeSummaryViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FixedIncomeErrorMapper FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IFixedIncomeSummaryInteractor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = i6 | i2 | i7;
        int i9 = ~i6;
        int i10 = (~i2) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i2 | i7 | i9)) | (~(i10 | i6));
        int i13 = i5 + i6 + i3 + (2053704882 * i4) + ((-167119771) * i);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i5) - 1543503872) + (1501345335 * i6) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i3) + (511705088 * i4) + ((-1639972864) * i) + (1278279680 * i14);
        int i16 = ((i5 * (-1228230693)) - 288632672) + (i6 * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i3 * (-1228230607)) + (i4 * 927583762) + (i * (-1784727723)) + (i14 * 1163984896);
        return i15 + ((i16 * i16) * 992935936) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public FixedIncomeSummaryViewModel(IFixedIncomeSummaryInteractor iFixedIncomeSummaryInteractor, Scheduler scheduler, Scheduler scheduler2, FixedIncomeErrorMapper fixedIncomeErrorMapper) {
        Intrinsics.checkNotNullParameter(iFixedIncomeSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(fixedIncomeErrorMapper, "");
        this.ColorUtils = iFixedIncomeSummaryInteractor;
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.FlutterError = fixedIncomeErrorMapper;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel = (FixedIncomeSummaryViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        CompositeDisposable compositeDisposable = fixedIncomeSummaryViewModel.getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = fixedIncomeSummaryViewModel.ColorUtils.IsEnabledMessageCompanion(str).subscribeOn(fixedIncomeSummaryViewModel.IsEnabledMessage).observeOn(fixedIncomeSummaryViewModel.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeSummaryViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitColorUtilsCompanion = FixedIncomeSummaryViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeSummaryViewModel.ColorUtils(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = FixedIncomeSummaryViewModel.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtils;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = FixedIncomeSummaryViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 57;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 39 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        fixedIncomeSummaryViewModel.plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeSummaryViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = FixedIncomeSummaryViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i4 = FlutterError + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 67 / 0;
                }
                return unitIsEnabledMessage;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = FixedIncomeSummaryViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (AcquisitionScreenVO) obj);
                int i5 = IsEnabledMessage + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = WakelockPlusApi + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
        return null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
    }

    private static final Unit FlutterError(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
            fixedIncomeSummaryViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
        fixedIncomeSummaryViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        int i3 = 9 / 0;
        return Unit.INSTANCE;
    }

    private static final SingleSource ColorUtilsCompanion(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            fixedIncomeSummaryViewModel.FlutterError.IsEnabledMessage(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessage = fixedIncomeSummaryViewModel.FlutterError.IsEnabledMessage(th);
        int i3 = ColorUtilsCompanion + 57;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
        return singleIsEnabledMessage;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final Unit FlutterError(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = fixedIncomeSummaryViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        fixedIncomeSummaryViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        fixedIncomeSummaryViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 15;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel = (FixedIncomeSummaryViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        fixedIncomeSummaryViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void IsEnabledMessage(String p0) {
        ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{this, p0}, -1184921467, 1184921468);
    }

    private static final Unit FlutterError(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, Throwable th) {
        return (Unit) ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{fixedIncomeSummaryViewModel, th}, -566139594, 566139594);
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 117;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(fixedIncomeSummaryViewModel, acquisitionScreenVO);
        int i4 = ColorUtilsCompanion + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils(), new Object[]{fixedIncomeSummaryViewModel, th}, -566139594, 566139594);
        int i4 = WakelockPlusApi + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(fixedIncomeSummaryViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(fixedIncomeSummaryViewModel);
        int i3 = ColorUtilsCompanion + 15;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtils(FixedIncomeSummaryViewModel fixedIncomeSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeSummaryViewModel, th);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApi + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
