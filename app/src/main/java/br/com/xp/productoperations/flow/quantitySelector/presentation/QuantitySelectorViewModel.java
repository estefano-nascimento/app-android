package br.com.xp.productoperations.flow.quantitySelector.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.productoperations.flow.quantitySelector.domain.QuantitySelectorInteractor;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorState;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 +2\u00020\u0001:\u0001+B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u000f\u0010$R \u0010'\u001a\b\u0012\u0004\u0012\u00020&0!8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b\u0017\u0010$R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u001c\u0010*"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xp/productoperations/flow/quantitySelector/domain/QuantitySelectorInteractor;", "p3", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xp/productoperations/flow/quantitySelector/domain/QuantitySelectorInteractor;)V", "", "onCreate", "()V", "", "IsEnabledMessage", "(D)V", "Lio/reactivex/disposables/Disposable;", "ColorUtilsCompanion", "(D)Lio/reactivex/disposables/Disposable;", "", "(Z)V", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "Lbr/com/xp/productoperations/flow/quantitySelector/domain/QuantitySelectorInteractor;", "ColorUtils", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Z", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorState;", "ToggleMessageCompanion", "Lbr/com/xp/base/SingleLiveEvent;", "Lbr/com/xp/base/SingleLiveEvent;", "()Lbr/com/xp/base/SingleLiveEvent;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuantitySelectorViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean Messages_gKt;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final QuantitySelectorInteractor ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<QuantitySelectorState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<Double> ToggleMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i7 | i)) | (~(i8 | i));
        int i10 = ~(i2 | i7);
        int i11 = i | i10 | (~(i8 | i6));
        int i12 = i + i6 + i4 + ((-393945980) * i3) + (1728320405 * i5);
        int i13 = i12 * i12;
        int i14 = ((-1552544754) * i) + 1566572544 + ((-1100352524) * i6) + (i9 * (-226096115)) + ((-226096115) * i10) + (226096115 * i11) + ((-1326448640) * i4) + (2076180480 * i3) + ((-877658112) * i5) + (214302720 * i13);
        int i15 = ((i * (-252835662)) - 192251156) + (i6 * (-252834676)) + (i9 * (-493)) + (i10 * (-493)) + (i11 * 493) + (i4 * (-252835169)) + (i3 * 1574575612) + (i5 * 147979147) + (i13 * (-1426456576));
        return i14 + ((i15 * i15) * 2075787264) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public QuantitySelectorViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, QuantitySelectorInteractor quantitySelectorInteractor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(quantitySelectorInteractor, "");
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.FlutterError = iReporter;
        this.ColorUtils = quantitySelectorInteractor;
        this.IsEnabledMessage = new CompositeDisposable();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.ToggleMessage = new SingleLiveEvent<>();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        boolean zIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        this.Messages_gKt = zIsEnabledMessage;
        ColorUtilsCompanion(zIsEnabledMessage);
        this.WakelockPlusApiCompanion.setValue(Boolean.valueOf(this.Messages_gKt));
        int i4 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuantitySelectorViewModel quantitySelectorViewModel = (QuantitySelectorViewModel) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        quantitySelectorViewModel.IsEnabledMessage.ColorUtilsCompanion();
        if (!quantitySelectorViewModel.Messages_gKt) {
            quantitySelectorViewModel.ToggleMessageCompanion.setValue(new QuantitySelectorState.isGeniusOfflne(dDoubleValue));
            return null;
        }
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            quantitySelectorViewModel.ColorUtilsCompanion(dDoubleValue);
            return null;
        }
        quantitySelectorViewModel.ColorUtilsCompanion(dDoubleValue);
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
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

    private static final Unit FlutterError(QuantitySelectorViewModel quantitySelectorViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorViewModel, "");
        quantitySelectorViewModel.ToggleMessageCompanion.setValue(QuantitySelectorState.LoadingBottomSheet.INSTANCE);
        quantitySelectorViewModel.ToggleMessageCompanion.setValue(QuantitySelectorState.DisableButtonNext.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(QuantitySelectorViewModel quantitySelectorViewModel, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quantitySelectorViewModel, "");
            quantitySelectorViewModel.ToggleMessage.setValue(Double.valueOf(d));
        } else {
            Intrinsics.checkNotNullParameter(quantitySelectorViewModel, "");
            quantitySelectorViewModel.ToggleMessage.setValue(Double.valueOf(d));
            throw null;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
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

    private final Disposable ColorUtilsCompanion(final double p0) {
        int i = 2 % 2;
        Completable completableTimer = Completable.timer(500L, TimeUnit.MILLISECONDS, this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    QuantitySelectorViewModel.m298$r8$lambda$mD_4fW6se5lTOqHTuCjW2Cxy9E(this.ColorUtilsCompanion, (Disposable) obj);
                    throw null;
                }
                Unit unitM298$r8$lambda$mD_4fW6se5lTOqHTuCjW2Cxy9E = QuantitySelectorViewModel.m298$r8$lambda$mD_4fW6se5lTOqHTuCjW2Cxy9E(this.ColorUtilsCompanion, (Disposable) obj);
                int i4 = ColorUtils + 33;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitM298$r8$lambda$mD_4fW6se5lTOqHTuCjW2Cxy9E;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableObserveOn = completableTimer.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuantitySelectorViewModel.m301$r8$lambda$s2Ff7hftjyE6mWepRG9kcAQ5eA(function1, obj);
                int i5 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }).observeOn(this.ColorUtilsCompanion);
        Action action = new Action() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuantitySelectorViewModel.m299$r8$lambda$1OJqvpIyU36evloUC6FYINIfdY(this.IsEnabledMessage, p0);
                int i5 = FlutterError + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuantitySelectorViewModel quantitySelectorViewModel = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return QuantitySelectorViewModel.$r8$lambda$oHzxFsnPtNUVCcEJ7n9xaPqp494(quantitySelectorViewModel, th);
                }
                QuantitySelectorViewModel.$r8$lambda$oHzxFsnPtNUVCcEJ7n9xaPqp494(quantitySelectorViewModel, th);
                throw null;
            }
        };
        Disposable disposableSubscribe = completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuantitySelectorViewModel.m300$r8$lambda$cMrqKAAMjAUKtUoQDQh3rPj_TQ(function12, obj);
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        Disposable disposableAddTo = DisposableKt.addTo(disposableSubscribe, this.IsEnabledMessage);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return disposableAddTo;
    }

    private static final Unit IsEnabledMessageCompanion(QuantitySelectorViewModel quantitySelectorViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorViewModel, "");
        IReporter iReporter = quantitySelectorViewModel.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        if (!(!p0)) {
            return;
        }
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.setValue(QuantitySelectorState.RemoveRiskGeniusListener.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ToggleMessageCompanion.setValue(QuantitySelectorState.RemoveRiskGeniusListener.INSTANCE);
        int i3 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuantitySelectorViewModel quantitySelectorViewModel = (QuantitySelectorViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = quantitySelectorViewModel.WakelockPlusApiCompanion;
        if (i4 != 0) {
            int i5 = 65 / 0;
        }
        int i6 = i3 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final void IsEnabledMessage(double p0) {
        ColorUtilsCompanion(-2111572289, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, Double.valueOf(p0)}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2111572290);
    }

    public final MutableLiveData<Boolean> IsEnabledMessage() {
        return (MutableLiveData) ColorUtilsCompanion(-1552539453, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1552539453);
    }

    public final SingleLiveEvent<Double> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<Double> singleLiveEvent = this.ToggleMessage;
        int i4 = i3 + 37;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public final MutableLiveData<QuantitySelectorState> IsEnabledMessageCompanion() {
        MutableLiveData<QuantitySelectorState> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            mutableLiveData = this.ToggleMessageCompanion;
            int i4 = 43 / 0;
        } else {
            mutableLiveData = this.ToggleMessageCompanion;
        }
        int i5 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    static {
        int i = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$s2Ff7hftjyE6mWe-pRG9kcAQ5eA */
    public static /* synthetic */ void m301$r8$lambda$s2Ff7hftjyE6mWepRG9kcAQ5eA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$oHzxFsnPtNUVCcEJ7n9xaPqp494(QuantitySelectorViewModel quantitySelectorViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(quantitySelectorViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$cMrqKAAMjA-UKtUoQDQh3rPj_TQ */
    public static /* synthetic */ void m300$r8$lambda$cMrqKAAMjAUKtUoQDQh3rPj_TQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$1OJqvpIyU-36evloUC6FYINIfdY */
    public static /* synthetic */ void m299$r8$lambda$1OJqvpIyU36evloUC6FYINIfdY(QuantitySelectorViewModel quantitySelectorViewModel, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(quantitySelectorViewModel, d);
        int i4 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$-mD_4fW6se5lTOqHTuCjW2Cxy9E */
    public static /* synthetic */ Unit m298$r8$lambda$mD_4fW6se5lTOqHTuCjW2Cxy9E(QuantitySelectorViewModel quantitySelectorViewModel, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(quantitySelectorViewModel);
        }
        FlutterError(quantitySelectorViewModel);
        throw null;
    }
}
