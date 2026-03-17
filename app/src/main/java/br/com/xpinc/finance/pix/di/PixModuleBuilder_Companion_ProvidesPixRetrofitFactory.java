package br.com.xpinc.finance.pix.di;

import br.com.xpinc.finance.pix.di.PixModuleBuilder;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class PixModuleBuilder_Companion_ProvidesPixRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<UserSessionManager> ColorUtilsCompanion;
    private final PixModuleBuilder.Companion IsEnabledMessage;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
            throw null;
        }
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i3 = ColorUtils + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return retrofitIsEnabledMessage;
    }

    private static Retrofit IsEnabledMessage(PixModuleBuilder.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(commonsNetworkWrapper, userSessionManager), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return retrofit;
        }
        throw null;
    }
}
