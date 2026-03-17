package br.com.xpinc.finance.transference.commons.pattern.command;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountOperationTypeValidationCommand_Factory implements Factory<InvestmentAccountOperationTypeValidationCommand> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final InvestmentAccountOperationTypeValidationCommand_Factory FlutterError = new InvestmentAccountOperationTypeValidationCommand_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = ColorUtils + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static InvestmentAccountOperationTypeValidationCommand IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountOperationTypeValidationCommand investmentAccountOperationTypeValidationCommand = new InvestmentAccountOperationTypeValidationCommand();
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountOperationTypeValidationCommand;
        }
        throw null;
    }
}
