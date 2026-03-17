package br.com.xpinc.stock.analysis.watchlist.list.di;

import br.com.xpinc.stock.analysis.watchlist.list.di.WatchlistFragmentModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistFragmentModuleBuilder_Companion_ProvidesViewPagerWatchlistFactory implements Factory<PublishSubject<Boolean>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final WatchlistFragmentModuleBuilder.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    private PublishSubject<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = ColorUtils(this.ColorUtils);
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtils;
    }

    private static PublishSubject<Boolean> ColorUtils(WatchlistFragmentModuleBuilder.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return publishSubject;
    }
}
