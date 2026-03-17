package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailModule_ProvidesVosLiveDataFactory implements Factory<SingleLiveEvent<List<SimpleVO>>> {
    private static int ColorUtils = 1;
    private static final WatchlistDetailModule_ProvidesVosLiveDataFactory ColorUtilsCompanion = new WatchlistDetailModule_ProvidesVosLiveDataFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEventIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventIsEnabledMessage;
    }

    static {
        int i = FlutterError + 29;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static SingleLiveEvent<List<SimpleVO>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEventColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return singleLiveEventColorUtilsCompanion;
    }

    private static SingleLiveEvent<List<SimpleVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEvent = (SingleLiveEvent) Preconditions.IsEnabledMessage(WatchlistDetailModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public static WatchlistDetailModule_ProvidesVosLiveDataFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        WatchlistDetailModule_ProvidesVosLiveDataFactory watchlistDetailModule_ProvidesVosLiveDataFactory = ColorUtilsCompanion;
        int i4 = i2 + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailModule_ProvidesVosLiveDataFactory;
    }
}
