package br.com.xp.carteira.di.navigator.investment;

import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class AcquisitionFlowNavigatorModule_ProvidesNavigatorFactory implements Factory<AcquisitionFlowNavigation> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final AcquisitionFlowNavigatorModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowNavigation FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion);
        }
        int i3 = 66 / 0;
        return IsEnabledMessage(this.IsEnabledMessageCompanion);
    }

    public static AcquisitionFlowNavigation IsEnabledMessage(AcquisitionFlowNavigatorModule acquisitionFlowNavigatorModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowNavigation acquisitionFlowNavigation = (AcquisitionFlowNavigation) Preconditions.IsEnabledMessage(acquisitionFlowNavigatorModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFlowNavigation;
    }
}
