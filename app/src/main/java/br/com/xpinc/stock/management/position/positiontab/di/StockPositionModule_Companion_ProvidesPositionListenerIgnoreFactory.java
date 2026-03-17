package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesPositionListenerIgnoreFactory implements Factory<PublishSubject<Boolean>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final StockPositionModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return publishSubjectFlutterError;
    }

    private PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = ColorUtils(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return publishSubjectColorUtils;
    }

    private static PublishSubject<Boolean> ColorUtils(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
