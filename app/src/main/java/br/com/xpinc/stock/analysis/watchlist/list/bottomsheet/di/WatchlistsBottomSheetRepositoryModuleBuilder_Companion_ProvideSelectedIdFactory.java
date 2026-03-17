package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di.WatchlistsBottomSheetRepositoryModuleBuilder;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistsBottomSheetRepositoryModuleBuilder_Companion_ProvideSelectedIdFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<WatchlistsBottomSheetFragment> ColorUtilsCompanion;
    private final WatchlistsBottomSheetRepositoryModuleBuilder.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 111;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    private static String FlutterError(WatchlistsBottomSheetRepositoryModuleBuilder.Companion companion, WatchlistsBottomSheetFragment watchlistsBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(watchlistsBottomSheetFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
