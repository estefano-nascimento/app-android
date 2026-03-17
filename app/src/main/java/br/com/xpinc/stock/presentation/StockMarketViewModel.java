package br.com.xpinc.stock.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.domain.StockMarketInteractor;
import br.com.xpinc.stock.home.presentation.view.HomeFragment;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment;
import br.com.xpinc.stock.presentation.StockMarketAction;
import br.com.xpinc.stock.presentation.StockMarketState;
import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0095\u0001\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\"J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020#¢\u0006\u0004\b\u0016\u0010$J\r\u0010%\u001a\u00020\u0015¢\u0006\u0004\b%\u0010\u0017R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0014\u0010%\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010/R\u0014\u0010\u001a\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00104R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u000203058G¢\u0006\u0006\u001a\u0004\b+\u00106R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u00109R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u000208058G¢\u0006\u0006\u001a\u0004\b'\u00106R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u001f078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u00109\u001a\u0004\b-\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u00109R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020<058G¢\u0006\u0006\u001a\u0004\b \u00106"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/subjects/PublishSubject;", "", "p0", "p1", "p2", "p3", "p4", "p5", "Lio/reactivex/Scheduler;", "p6", "p7", "Lbr/com/xpinc/stock/domain/StockMarketInteractor;", "p8", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p9", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p10", "<init>", "(Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/domain/StockMarketInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "FlutterError", "()V", "WakelockPlusApi", "Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "Messages_gKt", "()Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "ToggleMessage", "", "ColorUtilsCompanion", "(I)V", "(Z)V", "", "(Ljava/lang/CharSequence;)V", "WakelockPlusApiCompanion", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "IsEnabledMessageCompanion", "ArtificialStackFrames", "ColorUtils", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/stock/domain/StockMarketInteractor;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/presentation/StockMarketAction;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/presentation/StockMarketState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "_BOUNDARY", "", "_CREATION", "ICustomTabsCallbackDefault"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockMarketViewModel extends BaseViewModel {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<StockMarketState> ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<StockMarketAction> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CrashReporter WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<String> _CREATION;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> _BOUNDARY;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PublishSubject<Boolean> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final PublishSubject<Boolean> IsEnabledMessageCompanion;
    private final StockMarketInteractor WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final PublishSubject<Boolean> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final RemoteConfigRepository Messages_gKt;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = i6 | i7 | i8;
        int i10 = ~(i2 | i7);
        int i11 = (~(i7 | i8)) | (~i6);
        int i12 = i6 + i + i5 + ((-1537480081) * i4) + ((-1176924877) * i3);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i6) - 1179058176) + ((-1443770816) * i) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i5) + (1226178560 * i4) + ((-1044512768) * i3) + (1201733632 * i13);
        int i15 = (i6 * 1018573086) + 1206756779 + (i * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i5 * 1018572655) + (i4 * (-758184159)) + (i3 * (-595421667)) + (i13 * (-1647378432));
        return i14 + ((i15 * i15) * 1518272512) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public StockMarketViewModel(@Named(IsEnabledMessage = "publisherStateSDK") PublishSubject<Boolean> publishSubject, @Named(IsEnabledMessage = "publisherViewPagerWatchlist") PublishSubject<Boolean> publishSubject2, @Named(IsEnabledMessage = "publisherViewPagerPosition") PublishSubject<Boolean> publishSubject3, @Named(IsEnabledMessage = "publisherViewPagerOrder") PublishSubject<Boolean> publishSubject4, @Named(IsEnabledMessage = "publisherViewPagerServices") PublishSubject<Boolean> publishSubject5, @Named(IsEnabledMessage = "publisherViewPagerHome") PublishSubject<Boolean> publishSubject6, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, StockMarketInteractor stockMarketInteractor, RemoteConfigRepository remoteConfigRepository, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(publishSubject2, "");
        Intrinsics.checkNotNullParameter(publishSubject3, "");
        Intrinsics.checkNotNullParameter(publishSubject4, "");
        Intrinsics.checkNotNullParameter(publishSubject5, "");
        Intrinsics.checkNotNullParameter(publishSubject6, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(stockMarketInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.IsEnabledMessage = publishSubject;
        this.FlutterError = publishSubject2;
        this.ColorUtilsCompanion = publishSubject3;
        this.IsEnabledMessageCompanion = publishSubject4;
        this.ColorUtils = publishSubject5;
        this.ToggleMessage = publishSubject6;
        this.ToggleMessageCompanion = scheduler;
        this.WakelockPlusApi = scheduler2;
        this.WakelockPlusApiCompanion = stockMarketInteractor;
        this.Messages_gKt = remoteConfigRepository;
        this.WakelockPlusApiCompanioncodec2 = crashReporter;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new SingleLiveEvent<>();
        this.ArtificialStackFrames = new MutableLiveData<>();
        this._BOUNDARY = new MutableLiveData<>();
        this._CREATION = new MutableLiveData<>();
    }

    public final LiveData<StockMarketAction> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 79;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        int i3 = 45 / 0;
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final LiveData<StockMarketState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 45;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockMarketState> mutableLiveData = this.ArtificialStackFrames;
        int i5 = i3 + 19;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final LiveData<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 25;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this._CREATION;
        }
        MutableLiveData<String> mutableLiveData = this._CREATION;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockMarketViewModel stockMarketViewModel = (StockMarketViewModel) objArr[0];
        int i = 2 % 2;
        if (!stockMarketViewModel.Messages_gKt.IsEnabledMessage("stocks_remove_tabs")) {
            stockMarketViewModel.WakelockPlusApi();
            return null;
        }
        int i2 = CoroutineDebuggingKt + 17;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        stockMarketViewModel.ArtificialStackFrames.setValue(StockMarketState.OpenHomeScreen.INSTANCE);
        int i4 = CoroutineDebuggingKt + 115;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 103;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        List listMutableListOf = CollectionsKt.mutableListOf(Messages_gKt(), ToggleMessageCompanion(), WakelockPlusApiCompanioncodec2());
        if (!this.Messages_gKt.IsEnabledMessage("stocks_show_home_first")) {
            int i5 = ICustomTabsCallback + 17;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
            listMutableListOf.add(ToggleMessage());
        }
        if (listMutableListOf.size() <= 3) {
            int i7 = ICustomTabsCallback + 31;
            CoroutineDebuggingKt = i7 % 128;
            int i8 = i7 % 2;
            i4 = 1;
        }
        this.ArtificialStackFrames.setValue(new StockMarketState.OpenScreen(listMutableListOf, i4));
        int i9 = CoroutineDebuggingKt + 83;
        ICustomTabsCallback = i9 % 128;
        int i10 = i9 % 2;
    }

    private StockMarketTabModel Messages_gKt() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 7;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        if (this.Messages_gKt.IsEnabledMessage("stocks_show_home_first")) {
            HomeFragment.Companion companion = HomeFragment.INSTANCE;
            return new StockMarketTabModel("Mercado", HomeFragment.Companion.IsEnabledMessageCompanion());
        }
        WatchlistFragment.Companion companion2 = WatchlistFragment.INSTANCE;
        StockMarketTabModel stockMarketTabModel = new StockMarketTabModel("Ativos", WatchlistFragment.Companion.ColorUtilsCompanion());
        int i4 = ICustomTabsCallback + 53;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return stockMarketTabModel;
    }

    private static StockMarketTabModel ToggleMessageCompanion() {
        int i = 2 % 2;
        StockPositionFragment.Companion companion = StockPositionFragment.INSTANCE;
        StockMarketTabModel stockMarketTabModel = new StockMarketTabModel("Posições", StockPositionFragment.Companion.ColorUtils());
        int i2 = ICustomTabsCallback + 77;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockMarketTabModel;
        }
        throw null;
    }

    private static StockMarketTabModel WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        StockTradingOrderFragment.Companion companion = StockTradingOrderFragment.IsEnabledMessage;
        StockMarketTabModel stockMarketTabModel = new StockMarketTabModel("Ordens", StockTradingOrderFragment.Companion.IsEnabledMessageCompanion());
        int i2 = CoroutineDebuggingKt + 71;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return stockMarketTabModel;
    }

    private static StockMarketTabModel ToggleMessage() {
        int i = 2 % 2;
        HomeFragment.Companion companion = HomeFragment.INSTANCE;
        StockMarketTabModel stockMarketTabModel = new StockMarketTabModel("Mercado", HomeFragment.Companion.IsEnabledMessageCompanion());
        int i2 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return stockMarketTabModel;
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        if (!this.Messages_gKt.IsEnabledMessage("stocks_remove_tabs")) {
            this._BOUNDARY.setValue(Integer.valueOf(p0));
            int i2 = CoroutineDebuggingKt + 17;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        if (p0 == 1) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new StockMarketAction.NavigateDeeplink(DeeplinkKt.IsEnabledMessageCompanion()));
            return;
        }
        if (p0 == 2) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new StockMarketAction.NavigateDeeplink(DeeplinkKt.ColorUtilsCompanion()));
            int i4 = ICustomTabsCallback + 119;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockMarketViewModel stockMarketViewModel = (StockMarketViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 101;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        stockMarketViewModel.IsEnabledMessage.onNext(Boolean.valueOf(zBooleanValue));
        int i4 = ICustomTabsCallback + 57;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void FlutterError(CharSequence p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zAreEqual = Intrinsics.areEqual(p0, "Ativos");
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        if (zAreEqual) {
            this.FlutterError.onNext(bool);
            this.ColorUtilsCompanion.onNext(bool2);
            this.IsEnabledMessageCompanion.onNext(bool2);
            this.ColorUtils.onNext(bool2);
            this.ToggleMessage.onNext(bool2);
            return;
        }
        if (Intrinsics.areEqual(p0, "Posições")) {
            this.FlutterError.onNext(bool2);
            this.ColorUtilsCompanion.onNext(bool);
            this.IsEnabledMessageCompanion.onNext(bool2);
            this.ColorUtils.onNext(bool2);
            this.ToggleMessage.onNext(bool2);
            int i4 = CoroutineDebuggingKt + 41;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        if (Intrinsics.areEqual(p0, "Ordens")) {
            this.FlutterError.onNext(bool2);
            this.ColorUtilsCompanion.onNext(bool2);
            this.IsEnabledMessageCompanion.onNext(bool);
            this.ColorUtils.onNext(bool2);
            this.ToggleMessage.onNext(bool2);
            return;
        }
        if (!Intrinsics.areEqual(p0, "Serviços")) {
            if (Intrinsics.areEqual(p0, "Mercado")) {
                this.FlutterError.onNext(bool2);
                this.ColorUtilsCompanion.onNext(bool2);
                this.IsEnabledMessageCompanion.onNext(bool2);
                this.ColorUtils.onNext(bool2);
                this.ToggleMessage.onNext(bool);
                int i6 = CoroutineDebuggingKt + 19;
                ICustomTabsCallback = i6 % 128;
                int i7 = i6 % 2;
                return;
            }
            return;
        }
        int i8 = CoroutineDebuggingKt + 5;
        ICustomTabsCallback = i8 % 128;
        if (i8 % 2 == 0) {
            this.FlutterError.onNext(bool2);
            this.ColorUtilsCompanion.onNext(bool2);
            this.IsEnabledMessageCompanion.onNext(bool2);
            this.ColorUtils.onNext(bool);
            this.ToggleMessage.onNext(bool2);
            return;
        }
        this.FlutterError.onNext(bool2);
        this.ColorUtilsCompanion.onNext(bool2);
        this.IsEnabledMessageCompanion.onNext(bool2);
        this.ColorUtils.onNext(bool);
        this.ToggleMessage.onNext(bool2);
        throw null;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 95;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this._CREATION.setValue(this.Messages_gKt.ColorUtils("stocks_faq_url"));
        int i4 = CoroutineDebuggingKt + 43;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(boolean p0) {
        FlutterError(-1345267910, new Object[]{this, Boolean.valueOf(p0)}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1345267910);
    }

    public final void FlutterError() {
        FlutterError(1683915122, new Object[]{this}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1683915121);
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 19;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return this._BOUNDARY;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
