package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailViewModel_Factory implements Factory<WatchlistDetailViewModel> {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int _BOUNDARY = 1;
    private final Provider<SingleLiveEvent<List<SimpleVO>>> ArtificialStackFrames;
    private final Provider<Dynamic> ColorUtils;
    private final Provider<IWatchlistDetailAnalytics> ColorUtilsCompanion;
    private final Provider<PublishSubject<Boolean>> FlutterError;
    private final Provider<WatchlistDetailInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<MutableLiveData<LoadingSelectionViewModelState>> Messages_gKt;
    private final Provider<String> ToggleMessage;
    private final Provider<BehaviorSubject<InsightContent>> ToggleMessageCompanion;
    private final Provider<BehaviorSubject<Quote>> WakelockPlusApi;
    private final Provider<CrashReporter> WakelockPlusApiCodec;
    private final Provider<Scheduler> WakelockPlusApiCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<Resources> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailViewModel watchlistDetailViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return watchlistDetailViewModelColorUtils;
    }

    private WatchlistDetailViewModel_Factory(Provider<WatchlistDetailInteractor> provider, Provider<BehaviorSubject<InsightContent>> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<String> provider5, Provider<BehaviorSubject<Quote>> provider6, Provider<SingleLiveEvent<List<SimpleVO>>> provider7, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider8, Provider<PublishSubject<Boolean>> provider9, Provider<IWatchlistDetailAnalytics> provider10, Provider<CrashReporter> provider11, Provider<Resources> provider12, Provider<Dynamic> provider13, Provider<RemoteConfigRepository> provider14) {
        this.IsEnabledMessage = provider;
        this.ToggleMessageCompanion = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ToggleMessage = provider5;
        this.WakelockPlusApi = provider6;
        this.ArtificialStackFrames = provider7;
        this.Messages_gKt = provider8;
        this.FlutterError = provider9;
        this.ColorUtilsCompanion = provider10;
        this.WakelockPlusApiCodec = provider11;
        this.WakelockPlusApiCompanioncodec2 = provider12;
        this.ColorUtils = provider13;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider14;
    }

    private WatchlistDetailViewModel ColorUtils() {
        int i = 2 % 2;
        WatchlistDetailViewModel watchlistDetailViewModel = new WatchlistDetailViewModel(this.IsEnabledMessage.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessage.get(), this.WakelockPlusApi.get(), this.ArtificialStackFrames.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCodec.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        int i2 = _BOUNDARY + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return watchlistDetailViewModel;
    }

    public static WatchlistDetailViewModel_Factory FlutterError(Provider<WatchlistDetailInteractor> provider, Provider<BehaviorSubject<InsightContent>> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<String> provider5, Provider<BehaviorSubject<Quote>> provider6, Provider<SingleLiveEvent<List<SimpleVO>>> provider7, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider8, Provider<PublishSubject<Boolean>> provider9, Provider<IWatchlistDetailAnalytics> provider10, Provider<CrashReporter> provider11, Provider<Resources> provider12, Provider<Dynamic> provider13, Provider<RemoteConfigRepository> provider14) {
        int i = 2 % 2;
        WatchlistDetailViewModel_Factory watchlistDetailViewModel_Factory = new WatchlistDetailViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
        int i2 = _BOUNDARY + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetailViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
