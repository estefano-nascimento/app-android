package br.com.xpinc.treasury.summary.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import br.com.xpinc.treasury.summary.domain.ITreasurySummaryInteractor;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "p3", "<init>", "(Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;)V", "", "", "", "FlutterError", "(Ljava/lang/String;DLjava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySummaryViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    private final Scheduler ColorUtils;
    private final ITreasurySummaryInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;
    private final TreasuryErrorMapper IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~i;
        int i11 = i9 | (~(i7 | i10 | i5));
        int i12 = (~(i | i8)) | i7 | (~(i10 | i5));
        int i13 = i6 + i5 + i4 + (1112421973 * i3) + ((-1897213938) * i2);
        int i14 = i13 * i13;
        int i15 = ((1216318437 * i6) - 781189120) + ((-1395624931) * i5) + (i11 * (-1305971684)) + ((-1305971684) * i8) + (1305971684 * i12) + ((-89653248) * i4) + ((-1446510592) * i3) + (892338176 * i2) + ((-1657864192) * i14);
        int i16 = (i6 * 2010092721) + 1217064380 + (i5 * 2010090761) + (i11 * (-980)) + (i8 * (-980)) + (i12 * 980) + (i4 * 2010091741) + (i3 * (-1378896031)) + (i2 * 856652822) + (i14 * 563281920);
        return i15 + ((i16 * i16) * (-1077346304)) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public TreasurySummaryViewModel(ITreasurySummaryInteractor iTreasurySummaryInteractor, Scheduler scheduler, Scheduler scheduler2, TreasuryErrorMapper treasuryErrorMapper) {
        Intrinsics.checkNotNullParameter(iTreasurySummaryInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(treasuryErrorMapper, "");
        this.ColorUtilsCompanion = iTreasurySummaryInteractor;
        this.FlutterError = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessageCompanion = treasuryErrorMapper;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final TreasurySummaryViewModel treasurySummaryViewModel = (TreasurySummaryViewModel) objArr[0];
        String str = (String) objArr[1];
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        String str2 = (String) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        CompositeDisposable compositeDisposable = treasurySummaryViewModel.getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = treasurySummaryViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion(str, dDoubleValue, str2).subscribeOn(treasurySummaryViewModel.FlutterError).observeOn(treasurySummaryViewModel.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasurySummaryViewModel treasurySummaryViewModel2 = this.IsEnabledMessage;
                if (i4 != 0) {
                    return TreasurySummaryViewModel.FlutterError(treasurySummaryViewModel2);
                }
                TreasurySummaryViewModel.FlutterError(treasurySummaryViewModel2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasurySummaryViewModel.ColorUtils(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = TreasurySummaryViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 72 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = TreasurySummaryViewModel.FlutterError(function12, obj);
                int i5 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        treasurySummaryViewModel.plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasurySummaryViewModel treasurySummaryViewModel2 = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return TreasurySummaryViewModel.ColorUtilsCompanion(treasurySummaryViewModel2, th);
                }
                TreasurySummaryViewModel.ColorUtilsCompanion(treasurySummaryViewModel2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) TreasurySummaryViewModel.ColorUtilsCompanion(new Object[]{this.ColorUtils, (AcquisitionScreenVO) obj}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1420986083, -1420986083);
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 97;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(TreasurySummaryViewModel treasurySummaryViewModel) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
        treasurySummaryViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return unit;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(TreasurySummaryViewModel treasurySummaryViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            treasurySummaryViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessageCompanion = treasurySummaryViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(th);
        int i3 = FlutterError + 119;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySummaryViewModel treasurySummaryViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = treasurySummaryViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        treasurySummaryViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        treasurySummaryViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtils(TreasurySummaryViewModel treasurySummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            treasurySummaryViewModel.IsEnabledMessage(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasurySummaryViewModel.IsEnabledMessage(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TreasurySummaryViewModel treasurySummaryViewModel = (TreasurySummaryViewModel) objArr[0];
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySummaryViewModel, acquisitionScreenVO);
        int i4 = WakelockPlusApi + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public final void FlutterError(String p0, double p1, String p2) {
        ColorUtilsCompanion(new Object[]{this, p0, Double.valueOf(p1), p2}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -659523938, 659523939);
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(TreasurySummaryViewModel treasurySummaryViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySummaryViewModel, th);
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasurySummaryViewModel treasurySummaryViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        return (Unit) ColorUtilsCompanion(new Object[]{treasurySummaryViewModel, acquisitionScreenVO}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1420986083, -1420986083);
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = FlutterError + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasurySummaryViewModel treasurySummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(treasurySummaryViewModel, th);
        int i4 = WakelockPlusApi + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(TreasurySummaryViewModel treasurySummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(treasurySummaryViewModel);
        }
        IsEnabledMessage(treasurySummaryViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
