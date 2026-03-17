package br.com.xpinc.stock.services.cancellation.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics;
import br.com.xpinc.stock.services.cancellation.domain.CancellationInteractor;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReason;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasons;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationRequestState;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import com.google.android.gms.measurement.internal.zzga;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020#J\u000e\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\u001fJ\u000e\u0010.\u001a\u00020*2\u0006\u0010-\u001a\u00020\bJ\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u00020*J\u0006\u00101\u001a\u00020*J\r\u00102\u001a\u00020\u001fH\u0000¢\u0006\u0002\b3J\r\u00104\u001a\u00020\u001fH\u0000¢\u0006\u0002\b5J\u0012\u00106\u001a\u00020*2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\bJ\u0006\u00108\u001a\u00020*J\u0006\u00109\u001a\u00020*J\u0006\u0010:\u001a\u00020*J\u0006\u0010;\u001a\u00020*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00178F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00178F¢\u0006\u0006\u001a\u0004\b%\u0010\u0019R\u0012\u0010&\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010(\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "serviceId", "", "serviceName", "", "analytics", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;", "interactor", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;", "remoteConfigRepository", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "reporter", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;ILjava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "_screenState", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/ScreenState;", "screenState", "Landroidx/lifecycle/LiveData;", "getScreenState", "()Landroidx/lifecycle/LiveData;", "_cancellationRequestState", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationRequestState;", "cancellationRequestState", "getCancellationRequestState", "_isCancellationRequestButtonEnable", "", "kotlin.jvm.PlatformType", "isCancellationRequestButtonEnable", "_cancellationReason", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "cancellationReason", "getCancellationReason", "isCheckboxChecked", "Ljava/lang/Boolean;", "cancellationReasonCustomExplanation", "setCancellationReason", "", Constants.REASON, "setIsCheckboxChecked", "value", "setCancellationReasonCustomExplanation", "getServiceCancellationReasons", "postCancellation", "validateCancellationButtonEnable", "validateCheckbox", "validateCheckbox$services_release", "validateRadioButton", "validateRadioButton$services_release", "sendReasonsScreenView", "reasonType", "sendReasonsErrorScreenView", "sendTokenScreenView", "sendCancellationSuccessScreenView", "sendCancellationErrorScreenView", "services_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;
    private static int _BOUNDARY = 1;
    private final MutableLiveData<CancellationReason> ColorUtils;
    private final CancellationAnalytics ColorUtilsCompanion;
    private final MutableLiveData<ScreenState> FlutterError;
    private final MutableLiveData<CancellationRequestState> IsEnabledMessage;
    private final MutableLiveData<Boolean> IsEnabledMessageCompanion;
    private final CancellationInteractor Messages_gKt;
    private final Scheduler ToggleMessage;
    private String ToggleMessageCompanion;
    private Boolean WakelockPlusApi;
    private final RemoteConfigRepository WakelockPlusApiCodec;
    private final Scheduler WakelockPlusApiCompanion;
    private final CrashReporter WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final int WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~i5) | i8;
        int i10 = ~(i5 | i8);
        int i11 = i2 + i + i3 + ((-714989572) * i6) + (1142003473 * i4);
        int i12 = i11 * i11;
        int i13 = (((-190873766) * i2) - 1983905792) + (1136689320 * i) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i3) + ((-1891631104) * i6) + ((-1355808768) * i4) + ((-1882259456) * i12);
        int i14 = (i2 * (-1158907614)) + 1427560840 + (i * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + (i3 * (-1158906635)) + (i6 * 1387703340) + (i4 * 1202573125) + (i12 * (-451215360));
        switch (i13 + (i14 * i14 * (-310837248))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
                CancellationReasons cancellationReasons = (CancellationReasons) objArr[1];
                int i15 = 2 % 2;
                Intrinsics.checkNotNullParameter(cancellationViewModel, "");
                MutableLiveData<ScreenState> mutableLiveData = cancellationViewModel.FlutterError;
                Intrinsics.checkNotNull(cancellationReasons);
                mutableLiveData.setValue(new ScreenState.Success(cancellationReasons));
                Unit unit = Unit.INSTANCE;
                int i16 = _BOUNDARY + 31;
                ArtificialStackFrames = i16 % 128;
                int i17 = i16 % 2;
                return unit;
            case 7:
                return WakelockPlusApiCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public CancellationViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, int i, String str, CancellationAnalytics cancellationAnalytics, CancellationInteractor cancellationInteractor, RemoteConfigRepository remoteConfigRepository, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(cancellationAnalytics, "");
        Intrinsics.checkNotNullParameter(cancellationInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.WakelockPlusApiCompanion = scheduler;
        this.ToggleMessage = scheduler2;
        this.WakelockPlusApiCompanioncodec2 = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        this.ColorUtilsCompanion = cancellationAnalytics;
        this.Messages_gKt = cancellationInteractor;
        this.WakelockPlusApiCodec = remoteConfigRepository;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = crashReporter;
        this.FlutterError = new MutableLiveData<>();
        this.IsEnabledMessage = new MutableLiveData<>();
        this.IsEnabledMessageCompanion = new MutableLiveData<>(Boolean.FALSE);
        this.ColorUtils = new MutableLiveData<>();
        this.ToggleMessageCompanion = "";
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        if (i2 % 2 != 0) {
            MutableLiveData<ScreenState> mutableLiveData = cancellationViewModel.FlutterError;
            throw null;
        }
        MutableLiveData<ScreenState> mutableLiveData2 = cancellationViewModel.FlutterError;
        int i4 = i3 + 17;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData2;
    }

    public final LiveData<CancellationRequestState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        MutableLiveData<CancellationRequestState> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 39;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i3 + 55;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<CancellationReason> FlutterError() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        MutableLiveData<CancellationReason> mutableLiveData = this.ColorUtils;
        throw null;
    }

    public final void ColorUtils(CancellationReason cancellationReason) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationReason, "");
        String type = cancellationReason.getType();
        CancellationReason value = FlutterError().getValue();
        String type2 = null;
        if (value != null) {
            int i2 = _BOUNDARY + 7;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                value.getType();
                throw null;
            }
            type2 = value.getType();
            int i3 = ArtificialStackFrames + 27;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
        }
        if (!Intrinsics.areEqual(type, type2)) {
            FlutterError(527806934, -527806931, zzga.ColorUtils(), new Object[]{this, cancellationReason.getType()}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
        }
        this.ColorUtils.setValue(cancellationReason);
        WakelockPlusApi();
    }

    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi = Boolean.valueOf(z);
        WakelockPlusApi();
        int i4 = _BOUNDARY + 123;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.ToggleMessageCompanion = str;
            WakelockPlusApi();
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.ToggleMessageCompanion = str;
            WakelockPlusApi();
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<CancellationReasons> singleObserveOn = this.Messages_gKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2).subscribeOn(this.ToggleMessage).observeOn(this.WakelockPlusApiCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = CancellationViewModel.IsEnabledMessage(this.ColorUtils);
                    int i4 = 86 / 0;
                } else {
                    unitIsEnabledMessage = CancellationViewModel.IsEnabledMessage(this.ColorUtils);
                }
                int i5 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<CancellationReasons> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CancellationViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 74 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = CancellationViewModel.ColorUtils(this.ColorUtils, (CancellationReasons) obj);
                int i5 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super CancellationReasons> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CancellationViewModel.FlutterError(1157158343, -1157158342, zzga.ColorUtils(), new Object[]{function12, obj}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 32 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = CancellationViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CancellationViewModel.WakelockPlusApi(function13, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ArtificialStackFrames + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        _BOUNDARY = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _BOUNDARY + 55;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(CancellationViewModel cancellationViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cancellationViewModel, "");
            cancellationViewModel.FlutterError.setValue(ScreenState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(cancellationViewModel, "");
        cancellationViewModel.FlutterError.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 11;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 1;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r3 r4
      0x003a: PHI (r3v5 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>) = 
      (r3v4 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>)
      (r3v11 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>)
     binds: [B:10:0x0038, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r4v7 br.com.xpinc.stock.commons.data.model.ErrorResponse) = (r4v6 br.com.xpinc.stock.commons.data.model.ErrorResponse), (r4v11 br.com.xpinc.stock.commons.data.model.ErrorResponse) binds: [B:10:0x0038, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[PHI: r3
      0x0048: PHI (r3v10 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>) = 
      (r3v4 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>)
      (r3v11 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState>)
     binds: [B:10:0x0038, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            boolean r1 = r4 instanceof br.com.xpinc.stock.commons.exceptions.ServicesException
            if (r1 == 0) goto L56
            int r1 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2b
            br.com.xpinc.commons.shared.reporter.CrashReporter r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1.FlutterError(r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState> r3 = r3.FlutterError
            br.com.xpinc.stock.commons.exceptions.ServicesException r4 = (br.com.xpinc.stock.commons.exceptions.ServicesException) r4
            br.com.xpinc.stock.commons.data.model.ErrorResponse r4 = r4.IsEnabledMessage()
            r1 = 23
            int r1 = r1 / 0
            if (r4 == 0) goto L48
            goto L3a
        L2b:
            br.com.xpinc.commons.shared.reporter.CrashReporter r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1.FlutterError(r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState> r3 = r3.FlutterError
            br.com.xpinc.stock.commons.exceptions.ServicesException r4 = (br.com.xpinc.stock.commons.exceptions.ServicesException) r4
            br.com.xpinc.stock.commons.data.model.ErrorResponse r4 = r4.IsEnabledMessage()
            if (r4 == 0) goto L48
        L3a:
            java.lang.String r1 = r4.getTitle()
            java.lang.String r4 = r4.getMessage()
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Error r2 = new br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Error
            r2.<init>(r1, r4)
            goto L49
        L48:
            r2 = 0
        L49:
            r3.setValue(r2)
            int r3 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames = r4
            int r3 = r3 % r0
            goto L6c
        L56:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState> r4 = r3.FlutterError
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r3.WakelockPlusApiCodec
            java.lang.String r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0()
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r3 = r3.WakelockPlusApiCodec
            java.lang.String r3 = r3.ArtificialStackFrames()
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Error r2 = new br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Error
            r2.<init>(r1, r3)
            r4.setValue(r2)
        L6c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames
            int r4 = r4 + 21
            int r1 = r4 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.FlutterError(br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel, java.lang.Throwable):kotlin.Unit");
    }

    public final void Messages_gKt() {
        ScreenState.Success success;
        Boolean hasOtp;
        CancellationReasons cancellationReasonsIsEnabledMessage;
        int i = 2 % 2;
        CancellationReason value = FlutterError().getValue();
        Object obj = null;
        if (value != null) {
            int id = value.getId();
            Object value2 = ((LiveData) FlutterError(1575180195, -1575180191, zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils())).getValue();
            if (value2 instanceof ScreenState.Success) {
                int i2 = _BOUNDARY + 117;
                ArtificialStackFrames = i2 % 128;
                int i3 = i2 % 2;
                success = (ScreenState.Success) value2;
            } else {
                success = null;
            }
            if (success == null || (cancellationReasonsIsEnabledMessage = success.IsEnabledMessage()) == null) {
                hasOtp = null;
            } else {
                int i4 = _BOUNDARY + 67;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 != 0) {
                    cancellationReasonsIsEnabledMessage.getHasOtp();
                    obj.hashCode();
                    throw null;
                }
                hasOtp = cancellationReasonsIsEnabledMessage.getHasOtp();
            }
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            Single<Feedback> singleObserveOn = this.Messages_gKt.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, Intrinsics.areEqual(hasOtp, Boolean.TRUE), id, this.ToggleMessageCompanion).subscribeOn(this.ToggleMessage).observeOn(this.WakelockPlusApiCompanion);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 7;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitColorUtils = CancellationViewModel.ColorUtils(this.ColorUtils);
                    if (i7 == 0) {
                        int i8 = 89 / 0;
                    }
                    return unitColorUtils;
                }
            };
            Single<Feedback> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda9
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 83;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    CancellationViewModel.ColorUtils(function1, obj2);
                    if (i7 == 0) {
                        throw null;
                    }
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda10
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit unitColorUtils;
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 101;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        unitColorUtils = CancellationViewModel.ColorUtils(this.ColorUtilsCompanion, (Feedback) obj2);
                        int i7 = 54 / 0;
                    } else {
                        unitColorUtils = CancellationViewModel.ColorUtils(this.ColorUtilsCompanion, (Feedback) obj2);
                    }
                    int i8 = IsEnabledMessage + 43;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    return unitColorUtils;
                }
            };
            Consumer<? super Feedback> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda11
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 31;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    CancellationViewModel.IsEnabledMessageCompanion(function12, obj2);
                    if (i7 != 0) {
                        throw null;
                    }
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 99;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessageCompanion = CancellationViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj2);
                    int i8 = ColorUtils + 21;
                    FlutterError = i8 % 128;
                    if (i8 % 2 == 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 81;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    CancellationViewModel.ColorUtilsCompanion(function13, obj2);
                    if (i7 == 0) {
                        int i8 = 5 / 0;
                    }
                }
            }));
        }
        int i5 = ArtificialStackFrames + 33;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(CancellationViewModel cancellationViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationViewModel, "");
        cancellationViewModel.IsEnabledMessage.setValue(CancellationRequestState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 47;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 121;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 97;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
        Feedback feedback = (Feedback) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationViewModel, "");
        MutableLiveData<CancellationRequestState> mutableLiveData = cancellationViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(feedback);
        mutableLiveData.setValue(new CancellationRequestState.Success(feedback));
        Unit unit = Unit.INSTANCE;
        int i2 = _BOUNDARY + 13;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationViewModel, "");
        CrashReporter crashReporter = cancellationViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        cancellationViewModel.IsEnabledMessage.setValue(CancellationRequestState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 79;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 73;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            boolean z = IsEnabledMessage().getValue() instanceof CancellationRequestState.Loading;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.IsEnabledMessageCompanion;
        boolean z2 = false;
        if (!(IsEnabledMessage().getValue() instanceof CancellationRequestState.Loading)) {
            if (((Boolean) FlutterError(-866930845, 866930845, zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils())).booleanValue() && WakelockPlusApiCompanioncodec2()) {
                int i3 = _BOUNDARY + 11;
                ArtificialStackFrames = i3 % 128;
                int i4 = i3 % 2;
                z2 = true;
            }
        }
        mutableLiveData.setValue(Boolean.valueOf(z2));
        int i5 = ArtificialStackFrames + 107;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r10) {
        /*
            r0 = 0
            r10 = r10[r0]
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel r10 = (br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel) r10
            r1 = 2
            int r2 = r1 % r1
            r2 = 1
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r10
            int r8 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r5 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r9 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r7 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            r4 = -1575180191(0xffffffffa21ca861, float:-2.1231081E-18)
            r3 = 1575180195(0x5de357a3, float:2.0477177E18)
            java.lang.Object r3 = FlutterError(r3, r4, r5, r6, r7, r8, r9)
            androidx.lifecycle.LiveData r3 = (androidx.view.LiveData) r3
            java.lang.Object r3 = r3.getValue()
            boolean r4 = r3 instanceof br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState.Success
            r5 = 0
            if (r4 == 0) goto L46
            int r4 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames
            int r4 = r4 + 81
            int r6 = r4 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY = r6
            int r4 = r4 % r1
            if (r4 != 0) goto L43
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Success r3 = (br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState.Success) r3
            r4 = 53
            int r4 = r4 / r0
            goto L47
        L43:
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState$Success r3 = (br.com.xpinc.stock.services.cancellation.presentation.viewmodel.ScreenState.Success) r3
            goto L47
        L46:
            r3 = r5
        L47:
            if (r3 != 0) goto L5a
            int r10 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames
            int r10 = r10 + 41
            int r2 = r10 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY = r2
            int r10 = r10 % r1
            if (r10 == 0) goto L59
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        L59:
            throw r5
        L5a:
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasons r3 = r3.IsEnabledMessage()
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationFooter r3 = r3.getFooter()
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox r3 = r3.getCheckbox()
            if (r3 == 0) goto L87
            int r3 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.ArtificialStackFrames
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel._BOUNDARY = r4
            int r3 = r3 % r1
            java.lang.Boolean r10 = r10.WakelockPlusApi
            if (r3 == 0) goto L7e
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r1)
            if (r10 == 0) goto L88
            goto L87
        L7e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            r5.hashCode()
            throw r5
        L87:
            r0 = r2
        L88:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private boolean WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            CancellationReason value = FlutterError().getValue();
            String type = value != null ? value.getType() : null;
            if (Intrinsics.areEqual(type, CancellationReasonType.IsEnabledMessage.FlutterError())) {
                int i3 = _BOUNDARY + 87;
                ArtificialStackFrames = i3 % 128;
                int i4 = i3 % 2;
                String str = this.ToggleMessageCompanion;
                if (!StringsKt.isBlank(str)) {
                    int i5 = ArtificialStackFrames + 109;
                    _BOUNDARY = i5 % 128;
                    int i6 = i5 % 2;
                    if (str.length() <= 240) {
                        return true;
                    }
                }
            } else if (type != null) {
                return true;
            }
            return false;
        }
        FlutterError().getValue();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(CancellationViewModel cancellationViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        _BOUNDARY = i2 % 128;
        String type = null;
        if (i2 % 2 == 0) {
            cancellationViewModel.FlutterError().getValue();
            throw null;
        }
        CancellationReason value = cancellationViewModel.FlutterError().getValue();
        if (value != null) {
            type = value.getType();
        } else {
            int i3 = ArtificialStackFrames + 23;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
        }
        int iColorUtils = zzga.ColorUtils();
        FlutterError(527806934, -527806931, zzga.ColorUtils(), new Object[]{cancellationViewModel, type}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            CancellationAnalytics cancellationAnalytics = cancellationViewModel.ColorUtilsCompanion;
            String str2 = cancellationViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1;
            CancellationReasonType.Companion companion = CancellationReasonType.INSTANCE;
            cancellationAnalytics.IsEnabledMessageCompanion(str2, CancellationReasonType.Companion.IsEnabledMessageCompanion(str));
            return null;
        }
        CancellationAnalytics cancellationAnalytics2 = cancellationViewModel.ColorUtilsCompanion;
        String str3 = cancellationViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1;
        CancellationReasonType.Companion companion2 = CancellationReasonType.INSTANCE;
        cancellationAnalytics2.IsEnabledMessageCompanion(str3, CancellationReasonType.Companion.IsEnabledMessageCompanion(str));
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        CancellationViewModel cancellationViewModel = (CancellationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 65;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        cancellationViewModel.ColorUtilsCompanion.IsEnabledMessage(cancellationViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int i4 = _BOUNDARY + 85;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void WakelockPlusApiCompanion() {
        String text;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        CancellationReason value = FlutterError().getValue();
        if (value != null) {
            int i4 = _BOUNDARY + 39;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                text = value.getText();
                int i5 = 44 / 0;
                if (text == null) {
                    return;
                }
            } else {
                text = value.getText();
                if (text == null) {
                    return;
                }
            }
            this.ColorUtilsCompanion.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, text);
        }
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        CancellationReason value = FlutterError().getValue();
        if (value != null) {
            int i2 = _BOUNDARY + 105;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            String text = value.getText();
            if (text != null) {
                int i4 = _BOUNDARY + 63;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                this.ColorUtilsCompanion.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, text);
                int i6 = _BOUNDARY + 105;
                ArtificialStackFrames = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 51;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private boolean WakelockPlusApiCodec() {
        return ((Boolean) FlutterError(-866930845, 866930845, zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils())).booleanValue();
    }

    private void IsEnabledMessage(String str) {
        int iColorUtils = zzga.ColorUtils();
        FlutterError(527806934, -527806931, zzga.ColorUtils(), new Object[]{this, str}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
    }

    public final void ToggleMessage() {
        int iColorUtils = zzga.ColorUtils();
        FlutterError(-2068693219, 2068693224, zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
    }

    public final LiveData<ScreenState> ColorUtils() {
        return (LiveData) FlutterError(1575180195, -1575180191, zzga.ColorUtils(), new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static final Unit FlutterError(CancellationViewModel cancellationViewModel, Feedback feedback) {
        return (Unit) FlutterError(-145405645, 145405652, zzga.ColorUtils(), new Object[]{cancellationViewModel, feedback}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(CancellationViewModel cancellationViewModel, Throwable th) {
        return (Unit) FlutterError(-213529829, 213529831, zzga.ColorUtils(), new Object[]{cancellationViewModel, th}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(CancellationViewModel cancellationViewModel, CancellationReasons cancellationReasons) {
        return (Unit) FlutterError(1373831724, -1373831718, zzga.ColorUtils(), new Object[]{cancellationViewModel, cancellationReasons}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(CancellationViewModel cancellationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(cancellationViewModel, th);
        int i4 = ArtificialStackFrames + 117;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = _BOUNDARY + 69;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ArtificialStackFrames + 67;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(CancellationViewModel cancellationViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(cancellationViewModel);
        int i4 = ArtificialStackFrames + 45;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(CancellationViewModel cancellationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzga.ColorUtils();
        Unit unit = (Unit) FlutterError(-213529829, 213529831, zzga.ColorUtils(), new Object[]{cancellationViewModel, th}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
        int i4 = ArtificialStackFrames + 125;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(CancellationViewModel cancellationViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(cancellationViewModel);
        int i4 = _BOUNDARY + 83;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int iColorUtils = zzga.ColorUtils();
        FlutterError(1157158343, -1157158342, zzga.ColorUtils(), new Object[]{function1, obj}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(CancellationViewModel cancellationViewModel, CancellationReasons cancellationReasons) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(1373831724, -1373831718, zzga.ColorUtils(), new Object[]{cancellationViewModel, cancellationReasons}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
        }
        Object[] objArr = {cancellationViewModel, cancellationReasons};
        int i3 = 68 / 0;
        return (Unit) FlutterError(1373831724, -1373831718, zzga.ColorUtils(), objArr, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(CancellationViewModel cancellationViewModel, Feedback feedback) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzga.ColorUtils();
        Unit unit = (Unit) FlutterError(-145405645, 145405652, zzga.ColorUtils(), new Object[]{cancellationViewModel, feedback}, zzga.ColorUtils(), iColorUtils, zzga.ColorUtils());
        int i4 = _BOUNDARY + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return unit;
    }
}
