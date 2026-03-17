package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvideServiceFactory implements Factory<RedemptionFlowService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RedemptionFlowModule.Companion ColorUtils;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowService redemptionFlowServiceColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return redemptionFlowServiceColorUtils;
    }

    private RedemptionFlowService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowService redemptionFlowServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return redemptionFlowServiceIsEnabledMessage;
    }

    private static RedemptionFlowService IsEnabledMessage(RedemptionFlowModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowService redemptionFlowService = (RedemptionFlowService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return redemptionFlowService;
    }
}
