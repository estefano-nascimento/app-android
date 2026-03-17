package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di.StepInputTransferenceValueModuleBuilder_BindStepInputTransferenceValueFragment$from_digital_account_to_other_ownership_release;
import br.com.xpinc.financecomponenents.calendar.di.CalendarBindModule;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentFactory implements StepInputTransferenceValueModuleBuilder_BindStepInputTransferenceValueFragment$from_digital_account_to_other_ownership_release.StepInputTransferenceValueFragmentSubcomponent.Factory {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl ColorUtils;

    private DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentFactory(DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl toOtherOwnershipTransferenceActivitySubcomponentImpl) {
        this.ColorUtils = toOtherOwnershipTransferenceActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* synthetic */ AndroidInjector<StepInputTransferenceValueFragment> ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment2 = stepInputTransferenceValueFragment;
        if (i2 % 2 == 0) {
            return ColorUtils(stepInputTransferenceValueFragment2);
        }
        ColorUtils(stepInputTransferenceValueFragment2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StepInputTransferenceValueModuleBuilder_BindStepInputTransferenceValueFragment$from_digital_account_to_other_ownership_release.StepInputTransferenceValueFragmentSubcomponent ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(stepInputTransferenceValueFragment);
        DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentImpl daggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentImpl = new DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentImpl(this.ColorUtils, new CalendarBindModule(), stepInputTransferenceValueFragment);
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return daggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentImpl;
        }
        throw null;
    }

    /* synthetic */ DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$SITVMB_BSITVF$_______StepInputTransferenceValueFragmentSubcomponentFactory(DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl toOtherOwnershipTransferenceActivitySubcomponentImpl, byte b) {
        this(toOtherOwnershipTransferenceActivitySubcomponentImpl);
    }
}
