package br.com.xp.carteira.splash.data.repository.warnings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WarningConfigImpl_Factory implements Factory<WarningConfigImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return get();
        }
        get();
        throw null;
    }

    public WarningConfigImpl_Factory(Provider<SharedPreferences> provider) {
        this.sharedPreferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public final WarningConfigImpl get() {
        int i = 2 % 2;
        WarningConfigImpl warningConfigImpl = new WarningConfigImpl(this.sharedPreferencesProvider.get());
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return warningConfigImpl;
        }
        throw null;
    }

    public static WarningConfigImpl_Factory create(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        WarningConfigImpl_Factory warningConfigImpl_Factory = new WarningConfigImpl_Factory(provider);
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return warningConfigImpl_Factory;
    }

    public static WarningConfigImpl newInstance(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        WarningConfigImpl warningConfigImpl = new WarningConfigImpl(sharedPreferences);
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return warningConfigImpl;
    }
}
