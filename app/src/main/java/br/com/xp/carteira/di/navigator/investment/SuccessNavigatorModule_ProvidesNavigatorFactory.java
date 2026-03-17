package br.com.xp.carteira.di.navigator.investment;

import br.com.xp.productoperations.success.domain.SuccessNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class SuccessNavigatorModule_ProvidesNavigatorFactory implements Factory<SuccessNavigation> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final SuccessNavigatorModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        SuccessNavigation successNavigationColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return successNavigationColorUtils;
    }

    private SuccessNavigation ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuccessNavigation successNavigationIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return successNavigationIsEnabledMessageCompanion;
    }

    public static SuccessNavigation IsEnabledMessageCompanion(SuccessNavigatorModule successNavigatorModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SuccessNavigation successNavigation = (SuccessNavigation) Preconditions.IsEnabledMessage(successNavigatorModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return successNavigation;
    }
}
