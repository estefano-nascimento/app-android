package br.com.xpinc.stock.trading.externalorder.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.trading.data.StockTradingRepository;
import br.com.xpinc.stock.trading.externalorder.R;
import br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState;
import com.appsamurai.storyly.j;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0012\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0012\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0014\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010!\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b\u0014\u0010)"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;", "p0", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "p1", "Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p5", "<init>", "(Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;Lbr/com/xpinc/stock/trading/data/StockTradingRepository;Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "onCreate", "()V", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderStatus;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderStatus;)V", "", "", "(Ljava/lang/Throwable;)Z", "onDestroy", "ColorUtils", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "()Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "FlutterError", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/ChangeStatusState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final StockTradingExternalOrderAnalytics ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ChangeStatusState> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockTradingExternalOrderUIModel ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final StockTradingRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CrashReporter ToggleMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = ~(i7 | i2);
        int i10 = i8 | i9;
        int i11 = ~i6;
        int i12 = (~((~i2) | i7 | i6)) | (~(i7 | i11 | i2));
        int i13 = i9 | (~(i11 | i3));
        int i14 = i3 + i6 + i5 + ((-1696018712) * i4) + (2108813197 * i);
        int i15 = i14 * i14;
        int i16 = ((212195308 * i3) - 2121662464) + (1221732374 * i6) + (1009537066 * i10) + (i12 * (-504768533)) + ((-504768533) * i13) + (716963840 * i5) + (39845888 * i4) + (227278848 * i) + ((-1705377792) * i15);
        int i17 = ((i3 * 362004572) - 1408384217) + (i6 * 362004174) + (i10 * (-398)) + (i12 * 199) + (i13 * 199) + (i5 * 362004373) + (i4 * (-1290304248)) + (i * 155295761) + (i15 * (-60686336));
        int i18 = i16 + (i17 * i17 * (-1680474112));
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StockTradingExternalOrderViewModel(StockTradingExternalOrderAnalytics stockTradingExternalOrderAnalytics, StockTradingRepository stockTradingRepository, StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingRepository, "");
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderUIModel, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.ColorUtils = stockTradingExternalOrderAnalytics;
        this.IsEnabledMessageCompanion = stockTradingRepository;
        this.ColorUtilsCompanion = stockTradingExternalOrderUIModel;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = scheduler2;
        this.ToggleMessage = crashReporter;
        this.Messages_gKt = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.ColorUtils.FlutterError();
        } else {
            super.onCreate();
            this.ColorUtils.FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtils();
            return;
        }
        this.ColorUtils.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel = (StockTradingExternalOrderViewModel) objArr[0];
        final StockTradingExternalOrderStatus stockTradingExternalOrderStatus = (StockTradingExternalOrderStatus) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderStatus, "");
        CompositeDisposable compositeDisposable = stockTradingExternalOrderViewModel.getCompositeDisposable();
        Completable completableObserveOn = stockTradingExternalOrderViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(stockTradingExternalOrderViewModel.ColorUtilsCompanion.getId(), stockTradingExternalOrderStatus.getResponse()).subscribeOn(stockTradingExternalOrderViewModel.FlutterError).observeOn(stockTradingExternalOrderViewModel.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingExternalOrderViewModel.FlutterError(this.FlutterError);
                int i5 = ColorUtils + 37;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Completable completableDoOnSubscribe = completableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTradingExternalOrderViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 121;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr2 = {this.IsEnabledMessageCompanion, stockTradingExternalOrderStatus};
                    StockTradingExternalOrderViewModel.FlutterError(j.ColorUtils(), j.ColorUtils(), 263200379, j.ColorUtils(), j.ColorUtils(), objArr2, -263200377);
                    return;
                }
                Object[] objArr3 = {this.IsEnabledMessageCompanion, stockTradingExternalOrderStatus};
                StockTradingExternalOrderViewModel.FlutterError(j.ColorUtils(), j.ColorUtils(), 263200379, j.ColorUtils(), j.ColorUtils(), objArr3, -263200377);
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingExternalOrderViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoOnSubscribe.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingExternalOrderViewModel.ColorUtils(function12, obj);
                int i5 = IsEnabledMessage + 7;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        Messages_gKt = i2 % 128;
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

    private static final Unit IsEnabledMessage(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderViewModel, "");
        stockTradingExternalOrderViewModel.Messages_gKt.setValue(ChangeStatusState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047 A[PHI: r3
      0x0047: PHI (r3v7 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>) = 
      (r3v4 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>)
      (r3v8 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>)
     binds: [B:8:0x0034, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036 A[PHI: r3
      0x0036: PHI (r3v5 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>) = 
      (r3v4 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>)
      (r3v8 androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState>)
     binds: [B:8:0x0034, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel r1 = (br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel) r1
            r2 = 1
            r6 = r6[r2]
            br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus r6 = (br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus) r6
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel.WakelockPlusApi
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel.Messages_gKt = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState> r3 = r1.Messages_gKt
            br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus r4 = br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus.APPROVED
            r5 = 37
            int r5 = r5 / r0
            if (r6 != r4) goto L47
            goto L36
        L2a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState> r3 = r1.Messages_gKt
            br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus r0 = br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus.APPROVED
            if (r6 != r0) goto L47
        L36:
            br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState$Success r0 = new br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState$Success
            int r4 = br.com.xpinc.stock.trading.externalorder.R.string.ColorUtilsCompanion
            r0.<init>(r4)
            int r4 = br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel.Messages_gKt
            int r4 = r4 + 81
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel.WakelockPlusApi = r5
            int r4 = r4 % r2
            goto L4e
        L47:
            br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState$Success r0 = new br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState$Success
            int r2 = br.com.xpinc.stock.trading.externalorder.R.string.WakelockPlusApi
            r0.<init>(r2)
        L4e:
            r3.setValue(r0)
            br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics r0 = r1.ColorUtils
            boolean r6 = r6.getResponse()
            r0.ColorUtils(r6)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderViewModel, "");
        Intrinsics.checkNotNull(th);
        if (stockTradingExternalOrderViewModel.IsEnabledMessage(th)) {
            stockTradingExternalOrderViewModel.Messages_gKt.setValue(new ChangeStatusState.Error(R.string.FlutterError));
            stockTradingExternalOrderViewModel.ColorUtils.IsEnabledMessage(true);
        } else {
            stockTradingExternalOrderViewModel.Messages_gKt.setValue(new ChangeStatusState.Error(R.string.WakelockPlusApiCompanion));
            stockTradingExternalOrderViewModel.ColorUtils.IsEnabledMessage(false);
            int i4 = WakelockPlusApi + 29;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        stockTradingExternalOrderViewModel.ToggleMessage.FlutterError(th);
        return Unit.INSTANCE;
    }

    private final boolean IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        if (!(!(th instanceof TimeoutException))) {
            return true;
        }
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (th instanceof UnknownHostException) {
            return true;
        }
        if (!Intrinsics.areEqual(th.getCause(), th)) {
            int i4 = WakelockPlusApi + 119;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                th.getCause();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Throwable cause = th.getCause();
            if (cause != null && IsEnabledMessage(cause)) {
                int i5 = Messages_gKt + 83;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        getCompositeDisposable().ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel = (StockTradingExternalOrderViewModel) objArr[0];
        StockTradingExternalOrderStatus stockTradingExternalOrderStatus = (StockTradingExternalOrderStatus) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        int iColorUtils2 = j.ColorUtils();
        FlutterError(j.ColorUtils(), iColorUtils, -1734174279, j.ColorUtils(), iColorUtils2, new Object[]{stockTradingExternalOrderViewModel, stockTradingExternalOrderStatus}, 1734174279);
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final StockTradingExternalOrderUIModel ColorUtils() {
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 39;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            stockTradingExternalOrderUIModel = this.ColorUtilsCompanion;
            int i4 = 56 / 0;
        } else {
            stockTradingExternalOrderUIModel = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 51;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return stockTradingExternalOrderUIModel;
    }

    public final MutableLiveData<ChangeStatusState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<ChangeStatusState> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 69;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return mutableLiveData;
    }

    public final void ColorUtilsCompanion(StockTradingExternalOrderStatus p0) {
        int iColorUtils = j.ColorUtils();
        int iColorUtils2 = j.ColorUtils();
        FlutterError(j.ColorUtils(), iColorUtils, 999509785, j.ColorUtils(), iColorUtils2, new Object[]{this, p0}, -999509784);
    }

    private static final void ColorUtils(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel, StockTradingExternalOrderStatus stockTradingExternalOrderStatus) {
        int iColorUtils = j.ColorUtils();
        int iColorUtils2 = j.ColorUtils();
        FlutterError(j.ColorUtils(), iColorUtils, -1734174279, j.ColorUtils(), iColorUtils2, new Object[]{stockTradingExternalOrderViewModel, stockTradingExternalOrderStatus}, 1734174279);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(stockTradingExternalOrderViewModel, th);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingExternalOrderViewModel, th);
        int i3 = Messages_gKt + 29;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = Messages_gKt + 71;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel, StockTradingExternalOrderStatus stockTradingExternalOrderStatus) {
        int iColorUtils = j.ColorUtils();
        int iColorUtils2 = j.ColorUtils();
        FlutterError(j.ColorUtils(), iColorUtils, 263200379, j.ColorUtils(), iColorUtils2, new Object[]{stockTradingExternalOrderViewModel, stockTradingExternalOrderStatus}, -263200377);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stockTradingExternalOrderViewModel);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingExternalOrderViewModel);
        int i3 = WakelockPlusApi + 89;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
