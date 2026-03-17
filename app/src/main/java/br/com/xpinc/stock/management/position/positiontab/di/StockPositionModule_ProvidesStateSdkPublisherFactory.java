package br.com.xpinc.stock.management.position.positiontab.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesStateSdkPublisherFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final StockPositionModule_ProvidesStateSdkPublisherFactory IsEnabledMessageCompanion = new StockPositionModule_ProvidesStateSdkPublisherFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 41;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(StockPositionModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubject;
        }
        throw null;
    }

    public static StockPositionModule_ProvidesStateSdkPublisherFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockPositionModule_ProvidesStateSdkPublisherFactory stockPositionModule_ProvidesStateSdkPublisherFactory = IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return stockPositionModule_ProvidesStateSdkPublisherFactory;
    }
}
