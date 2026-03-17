package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvideServiceFactory implements Factory<RedemptionFlowService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowService redemptionFlowServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return redemptionFlowServiceIsEnabledMessageCompanion;
    }

    private RedemptionFlowModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private RedemptionFlowService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.ColorUtils.get());
        }
        ColorUtils(this.ColorUtils.get());
        throw null;
    }

    public static RedemptionFlowModule_ProvideServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvideServiceFactory redemptionFlowModule_ProvideServiceFactory = new RedemptionFlowModule_ProvideServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return redemptionFlowModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RedemptionFlowService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowService redemptionFlowService = (RedemptionFlowService) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return redemptionFlowService;
    }
}
