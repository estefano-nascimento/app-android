package br.com.xpinc.commons.shared.repositories.auth;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SharedPreferences> ColorUtils;
    private final Provider<CustomerCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AuthRepositoryImpl authRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return authRepositoryImplIsEnabledMessage;
    }

    private AuthRepositoryImpl_Factory(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private AuthRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        AuthRepositoryImpl authRepositoryImpl = new AuthRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return authRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AuthRepositoryImpl_Factory ColorUtils(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        AuthRepositoryImpl_Factory authRepositoryImpl_Factory = new AuthRepositoryImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return authRepositoryImpl_Factory;
    }
}
