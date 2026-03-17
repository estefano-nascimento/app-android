package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankFragment_MembersInjector implements MembersInjector<StepSelectTransferenceBankFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessageCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepSelectTransferenceBankFragment.pixIntentHandler = iPixIntentHandler;
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
