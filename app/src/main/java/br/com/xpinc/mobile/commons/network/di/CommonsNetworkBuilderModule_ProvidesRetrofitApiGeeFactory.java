package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory implements Factory<Retrofit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<CommonsNetworkWrapper> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessageCompanion;
    }

    private CommonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory(Provider<CommonsNetworkWrapper> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
            throw null;
        }
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i3 = IsEnabledMessage + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return retrofitIsEnabledMessageCompanion;
    }

    public static CommonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory FlutterError(Provider<CommonsNetworkWrapper> provider) {
        int i = 2 % 2;
        CommonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory commonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory = new CommonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory(provider);
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 18 / 0;
        }
        return commonsNetworkBuilderModule_ProvidesRetrofitApiGeeFactory;
    }

    private static Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(CommonsNetworkBuilderModule.ColorUtilsCompanion(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
