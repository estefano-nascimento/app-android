package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules.InvestmentAccountHomeModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountHomeModule_Companion_ProvideIsComingFromDigitalAccountFactory implements Factory<Boolean> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<InvestmentAccountHomeActivity> ColorUtilsCompanion;
    private final InvestmentAccountHomeModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessage;
    }

    private Boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(IsEnabledMessage(this.FlutterError, this.ColorUtilsCompanion.get()));
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static boolean IsEnabledMessage(InvestmentAccountHomeModule.Companion companion, InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = companion.FlutterError(investmentAccountHomeActivity);
        int i4 = ColorUtils + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return zFlutterError;
        }
        throw null;
    }
}
