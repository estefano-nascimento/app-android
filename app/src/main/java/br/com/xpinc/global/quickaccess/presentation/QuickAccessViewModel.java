package br.com.xpinc.global.quickaccess.presentation;

import br.com.xpinc.global.quickaccess.data.QuickAccessAnalytics;
import br.com.xpinc.global.quickaccess.domain.GetQuickAccessUseCase;
import br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.commons.widgets.domain.ClearWidgetCacheUseCase;
import br.com.xpinc.mobile.commons.widgets.domain.GetWidgetBoundsUseCase;
import br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewModel;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.view.StateComponent;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u001c\u0010\u001e\u001a\u00020\u00138\u0017@\u0016X\u0096\f¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0015\u0010#R \u0010)\u001a\b\u0012\u0004\u0012\u00020%0$8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170$8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b\u001e\u0010(R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130$8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b\u0018\u0010("}, d2 = {"Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/global/quickaccess/domain/GetQuickAccessUseCase;", "p2", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "p3", "Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;", "p4", "Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/global/quickaccess/domain/GetQuickAccessUseCase;Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;)V", "", "onCreate", "()V", "ColorUtilsCompanion", "", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "IsEnabledMessage", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;)V", "Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "ColorUtils", "(Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;)V", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/global/quickaccess/domain/GetQuickAccessUseCase;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lcom/xpinc/soma/view/StateComponent$State;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessViewModel extends WidgetViewModel {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final QuickAccessAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<String> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final GetQuickAccessUseCase ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SingleLiveEvent<StateComponent.State> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<QuickAccessContent> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~((~i2) | i7 | i4);
        int i9 = (~(i7 | (~i4))) | (~(i4 | i2));
        int i10 = (~(i2 | i3)) | i4;
        int i11 = i4 + i3 + i5 + ((-407681510) * i) + ((-298114539) * i6);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i4) + 672923648 + (2103481690 * i3) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i5) + ((-328728576) * i) + ((-2108424192) * i6) + ((-1296629760) * i12);
        int i14 = ((i4 * 57881544) - 1472685786) + (i3 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i5 * 57881749) + (i * 289608994) + (i6 * 969284153) + (i12 * 813891584);
        int i15 = i13 + (i14 * i14 * 454098944);
        return i15 != 1 ? i15 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public static final /* synthetic */ void ColorUtils(QuickAccessViewModel quickAccessViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        quickAccessViewModel.FlutterError(th);
        int i4 = ToggleMessage + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) objArr[0];
        QuickAccessContent quickAccessContent = (QuickAccessContent) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        quickAccessViewModel.ColorUtils(quickAccessContent);
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        int i5 = WakelockPlusApi + 107;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public QuickAccessViewModel(@Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2, GetQuickAccessUseCase getQuickAccessUseCase, QuickAccessAnalytics quickAccessAnalytics, ClearWidgetCacheUseCase clearWidgetCacheUseCase, GetWidgetBoundsUseCase getWidgetBoundsUseCase) {
        super(clearWidgetCacheUseCase, getWidgetBoundsUseCase);
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(getQuickAccessUseCase, "");
        Intrinsics.checkNotNullParameter(quickAccessAnalytics, "");
        Intrinsics.checkNotNullParameter(clearWidgetCacheUseCase, "");
        Intrinsics.checkNotNullParameter(getWidgetBoundsUseCase, "");
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = getQuickAccessUseCase;
        this.IsEnabledMessage = quickAccessAnalytics;
        this.IsEnabledMessageCompanion = "QuickAccess";
        this.ToggleMessageCompanion = new SingleLiveEvent<>();
        this.WakelockPlusApi = new SingleLiveEvent<>();
        this.Messages_gKt = new SingleLiveEvent<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt();
        int i4 = ToggleMessage + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 119;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(QuickAccessViewModel quickAccessViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
            quickAccessViewModel.ToggleMessageCompanion.setValue(StateComponent.State.WakelockPlusApi);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(quickAccessViewModel, "");
        quickAccessViewModel.ToggleMessageCompanion.setValue(StateComponent.State.WakelockPlusApi);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 34 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 103;
        ToggleMessage = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 89;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 65 / 0;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<QuickAccessContent> singleObserveOn = this.ColorUtils.ColorUtilsCompanion().subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = QuickAccessViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<QuickAccessContent> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    QuickAccessViewModel.ColorUtilsCompanion(function1, obj);
                    int i4 = 93 / 0;
                } else {
                    QuickAccessViewModel.ColorUtilsCompanion(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final QuickAccessViewModel$getContent$2 quickAccessViewModel$getContent$2 = new QuickAccessViewModel$getContent$2(this);
        Consumer<? super QuickAccessContent> consumer = new Consumer() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    QuickAccessViewModel.IsEnabledMessage(quickAccessViewModel$getContent$2, obj);
                    int i4 = 57 / 0;
                } else {
                    QuickAccessViewModel.IsEnabledMessage(quickAccessViewModel$getContent$2, obj);
                }
                int i5 = FlutterError + 17;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final QuickAccessViewModel$getContent$3 quickAccessViewModel$getContent$3 = new QuickAccessViewModel$getContent$3(this);
        Disposable disposableSubscribe = singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.global.quickaccess.presentation.QuickAccessViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuickAccessViewModel.IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{quickAccessViewModel$getContent$3, obj}, 782872566, -782872565, R.id.ColorUtils(), R.id.ColorUtils());
                int i5 = FlutterError + 61;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String p0, AnalyticsUserInteraction p1) {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 == 0) {
            str = p0;
            int i4 = 36 / 0;
            if (str == null) {
                return;
            }
        } else {
            str = p0;
            if (str == null) {
                return;
            }
        }
        int i5 = i3 + 13;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        if (StringsKt.isBlank(str)) {
            return;
        }
        QuickAccessAnalytics.DefaultImpls.FlutterError(this.IsEnabledMessage, p1);
        this.Messages_gKt.setValue(p0);
    }

    private final void ColorUtils(QuickAccessContent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.setValue(p0.getState());
            int i3 = 87 / 0;
            if (p0.getState() != StateComponent.State.ColorUtilsCompanion) {
                return;
            }
        } else {
            this.ToggleMessageCompanion.setValue(p0.getState());
            if (p0.getState() != StateComponent.State.ColorUtilsCompanion) {
                return;
            }
        }
        this.WakelockPlusApi.setValue(p0);
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion(p0);
        this.ToggleMessageCompanion.setValue(StateComponent.State.ColorUtils);
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{function1, obj}, 2104922388, -2104922388, R.id.ColorUtils(), R.id.ColorUtils());
            int i3 = 40 / 0;
        } else {
            IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{function1, obj}, 2104922388, -2104922388, R.id.ColorUtils(), R.id.ColorUtils());
        }
        int i4 = WakelockPlusApi + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewModel
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final SingleLiveEvent<StateComponent.State> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 119;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<StateComponent.State> singleLiveEvent = this.ToggleMessageCompanion;
        int i5 = i2 + 119;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<QuickAccessContent> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<QuickAccessContent> singleLiveEvent = this.WakelockPlusApi;
        int i5 = i3 + 105;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<String> ColorUtils() {
        SingleLiveEvent<String> singleLiveEvent;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 == 0) {
            singleLiveEvent = this.Messages_gKt;
            int i4 = 74 / 0;
        } else {
            singleLiveEvent = this.Messages_gKt;
        }
        int i5 = i3 + 11;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{function1, obj}, 2104922388, -2104922388, R.id.ColorUtils(), R.id.ColorUtils());
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(QuickAccessViewModel quickAccessViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(quickAccessViewModel);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        int i5 = WakelockPlusApi + 109;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
