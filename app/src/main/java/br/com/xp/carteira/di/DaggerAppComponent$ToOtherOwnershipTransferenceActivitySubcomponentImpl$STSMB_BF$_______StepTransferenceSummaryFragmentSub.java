package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.di.StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryFragment;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentFactory implements StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release.StepTransferenceSummaryFragmentSubcomponent.Factory {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl FlutterError;

    private DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentFactory(DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl toOtherOwnershipTransferenceActivitySubcomponentImpl) {
        this.FlutterError = toOtherOwnershipTransferenceActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* bridge */ /* synthetic */ AndroidInjector<StepTransferenceSummaryFragment> ColorUtilsCompanion(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release.StepTransferenceSummaryFragmentSubcomponent stepTransferenceSummaryFragmentSubcomponentColorUtilsCompanion2 = ColorUtilsCompanion2(stepTransferenceSummaryFragment);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        int i5 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stepTransferenceSummaryFragmentSubcomponentColorUtilsCompanion2;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: avoid collision after fix types in other method */
    private StepTransferenceSummaryModuleBuilder_BindFragment$from_digital_account_to_other_ownership_release.StepTransferenceSummaryFragmentSubcomponent ColorUtilsCompanion2(StepTransferenceSummaryFragment stepTransferenceSummaryFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(stepTransferenceSummaryFragment);
        DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentImpl daggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentImpl = new DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentImpl(this.FlutterError, stepTransferenceSummaryFragment);
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return daggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentImpl;
    }

    /* synthetic */ DaggerAppComponent$ToOtherOwnershipTransferenceActivitySubcomponentImpl$STSMB_BF$_______StepTransferenceSummaryFragmentSubcomponentFactory(DaggerAppComponent.ToOtherOwnershipTransferenceActivitySubcomponentImpl toOtherOwnershipTransferenceActivitySubcomponentImpl, byte b) {
        this(toOtherOwnershipTransferenceActivitySubcomponentImpl);
    }
}
