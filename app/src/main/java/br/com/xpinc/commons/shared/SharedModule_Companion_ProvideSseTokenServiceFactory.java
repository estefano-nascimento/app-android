package br.com.xpinc.commons.shared;

import br.com.xpinc.commons.shared.SharedModule;
import br.com.xpinc.commons.shared.sse.SseTokenService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class SharedModule_Companion_ProvideSseTokenServiceFactory implements Factory<SseTokenService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;
    private final SharedModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SseTokenService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SseTokenService sseTokenServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sseTokenServiceIsEnabledMessageCompanion;
    }

    private static SseTokenService IsEnabledMessageCompanion(SharedModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        SseTokenService sseTokenService = (SseTokenService) objIsEnabledMessage;
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return sseTokenService;
        }
        obj.hashCode();
        throw null;
    }
}
