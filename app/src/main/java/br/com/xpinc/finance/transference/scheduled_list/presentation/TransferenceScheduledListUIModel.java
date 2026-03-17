package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.transference.scheduled_list.R;
import com.xpinc.soma.alerts.SomaAlert;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/presentation/TransferenceScheduledListUIModel;", "Lbr/com/xpinc/finance/transference/scheduled_list/presentation/ITransferenceScheduledListUIModel;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "IsEnabledMessageCompanion", "(Z)Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "", "(Ljava/lang/Throwable;)Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListUIModel implements ITransferenceScheduledListUIModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public TransferenceScheduledListUIModel() {
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.presentation.ITransferenceScheduledListUIModel
    public final SomaAlertVO IsEnabledMessageCompanion(boolean p0) {
        Pair pair;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0) {
            pair = TuplesKt.to(Integer.valueOf(R.string.WakelockPlusApiCompanion), SomaAlert.Mode.Type.IsEnabledMessageCompanion);
        } else {
            if (!(!p0)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(Integer.valueOf(R.string.ToggleMessageCompanion), SomaAlert.Mode.Type.ColorUtilsCompanion);
        }
        SomaAlertVO.SomaAlertResVO somaAlertResVO = new SomaAlertVO.SomaAlertResVO(((Number) pair.component1()).intValue(), SomaAlert.Gravity.Type.ColorUtils, 4000L, (SomaAlert.Mode.Type) pair.component2());
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAlertResVO;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // br.com.xpinc.finance.transference.scheduled_list.presentation.ITransferenceScheduledListUIModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO IsEnabledMessageCompanion(java.lang.Throwable r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            boolean r1 = r10 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            r2 = 93
            int r2 = r2 / 0
            if (r1 == 0) goto L3d
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            boolean r1 = r10 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r1 == 0) goto L3d
        L23:
            r1 = r10
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r1 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r1
            int r1 = r1.ColorUtils
            r2 = 401(0x191, float:5.62E-43)
            if (r1 != r2) goto L3d
            int r4 = br.com.xpinc.finance.transference.scheduled_list.R.string.IsEnabledMessageCompanion
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r5 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r8 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO r10 = new br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO
            r6 = 4000(0xfa0, double:1.9763E-320)
            r3 = r10
            r3.<init>(r4, r5, r6, r8)
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO r10 = (br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO) r10
            goto L92
        L3d:
            boolean r1 = r10 instanceof br.com.xpinc.finance.service.core.model.exceptions.XPFinanceException
            if (r1 == 0) goto L82
            int r1 = br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessageCompanion
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessage = r2
            int r1 = r1 % r0
            br.com.xpinc.finance.service.core.model.exceptions.XPFinanceException r10 = (br.com.xpinc.finance.service.core.model.exceptions.XPFinanceException) r10
            java.lang.String r1 = r10.getMessage()
            if (r1 == 0) goto L71
            int r1 = br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r3 = r10.getMessage()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r4 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r7 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertTextVO r10 = new br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertTextVO
            r5 = 4000(0xfa0, double:1.9763E-320)
            r2 = r10
            r2.<init>(r3, r4, r5, r7)
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO r10 = (br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO) r10
            goto L92
        L71:
            int r1 = br.com.xpinc.finance.transference.scheduled_list.R.string.ToggleMessageCompanion
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r2 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r5 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO r10 = new br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO
            r3 = 4000(0xfa0, double:1.9763E-320)
            r0 = r10
            r0.<init>(r1, r2, r3, r5)
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO r10 = (br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO) r10
            goto L92
        L82:
            int r1 = br.com.xpinc.finance.transference.scheduled_list.R.string.ToggleMessageCompanion
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r2 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r5 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO r10 = new br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO$SomaAlertResVO
            r3 = 4000(0xfa0, double:1.9763E-320)
            r0 = r10
            r0.<init>(r1, r2, r3, r5)
            br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO r10 = (br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO) r10
        L92:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListUIModel.IsEnabledMessageCompanion(java.lang.Throwable):br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO");
    }
}
