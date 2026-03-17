package br.com.xpinc.finance.transference.ted.domain.pattern;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountBuilder_Factory implements Factory<TransferenceUsingAgencyAndAccountBuilder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilderColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return transferenceUsingAgencyAndAccountBuilderColorUtilsCompanion;
    }

    private TransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountBuilder transferenceUsingAgencyAndAccountBuilder = new TransferenceUsingAgencyAndAccountBuilder(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountBuilder;
    }
}
