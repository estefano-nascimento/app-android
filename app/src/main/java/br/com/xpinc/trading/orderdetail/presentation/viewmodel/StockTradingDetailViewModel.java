package br.com.xpinc.trading.orderdetail.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailCancelDialog;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailDialogInfoUIModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingCancelState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingOrderDetailButtonsState;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingResendState;
import com.google.android.gms.internal.gtm.zzqq;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0019\u0010\u001fJ\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020 ¢\u0006\u0004\b\u001c\u0010!J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020 ¢\u0006\u0004\b\u0019\u0010!J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020 ¢\u0006\u0004\b\u0017\u0010!J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010\u0014J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0014J\r\u0010'\u001a\u00020\u0012¢\u0006\u0004\b'\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020#¢\u0006\u0004\b\u0019\u0010%R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\u0006\n\u0004\b&\u0010-R\u001c\u0010$\u001a\u00020\n8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b+\u0010/R\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u00100R\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u000203058G¢\u0006\u0006\u001a\u0004\b$\u00106R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u000207028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u00104R\u0017\u00108\u001a\b\u0012\u0004\u0012\u000207058G¢\u0006\u0006\u001a\u0004\b*\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000209028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u00104R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u000209058G¢\u0006\u0006\u001a\u0004\b(\u00106"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p3", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "p4", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "p5", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "p6", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()V", "onStart", "onDestroy", "ColorUtils", "ToggleMessageCompanion", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;)V", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "IsEnabledMessage", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "", "(Ljava/lang/String;)V", "Messages_gKt", "", "FlutterError", "(Z)V", "WakelockPlusApi", "WakelockPlusApiCodec", "ToggleMessage", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "()Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingOrderDetailButtonsState;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingCancelState;", "ArtificialStackFrames", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingResendState;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingDetailViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingResendState> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTradingOrderDetailInteractor ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingCancelState> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingOrderDetailButtonsState> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockTradingOrderDetailAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private StockTradingOrderDetailUIModel FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i2);
        int i9 = ~i4;
        int i10 = ~(i9 | i2);
        int i11 = i8 | i10;
        int i12 = ~i2;
        int i13 = ~(i12 | i3);
        int i14 = (~(i4 | i7)) | i13 | i10;
        int i15 = (~(i9 | i3)) | (~(i12 | i9)) | i13;
        int i16 = i2 + i3 + i + ((-954185507) * i5) + (2055044340 * i6);
        int i17 = i16 * i16;
        int i18 = ((1110557339 * i2) - 760807424) + ((-878567756) * i3) + ((-1537228134) * i11) + (i14 * 768614067) + (768614067 * i15) + ((-1647181824) * i) + (1313472512 * i5) + (606601216 * i6) + ((-1232666624) * i17);
        int i19 = (i2 * 1290134917) + 267690129 + (i3 * 1290136780) + (i11 * (-1242)) + (i14 * 621) + (i15 * 621) + (i * 1290136159) + (i5 * 826674179) + (i6 * 1594648204) + (i17 * 572063744);
        switch (i18 + (i19 * i19 * 607715328)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return Messages_gKt(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTradingDetailViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, BehaviorSubject<Quote> behaviorSubject, StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel, StockTradingOrderDetailAnalytics stockTradingOrderDetailAnalytics, StockTradingOrderDetailInteractor stockTradingOrderDetailInteractor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailUIModel, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailAnalytics, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailInteractor, "");
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.IsEnabledMessage = iReporter;
        this.ColorUtils = behaviorSubject;
        this.FlutterError = stockTradingOrderDetailUIModel;
        this.ToggleMessageCompanion = stockTradingOrderDetailAnalytics;
        this.ToggleMessage = stockTradingOrderDetailInteractor;
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
    }

    public final LiveData<StockTradingOrderDetailButtonsState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Messages_gKt;
        }
        int i3 = 66 / 0;
        return this.Messages_gKt;
    }

    public final LiveData<StockTradingCancelState> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 85;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockTradingCancelState> mutableLiveData = this.WakelockPlusApi;
        int i5 = i2 + 21;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final LiveData<StockTradingResendState> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanioncodec2;
        }
        MutableLiveData<StockTradingResendState> mutableLiveData = this.WakelockPlusApiCompanioncodec2;
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.FlutterError.getAction().getShowCancel();
            obj.hashCode();
            throw null;
        }
        if (this.FlutterError.getAction().getShowCancel() == 0 && this.FlutterError.getAction().getShowEdit() == 0) {
            int i3 = WakelockPlusApiCodec + 57;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.CancelChangeButtons.INSTANCE);
            return;
        }
        if (this.FlutterError.getAction().getShowResend() == 0) {
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.ResendButton.INSTANCE);
            return;
        }
        if (this.FlutterError.getAction().getShowCancel() == 0) {
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.CancelButton.INSTANCE);
            return;
        }
        if (this.FlutterError.getAction().getShowEdit() != 0) {
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.NoButtons.INSTANCE);
            return;
        }
        int i5 = WakelockPlusApiCodec + 61;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.ChangeButton.INSTANCE);
        } else {
            this.Messages_gKt.setValue(StockTradingOrderDetailButtonsState.ChangeButton.INSTANCE);
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            super.onStart();
            stockTradingDetailViewModel.WakelockPlusApi.setValue(StockTradingCancelState.Init.INSTANCE);
            stockTradingDetailViewModel.WakelockPlusApiCompanioncodec2.setValue(StockTradingResendState.Init.INSTANCE);
            int i3 = ArtificialStackFrames + 21;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        super.onStart();
        stockTradingDetailViewModel.WakelockPlusApi.setValue(StockTradingCancelState.Init.INSTANCE);
        stockTradingDetailViewModel.WakelockPlusApiCompanioncodec2.setValue(StockTradingResendState.Init.INSTANCE);
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            getCompositeDisposable().ColorUtilsCompanion();
        } else {
            super.onDestroy();
            getCompositeDisposable().ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[PHI: r1 r2 r3 r4
      0x0041: PHI (r1v15 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel) = 
      (r1v5 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel)
      (r1v6 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel)
      (r1v17 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel)
     binds: [B:8:0x0039, B:10:0x003f, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r2v4 io.reactivex.disposables.CompositeDisposable) = 
      (r2v1 io.reactivex.disposables.CompositeDisposable)
      (r2v2 io.reactivex.disposables.CompositeDisposable)
      (r2v5 io.reactivex.disposables.CompositeDisposable)
     binds: [B:8:0x0039, B:10:0x003f, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r3v6 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor) = 
      (r3v0 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor)
      (r3v1 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor)
      (r3v7 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor)
     binds: [B:8:0x0039, B:10:0x003f, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v2 java.lang.String), (r4v7 java.lang.String) binds: [B:8:0x0039, B:10:0x003f, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[PHI: r1 r2 r3 r4
      0x003b: PHI (r1v6 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel) = 
      (r1v5 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel)
      (r1v17 br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel)
     binds: [B:8:0x0039, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r2v2 io.reactivex.disposables.CompositeDisposable) = (r2v1 io.reactivex.disposables.CompositeDisposable), (r2v5 io.reactivex.disposables.CompositeDisposable) binds: [B:8:0x0039, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r3v1 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor) = 
      (r3v0 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor)
      (r3v7 br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor)
     binds: [B:8:0x0039, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v7 java.lang.String) binds: [B:8:0x0039, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils() {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L27
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r1 = r12.FlutterError
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel r1 = r1.getAdicionalFields()
            io.reactivex.disposables.CompositeDisposable r2 = r12.getCompositeDisposable()
            br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor r3 = r12.ToggleMessage
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r4 = r12.FlutterError
            java.lang.String r4 = r4.getOrderId()
            r5 = 68
            int r5 = r5 / 0
            if (r1 == 0) goto L41
            goto L3b
        L27:
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r1 = r12.FlutterError
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel r1 = r1.getAdicionalFields()
            io.reactivex.disposables.CompositeDisposable r2 = r12.getCompositeDisposable()
            br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor r3 = r12.ToggleMessage
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r4 = r12.FlutterError
            java.lang.String r4 = r4.getOrderId()
            if (r1 == 0) goto L41
        L3b:
            java.lang.String r5 = r1.getOrigClOrderId()
            if (r5 != 0) goto L43
        L41:
            java.lang.String r5 = ""
        L43:
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r6 = r12.FlutterError
            int r6 = r6.getSentQuantity()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r7 = r12.FlutterError
            int r7 = r7.getSideId()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r8 = r12.FlutterError
            java.lang.String r8 = r8.getAssetSymbol()
            r9 = 0
            if (r1 == 0) goto L6d
            int r10 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r10 = r10 + 95
            int r11 = r10 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r11
            int r10 = r10 % r0
            if (r10 == 0) goto L69
            java.lang.String r0 = r1.getUniqueId()
            r9 = r0
            goto L76
        L69:
            r1.getUniqueId()
            throw r9
        L6d:
            int r1 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r1 = r1 + 65
            int r10 = r1 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r10
            int r1 = r1 % r0
        L76:
            io.reactivex.Single r0 = r3.ColorUtils(r4, r5, r6, r7, r8, r9)
            io.reactivex.Scheduler r1 = r12.IsEnabledMessageCompanion
            io.reactivex.Single r0 = r0.subscribeOn(r1)
            io.reactivex.Scheduler r1 = r12.ColorUtilsCompanion
            io.reactivex.Single r0 = r0.observeOn(r1)
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda9 r1 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda9
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda8 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda8
            r3.<init>()
            r1.<init>()
            io.reactivex.Single r0 = r0.doOnSubscribe(r1)
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda11 r1 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda11
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda10 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda10
            r3.<init>()
            r1.<init>()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda1 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda1
            r3.<init>()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda2 r4 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda2
            r4.<init>()
            io.reactivex.disposables.Disposable r0 = r0.subscribe(r1, r4)
            r2.ColorUtilsCompanion(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ColorUtils():void");
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 3;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingDetailViewModel stockTradingDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
            stockTradingDetailViewModel.WakelockPlusApi.setValue(StockTradingCancelState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        stockTradingDetailViewModel.WakelockPlusApi.setValue(StockTradingCancelState.Loading.INSTANCE);
        int i3 = 11 / 0;
        return Unit.INSTANCE;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 19;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingDetailViewModel stockTradingDetailViewModel, Boolean bool) {
        StockTradingCancelState.Error error;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        MutableLiveData<StockTradingCancelState> mutableLiveData = stockTradingDetailViewModel.WakelockPlusApi;
        if (!(!bool.booleanValue())) {
            error = StockTradingCancelState.Success.INSTANCE;
            int i2 = WakelockPlusApiCodec + 29;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        } else {
            error = StockTradingCancelState.Error.INSTANCE;
            int i4 = ArtificialStackFrames + 117;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 % 3;
            }
        }
        mutableLiveData.setValue(error);
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 109;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockTradingDetailViewModel stockTradingDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        stockTradingDetailViewModel.WakelockPlusApi.setValue(StockTradingCancelState.Error.INSTANCE);
        IReporter iReporter = stockTradingDetailViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 89;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ToggleMessageCompanion() {
        /*
            r15 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r1 = r15.FlutterError
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel r1 = r1.getAdicionalFields()
            io.reactivex.disposables.CompositeDisposable r2 = r15.getCompositeDisposable()
            br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor r3 = r15.ToggleMessage
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r4 = r15.FlutterError
            int r4 = r4.getSentQuantity()
            java.lang.String r5 = ""
            if (r1 == 0) goto L1f
            java.lang.String r6 = r1.getModule()
            if (r6 != 0) goto L20
        L1f:
            r6 = r5
        L20:
            r7 = 0
            if (r1 == 0) goto L3a
            int r8 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r8 = r8 + 95
            int r9 = r8 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r9
            int r8 = r8 % r0
            int r8 = r1.getTimeInForce()
            int r9 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r9 = r9 + 59
            int r10 = r9 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r10
            int r9 = r9 % r0
            goto L3b
        L3a:
            r8 = r7
        L3b:
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r9 = r15.FlutterError
            int r9 = r9.getSideId()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r10 = r15.FlutterError
            java.lang.String r10 = r10.getAssetSymbol()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r11 = r15.FlutterError
            double r11 = r11.getSentPrice()
            if (r1 == 0) goto L55
            java.lang.String r13 = r1.getExpireDate()
            if (r13 != 0) goto L5f
        L55:
            int r13 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r13 = r13 + 37
            int r14 = r13 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r14
            int r13 = r13 % r0
            r13 = r5
        L5f:
            if (r1 == 0) goto L7b
            int r5 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec
            int r5 = r5 + 101
            int r14 = r5 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames = r14
            int r5 = r5 % r0
            if (r5 == 0) goto L75
            java.lang.String r0 = r1.getUniqueId()
            r1 = 6
            int r1 = r1 / r7
            if (r0 != 0) goto L7d
            goto L7b
        L75:
            java.lang.String r0 = r1.getUniqueId()
            if (r0 != 0) goto L7d
        L7b:
            java.lang.String r0 = "AXA"
        L7d:
            r5 = r6
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r11
            r11 = r13
            r12 = r0
            io.reactivex.Single r0 = r3.ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r11, r12)
            io.reactivex.Scheduler r1 = r15.IsEnabledMessageCompanion
            io.reactivex.Single r0 = r0.subscribeOn(r1)
            io.reactivex.Scheduler r1 = r15.ColorUtilsCompanion
            io.reactivex.Single r0 = r0.observeOn(r1)
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda3 r1 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda3
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda0
            r3.<init>()
            r1.<init>()
            io.reactivex.Single r0 = r0.doOnSubscribe(r1)
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda5 r1 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda5
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda4 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda4
            r3.<init>()
            r1.<init>()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda6 r3 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda6
            r3.<init>()
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda7 r4 = new br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel$$ExternalSyntheticLambda7
            r4.<init>()
            io.reactivex.disposables.Disposable r0 = r0.subscribe(r1, r4)
            r2.ColorUtilsCompanion(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ToggleMessageCompanion():void");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        WakelockPlusApiCodec = i2 % 128;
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

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        stockTradingDetailViewModel.WakelockPlusApiCompanioncodec2.setValue(StockTradingResendState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 23;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 3;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(StockTradingDetailViewModel stockTradingDetailViewModel, Boolean bool) {
        StockTradingResendState.Error error;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        MutableLiveData<StockTradingResendState> mutableLiveData = stockTradingDetailViewModel.WakelockPlusApiCompanioncodec2;
        if (bool.booleanValue()) {
            int i2 = ArtificialStackFrames + 25;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                error = StockTradingResendState.Success.INSTANCE;
                int i3 = 88 / 0;
            } else {
                error = StockTradingResendState.Success.INSTANCE;
            }
        } else {
            error = StockTradingResendState.Error.INSTANCE;
            int i4 = ArtificialStackFrames + 93;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
        mutableLiveData.setValue(error);
        Unit unit = Unit.INSTANCE;
        int i6 = ArtificialStackFrames + 23;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ArtificialStackFrames + 69;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 31 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingDetailViewModel stockTradingDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingDetailViewModel, "");
        stockTradingDetailViewModel.WakelockPlusApiCompanioncodec2.setValue(StockTradingResendState.Error.INSTANCE);
        IReporter iReporter = stockTradingDetailViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialogColorUtils;
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 9;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            stockTradingOrderDetailCancelDialogColorUtils = stockTradingDetailViewModel.ToggleMessage.ColorUtils(stockTradingDetailViewModel.FlutterError.getSideText(), stockTradingDetailViewModel.FlutterError.getAssetSymbol(), stockTradingDetailViewModel.FlutterError.getType());
            int i3 = 30 / 0;
        } else {
            stockTradingOrderDetailCancelDialogColorUtils = stockTradingDetailViewModel.ToggleMessage.ColorUtils(stockTradingDetailViewModel.FlutterError.getSideText(), stockTradingDetailViewModel.FlutterError.getAssetSymbol(), stockTradingDetailViewModel.FlutterError.getType());
        }
        int i4 = WakelockPlusApiCodec + 109;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return stockTradingOrderDetailCancelDialogColorUtils;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            stockTradingDetailViewModel.FlutterError.getDialogInfo();
            obj.hashCode();
            throw null;
        }
        StockTradingOrderDetailDialogInfoUIModel dialogInfo = stockTradingDetailViewModel.FlutterError.getDialogInfo();
        int i3 = WakelockPlusApiCodec + 41;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return dialogInfo;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[PHI: r2
      0x0035: PHI (r2v8 java.lang.String) = (r2v7 java.lang.String), (r2v9 java.lang.String) binds: [B:10:0x0032, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics r3 = r11.ToggleMessageCompanion
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r2 = r11.FlutterError
            java.lang.String r4 = r2.getOrderId()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r2 = r11.FlutterError
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailAdicionalFieldsUIModel r2 = r2.getAdicionalFields()
            if (r2 == 0) goto L37
            int r5 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r5 = r5 + 117
            int r6 = r5 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L2e
            java.lang.String r2 = r2.getOrigClOrderId()
            r5 = 54
            int r5 = r5 / 0
            if (r2 != 0) goto L35
            goto L37
        L2e:
            java.lang.String r2 = r2.getOrigClOrderId()
            if (r2 != 0) goto L35
            goto L37
        L35:
            r5 = r2
            goto L41
        L37:
            int r2 = br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.ArtificialStackFrames
            int r2 = r2 + 117
            int r5 = r2 % 128
            br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.WakelockPlusApiCodec = r5
            int r2 = r2 % r1
            r5 = r0
        L41:
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r0 = r11.FlutterError
            java.lang.String r6 = r0.getAssetSymbol()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r0 = r11.FlutterError
            java.lang.String r7 = r0.getSideText()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r0 = r11.FlutterError
            java.lang.String r8 = r0.getStatusDescription()
            br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel r0 = r11.FlutterError
            java.lang.String r9 = r0.getType()
            r10 = r12
            r3.IsEnabledMessage(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel.IsEnabledMessage(java.lang.String):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            stockTradingDetailViewModel.ToggleMessageCompanion.IsEnabledMessageCompanion(str);
            return null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        stockTradingDetailViewModel.ToggleMessageCompanion.IsEnabledMessageCompanion(str);
        int i3 = 30 / 0;
        return null;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ToggleMessageCompanion.ColorUtilsCompanion(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion.ColorUtilsCompanion(p0);
        int i3 = ArtificialStackFrames + 11;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.ColorUtils();
            int i3 = 70 / 0;
        } else {
            this.ToggleMessageCompanion.ColorUtils();
        }
        int i4 = WakelockPlusApiCodec + 97;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.IsEnabledMessage(p0);
        } else {
            this.ToggleMessageCompanion.IsEnabledMessage(p0);
            int i3 = 15 / 0;
        }
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.FlutterError();
            int i3 = 40 / 0;
        } else {
            this.ToggleMessageCompanion.FlutterError();
        }
        int i4 = WakelockPlusApiCodec + 119;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.IsEnabledMessage();
        int i4 = ArtificialStackFrames + 17;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(p0);
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTradingDetailViewModel stockTradingDetailViewModel = (StockTradingDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingDetailViewModel, th);
        int i4 = ArtificialStackFrames + 43;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = WakelockPlusApiCodec + 101;
        ArtificialStackFrames = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = ArtificialStackFrames + 71;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ColorUtilsCompanion(StockTradingOrderDetailUIModel p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        int i4 = WakelockPlusApiCodec + 81;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    public final void ColorUtilsCompanion(String p0) {
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -326060853, 326060855, new Object[]{this, p0}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -346878338, 346878338, new Object[]{this}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public final StockTradingOrderDetailUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = this.FlutterError;
        int i5 = i3 + 33;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailUIModel;
    }

    public final StockTradingOrderDetailDialogInfoUIModel ColorUtilsCompanion() {
        return (StockTradingOrderDetailDialogInfoUIModel) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), 2066865973, -2066865968, new Object[]{this}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public final StockTradingOrderDetailCancelDialog IsEnabledMessage() {
        return (StockTradingOrderDetailCancelDialog) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -1615028038, 1615028041, new Object[]{this}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    private static final Unit FlutterError(StockTradingDetailViewModel stockTradingDetailViewModel) {
        return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), 635875070, -635875063, new Object[]{stockTradingDetailViewModel}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingDetailViewModel stockTradingDetailViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(stockTradingDetailViewModel, bool);
        }
        IsEnabledMessageCompanion(stockTradingDetailViewModel, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingDetailViewModel stockTradingDetailViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), 635875070, -635875063, new Object[]{stockTradingDetailViewModel}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        }
        int i3 = 23 / 0;
        return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), 635875070, -635875063, new Object[]{stockTradingDetailViewModel}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCodec + 67;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 63;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingDetailViewModel stockTradingDetailViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingDetailViewModel, bool);
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingDetailViewModel stockTradingDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(stockTradingDetailViewModel, th);
        }
        IsEnabledMessageCompanion(stockTradingDetailViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCodec + 37;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingDetailViewModel stockTradingDetailViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTradingDetailViewModel);
        int i4 = WakelockPlusApiCodec + 55;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingDetailViewModel stockTradingDetailViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(zzqq.ColorUtilsCompanion(), -1239639553, 1239639559, new Object[]{stockTradingDetailViewModel, th}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
    }
}
