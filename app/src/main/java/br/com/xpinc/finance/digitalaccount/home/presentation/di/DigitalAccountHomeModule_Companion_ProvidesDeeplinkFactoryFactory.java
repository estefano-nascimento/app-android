package br.com.xpinc.finance.digitalaccount.home.presentation.di;

import br.com.xpinc.finance.digitalaccount.home.presentation.di.DigitalAccountHomeModule;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountHomeModule_Companion_ProvidesDeeplinkFactoryFactory implements Factory<IDeeplinkFactory> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final DigitalAccountHomeModule.Companion FlutterError;
    private final Provider<IRunningAppStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return iDeeplinkFactoryIsEnabledMessage;
    }

    private IDeeplinkFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return iDeeplinkFactoryIsEnabledMessage;
    }

    private static IDeeplinkFactory IsEnabledMessage(DigitalAccountHomeModule.Companion companion, String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(str, iRunningAppStrategy), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        IDeeplinkFactory iDeeplinkFactory = (IDeeplinkFactory) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iDeeplinkFactory;
    }
}
