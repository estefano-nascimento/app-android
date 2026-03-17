package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.riskgenius.geniusenable.data.service.GeniusValidationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class GeniusEnableModule_ProvideGeniusValidationServiceFactory implements Factory<GeniusValidationService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final GeniusEnableModule ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        GeniusValidationService geniusValidationServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return geniusValidationServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private GeniusValidationService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GeniusValidationService geniusValidationServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return geniusValidationServiceFlutterError;
    }

    private static GeniusValidationService FlutterError(GeniusEnableModule geniusEnableModule, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        GeniusValidationService geniusValidationService = (GeniusValidationService) Preconditions.IsEnabledMessage(geniusEnableModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return geniusValidationService;
    }
}
