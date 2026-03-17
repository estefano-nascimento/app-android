package br.com.xpinc.treasury.offer.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.treasury.offer.domain.TreasuryOfferInteractor;
import br.com.xpinc.treasury.offer.presentation.TreasuryOfferState;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "<init>", "(Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferState;", "FlutterError", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryOfferViewModel extends BaseViewModel {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TreasuryOfferInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<TreasuryOfferState> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = i7 | i3;
        int i10 = (~(i7 | i8)) | (~i9) | (~(i8 | i3));
        int i11 = (~(i6 | i3)) | (~(i7 | i6));
        int i12 = i9 | i8;
        int i13 = i3 + i2 + i4 + (988256597 * i) + ((-695401848) * i5);
        int i14 = i13 * i13;
        int i15 = (((-880163897) * i3) - 1270611968) + ((-1462879173) * i2) + (i10 * 291357638) + (291357638 * i11) + ((-291357638) * i12) + ((-1171521536) * i4) + (479985664 * i) + (1063256064 * i5) + (1273561088 * i14);
        int i16 = (i3 * (-1367684995)) + 376186498 + (i2 * (-1367684423)) + (i10 * (-286)) + (i11 * (-286)) + (i12 * 286) + (i4 * (-1367684709)) + (i * 1512018807) + (i5 * 1127043160) + (i14 * (-418185216));
        return i15 + ((i16 * i16) * 1903099904) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public TreasuryOfferViewModel(TreasuryOfferInteractor treasuryOfferInteractor, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(treasuryOfferInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = treasuryOfferInteractor;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtils = new SingleLiveEvent<>();
    }

    public final MutableLiveData<TreasuryOfferState> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        int i3 = 33 / 0;
        return this.ColorUtils;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryOfferViewModel.FlutterError(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitFlutterError = TreasuryOfferViewModel.FlutterError(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 89;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Single<Boolean> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasuryOfferViewModel.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 33;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TreasuryOfferViewModel.IsEnabledMessage(this.IsEnabledMessage, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryOfferViewModel.ColorUtils(function12, obj);
                int i5 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TreasuryOfferViewModel.IsEnabledMessage(this.IsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryOfferViewModel.IsEnabledMessage(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -878753383, 878753383, new Object[]{function13, obj}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        plus(compositeDisposable, disposableSubscribe);
        int i2 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryOfferViewModel treasuryOfferViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryOfferViewModel, "");
        treasuryOfferViewModel.ColorUtils.setValue(TreasuryOfferState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryOfferViewModel treasuryOfferViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryOfferViewModel, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryOfferViewModel, "");
        if (bool.booleanValue()) {
            int i3 = IsEnabledMessageCompanion + 121;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                treasuryOfferViewModel.ColorUtils.postValue(TreasuryOfferState.Success.INSTANCE);
                throw null;
            }
            treasuryOfferViewModel.ColorUtils.postValue(TreasuryOfferState.Success.INSTANCE);
        } else {
            treasuryOfferViewModel.ColorUtils.postValue(TreasuryOfferState.Error.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 55;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(TreasuryOfferViewModel treasuryOfferViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryOfferViewModel, "");
            treasuryOfferViewModel.ColorUtils.postValue(TreasuryOfferState.Error.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 12 / 0;
        } else {
            Intrinsics.checkNotNullParameter(treasuryOfferViewModel, "");
            treasuryOfferViewModel.ColorUtils.postValue(TreasuryOfferState.Error.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = ToggleMessageCompanion + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessage(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1439256487, -1439256486, new Object[]{function1, obj}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryOfferViewModel treasuryOfferViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryOfferViewModel, bool);
        int i4 = IsEnabledMessageCompanion + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryOfferViewModel treasuryOfferViewModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryOfferViewModel);
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 39;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TreasuryOfferViewModel treasuryOfferViewModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(treasuryOfferViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryOfferViewModel);
        int i3 = IsEnabledMessageCompanion + 45;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1439256487, -1439256486, new Object[]{function1, obj}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError());
        int i4 = ToggleMessageCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
