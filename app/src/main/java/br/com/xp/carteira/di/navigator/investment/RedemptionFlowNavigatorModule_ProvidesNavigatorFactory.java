package br.com.xp.carteira.di.navigator.investment;

import br.com.xp.productoperations.redemption.domain.RedemptionFlowNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class RedemptionFlowNavigatorModule_ProvidesNavigatorFactory implements Factory<RedemptionFlowNavigation> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final RedemptionFlowNavigatorModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowNavigation redemptionFlowNavigationFlutterError = FlutterError();
        int i4 = FlutterError + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return redemptionFlowNavigationFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RedemptionFlowNavigation FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion);
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion);
        throw null;
    }

    public static RedemptionFlowNavigation IsEnabledMessage(RedemptionFlowNavigatorModule redemptionFlowNavigatorModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowNavigation redemptionFlowNavigation = (RedemptionFlowNavigation) Preconditions.IsEnabledMessage(redemptionFlowNavigatorModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return redemptionFlowNavigation;
    }
}
