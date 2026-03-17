package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesVosLiveDataFactory implements Factory<SingleLiveEvent<List<SimpleVO>>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockPositionModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEventColorUtils = ColorUtils();
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SingleLiveEvent<List<SimpleVO>> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<List<SimpleVO>> singleLiveEventIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage);
        int i3 = FlutterError + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 94 / 0;
        }
        return singleLiveEventIsEnabledMessage;
    }

    private static SingleLiveEvent<List<SimpleVO>> IsEnabledMessage(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEvent = (SingleLiveEvent) Preconditions.IsEnabledMessage(companion.WakelockPlusApi(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }
}
