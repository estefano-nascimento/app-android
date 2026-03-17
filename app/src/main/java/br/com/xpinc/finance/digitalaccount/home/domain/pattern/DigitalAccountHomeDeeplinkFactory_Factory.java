package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountHomeDeeplinkFactory_Factory implements Factory<DigitalAccountHomeDeeplinkFactory> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final Provider<IRunningAppStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        DigitalAccountHomeDeeplinkFactory digitalAccountHomeDeeplinkFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountHomeDeeplinkFactoryIsEnabledMessageCompanion;
    }

    private DigitalAccountHomeDeeplinkFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountHomeDeeplinkFactory digitalAccountHomeDeeplinkFactory = new DigitalAccountHomeDeeplinkFactory(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountHomeDeeplinkFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
