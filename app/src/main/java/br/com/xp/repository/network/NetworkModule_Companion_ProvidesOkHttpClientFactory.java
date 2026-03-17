package br.com.xp.repository.network;

import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvidesOkHttpClientFactory implements Factory<OkHttpClient> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CommonsNetworkWrapper> ColorUtils;
    private final NetworkModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private OkHttpClient ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClientIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return okHttpClientIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static OkHttpClient IsEnabledMessage(NetworkModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClient = (OkHttpClient) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return okHttpClient;
        }
        throw null;
    }
}
