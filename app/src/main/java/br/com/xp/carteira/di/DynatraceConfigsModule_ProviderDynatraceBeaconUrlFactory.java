package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedFlavor> ColorUtilsCompanion;
    private final DynatraceConfigsModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessage;
    }

    private DynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory(DynatraceConfigsModule dynatraceConfigsModule, Provider<SelectedFlavor> provider) {
        this.IsEnabledMessage = dynatraceConfigsModule;
        this.ColorUtilsCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i3 = IsEnabledMessageCompanion + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static DynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory FlutterError(DynatraceConfigsModule dynatraceConfigsModule, Provider<SelectedFlavor> provider) {
        int i = 2 % 2;
        DynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory dynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory = new DynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory(dynatraceConfigsModule, provider);
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return dynatraceConfigsModule_ProviderDynatraceBeaconUrlFactory;
    }

    private static String ColorUtils(DynatraceConfigsModule dynatraceConfigsModule, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(dynatraceConfigsModule.IsEnabledMessage(selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
