package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.stock.analysis.watchlist.add.data.service.AddSymbolService;
import br.com.xpinc.stock.analysis.watchlist.add.di.AddSymbolModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class AddSymbolModule_Companion_ProvideAddSymbolServiceFactory implements Factory<AddSymbolService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtils;
    private final AddSymbolModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return addSymbolServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AddSymbolService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return addSymbolServiceIsEnabledMessageCompanion;
    }

    private static AddSymbolService IsEnabledMessageCompanion(AddSymbolModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolService = (AddSymbolService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return addSymbolService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
