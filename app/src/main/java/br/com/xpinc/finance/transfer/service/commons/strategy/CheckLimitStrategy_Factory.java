package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckLimitStrategy_Factory implements Factory<CheckLimitStrategy> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ITransferenceRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CheckLimitStrategy checkLimitStrategyColorUtils = ColorUtils();
        int i4 = FlutterError + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return checkLimitStrategyColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CheckLimitStrategy_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.ColorUtils = provider;
    }

    private CheckLimitStrategy ColorUtils() {
        int i = 2 % 2;
        CheckLimitStrategy checkLimitStrategy = new CheckLimitStrategy(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return checkLimitStrategy;
    }

    public static CheckLimitStrategy_Factory ColorUtilsCompanion(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        CheckLimitStrategy_Factory checkLimitStrategy_Factory = new CheckLimitStrategy_Factory(provider);
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return checkLimitStrategy_Factory;
        }
        throw null;
    }
}
