package br.com.xpinc.mobile.commons.network.di;

import br.com.xpinc.mobile.commons.network.di.CommonsNetworkBuilderModule;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkBuilderModule_Companion_ProvidesRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final CommonsNetworkBuilderModule.Companion FlutterError;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static Retrofit IsEnabledMessage(CommonsNetworkBuilderModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (Retrofit) objIsEnabledMessage;
        }
        throw null;
    }
}
