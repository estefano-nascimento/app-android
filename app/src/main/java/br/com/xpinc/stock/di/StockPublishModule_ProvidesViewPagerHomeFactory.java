package br.com.xpinc.stock.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockPublishModule_ProvidesViewPagerHomeFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final StockPublishModule_ProvidesViewPagerHomeFactory IsEnabledMessageCompanion = new StockPublishModule_ProvidesViewPagerHomeFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectFlutterError = FlutterError();
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 73;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    private static PublishSubject<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(StockPublishModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return publishSubject;
    }

    public static StockPublishModule_ProvidesViewPagerHomeFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StockPublishModule_ProvidesViewPagerHomeFactory stockPublishModule_ProvidesViewPagerHomeFactory = IsEnabledMessageCompanion;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return stockPublishModule_ProvidesViewPagerHomeFactory;
        }
        throw null;
    }
}
