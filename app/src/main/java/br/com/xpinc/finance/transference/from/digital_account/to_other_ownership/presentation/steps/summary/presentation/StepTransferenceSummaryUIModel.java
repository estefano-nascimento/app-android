package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfoVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "ColorUtils", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryUIModel implements IStepTransferenceSummaryUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public StepTransferenceSummaryUIModel(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.IStepTransferenceSummaryUIModel
    public final TransferenceSummaryVO FlutterError(TransferenceSummary p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String string = this.FlutterError.getString(R.string.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        InfoSheetVO infoSheetVO = new InfoSheetVO(string, string2);
        String string3 = this.FlutterError.getString(R.string.IEngagementSignalsCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        InfoSheetVO infoSheetVO2 = new InfoSheetVO(string3, p0.getDate());
        String string4 = this.FlutterError.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        TransferenceSummaryVO transferenceSummaryVO = new TransferenceSummaryVO(new HeaderSummaryInfoVO(p0.getBeneficiaryName(), p0.getDocument(), p0.getBankInformation().getName(), p0.getBankInformation().getBranch(), p0.getBankInformation().getAccount()), new InfoSheetVO(string4, p0.getAmount()), infoSheetVO, infoSheetVO2, p0.getBeneficiaryName());
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 93 / 0;
        }
        return transferenceSummaryVO;
    }
}
