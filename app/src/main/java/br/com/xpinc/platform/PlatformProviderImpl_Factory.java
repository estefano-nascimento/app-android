package br.com.xpinc.platform;

import android.content.Context;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.platform.data.PlatformProviderCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformProviderImpl_Factory implements Factory<PlatformProviderImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<XpIncBrandsRepository> brandsRepositoryProvider;
    private final Provider<PlatformProviderCache> cacheProvider;
    private final Provider<Context> contextProvider;
    private final Provider<SelectedFlavor> selectedFlavorProvider;
    private final Provider<String> userAgentProvider;
    private final Provider<UserSessionManager> userSessionManagerProvider;
    private final Provider<String> versionNameProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PlatformProviderImpl platformProviderImpl = get();
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return platformProviderImpl;
    }

    public PlatformProviderImpl_Factory(Provider<String> provider, Provider<String> provider2, Provider<UserSessionManager> provider3, Provider<SelectedFlavor> provider4, Provider<XpIncBrandsRepository> provider5, Provider<Context> provider6, Provider<PlatformProviderCache> provider7) {
        this.versionNameProvider = provider;
        this.userAgentProvider = provider2;
        this.userSessionManagerProvider = provider3;
        this.selectedFlavorProvider = provider4;
        this.brandsRepositoryProvider = provider5;
        this.contextProvider = provider6;
        this.cacheProvider = provider7;
    }

    @Override // javax.inject.Provider
    public final PlatformProviderImpl get() {
        int i = 2 % 2;
        PlatformProviderImpl platformProviderImpl = new PlatformProviderImpl(this.versionNameProvider.get(), this.userAgentProvider.get(), this.userSessionManagerProvider.get(), this.selectedFlavorProvider.get(), this.brandsRepositoryProvider.get(), this.contextProvider.get(), this.cacheProvider.get());
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return platformProviderImpl;
    }

    public static PlatformProviderImpl_Factory create(Provider<String> provider, Provider<String> provider2, Provider<UserSessionManager> provider3, Provider<SelectedFlavor> provider4, Provider<XpIncBrandsRepository> provider5, Provider<Context> provider6, Provider<PlatformProviderCache> provider7) {
        int i = 2 % 2;
        PlatformProviderImpl_Factory platformProviderImpl_Factory = new PlatformProviderImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return platformProviderImpl_Factory;
    }

    public static PlatformProviderImpl newInstance(String str, String str2, UserSessionManager userSessionManager, SelectedFlavor selectedFlavor, XpIncBrandsRepository xpIncBrandsRepository, Context context, PlatformProviderCache platformProviderCache) {
        int i = 2 % 2;
        PlatformProviderImpl platformProviderImpl = new PlatformProviderImpl(str, str2, userSessionManager, selectedFlavor, xpIncBrandsRepository, context, platformProviderCache);
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 42 / 0;
        }
        return platformProviderImpl;
    }
}
