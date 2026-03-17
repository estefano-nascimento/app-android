package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CommonsNetworkWrapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessageCompanion;
    }

    private CommonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory(Provider<CommonsNetworkWrapper> provider) {
        this.FlutterError = provider;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = ColorUtils(this.FlutterError.get());
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return retrofitColorUtils;
    }

    public static CommonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory ColorUtilsCompanion(Provider<CommonsNetworkWrapper> provider) {
        int i = 2 % 2;
        CommonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory commonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory = new CommonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory(provider);
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsNetworkBuilderModule_ProvidesRetrofitBrandApiGeeFactory;
        }
        throw null;
    }

    private static Retrofit ColorUtils(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(CommonsNetworkBuilderModule.IsEnabledMessageCompanion(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
