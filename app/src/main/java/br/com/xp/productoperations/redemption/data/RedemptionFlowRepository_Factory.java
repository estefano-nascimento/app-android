package br.com.xp.productoperations.redemption.data;

import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowRepository_Factory implements Factory<RedemptionFlowRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RedemptionFlowService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowRepository redemptionFlowRepositoryColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return redemptionFlowRepositoryColorUtils;
    }

    private RedemptionFlowRepository ColorUtils() {
        int i = 2 % 2;
        RedemptionFlowRepository redemptionFlowRepository = new RedemptionFlowRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowRepository;
    }
}
