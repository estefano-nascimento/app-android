package br.com.xp.productoperations.flow.valueSelector.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.productoperations.flow.valueSelector.domain.ValuePickerInteractor;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerState;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u0012\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0016\u0010\u001a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R \u0010'\u001a\b\u0012\u0004\u0012\u00020&0!8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u000f\u0010$R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u0012\u0010+"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xp/productoperations/flow/valueSelector/domain/ValuePickerInteractor;", "p3", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xp/productoperations/flow/valueSelector/domain/ValuePickerInteractor;)V", "", "onCreate", "()V", "", "ColorUtils", "(D)V", "Lio/reactivex/disposables/Disposable;", "IsEnabledMessageCompanion", "(D)Lio/reactivex/disposables/Disposable;", "", "(Z)V", "onCleared", "Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessage", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xp/productoperations/flow/valueSelector/domain/ValuePickerInteractor;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Z", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "ToggleMessageCompanion", "Lbr/com/xp/base/SingleLiveEvent;", "WakelockPlusApiCompanion", "Lbr/com/xp/base/SingleLiveEvent;", "()Lbr/com/xp/base/SingleLiveEvent;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ValuePickerViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ValuePickerInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<ValuePickerState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<Double> WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i)) | i9 | (~(i8 | i));
        int i11 = ~i;
        int i12 = (~(i8 | i11)) | i9;
        int i13 = (~(i11 | i7)) | i4;
        int i14 = i5 + i4 + i3 + ((-700610695) * i6) + ((-1151578525) * i2);
        int i15 = i14 * i14;
        int i16 = (1165304685 * i5) + 1030029312 + ((-1366800679) * i4) + (i10 * (-1762861932)) + (i12 * (-1762861932)) + ((-1762861932) * i13) + ((-597557248) * i3) + ((-665714688) * i6) + (367394816 * i2) + (374145024 * i15);
        int i17 = ((i5 * 323709325) - 650539883) + (i4 * 323709049) + (i10 * 276) + (i12 * 276) + (i13 * 276) + (i3 * 323709601) + (i6 * (-499299047)) + (i2 * 1568885315) + (i15 * (-395509760));
        return i16 + ((i17 * i17) * (-772603904)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public ValuePickerViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, ValuePickerInteractor valuePickerInteractor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(valuePickerInteractor, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = iReporter;
        this.ColorUtilsCompanion = valuePickerInteractor;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        this.ToggleMessage = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new SingleLiveEvent<>();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        int i2 = WakelockPlusApiCodec + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            boolean zIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
            this.Messages_gKt = zIsEnabledMessage;
            IsEnabledMessageCompanion(zIsEnabledMessage);
            this.ToggleMessage.setValue(Boolean.valueOf(this.Messages_gKt));
            return;
        }
        super.onCreate();
        boolean zIsEnabledMessage2 = this.ColorUtilsCompanion.IsEnabledMessage();
        this.Messages_gKt = zIsEnabledMessage2;
        IsEnabledMessageCompanion(zIsEnabledMessage2);
        this.ToggleMessage.setValue(Boolean.valueOf(this.Messages_gKt));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        if (!this.Messages_gKt) {
            this.ToggleMessageCompanion.setValue(new ValuePickerState.isGeniusOfflne(p0));
            return;
        }
        int i4 = WakelockPlusApiCodec + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        IsEnabledMessageCompanion(p0);
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }

    private static final Unit IsEnabledMessage(ValuePickerViewModel valuePickerViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerViewModel, "");
        valuePickerViewModel.ToggleMessageCompanion.setValue(ValuePickerState.LoadingBottomSheet.INSTANCE);
        valuePickerViewModel.ToggleMessageCompanion.setValue(ValuePickerState.DisableButtonNext.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(ValuePickerViewModel valuePickerViewModel, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerViewModel, "");
        valuePickerViewModel.WakelockPlusApi.setValue(Double.valueOf(d));
        int i4 = ToggleMessageCompanion + 45;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 69 / 0;
        }
    }

    private final Disposable IsEnabledMessageCompanion(final double p0) {
        int i = 2 % 2;
        Completable completableTimer = Completable.timer(500L, TimeUnit.MILLISECONDS, this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$pLWS9btF3GDtRpTmzURRApS5fyY = ValuePickerViewModel.$r8$lambda$pLWS9btF3GDtRpTmzURRApS5fyY(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i5 = FlutterError + 115;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$pLWS9btF3GDtRpTmzURRApS5fyY;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableObserveOn = completableTimer.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ValuePickerViewModel.$r8$lambda$74dSIEFzgRnY_jU4wmxXcGF9nAI(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).observeOn(this.ColorUtils);
        Action action = new Action() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ValuePickerViewModel valuePickerViewModel = this.ColorUtils;
                if (i4 == 0) {
                    ValuePickerViewModel.m304$r8$lambda$GygyuF0z9ro9T4BFuQKv13KQQI(valuePickerViewModel, p0);
                    return;
                }
                ValuePickerViewModel.m304$r8$lambda$GygyuF0z9ro9T4BFuQKv13KQQI(valuePickerViewModel, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM305$r8$lambda$ZyUtpnqdKe8RmHBAJ0lejKI3k4 = ValuePickerViewModel.m305$r8$lambda$ZyUtpnqdKe8RmHBAJ0lejKI3k4(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 51;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitM305$r8$lambda$ZyUtpnqdKe8RmHBAJ0lejKI3k4;
            }
        };
        Disposable disposableSubscribe = completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ValuePickerViewModel.$r8$lambda$ANBq6KVKg0NDW2xjREUbXu1iyGc(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ValuePickerViewModel.$r8$lambda$ANBq6KVKg0NDW2xjREUbXu1iyGc(function12, obj);
                int i4 = ColorUtilsCompanion + 97;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        Disposable disposableAddTo = DisposableKt.addTo(disposableSubscribe, this.IsEnabledMessageCompanion);
        int i2 = WakelockPlusApiCodec + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return disposableAddTo;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Unit unit;
        ValuePickerViewModel valuePickerViewModel = (ValuePickerViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(valuePickerViewModel, "");
            IReporter iReporter = valuePickerViewModel.FlutterError;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 53 / 0;
        } else {
            Intrinsics.checkNotNullParameter(valuePickerViewModel, "");
            IReporter iReporter2 = valuePickerViewModel.FlutterError;
            Intrinsics.checkNotNull(th);
            iReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        if (!p0) {
            this.ToggleMessageCompanion.setValue(ValuePickerState.RemoveRiskGeniusListener.INSTANCE);
            int i2 = WakelockPlusApiCodec + 9;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 5;
            }
        }
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            super.onCleared();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        super.onCleared();
        int i3 = WakelockPlusApiCodec + 55;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ValuePickerViewModel valuePickerViewModel = (ValuePickerViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = valuePickerViewModel.ToggleMessage;
        if (i3 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<ValuePickerState> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 115;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<ValuePickerState> mutableLiveData = this.ToggleMessageCompanion;
        int i4 = i2 + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> IsEnabledMessage() {
        return (MutableLiveData) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 1954261567, -1954261566, PdfViewerRepositoryImpl.FlutterError());
    }

    public final SingleLiveEvent<Double> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Double> singleLiveEvent = this.WakelockPlusApi;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return singleLiveEvent;
    }

    private static final Unit IsEnabledMessageCompanion(ValuePickerViewModel valuePickerViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{valuePickerViewModel, th}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -2046675027, 2046675027, PdfViewerRepositoryImpl.FlutterError());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$pLWS9btF3GDtRpTmzURRApS5fyY(ValuePickerViewModel valuePickerViewModel, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(valuePickerViewModel);
        int i4 = WakelockPlusApiCodec + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ZyUtpnqdKe8RmH-BAJ0lejKI3k4, reason: not valid java name */
    public static /* synthetic */ Unit m305$r8$lambda$ZyUtpnqdKe8RmHBAJ0lejKI3k4(ValuePickerViewModel valuePickerViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{valuePickerViewModel, th}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -2046675027, 2046675027, PdfViewerRepositoryImpl.FlutterError());
        int i4 = WakelockPlusApiCodec + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Gygyu-F0z9ro9T4BFuQKv13KQQI, reason: not valid java name */
    public static /* synthetic */ void m304$r8$lambda$GygyuF0z9ro9T4BFuQKv13KQQI(ValuePickerViewModel valuePickerViewModel, double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(valuePickerViewModel, d);
        int i4 = WakelockPlusApiCodec + 49;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$ANBq6KVKg0NDW2xjREUbXu1iyGc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$74dSIEFzgRnY_jU4wmxXcGF9nAI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCodec + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
