package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di.StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release;
import br.com.xpinc.financecomponenents.calendar.di.CalendarBindModule;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentFactory implements StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release.StepInputTransferenceValueFragmentSubcomponent.Factory {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final /* synthetic */ DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl IsEnabledMessage;

    private DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentFactory(DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl transferenceUsingAgencyAndAccountActivitySubcomponentImpl) {
        this.IsEnabledMessage = transferenceUsingAgencyAndAccountActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* synthetic */ AndroidInjector<StepInputTransferenceValueFragment> ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment2 = stepInputTransferenceValueFragment;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stepInputTransferenceValueFragment2);
            throw null;
        }
        StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release.StepInputTransferenceValueFragmentSubcomponent stepInputTransferenceValueFragmentSubcomponentIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueFragment2);
        int i3 = ColorUtilsCompanion + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return stepInputTransferenceValueFragmentSubcomponentIsEnabledMessage;
        }
        throw null;
    }

    private StepInputTransferenceValueFragmentModuleBuilder_BindStepInputTransferenceValueFragment$ted_release.StepInputTransferenceValueFragmentSubcomponent IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(stepInputTransferenceValueFragment);
        DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentImpl daggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentImpl = new DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentImpl(this.IsEnabledMessage, new CalendarBindModule(), stepInputTransferenceValueFragment);
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return daggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentImpl;
    }

    /* synthetic */ DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$SITVFMB_BSITVF$__StepInputTransferenceValueFragmentSubcomponentFactory(DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl transferenceUsingAgencyAndAccountActivitySubcomponentImpl, byte b) {
        this(transferenceUsingAgencyAndAccountActivitySubcomponentImpl);
    }
}
