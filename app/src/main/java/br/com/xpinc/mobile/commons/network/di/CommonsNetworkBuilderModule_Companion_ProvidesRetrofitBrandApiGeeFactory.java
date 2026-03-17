package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkBuilderModule_Companion_ProvidesRetrofitBrandApiGeeFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<CommonsNetworkWrapper> FlutterError;
    private final CommonsNetworkBuilderModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = ColorUtils();
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtils;
    }

    private Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        }
        int i3 = 99 / 0;
        return FlutterError(this.IsEnabledMessage, this.FlutterError.get());
    }

    private static Retrofit FlutterError(CommonsNetworkBuilderModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.FlutterError(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
