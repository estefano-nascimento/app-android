package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern;

import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import br.com.xpinc.financecomponenents.patterns.validation.CPFValidationStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DocumentValidationCommand_Factory implements Factory<DocumentValidationCommand> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<CPFValidationStrategy> IsEnabledMessage;
    private final Provider<CNPJValidationStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DocumentValidationCommand documentValidationCommandColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return documentValidationCommandColorUtilsCompanion;
    }

    private DocumentValidationCommand_Factory(Provider<CPFValidationStrategy> provider, Provider<CNPJValidationStrategy> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private DocumentValidationCommand ColorUtilsCompanion() {
        int i = 2 % 2;
        DocumentValidationCommand documentValidationCommand = new DocumentValidationCommand(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return documentValidationCommand;
    }

    public static DocumentValidationCommand_Factory IsEnabledMessage(Provider<CPFValidationStrategy> provider, Provider<CNPJValidationStrategy> provider2) {
        int i = 2 % 2;
        DocumentValidationCommand_Factory documentValidationCommand_Factory = new DocumentValidationCommand_Factory(provider, provider2);
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return documentValidationCommand_Factory;
    }
}
