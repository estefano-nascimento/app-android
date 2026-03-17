package br.com.xpinc.commons.shared;

import br.com.xpinc.commons.shared.sse.SseTokenService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class SharedModule_ProvideSseTokenServiceFactory implements Factory<SseTokenService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SseTokenService sseTokenServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return sseTokenServiceColorUtilsCompanion;
        }
        throw null;
    }

    private SharedModule_ProvideSseTokenServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SseTokenService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SseTokenService sseTokenServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return sseTokenServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SharedModule_ProvideSseTokenServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        SharedModule_ProvideSseTokenServiceFactory sharedModule_ProvideSseTokenServiceFactory = new SharedModule_ProvideSseTokenServiceFactory(provider);
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 16 / 0;
        }
        return sharedModule_ProvideSseTokenServiceFactory;
    }

    private static SseTokenService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SseTokenService sseTokenService = (SseTokenService) Preconditions.IsEnabledMessage(SharedModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sseTokenService;
    }
}
