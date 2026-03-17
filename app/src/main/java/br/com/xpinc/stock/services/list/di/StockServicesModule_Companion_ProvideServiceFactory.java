package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import br.com.xpinc.stock.services.list.di.StockServicesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockServicesModule_Companion_ProvideServiceFactory implements Factory<NewServicesTabService> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final StockServicesModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabServiceIsEnabledMessage;
        }
        throw null;
    }

    private NewServicesTabService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
            throw null;
        }
        NewServicesTabService newServicesTabServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i3 = FlutterError + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return newServicesTabServiceIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static NewServicesTabService IsEnabledMessageCompanion(StockServicesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabService = (NewServicesTabService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabService;
        }
        throw null;
    }
}
