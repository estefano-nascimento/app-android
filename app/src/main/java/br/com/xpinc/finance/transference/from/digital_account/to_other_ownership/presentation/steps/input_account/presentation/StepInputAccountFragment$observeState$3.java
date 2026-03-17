package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation;

import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputAccountFragment$observeState$3 extends FunctionReferenceImpl implements Function1<BeneficiaryInformation, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtilsCompanion(BeneficiaryInformation beneficiaryInformation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(beneficiaryInformation, "");
            StepInputAccountFragment.IsEnabledMessageCompanion((StepInputAccountFragment) this.receiver, beneficiaryInformation);
            throw null;
        }
        Intrinsics.checkNotNullParameter(beneficiaryInformation, "");
        StepInputAccountFragment.IsEnabledMessageCompanion((StepInputAccountFragment) this.receiver, beneficiaryInformation);
        int i3 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BeneficiaryInformation beneficiaryInformation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(beneficiaryInformation);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepInputAccountFragment$observeState$3(Object obj) {
        super(1, obj, StepInputAccountFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)V", 0);
    }
}
