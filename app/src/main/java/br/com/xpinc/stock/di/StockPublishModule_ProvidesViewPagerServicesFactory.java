package br.com.xpinc.stock.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockPublishModule_ProvidesViewPagerServicesFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final StockPublishModule_ProvidesViewPagerServicesFactory IsEnabledMessage = new StockPublishModule_ProvidesViewPagerServicesFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 87;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtilsCompanion;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(StockPublishModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return publishSubject;
        }
        obj.hashCode();
        throw null;
    }

    public static StockPublishModule_ProvidesViewPagerServicesFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockPublishModule_ProvidesViewPagerServicesFactory stockPublishModule_ProvidesViewPagerServicesFactory = IsEnabledMessage;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockPublishModule_ProvidesViewPagerServicesFactory;
    }
}
