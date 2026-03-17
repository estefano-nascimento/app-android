package br.com.xpinc.mobile.commons.network.sse.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkSSEModule_ProvidesSSEOkHttpFactory implements Factory<OkHttpClient> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Environments> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private OkHttpClient ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClientIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return okHttpClientIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static OkHttpClient IsEnabledMessage(Environments environments) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClient = (OkHttpClient) Preconditions.IsEnabledMessage(CommonsNetworkSSEModule.IsEnabledMessageCompanion(environments), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return okHttpClient;
    }
}
