package br.com.xpinc.stock.analysis.watchlist.list.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistFragmentModuleBuilder_ProvidesViewPagerWatchlistFactory implements Factory<PublishSubject<Boolean>> {
    private static final WatchlistFragmentModuleBuilder_ProvidesViewPagerWatchlistFactory ColorUtils = new WatchlistFragmentModuleBuilder_ProvidesViewPagerWatchlistFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        PublishSubject<Boolean> publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
    }

    private static PublishSubject<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(WatchlistFragmentModuleBuilder.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    public static WatchlistFragmentModuleBuilder_ProvidesViewPagerWatchlistFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
