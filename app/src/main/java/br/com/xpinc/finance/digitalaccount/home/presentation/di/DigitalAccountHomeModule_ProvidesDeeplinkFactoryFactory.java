package br.com.xpinc.finance.digitalaccount.home.presentation.di;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeModule_ProvidesDeeplinkFactoryFactory implements Factory<IDeeplinkFactory> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IRunningAppStrategy> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IDeeplinkFactory iDeeplinkFactoryIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iDeeplinkFactoryIsEnabledMessage;
    }

    private DigitalAccountHomeModule_ProvidesDeeplinkFactoryFactory(Provider<String> provider, Provider<IRunningAppStrategy> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private IDeeplinkFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return iDeeplinkFactoryColorUtilsCompanion;
    }

    public static DigitalAccountHomeModule_ProvidesDeeplinkFactoryFactory FlutterError(Provider<String> provider, Provider<IRunningAppStrategy> provider2) {
        int i = 2 % 2;
        DigitalAccountHomeModule_ProvidesDeeplinkFactoryFactory digitalAccountHomeModule_ProvidesDeeplinkFactoryFactory = new DigitalAccountHomeModule_ProvidesDeeplinkFactoryFactory(provider, provider2);
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountHomeModule_ProvidesDeeplinkFactoryFactory;
        }
        throw null;
    }

    private static IDeeplinkFactory ColorUtilsCompanion(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(DigitalAccountHomeModule.ColorUtilsCompanion(str, iRunningAppStrategy), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        IDeeplinkFactory iDeeplinkFactory = (IDeeplinkFactory) objIsEnabledMessage;
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iDeeplinkFactory;
    }
}
