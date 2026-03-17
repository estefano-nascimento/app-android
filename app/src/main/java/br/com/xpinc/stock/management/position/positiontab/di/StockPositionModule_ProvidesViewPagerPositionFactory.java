package br.com.xpinc.stock.management.position.positiontab.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesViewPagerPositionFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final StockPositionModule_ProvidesViewPagerPositionFactory FlutterError = new StockPositionModule_ProvidesViewPagerPositionFactory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 25 / 0;
        }
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PublishSubject) Preconditions.IsEnabledMessage(StockPositionModule.ToggleMessage(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidesViewPagerPositionFactory FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockPositionModule_ProvidesViewPagerPositionFactory stockPositionModule_ProvidesViewPagerPositionFactory = FlutterError;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionModule_ProvidesViewPagerPositionFactory;
    }
}
