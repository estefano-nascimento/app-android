package br.com.xp.carteira.splash.domain;

import android.content.SharedPreferences;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashIteractor_Factory implements Factory<SplashIteractor> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<Environments> environmentsProvider;
    private final Provider<FirebaseRemoteConfig> remoteConfigProvider;
    private final Provider<IReporter> reporterProvider;
    private final Provider<SplashContract.IRepository> repositoryProvider;
    private final Provider<SecureStorage> secureStorageProvider;
    private final Provider<SelectedFlavor> selectedFlavorProvider;
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            get();
            throw null;
        }
        SplashIteractor splashIteractor = get();
        int i3 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return splashIteractor;
        }
        throw null;
    }

    public SplashIteractor_Factory(Provider<SplashContract.IRepository> provider, Provider<CustomerCache> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<SharedPreferences> provider4, Provider<SecureStorage> provider5, Provider<IReporter> provider6, Provider<SelectedFlavor> provider7, Provider<Environments> provider8) {
        this.repositoryProvider = provider;
        this.customerCacheProvider = provider2;
        this.remoteConfigProvider = provider3;
        this.sharedPreferencesProvider = provider4;
        this.secureStorageProvider = provider5;
        this.reporterProvider = provider6;
        this.selectedFlavorProvider = provider7;
        this.environmentsProvider = provider8;
    }

    @Override // javax.inject.Provider
    public final SplashIteractor get() {
        int i = 2 % 2;
        SplashIteractor splashIteractor = new SplashIteractor(this.repositoryProvider.get(), this.customerCacheProvider.get(), this.remoteConfigProvider.get(), this.sharedPreferencesProvider.get(), this.secureStorageProvider.get(), this.reporterProvider.get(), this.selectedFlavorProvider.get(), this.environmentsProvider.get());
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
        return splashIteractor;
    }

    public static SplashIteractor_Factory create(Provider<SplashContract.IRepository> provider, Provider<CustomerCache> provider2, Provider<FirebaseRemoteConfig> provider3, Provider<SharedPreferences> provider4, Provider<SecureStorage> provider5, Provider<IReporter> provider6, Provider<SelectedFlavor> provider7, Provider<Environments> provider8) {
        int i = 2 % 2;
        SplashIteractor_Factory splashIteractor_Factory = new SplashIteractor_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return splashIteractor_Factory;
    }

    public static SplashIteractor newInstance(SplashContract.IRepository iRepository, CustomerCache customerCache, FirebaseRemoteConfig firebaseRemoteConfig, SharedPreferences sharedPreferences, SecureStorage secureStorage, IReporter iReporter, SelectedFlavor selectedFlavor, Environments environments) {
        int i = 2 % 2;
        SplashIteractor splashIteractor = new SplashIteractor(iRepository, customerCache, firebaseRemoteConfig, sharedPreferences, secureStorage, iReporter, selectedFlavor, environments);
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return splashIteractor;
    }
}
