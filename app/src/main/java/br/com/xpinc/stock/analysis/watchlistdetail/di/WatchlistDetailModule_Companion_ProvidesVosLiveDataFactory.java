package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlistdetail.di.WatchlistDetailModule;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistDetailModule_Companion_ProvidesVosLiveDataFactory implements Factory<SingleLiveEvent<List<SimpleVO>>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final WatchlistDetailModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEventColorUtils = ColorUtils();
        int i4 = ColorUtils + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventColorUtils;
    }

    private SingleLiveEvent<List<SimpleVO>> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.IsEnabledMessageCompanion);
            throw null;
        }
        SingleLiveEvent<List<SimpleVO>> singleLiveEventFlutterError = FlutterError(this.IsEnabledMessageCompanion);
        int i3 = ColorUtils + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventFlutterError;
    }

    private static SingleLiveEvent<List<SimpleVO>> FlutterError(WatchlistDetailModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEvent = (SingleLiveEvent) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return singleLiveEvent;
    }
}
