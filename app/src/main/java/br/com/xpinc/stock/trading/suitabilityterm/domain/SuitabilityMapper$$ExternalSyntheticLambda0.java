package br.com.xpinc.stock.trading.suitabilityterm.domain;

import br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SuitabilityMapper$$ExternalSyntheticLambda0 implements Callable {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderResult orderResultICustomTabsCallbackDefault = SuitabilityMapper.ICustomTabsCallbackDefault();
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return orderResultICustomTabsCallbackDefault;
        }
        throw null;
    }
}
