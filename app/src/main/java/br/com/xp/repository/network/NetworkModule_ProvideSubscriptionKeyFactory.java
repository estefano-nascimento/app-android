package br.com.xp.repository.network;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideSubscriptionKeyFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private NetworkModule_ProvideSubscriptionKeyFactory(Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static NetworkModule_ProvideSubscriptionKeyFactory ColorUtils(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        NetworkModule_ProvideSubscriptionKeyFactory networkModule_ProvideSubscriptionKeyFactory = new NetworkModule_ProvideSubscriptionKeyFactory(provider);
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return networkModule_ProvideSubscriptionKeyFactory;
    }

    public static String ColorUtilsCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(NetworkModule.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
