package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesPositionListFactory implements Factory<BehaviorSubject<List<StockPosition>>> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final StockPositionModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<List<StockPosition>> behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessageCompanion;
    }

    private BehaviorSubject<List<StockPosition>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<List<StockPosition>> behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectIsEnabledMessageCompanion;
    }

    private static BehaviorSubject<List<StockPosition>> IsEnabledMessageCompanion(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<List<StockPosition>> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = ColorUtilsCompanion + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return behaviorSubject;
    }
}
