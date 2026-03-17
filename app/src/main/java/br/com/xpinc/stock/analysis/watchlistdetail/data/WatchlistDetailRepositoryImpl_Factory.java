package br.com.xpinc.stock.analysis.watchlistdetail.data;

import android.content.Context;
import br.com.xpinc.stock.analysis.watchlistdetail.data.service.WatchlistDetailService;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailRepositoryImpl_Factory implements Factory<WatchlistDetailRepositoryImpl> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<WarningConfig> ColorUtils;
    private final Provider<Moshi> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<WatchlistDetailService> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailRepositoryImpl watchlistDetailRepositoryImplFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailRepositoryImplFlutterError;
    }

    private WatchlistDetailRepositoryImpl_Factory(Provider<Context> provider, Provider<WatchlistDetailService> provider2, Provider<WarningConfig> provider3, Provider<FirebaseRemoteConfig> provider4, Provider<Moshi> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private WatchlistDetailRepositoryImpl FlutterError() {
        int i = 2 % 2;
        WatchlistDetailRepositoryImpl watchlistDetailRepositoryImpl = new WatchlistDetailRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailRepositoryImpl;
    }

    public static WatchlistDetailRepositoryImpl_Factory ColorUtils(Provider<Context> provider, Provider<WatchlistDetailService> provider2, Provider<WarningConfig> provider3, Provider<FirebaseRemoteConfig> provider4, Provider<Moshi> provider5) {
        int i = 2 % 2;
        WatchlistDetailRepositoryImpl_Factory watchlistDetailRepositoryImpl_Factory = new WatchlistDetailRepositoryImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistDetailRepositoryImpl_Factory;
        }
        throw null;
    }
}
