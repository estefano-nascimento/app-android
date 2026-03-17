package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFragment;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.di.StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentFactory implements StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release.StepTransferenceSummaryFragmentSubcomponent.Factory {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    final /* synthetic */ DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl IsEnabledMessage;

    private DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentFactory(DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl transferenceUsingAgencyAndAccountActivitySubcomponentImpl) {
        this.IsEnabledMessage = transferenceUsingAgencyAndAccountActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* bridge */ /* synthetic */ AndroidInjector<StepTransferenceSummaryFragment> ColorUtilsCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release.StepTransferenceSummaryFragmentSubcomponent stepTransferenceSummaryFragmentSubcomponentColorUtilsCompanion2 = ColorUtilsCompanion2(stepTransferenceSummaryFragment);
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryFragmentSubcomponentColorUtilsCompanion2;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: avoid collision after fix types in other method */
    private StepTransferenceSummaryFragmentModuleBuilder_BindStepTransferenceSummaryFragment$ted_release.StepTransferenceSummaryFragmentSubcomponent ColorUtilsCompanion2(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(stepTransferenceSummaryFragment);
        DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentImpl daggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentImpl = new DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentImpl(this.IsEnabledMessage, stepTransferenceSummaryFragment);
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return daggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* synthetic */ DaggerAppComponent$TransferenceUsingAgencyAndAccountActivitySubcomponentImpl$STSFMB_BSTSF$__StepTransferenceSummaryFragmentSubcomponentFactory(DaggerAppComponent.TransferenceUsingAgencyAndAccountActivitySubcomponentImpl transferenceUsingAgencyAndAccountActivitySubcomponentImpl, byte b) {
        this(transferenceUsingAgencyAndAccountActivitySubcomponentImpl);
    }
}
