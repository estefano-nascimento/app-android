package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.stock.analysis.watchlist.add.data.service.AddSymbolService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolModule_ProvideAddSymbolServiceFactory implements Factory<AddSymbolService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolServiceFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return addSymbolServiceFlutterError;
    }

    private AddSymbolModule_ProvideAddSymbolServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private AddSymbolService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return addSymbolServiceIsEnabledMessageCompanion;
    }

    public static AddSymbolModule_ProvideAddSymbolServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        AddSymbolModule_ProvideAddSymbolServiceFactory addSymbolModule_ProvideAddSymbolServiceFactory = new AddSymbolModule_ProvideAddSymbolServiceFactory(provider);
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return addSymbolModule_ProvideAddSymbolServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AddSymbolService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolService addSymbolService = (AddSymbolService) Preconditions.IsEnabledMessage(AddSymbolModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return addSymbolService;
        }
        throw null;
    }
}
