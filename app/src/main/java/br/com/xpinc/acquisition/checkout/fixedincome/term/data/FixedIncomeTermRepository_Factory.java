package br.com.xpinc.acquisition.checkout.fixedincome.term.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeTermRepository_Factory implements Factory<FixedIncomeTermRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<FixedIncomeTermService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermRepository fixedIncomeTermRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return fixedIncomeTermRepositoryIsEnabledMessage;
    }

    private FixedIncomeTermRepository IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeTermRepository fixedIncomeTermRepository = new FixedIncomeTermRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeTermRepository;
    }
}
