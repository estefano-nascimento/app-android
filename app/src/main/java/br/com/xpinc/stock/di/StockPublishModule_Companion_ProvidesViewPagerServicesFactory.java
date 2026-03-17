package br.com.xpinc.stock.di;

import br.com.xpinc.stock.di.StockPublishModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPublishModule_Companion_ProvidesViewPagerServicesFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final StockPublishModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        int i3 = 35 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion(StockPublishModule.Companion companion) {
        PublishSubject<Boolean> publishSubject;
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            publishSubject = (PublishSubject) objIsEnabledMessage;
            int i4 = 11 / 0;
        } else {
            publishSubject = (PublishSubject) objIsEnabledMessage;
        }
        int i5 = FlutterError + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }
}
