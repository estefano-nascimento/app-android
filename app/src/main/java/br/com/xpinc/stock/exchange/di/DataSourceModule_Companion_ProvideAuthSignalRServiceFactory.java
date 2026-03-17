package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import br.com.xpinc.stock.exchange.di.DataSourceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class DataSourceModule_Companion_ProvideAuthSignalRServiceFactory implements Factory<AuthSignalRService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DataSourceModule.Companion ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AuthSignalRService authSignalRServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            authSignalRServiceIsEnabledMessage = IsEnabledMessage();
            int i3 = 39 / 0;
        } else {
            authSignalRServiceIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return authSignalRServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AuthSignalRService IsEnabledMessage() {
        AuthSignalRService authSignalRServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            authSignalRServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion.get());
            int i3 = 77 / 0;
        } else {
            authSignalRServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        int i4 = FlutterError + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return authSignalRServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AuthSignalRService IsEnabledMessage(DataSourceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthSignalRService authSignalRService = (AuthSignalRService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return authSignalRService;
    }
}
