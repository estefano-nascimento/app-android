package br.com.xpinc.financeui.bankcontacts.detail.domain;

import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceActionUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceActionUseCase;", "<init>", "()V", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceActionEnum;", "IsEnabledMessage", "(Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceActionEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetTransferenceActionUseCaseImpl implements IGetTransferenceActionUseCase {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public GetTransferenceActionUseCaseImpl() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceActionUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum IsEnabledMessage(java.util.List<? extends br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl.IsEnabledMessage
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            java.lang.String r4 = ""
            if (r1 == 0) goto L2d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            r1 = 5
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions[] r1 = new br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions[r1]
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions r4 = br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions.PIX
            r1[r3] = r4
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions r3 = br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions.TED
            r1[r2] = r3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r6 = r6.containsAll(r1)
            if (r6 == 0) goto L49
            goto L46
        L2d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions[] r1 = new br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions[r0]
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions r4 = br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions.PIX
            r1[r3] = r4
            br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions r3 = br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions.TED
            r1[r2] = r3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r6 = r6.containsAll(r1)
            if (r6 == 0) goto L49
        L46:
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum.SHOW_SHEET_WITH_OPTIONS
            goto L4b
        L49:
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum.NAVIGATE
        L4b:
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl.ColorUtilsCompanion
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L57
            return r6
        L57:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.domain.GetTransferenceActionUseCaseImpl.IsEnabledMessage(java.util.List):br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceActionEnum");
    }
}
