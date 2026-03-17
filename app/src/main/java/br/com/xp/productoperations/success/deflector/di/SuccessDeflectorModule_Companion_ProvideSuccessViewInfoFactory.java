package br.com.xp.productoperations.success.deflector.di;

import br.com.xp.productoperations.success.deflector.di.SuccessDeflectorModule;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessDeflectorModule_Companion_ProvideSuccessViewInfoFactory implements Factory<SuccessViewInfo> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SuccessDeflectorActivity> IsEnabledMessage;
    private final SuccessDeflectorModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuccessViewInfo successViewInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return successViewInfoIsEnabledMessageCompanion;
    }

    private SuccessViewInfo IsEnabledMessageCompanion() {
        SuccessViewInfo successViewInfoIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            successViewInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
            int i3 = 57 / 0;
        } else {
            successViewInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        }
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return successViewInfoIsEnabledMessageCompanion;
    }

    private static SuccessViewInfo IsEnabledMessageCompanion(SuccessDeflectorModule.Companion companion, SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuccessViewInfo successViewInfo = (SuccessViewInfo) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(successDeflectorActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return successViewInfo;
    }
}
