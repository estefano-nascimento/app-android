package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesVosLiveDataFactory implements Factory<SingleLiveEvent<List<SimpleVO>>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final StockPositionModule_ProvidesVosLiveDataFactory IsEnabledMessage = new StockPositionModule_ProvidesVosLiveDataFactory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        SingleLiveEvent<List<SimpleVO>> singleLiveEventColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 45 / 0;
        } else {
            singleLiveEventColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventColorUtilsCompanion;
    }

    static {
        int i = FlutterError + 73;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static SingleLiveEvent<List<SimpleVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private static SingleLiveEvent<List<SimpleVO>> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEvent = (SingleLiveEvent) Preconditions.IsEnabledMessage(StockPositionModule.WakelockPlusApiCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidesVosLiveDataFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockPositionModule_ProvidesVosLiveDataFactory stockPositionModule_ProvidesVosLiveDataFactory = IsEnabledMessage;
        int i4 = i3 + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionModule_ProvidesVosLiveDataFactory;
    }
}
