package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkBuilderModule_ProvidesRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<CommonsNetworkWrapper> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitIsEnabledMessageCompanion;
        }
        throw null;
    }

    private CommonsNetworkBuilderModule_ProvidesRetrofitFactory(Provider<CommonsNetworkWrapper> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        int i3 = 22 / 0;
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
    }

    public static CommonsNetworkBuilderModule_ProvidesRetrofitFactory IsEnabledMessage(Provider<CommonsNetworkWrapper> provider) {
        int i = 2 % 2;
        CommonsNetworkBuilderModule_ProvidesRetrofitFactory commonsNetworkBuilderModule_ProvidesRetrofitFactory = new CommonsNetworkBuilderModule_ProvidesRetrofitFactory(provider);
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return commonsNetworkBuilderModule_ProvidesRetrofitFactory;
    }

    private static Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(CommonsNetworkBuilderModule.IsEnabledMessage(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
