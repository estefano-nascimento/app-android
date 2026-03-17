package br.com.xpinc.finance.pix.di;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class PixModuleBuilder_ProvidesPixRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<UserSessionManager> ColorUtils;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return retrofitIsEnabledMessageCompanion;
    }

    private PixModuleBuilder_ProvidesPixRetrofitFactory(Provider<CommonsNetworkWrapper> provider, Provider<UserSessionManager> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessage.get(), this.ColorUtils.get());
            throw null;
        }
        Retrofit retrofitColorUtils = ColorUtils(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i3 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return retrofitColorUtils;
    }

    public static PixModuleBuilder_ProvidesPixRetrofitFactory ColorUtilsCompanion(Provider<CommonsNetworkWrapper> provider, Provider<UserSessionManager> provider2) {
        int i = 2 % 2;
        PixModuleBuilder_ProvidesPixRetrofitFactory pixModuleBuilder_ProvidesPixRetrofitFactory = new PixModuleBuilder_ProvidesPixRetrofitFactory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixModuleBuilder_ProvidesPixRetrofitFactory;
    }

    private static Retrofit ColorUtils(CommonsNetworkWrapper commonsNetworkWrapper, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(PixModuleBuilder.IsEnabledMessage(commonsNetworkWrapper, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofit;
        }
        throw null;
    }
}
