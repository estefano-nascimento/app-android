package br.com.xp.productoperations.success.deflector.di;

import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorModule_ProvideSuccessViewInfoFactory implements Factory<SuccessViewInfo> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SuccessDeflectorActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        SuccessViewInfo successViewInfoColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 107;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return successViewInfoColorUtilsCompanion;
        }
        throw null;
    }

    private SuccessDeflectorModule_ProvideSuccessViewInfoFactory(Provider<SuccessDeflectorActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SuccessViewInfo ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuccessViewInfo successViewInfoFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return successViewInfoFlutterError;
    }

    public static SuccessDeflectorModule_ProvideSuccessViewInfoFactory IsEnabledMessageCompanion(Provider<SuccessDeflectorActivity> provider) {
        int i = 2 % 2;
        SuccessDeflectorModule_ProvideSuccessViewInfoFactory successDeflectorModule_ProvideSuccessViewInfoFactory = new SuccessDeflectorModule_ProvideSuccessViewInfoFactory(provider);
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorModule_ProvideSuccessViewInfoFactory;
    }

    private static SuccessViewInfo FlutterError(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuccessViewInfo successViewInfo = (SuccessViewInfo) Preconditions.IsEnabledMessage(SuccessDeflectorModule.ColorUtilsCompanion(successDeflectorActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = IsEnabledMessage + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return successViewInfo;
    }
}
