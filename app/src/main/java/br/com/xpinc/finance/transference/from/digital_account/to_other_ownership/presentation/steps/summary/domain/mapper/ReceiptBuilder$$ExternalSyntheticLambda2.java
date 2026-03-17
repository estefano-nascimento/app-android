package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper;

import br.com.xpinc.finance.transference.service.model.WithdrawalStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ReceiptBuilder$$ExternalSyntheticLambda2 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ WithdrawalStatus ColorUtils;
    public final /* synthetic */ ReceiptBuilder ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ReceiptBuilder.IsEnabledMessageCompanion(-1989368989, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1989368992, new Object[]{this.ColorUtils, this.ColorUtilsCompanion, (ReceiptVOText.Builder) obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        }
        throw null;
    }
}
