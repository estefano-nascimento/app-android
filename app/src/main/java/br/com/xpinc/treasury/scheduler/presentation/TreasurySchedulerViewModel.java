package br.com.xpinc.treasury.scheduler.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionValidateDateResponse;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.ValidateDateEvent;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import br.com.xpinc.treasury.scheduler.domain.ITreasurySchedulerInteractor;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\"\u0010\u001d\u001a\u00020\f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b\u0015\u0010!\"\u0004\b\u0011\u0010\""}, d2 = {"Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "p3", "<init>", "(Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;)V", "", "", "", "FlutterError", "(Ljava/lang/String;D)V", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "ColorUtils", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/base/model/order/ValidateDateEvent;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySchedulerViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String ToggleMessageCompanion;
    private final TreasuryErrorMapper FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITreasurySchedulerInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ValidateDateEvent> IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = i | i2 | (~i3);
        int i8 = (~((~i) | i2)) | (~(i | i3));
        int i9 = (~(i3 | (~i2))) | i;
        int i10 = i + i2 + i5 + ((-1069702238) * i4) + (1645725337 * i6);
        int i11 = i10 * i10;
        int i12 = ((i * 2084108943) - 1824784384) + (2084108943 * i2) + (i7 * (-929364622)) + (929364622 * i8) + ((-929364622) * i9) + (1154744320 * i5) + ((-1977090048) * i4) + (448004096 * i6) + (1807155200 * i11);
        int i13 = (i * (-999696423)) + 1136243370 + (i2 * (-999696423)) + (i7 * 830) + (i8 * (-830)) + (i9 * 830) + (i5 * (-999695593)) + (i4 * 636963214) + (i6 * (-1077364033)) + (i11 * 980484096);
        int i14 = i12 + (i13 * i13 * 1287192576);
        if (i14 == 1) {
            Function1 function1 = (Function1) objArr[0];
            Object obj = objArr[1];
            int i15 = 2 % 2;
            int i16 = Messages_gKt + 41;
            WakelockPlusApi = i16 % 128;
            int i17 = i16 % 2;
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i18 = WakelockPlusApi + 43;
            Messages_gKt = i18 % 128;
            int i19 = i18 % 2;
            return null;
        }
        if (i14 == 2) {
            return ColorUtils(objArr);
        }
        if (i14 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i14 != 4) {
            return FlutterError(objArr);
        }
        TreasurySchedulerViewModel treasurySchedulerViewModel = (TreasurySchedulerViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i20 = 2 % 2;
        int i21 = WakelockPlusApi + 111;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerViewModel, th);
        int i23 = Messages_gKt + 97;
        WakelockPlusApi = i23 % 128;
        int i24 = i23 % 2;
        return unitIsEnabledMessageCompanion;
    }

    @Inject
    public TreasurySchedulerViewModel(ITreasurySchedulerInteractor iTreasurySchedulerInteractor, Scheduler scheduler, Scheduler scheduler2, TreasuryErrorMapper treasuryErrorMapper) {
        Intrinsics.checkNotNullParameter(iTreasurySchedulerInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(treasuryErrorMapper, "");
        this.ColorUtilsCompanion = iTreasurySchedulerInteractor;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.FlutterError = treasuryErrorMapper;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ToggleMessageCompanion;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 43;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final void FlutterError(String p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = this.ColorUtilsCompanion.IsEnabledMessage(p0, p1).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerViewModel treasurySchedulerViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return TreasurySchedulerViewModel.IsEnabledMessage(treasurySchedulerViewModel);
                }
                Unit unitIsEnabledMessage = TreasurySchedulerViewModel.IsEnabledMessage(treasurySchedulerViewModel);
                int i5 = 6 / 0;
                return unitIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerViewModel.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasurySchedulerViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = TreasurySchedulerViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = ColorUtils + 33;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource = (SingleSource) TreasurySchedulerViewModel.FlutterError(-2131966215, 2131966217, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{function12, obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
                int i4 = FlutterError + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleSource;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) TreasurySchedulerViewModel.FlutterError(-1529899292, 1529899296, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (Throwable) obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
                int i5 = FlutterError + 3;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerViewModel treasurySchedulerViewModel = this.IsEnabledMessageCompanion;
                AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) obj;
                if (i4 != 0) {
                    return TreasurySchedulerViewModel.IsEnabledMessage(treasurySchedulerViewModel, acquisitionScreenVO);
                }
                TreasurySchedulerViewModel.IsEnabledMessage(treasurySchedulerViewModel, acquisitionScreenVO);
                throw null;
            }
        }));
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerViewModel treasurySchedulerViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        treasurySchedulerViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            treasurySchedulerViewModel.FlutterError.IsEnabledMessageCompanion(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessageCompanion = treasurySchedulerViewModel.FlutterError.IsEnabledMessageCompanion(th);
        int i3 = WakelockPlusApi + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 51 / 0;
        }
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasurySchedulerViewModel treasurySchedulerViewModel = (TreasurySchedulerViewModel) objArr[0];
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = treasurySchedulerViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        treasurySchedulerViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        treasurySchedulerViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 99;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasurySchedulerViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 7;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void IsEnabledMessage(String p0, String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AcquisitionValidateDateResponse> singleObserveOn = this.ColorUtilsCompanion.ColorUtils(p0, p1).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    TreasurySchedulerViewModel.ColorUtilsCompanion(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitColorUtilsCompanion = TreasurySchedulerViewModel.ColorUtilsCompanion(this.IsEnabledMessage);
                int i4 = FlutterError + 45;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single<AcquisitionValidateDateResponse> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasurySchedulerViewModel.FlutterError(function1, obj);
                int i5 = IsEnabledMessageCompanion + 83;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) TreasurySchedulerViewModel.FlutterError(-1579270204, 1579270204, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage, (Throwable) obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
                }
                int i4 = 10 / 0;
                return (Unit) TreasurySchedulerViewModel.FlutterError(-1579270204, 1579270204, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessage, (Throwable) obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TreasurySchedulerViewModel.ColorUtils(this.FlutterError, p2, (AcquisitionValidateDateResponse) obj);
                int i5 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(TreasurySchedulerViewModel treasurySchedulerViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
            treasurySchedulerViewModel.IsEnabledMessageCompanion.setValue(ValidateDateEvent.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 32 / 0;
        } else {
            Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
            treasurySchedulerViewModel.IsEnabledMessageCompanion.setValue(ValidateDateEvent.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 91;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(TreasurySchedulerViewModel treasurySchedulerViewModel, String str, AcquisitionValidateDateResponse acquisitionValidateDateResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        MutableLiveData<ValidateDateEvent> mutableLiveData = treasurySchedulerViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(acquisitionValidateDateResponse);
        mutableLiveData.setValue(new ValidateDateEvent.Success(acquisitionValidateDateResponse, str, false, 4, null));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ToggleMessage(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasurySchedulerViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasurySchedulerViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtilsCompanion(String p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.IsEnabledMessageCompanion.setValue(new ValidateDateEvent.ValidateDate(p0, p1, p2));
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(AcquisitionActionVO p0) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = WakelockPlusApi + 71;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionRequestBodyVO requestBody = p0.getRequestBody();
            if (requestBody != null) {
                requestBody.setOrderDate(IsEnabledMessageCompanion());
            }
            IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(AcquisitionActionVO.copy$default(p0, null, null, null, null, null, false, null, 127, null)));
            int i4 = WakelockPlusApi + 39;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApi + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceColorUtilsCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TreasurySchedulerViewModel treasurySchedulerViewModel = (TreasurySchedulerViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ToggleMessage(treasurySchedulerViewModel, th);
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessage = ToggleMessage(treasurySchedulerViewModel, th);
        int i3 = WakelockPlusApi + 95;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unitToggleMessage;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ToggleMessageCompanion = str;
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final MutableLiveData<ValidateDateEvent> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 77;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<ValidateDateEvent> mutableLiveData = this.IsEnabledMessageCompanion;
        int i4 = i2 + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final Unit ColorUtils(TreasurySchedulerViewModel treasurySchedulerViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        return (Unit) FlutterError(72162223, -72162220, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{treasurySchedulerViewModel, acquisitionScreenVO}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        FlutterError(-2130442964, 2130442965, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{function1, obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit FlutterError(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) {
        return (Unit) FlutterError(-1529899292, 1529899296, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{treasurySchedulerViewModel, th}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApi + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-2130442964, 2130442965, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{function1, obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
        int i4 = WakelockPlusApi + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasurySchedulerViewModel treasurySchedulerViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerViewModel);
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        int i5 = WakelockPlusApi + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) {
        return (Unit) FlutterError(-1579270204, 1579270204, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{treasurySchedulerViewModel, th}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasurySchedulerViewModel treasurySchedulerViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(72162223, -72162220, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{treasurySchedulerViewModel, acquisitionScreenVO}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
        int i4 = WakelockPlusApi + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(-2131966215, 2131966217, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), new Object[]{function1, obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(TreasurySchedulerViewModel treasurySchedulerViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(treasurySchedulerViewModel, th);
        int i4 = Messages_gKt + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasurySchedulerViewModel treasurySchedulerViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(treasurySchedulerViewModel);
        }
        FlutterError(treasurySchedulerViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TreasurySchedulerViewModel treasurySchedulerViewModel, String str, AcquisitionValidateDateResponse acquisitionValidateDateResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasurySchedulerViewModel, str, acquisitionValidateDateResponse);
        int i4 = Messages_gKt + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
