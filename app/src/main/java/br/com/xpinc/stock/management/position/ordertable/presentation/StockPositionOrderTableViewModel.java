package br.com.xpinc.stock.management.position.ordertable.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor;
import br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems;
import br.com.xpinc.stock.widget.xpviewcomponents.ActionSnack;
import com.google.android.gms.internal.measurement.zzee;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R(\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b\u0015\u0010*R(\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u001a\u0010*R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020+0&8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010)\u001a\u0004\b\u001c\u0010*R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0&8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b\u001e\u0010*"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;", "p0", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;", "p1", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "onStart", "ToggleMessageCompanion", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "FlutterError", "()Z", "IsEnabledMessageCompanion", "ToggleMessage", "ColorUtils", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;", "IsEnabledMessage", "WakelockPlusApi", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionSnack;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockPositionOrderTableInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ActionSnack> WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockPositionOrderTableAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MutableLiveData<List<OrderTableItems>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private MutableLiveData<List<OrderTableItems>> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;
    private final MutableLiveData<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final StockPositionOrderTableUiModel IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i2 | i;
        int i8 = ~((~i) | i2);
        int i9 = ~i2;
        int i10 = i8 | (~(i9 | i4 | i));
        int i11 = (~(i | i9)) | i4;
        int i12 = i2 + i4 + i5 + (2127773517 * i3) + (1026174006 * i6);
        int i13 = i12 * i12;
        int i14 = (i2 * (-484454144)) + 743702528 + ((-484454144) * i4) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i5) + (367263744 * i3) + ((-1434976256) * i6) + (1105526784 * i13);
        int i15 = (i2 * 21308160) + 1622758390 + (i4 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i5 * 21309107) + (i3 * 1708896471) + (i6 * 664464834) + (i13 * 287244288);
        int i16 = i14 + (i15 * i15 * 966983680);
        if (i16 == 1) {
            return ColorUtils(objArr);
        }
        if (i16 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 3) {
            return IsEnabledMessage(objArr);
        }
        if (i16 != 4) {
            return IsEnabledMessageCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i17 = 2 % 2;
        int i18 = WakelockPlusApiCodec + 21;
        ArtificialStackFrames = i18 % 128;
        int i19 = i18 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i20 = ArtificialStackFrames + 101;
        WakelockPlusApiCodec = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    @Inject
    public StockPositionOrderTableViewModel(StockPositionOrderTableInteractor stockPositionOrderTableInteractor, StockPositionOrderTableUiModel stockPositionOrderTableUiModel, StockPositionOrderTableAnalytics stockPositionOrderTableAnalytics, CrashReporter crashReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(stockPositionOrderTableInteractor, "");
        Intrinsics.checkNotNullParameter(stockPositionOrderTableUiModel, "");
        Intrinsics.checkNotNullParameter(stockPositionOrderTableAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = stockPositionOrderTableInteractor;
        this.IsEnabledMessageCompanion = stockPositionOrderTableUiModel;
        this.ColorUtils = stockPositionOrderTableAnalytics;
        this.ColorUtilsCompanion = crashReporter;
        this.FlutterError = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            ToggleMessageCompanion();
            int i3 = 2 / 0;
        } else {
            super.onCreate();
            ToggleMessageCompanion();
        }
        int i4 = WakelockPlusApiCodec + 7;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            super.onStart();
            this.ColorUtils.ColorUtils();
            int i3 = ArtificialStackFrames + 25;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onStart();
        this.ColorUtils.ColorUtils();
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<OrderTableItems>> singleSubscribeOn = this.IsEnabledMessage.IsEnabledMessage().observeOn(this.FlutterError).subscribeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockPositionOrderTableViewModel.ColorUtils(this.ColorUtils, (List) obj);
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super List<OrderTableItems>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionOrderTableViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 29;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 16 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionOrderTableViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockPositionOrderTableViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionOrderTableViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCodec + 115;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 78 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 13;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 47 / 0;
        return null;
    }

    private static final Unit FlutterError(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableViewModel, "");
        stockPositionOrderTableViewModel.ToggleMessage.setValue(list);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 81;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit FlutterError(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionOrderTableViewModel, "");
            CrashReporter crashReporter = stockPositionOrderTableViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionOrderTableViewModel, "");
        CrashReporter crashReporter2 = stockPositionOrderTableViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ArtificialStackFrames + 59;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 77 / 0;
        }
        return unit2;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtilsCompanion(p0);
        List<OrderTableItems> value = this.WakelockPlusApiCompanion.getValue();
        if (value != null) {
            CompositeDisposable compositeDisposable = getCompositeDisposable();
            Single<Boolean> singleSubscribeOn = this.IsEnabledMessage.IsEnabledMessage(value).observeOn(this.FlutterError).subscribeOn(this.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unitColorUtils;
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 85;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        unitColorUtils = StockPositionOrderTableViewModel.ColorUtils(this.IsEnabledMessage);
                        int i6 = 38 / 0;
                    } else {
                        unitColorUtils = StockPositionOrderTableViewModel.ColorUtils(this.IsEnabledMessage);
                    }
                    int i7 = FlutterError + 83;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        return unitColorUtils;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda5
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 95;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    StockPositionOrderTableViewModel.ColorUtils(zzee.ColorUtils(), -1004398472, zzee.ColorUtils(), 1004398472, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
                    int i7 = IsEnabledMessage + 29;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 65;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessageCompanion = StockPositionOrderTableViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    int i7 = ColorUtilsCompanion + 11;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 != 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel$$ExternalSyntheticLambda7
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 57;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    StockPositionOrderTableViewModel.FlutterError(function12, obj);
                    int i7 = IsEnabledMessageCompanion + 119;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        throw null;
                    }
                }
            }));
            int i4 = ArtificialStackFrames + 87;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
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

    private static final Unit IsEnabledMessageCompanion(StockPositionOrderTableViewModel stockPositionOrderTableViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableViewModel, "");
        stockPositionOrderTableViewModel.ToggleMessageCompanion.setValue(Unit.INSTANCE);
        stockPositionOrderTableViewModel.WakelockPlusApi.setValue(stockPositionOrderTableViewModel.IsEnabledMessageCompanion.FlutterError());
        stockPositionOrderTableViewModel.ColorUtils.IsEnabledMessage(true);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 69;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableViewModel, "");
        stockPositionOrderTableViewModel.WakelockPlusApi.setValue(stockPositionOrderTableViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        CrashReporter crashReporter = stockPositionOrderTableViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        stockPositionOrderTableViewModel.ColorUtils.IsEnabledMessage(false);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 111;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return unit;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = this.IsEnabledMessage.FlutterError(this.WakelockPlusApiCompanion.getValue());
        int i4 = ArtificialStackFrames + 89;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionOrderTableViewModel stockPositionOrderTableViewModel = (StockPositionOrderTableViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            stockPositionOrderTableViewModel.ColorUtils.IsEnabledMessage(str);
            return null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        stockPositionOrderTableViewModel.ColorUtils.IsEnabledMessage(str);
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.FlutterError(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.FlutterError();
        int i4 = WakelockPlusApiCodec + 65;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionOrderTableViewModel stockPositionOrderTableViewModel = (StockPositionOrderTableViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 49;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<OrderTableItems>> mutableLiveData = stockPositionOrderTableViewModel.ToggleMessage;
        int i5 = i3 + 79;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 7;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError(String p0) {
        ColorUtils(zzee.ColorUtils(), -1483791231, zzee.ColorUtils(), 1483791233, zzee.ColorUtils(), new Object[]{this, p0}, zzee.ColorUtils());
    }

    public final MutableLiveData<Unit> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        MutableLiveData<Unit> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 113;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<List<OrderTableItems>> IsEnabledMessageCompanion() {
        return (MutableLiveData) ColorUtils(zzee.ColorUtils(), 977020581, zzee.ColorUtils(), -977020578, zzee.ColorUtils(), new Object[]{this}, zzee.ColorUtils());
    }

    public final MutableLiveData<List<OrderTableItems>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<ActionSnack> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        MutableLiveData<ActionSnack> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 61;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        ColorUtils(zzee.ColorUtils(), 96035491, zzee.ColorUtils(), -96035487, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        ColorUtils(zzee.ColorUtils(), 1660362194, zzee.ColorUtils(), -1660362193, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stockPositionOrderTableViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockPositionOrderTableViewModel, th);
        int i3 = ArtificialStackFrames + 81;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 82 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(zzee.ColorUtils(), 96035491, zzee.ColorUtils(), -96035487, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
            int i3 = 98 / 0;
        } else {
            ColorUtils(zzee.ColorUtils(), 96035491, zzee.ColorUtils(), -96035487, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
        }
        int i4 = WakelockPlusApiCodec + 33;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionOrderTableViewModel stockPositionOrderTableViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionOrderTableViewModel);
        int i4 = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(zzee.ColorUtils(), 1660362194, zzee.ColorUtils(), -1660362193, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
        } else {
            ColorUtils(zzee.ColorUtils(), 1660362194, zzee.ColorUtils(), -1660362193, zzee.ColorUtils(), new Object[]{function1, obj}, zzee.ColorUtils());
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockPositionOrderTableViewModel, th);
        int i4 = ArtificialStackFrames + 107;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionOrderTableViewModel stockPositionOrderTableViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(stockPositionOrderTableViewModel, list);
        }
        FlutterError(stockPositionOrderTableViewModel, list);
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }
}
