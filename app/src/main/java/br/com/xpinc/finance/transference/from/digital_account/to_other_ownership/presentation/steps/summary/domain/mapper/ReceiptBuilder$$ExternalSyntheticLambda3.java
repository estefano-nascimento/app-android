package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper;

import br.com.xpinc.finance.transference.service.model.ToThirdPartyAccountWithdrawalResponse;
import br.com.xpinc.finance.transference.service.model.WithdrawalStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ReceiptBuilder$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ ReceiptBuilder ColorUtilsCompanion;
    public final /* synthetic */ ToThirdPartyAccountWithdrawalResponse FlutterError;
    public final /* synthetic */ WithdrawalStatus IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = this.FlutterError;
        if (i3 != 0) {
            return ReceiptBuilder.ColorUtils(toThirdPartyAccountWithdrawalResponse, this.ColorUtilsCompanion, this.IsEnabledMessage, (ReceiptVOSections.Builder) obj);
        }
        Unit unitColorUtils = ReceiptBuilder.ColorUtils(toThirdPartyAccountWithdrawalResponse, this.ColorUtilsCompanion, this.IsEnabledMessage, (ReceiptVOSections.Builder) obj);
        int i4 = 27 / 0;
        return unitColorUtils;
    }
}
