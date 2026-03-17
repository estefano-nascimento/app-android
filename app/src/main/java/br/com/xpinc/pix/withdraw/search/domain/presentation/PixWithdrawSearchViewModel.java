package br.com.xpinc.pix.withdraw.search.domain.presentation;

import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.presentation.analytics.IPixWithdrawSearchAnalytics;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawCityVO;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawSearchBuilder;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0019¢\u0006\u0004\b\u0013\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010$\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R'\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001d\u0010+R'\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0'0&8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b-\u0010+R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020.0&8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b\u001f\u0010+R%\u0010-\u001a\f\u0012\b\u0012\u0006*\u00020/0/0&8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b)\u0010+R!\u00102\u001a\b\u0012\u0004\u0012\u000201008GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u0002048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u00105"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "p2", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "p3", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;", "p4", "<init>", "(Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;)V", "", "onCreate", "()V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "", "FlutterError", "(Ljava/lang/Object;)V", "ColorUtils", "", "IsEnabledMessage", "(Z)V", "", "(Ljava/lang/String;)V", "ArtificialStackFrames", "ColorUtilsCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/analytics/IPixWithdrawSearchAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawStateVO;", "WakelockPlusApi", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawCityVO;", "ToggleMessage", "Lbr/com/xpinc/financecomponenents/ScreenState;", "", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawSearchBuilder;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawSearchBuilder;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DispatcherFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPixWithdrawSearchAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final PixWithdrawSearchBuilder WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IPixWithdrawSearchInteractor IsEnabledMessage;
    private final Lazy WakelockPlusApi;
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final IPixWithdrawSearchUIModel IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i4));
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i3 | i5));
        int i12 = i3 | i5;
        int i13 = i10 | i12;
        int i14 = (~(i4 | i3)) | (~i12);
        int i15 = i3 + i5 + i6 + (1068639271 * i2) + ((-1919980423) * i);
        int i16 = i15 * i15;
        int i17 = ((i3 * 1648758371) - 594280448) + (1648758371 * i5) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i6) + ((-1693188096) * i2) + (611057664 * i) + ((-810221568) * i16);
        int i18 = (i3 * 982247175) + 1844138806 + (i5 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i6 * 982246413) + (i2 * 1533776379) + (i * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ IReporter ColorUtils(PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = pixWithdrawSearchViewModel.FlutterError;
        if (i3 != 0) {
            return iReporter;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = (PixWithdrawSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IPixWithdrawSearchUIModel iPixWithdrawSearchUIModel = pixWithdrawSearchViewModel.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return iPixWithdrawSearchUIModel;
        }
        throw null;
    }

    public static final /* synthetic */ IPixWithdrawSearchInteractor ColorUtilsCompanion(PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IPixWithdrawSearchInteractor iPixWithdrawSearchInteractor = pixWithdrawSearchViewModel.IsEnabledMessage;
        if (i3 == 0) {
            return iPixWithdrawSearchInteractor;
        }
        throw null;
    }

    public static final /* synthetic */ DispatcherFacade IsEnabledMessageCompanion(PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        DispatcherFacade dispatcherFacade = pixWithdrawSearchViewModel.ColorUtilsCompanion;
        int i5 = i3 + 39;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacade;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(PixWithdrawSearchViewModel pixWithdrawSearchViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        pixWithdrawSearchViewModel.ColorUtilsCompanion(z);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Inject
    public PixWithdrawSearchViewModel(IPixWithdrawSearchInteractor iPixWithdrawSearchInteractor, IReporter iReporter, DispatcherFacade dispatcherFacade, IPixWithdrawSearchUIModel iPixWithdrawSearchUIModel, IPixWithdrawSearchAnalytics iPixWithdrawSearchAnalytics) {
        Intrinsics.checkNotNullParameter(iPixWithdrawSearchInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(iPixWithdrawSearchUIModel, "");
        Intrinsics.checkNotNullParameter(iPixWithdrawSearchAnalytics, "");
        this.IsEnabledMessage = iPixWithdrawSearchInteractor;
        this.FlutterError = iReporter;
        this.ColorUtilsCompanion = dispatcherFacade;
        this.IsEnabledMessageCompanion = iPixWithdrawSearchUIModel;
        this.ColorUtils = iPixWithdrawSearchAnalytics;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataFlutterError = PixWithdrawSearchViewModel.FlutterError();
                int i4 = ColorUtils + 25;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataFlutterError;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 63;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
                MutableLiveData mutableLiveData = (MutableLiveData) PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion3, -1575908177, iIsEnabledMessageCompanion, new Object[0], 1575908177, iIsEnabledMessageCompanion2);
                int i4 = IsEnabledMessageCompanion + 97;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveData;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessage = PixWithdrawSearchViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = PixWithdrawSearchViewModel.IsEnabledMessageCompanion();
                if (i3 == 0) {
                    int i4 = 79 / 0;
                }
                return mutableLiveDataIsEnabledMessageCompanion;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtilsCompanion = PixWithdrawSearchViewModel.ColorUtilsCompanion();
                int i4 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventColorUtilsCompanion;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = new PixWithdrawSearchBuilder();
    }

    private static final MutableLiveData _BOUNDARY() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<PixWithdrawStateVO>> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<PixWithdrawStateVO>> mutableLiveData = (MutableLiveData) this.WakelockPlusApi.getValue();
        int i4 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<PixWithdrawCityVO>> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<PixWithdrawCityVO>> mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = (PixWithdrawSearchViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveData = (MutableLiveData) pixWithdrawSearchViewModel.ToggleMessageCompanion.getValue();
        int i4 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCodec() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData(0);
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ToggleMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<NavDirection> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$onCreate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        public final void ColorUtilsCompanion(boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                PixWithdrawSearchViewModel.IsEnabledMessageCompanion((PixWithdrawSearchViewModel) this.receiver, z);
                throw null;
            }
            PixWithdrawSearchViewModel.IsEnabledMessageCompanion((PixWithdrawSearchViewModel) this.receiver, z);
            int i3 = ColorUtils + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Boolean bool) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(bool.booleanValue());
            Unit unit = Unit.INSTANCE;
            if (i3 != 0) {
                int i4 = 28 / 0;
            }
            int i5 = ColorUtils + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return unit;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, PixWithdrawSearchViewModel.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Z)V", 0);
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        this.ColorUtils.IsEnabledMessage();
        this.WakelockPlusApiCompanioncodec2.listenValidation(new AnonymousClass1(this));
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -1254731639, iIsEnabledMessageCompanion, new Object[]{this}, 1254731643, iIsEnabledMessageCompanion2);
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = (PixWithdrawSearchViewModel) objArr[0];
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(pixWithdrawSearchViewModel), null, null, new PixWithdrawSearchViewModel$loadStates$1(pixWithdrawSearchViewModel, null), 3, null);
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    public final void FlutterError(Object p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PixWithdrawStateVO pixWithdrawStateVO = (PixWithdrawStateVO) p0;
        this.WakelockPlusApiCompanioncodec2.setState(pixWithdrawStateVO.getState());
        ToggleMessage().setValue(CollectionsKt.emptyList());
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new PixWithdrawSearchViewModel$onStateSelected$1(this, pixWithdrawStateVO, null), 3, null);
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
    }

    public final void ColorUtils(Object p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanioncodec2.setCity(((PixWithdrawCityVO) p0).getName());
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = (PixWithdrawSearchViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        pixWithdrawSearchViewModel.WakelockPlusApiCompanioncodec2.setChangeChecked(zBooleanValue);
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return null;
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanioncodec2.setWithdrawChecked(p0);
        int i4 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanioncodec2.setQuery(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 81;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError();
        WakelockPlusApiCompanion().setValue(new ToPixWithdrawPlaces(this.WakelockPlusApiCompanioncodec2.buildSearchData()));
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Integer> mutableLiveDataWakelockPlusApi = WakelockPlusApi();
        Integer numValueOf = Integer.valueOf(p0 ? 1 : 0);
        if (i3 == 0) {
            mutableLiveDataWakelockPlusApi.setValue(numValueOf);
        } else {
            mutableLiveDataWakelockPlusApi.setValue(numValueOf);
            int i4 = 32 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MutableLiveData mutableLiveDataWakelockPlusApiCompanioncodec2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            int i3 = 32 / 0;
        } else {
            mutableLiveDataWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return mutableLiveDataWakelockPlusApiCompanioncodec2;
    }

    public final void IsEnabledMessage(boolean p0) {
        Object[] objArr = {this, Boolean.valueOf(p0)};
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -1519711900, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, 1519711901, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public final MutableLiveData<ScreenState> Messages_gKt() {
        Object[] objArr = {this};
        return (MutableLiveData) ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -237748326, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, 237748329, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -1254731639, iIsEnabledMessageCompanion, new Object[]{this}, 1254731643, iIsEnabledMessageCompanion2);
    }

    public static final /* synthetic */ IPixWithdrawSearchUIModel IsEnabledMessage(PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        Object[] objArr = {pixWithdrawSearchViewModel};
        return (IPixWithdrawSearchUIModel) ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1467274926, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, -1467274924, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i4 = WakelockPlusApiCompanioncodec2 + 79;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        MutableLiveData mutableLiveData_BOUNDARY;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData_BOUNDARY = _BOUNDARY();
            int i3 = 73 / 0;
        } else {
            mutableLiveData_BOUNDARY = _BOUNDARY();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return mutableLiveData_BOUNDARY;
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        return (MutableLiveData) ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion3, -1575908177, iIsEnabledMessageCompanion, new Object[0], 1575908177, iIsEnabledMessageCompanion2);
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return mutableLiveDataWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        SingleLiveEvent singleLiveEventICustomTabsCallbackDefault;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
            int i3 = 79 / 0;
        } else {
            singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        }
        int i4 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventICustomTabsCallbackDefault;
        }
        throw null;
    }
}
