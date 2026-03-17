package br.com.xpinc.stock.di;

import br.com.xpinc.stock.di.StockPublishModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPublishModule_Companion_ProvidesViewPagerHomeFactory implements Factory<PublishSubject<Boolean>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final StockPublishModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError();
        int i4 = FlutterError + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return publishSubjectFlutterError;
    }

    private PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion);
        }
        ColorUtilsCompanion(this.ColorUtilsCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion(StockPublishModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return publishSubject;
        }
        throw null;
    }
}
