package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.ted.R;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankUIModel implements IStepSelectTransferenceBankUIModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public StepSelectTransferenceBankUIModel() {
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.IStepSelectTransferenceBankUIModel
    public final WarningBottomSheetVO ColorUtilsCompanion() {
        int i = 2 % 2;
        WarningBottomSheetVO.Res res = new WarningBottomSheetVO.Res(R.string.INotificationSideChannelDefault, R.string.ITrustedWebActivityCallbackStub, R.string.ITrustedWebActivityCallback_Parcel, R.string.ITrustedWebActivityService_Parcel, R.drawable.IsEnabledMessageCompanion);
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return res;
    }
}
