package br.com.xpinc.stock.analysis.watchlist.add.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.add.data.service.AddSymbolService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolRepositoryImpl_Factory implements Factory<AddSymbolRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<AuthRepository> ColorUtilsCompanion;
    private final Provider<AddSymbolService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AddSymbolRepositoryImpl addSymbolRepositoryImplColorUtils = ColorUtils();
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return addSymbolRepositoryImplColorUtils;
    }

    private AddSymbolRepositoryImpl_Factory(Provider<AddSymbolService> provider, Provider<AuthRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private AddSymbolRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        AddSymbolRepositoryImpl addSymbolRepositoryImpl = new AddSymbolRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return addSymbolRepositoryImpl;
    }

    public static AddSymbolRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<AddSymbolService> provider, Provider<AuthRepository> provider2) {
        int i = 2 % 2;
        AddSymbolRepositoryImpl_Factory addSymbolRepositoryImpl_Factory = new AddSymbolRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return addSymbolRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
