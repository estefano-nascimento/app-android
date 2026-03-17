package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesViewPagerPositionFactory implements Factory<PublishSubject<Boolean>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final StockPositionModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils);
        }
        ColorUtilsCompanion(this.ColorUtils);
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.Messages_gKt(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }
}
