package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DynatraceConfigsModule_ProviderDynatraceApplicationIdFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DynatraceConfigsModule FlutterError;
    private final Provider<SelectedFlavor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private DynatraceConfigsModule_ProviderDynatraceApplicationIdFactory(DynatraceConfigsModule dynatraceConfigsModule, Provider<SelectedFlavor> provider) {
        this.FlutterError = dynatraceConfigsModule;
        this.IsEnabledMessage = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.FlutterError, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessage.get());
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    public static DynatraceConfigsModule_ProviderDynatraceApplicationIdFactory ColorUtilsCompanion(DynatraceConfigsModule dynatraceConfigsModule, Provider<SelectedFlavor> provider) {
        int i = 2 % 2;
        DynatraceConfigsModule_ProviderDynatraceApplicationIdFactory dynatraceConfigsModule_ProviderDynatraceApplicationIdFactory = new DynatraceConfigsModule_ProviderDynatraceApplicationIdFactory(dynatraceConfigsModule, provider);
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return dynatraceConfigsModule_ProviderDynatraceApplicationIdFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(DynatraceConfigsModule dynatraceConfigsModule, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(dynatraceConfigsModule.IsEnabledMessageCompanion(selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
