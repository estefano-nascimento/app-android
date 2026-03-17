package br.com.xpinc.stock.home.investment.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentRepositoryImpl_Factory implements Factory<InvestmentRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<InvestmentService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentRepositoryImpl_Factory(Provider<InvestmentService> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private InvestmentRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentRepositoryImpl investmentRepositoryImpl = new InvestmentRepositoryImpl(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return investmentRepositoryImpl;
    }

    public static InvestmentRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<InvestmentService> provider) {
        int i = 2 % 2;
        InvestmentRepositoryImpl_Factory investmentRepositoryImpl_Factory = new InvestmentRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return investmentRepositoryImpl_Factory;
    }
}
