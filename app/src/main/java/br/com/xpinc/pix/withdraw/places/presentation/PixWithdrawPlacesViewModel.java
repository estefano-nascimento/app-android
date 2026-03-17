package br.com.xpinc.pix.withdraw.places.presentation;

import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.places.domain.interactor.IPixWithdrawPlacesInteractor;
import br.com.xpinc.pix.withdraw.places.presentation.analytics.IPixWithdrawPlacesAnalytics;
import br.com.xpinc.pix.withdraw.places.presentation.model.PixWithdrawPlaceVO;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R'\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b\u0014\u0010%R!\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b\u0019\u0010%"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "p2", "Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;", "p3", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "p4", "Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;", "p5", "<init>", "(Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;)V", "", "onCreate", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "IsEnabledMessage", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;", "ColorUtils", "ToggleMessage", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IPixWithdrawPlacesAnalytics WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IPixWithdrawPlacesInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DispatcherFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final PixWithdrawSearchData IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IPixWithdrawPlacesUIModel ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i3;
        int i9 = (~(i7 | i8 | (~i5))) | (~(i4 | i3 | i5));
        int i10 = (~(i8 | i5)) | (~(i8 | i4));
        int i11 = (~(i5 | i3)) | i4;
        int i12 = i4 + i3 + i2 + (1661237432 * i6) + (961048624 * i);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i4) - 281083904) + ((-1329838950) * i3) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i2) + ((-1559232512) * i6) + (1553989632 * i) + (2020540416 * i13);
        int i15 = (i4 * (-2040814728)) + 92927091 + (i3 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i2 * (-2040814133)) + (i6 * (-1614655000)) + (i * 500164112) + (i13 * 184877056);
        return i14 + ((i15 * i15) * 1800994816) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ IPixWithdrawPlacesUIModel ColorUtilsCompanion(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IPixWithdrawPlacesUIModel iPixWithdrawPlacesUIModel = pixWithdrawPlacesViewModel.ColorUtils;
        if (i3 != 0) {
            return iPixWithdrawPlacesUIModel;
        }
        throw null;
    }

    public static final /* synthetic */ PixWithdrawSearchData FlutterError(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = pixWithdrawPlacesViewModel.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return pixWithdrawSearchData;
        }
        throw null;
    }

    public static final /* synthetic */ DispatcherFacade IsEnabledMessage(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacade dispatcherFacade = pixWithdrawPlacesViewModel.ColorUtilsCompanion;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 97;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return dispatcherFacade;
    }

    public static final /* synthetic */ IReporter IsEnabledMessageCompanion(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 79;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        IReporter iReporter = pixWithdrawPlacesViewModel.FlutterError;
        int i5 = i2 + 29;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return iReporter;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel = (PixWithdrawPlacesViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        IPixWithdrawPlacesInteractor iPixWithdrawPlacesInteractor = pixWithdrawPlacesViewModel.IsEnabledMessage;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 119;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
        return iPixWithdrawPlacesInteractor;
    }

    @Inject
    public PixWithdrawPlacesViewModel(IPixWithdrawPlacesInteractor iPixWithdrawPlacesInteractor, IReporter iReporter, DispatcherFacade dispatcherFacade, IPixWithdrawPlacesUIModel iPixWithdrawPlacesUIModel, PixWithdrawSearchData pixWithdrawSearchData, IPixWithdrawPlacesAnalytics iPixWithdrawPlacesAnalytics) {
        Intrinsics.checkNotNullParameter(iPixWithdrawPlacesInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(iPixWithdrawPlacesUIModel, "");
        Intrinsics.checkNotNullParameter(pixWithdrawSearchData, "");
        Intrinsics.checkNotNullParameter(iPixWithdrawPlacesAnalytics, "");
        this.IsEnabledMessage = iPixWithdrawPlacesInteractor;
        this.FlutterError = iReporter;
        this.ColorUtilsCompanion = dispatcherFacade;
        this.ColorUtils = iPixWithdrawPlacesUIModel;
        this.IsEnabledMessageCompanion = pixWithdrawSearchData;
        this.WakelockPlusApi = iPixWithdrawPlacesAnalytics;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
                int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
                int iColorUtilsCompanion3 = RxAppBarLayout.ColorUtilsCompanion();
                MutableLiveData mutableLiveData = (MutableLiveData) PixWithdrawPlacesViewModel.FlutterError(RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, -981754902, 981754902, iColorUtilsCompanion, iColorUtilsCompanion3, new Object[0]);
                int i4 = FlutterError + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveData;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 115;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessage = PixWithdrawPlacesViewModel.IsEnabledMessage();
                int i4 = ColorUtils + 33;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataIsEnabledMessage;
            }
        });
    }

    private static final MutableLiveData ToggleMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<List<PixWithdrawPlaceVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
        }
        throw null;
    }

    private static final MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessageCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<ScreenState> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.ToggleMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.WakelockPlusApi.ColorUtils();
        IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FlutterError().setValue(ScreenState.FlutterError);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new PixWithdrawPlacesViewModel$loadPlaces$1(this, null), 3, null);
        int i2 = Messages_gKt + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessage = ToggleMessage();
        int i4 = Messages_gKt + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataToggleMessage;
    }

    public static final /* synthetic */ IPixWithdrawPlacesInteractor ColorUtils(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        Object[] objArr = {pixWithdrawPlacesViewModel};
        return (IPixWithdrawPlacesInteractor) FlutterError(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -879896393, 879896394, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), objArr);
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = Messages_gKt + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataToggleMessageCompanion;
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = RxAppBarLayout.ColorUtilsCompanion();
        return (MutableLiveData) FlutterError(RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, -981754902, 981754902, iColorUtilsCompanion, iColorUtilsCompanion3, new Object[0]);
    }
}
