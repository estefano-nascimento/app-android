package br.com.xpinc.stock.management.position.positiontab.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionFragmentViewModel_Factory implements Factory<StockPositionFragmentViewModel> {
    private static int ArtificialStackFrames = 0;
    private static int _BOUNDARY = 1;
    private final Provider<StockPositionAnalytics> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<MutableLiveData<LoadingSelectionViewModelState>> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockPositionInteractor> IsEnabledMessageCompanion;
    private final Provider<BehaviorSubject<String>> Messages_gKt;
    private final Provider<BehaviorSubject<List<StockPosition>>> ToggleMessage;
    private final Provider<PublishSubject<Boolean>> ToggleMessageCompanion;
    private final Provider<PublishSubject<Boolean>> WakelockPlusApi;
    private final Provider<SingleLiveEvent<List<SimpleVO>>> WakelockPlusApiCodec;
    private final Provider<PublishSubject<Boolean>> WakelockPlusApiCompanion;
    private final Provider<StockPositionUiModel> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<CrashReporter> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFragmentViewModel stockPositionFragmentViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = ArtificialStackFrames + 63;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionFragmentViewModelIsEnabledMessage;
    }

    private StockPositionFragmentViewModel_Factory(Provider<StockPositionInteractor> provider, Provider<SingleLiveEvent<List<SimpleVO>>> provider2, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<PublishSubject<Boolean>> provider6, Provider<PublishSubject<Boolean>> provider7, Provider<PublishSubject<Boolean>> provider8, Provider<BehaviorSubject<List<StockPosition>>> provider9, Provider<BehaviorSubject<String>> provider10, Provider<RemoteConfigRepository> provider11, Provider<StockPositionAnalytics> provider12, Provider<CrashReporter> provider13, Provider<StockPositionUiModel> provider14) {
        this.IsEnabledMessageCompanion = provider;
        this.WakelockPlusApiCodec = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessage = provider5;
        this.WakelockPlusApi = provider6;
        this.WakelockPlusApiCompanion = provider7;
        this.ToggleMessageCompanion = provider8;
        this.ToggleMessage = provider9;
        this.Messages_gKt = provider10;
        this.WakelockPlusApiCompanioncodec2 = provider11;
        this.ColorUtils = provider12;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider13;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider14;
    }

    private StockPositionFragmentViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockPositionFragmentViewModel stockPositionFragmentViewModel = new StockPositionFragmentViewModel(this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCodec.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCompanion.get(), this.ToggleMessageCompanion.get(), this.ToggleMessage.get(), this.Messages_gKt.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        int i2 = ArtificialStackFrames + 97;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPositionFragmentViewModel;
        }
        throw null;
    }

    public static StockPositionFragmentViewModel_Factory FlutterError(Provider<StockPositionInteractor> provider, Provider<SingleLiveEvent<List<SimpleVO>>> provider2, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<PublishSubject<Boolean>> provider6, Provider<PublishSubject<Boolean>> provider7, Provider<PublishSubject<Boolean>> provider8, Provider<BehaviorSubject<List<StockPosition>>> provider9, Provider<BehaviorSubject<String>> provider10, Provider<RemoteConfigRepository> provider11, Provider<StockPositionAnalytics> provider12, Provider<CrashReporter> provider13, Provider<StockPositionUiModel> provider14) {
        int i = 2 % 2;
        StockPositionFragmentViewModel_Factory stockPositionFragmentViewModel_Factory = new StockPositionFragmentViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
        int i2 = ArtificialStackFrames + 19;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionFragmentViewModel_Factory;
    }
}
