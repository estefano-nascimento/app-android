package br.com.xp.repository.network.environment.environment;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class EnvironmentsModule_ProvideEnvironmentsFactory implements Factory<Environments> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final EnvironmentsModule ColorUtilsCompanion;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private EnvironmentsModule_ProvideEnvironmentsFactory(EnvironmentsModule environmentsModule, Provider<SelectedFlavor> provider) {
        this.ColorUtilsCompanion = environmentsModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private Environments ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Environments environmentsIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return environmentsIsEnabledMessage;
    }

    public static EnvironmentsModule_ProvideEnvironmentsFactory FlutterError(EnvironmentsModule environmentsModule, Provider<SelectedFlavor> provider) {
        int i = 2 % 2;
        EnvironmentsModule_ProvideEnvironmentsFactory environmentsModule_ProvideEnvironmentsFactory = new EnvironmentsModule_ProvideEnvironmentsFactory(environmentsModule, provider);
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return environmentsModule_ProvideEnvironmentsFactory;
    }

    private static Environments IsEnabledMessage(EnvironmentsModule environmentsModule, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Environments environments = (Environments) Preconditions.IsEnabledMessage(environmentsModule.IsEnabledMessageCompanion(selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return environments;
    }
}
