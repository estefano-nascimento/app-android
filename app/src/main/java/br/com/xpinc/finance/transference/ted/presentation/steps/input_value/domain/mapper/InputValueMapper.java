package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.OverdraftTransactionResponse;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Account;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.OverdraftTransaction;
import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import io.reactivex.functions.BiFunction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000b\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/InputValueMapper;", "Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "", "p0", "<init>", "(Ljava/lang/String;)V", "p1", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "(Lbr/com/xpinc/finance/transference/service/model/OverdraftTransactionResponse;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "IsEnabledMessage", "(ZLjava/lang/String;)Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputValueMapper implements BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    @Inject
    public InputValueMapper(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ InputValue apply(AccountBalance accountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse> xPDigitalAccountBody) {
        InputValue inputValueColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        AccountBalance accountBalance2 = accountBalance;
        XPDigitalAccountBody<DigitalAccountTransferenceContextResponse> xPDigitalAccountBody2 = xPDigitalAccountBody;
        if (i2 % 2 == 0) {
            inputValueColorUtils = ColorUtils(accountBalance2, xPDigitalAccountBody2);
            int i3 = 56 / 0;
        } else {
            inputValueColorUtils = ColorUtils(accountBalance2, xPDigitalAccountBody2);
        }
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return inputValueColorUtils;
    }

    private InputValue ColorUtils(AccountBalance p0, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        InputValue inputValue = new InputValue(new Account(this.FlutterError, FinanceStringExtKt.IsEnabledMessage(p0.getAmountFormatted())), IsEnabledMessage(p1.getResult().getClosestDateIsToday(), p1.getResult().getClosestDate()), ColorUtils(p1.getResult().getOverdraft()), p1.getResult().getAmountWithOverdraft());
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return inputValue;
    }

    private static OverdraftTransaction ColorUtils(OverdraftTransactionResponse overdraftTransactionResponse) {
        int i = 2 % 2;
        OverdraftTransaction overdraftTransaction = new OverdraftTransaction(overdraftTransactionResponse.getLimit(), overdraftTransactionResponse.getAvailable(), overdraftTransactionResponse.getConsumed());
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return overdraftTransaction;
        }
        throw null;
    }

    private static OperationWindow IsEnabledMessage(boolean p0, String p1) {
        OperationWindow.Outside outside;
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (p0) {
            outside = OperationWindow.Inside.INSTANCE;
            i = IsEnabledMessageCompanion + 11;
            i2 = i % 128;
        } else {
            if (p0) {
                throw new NoWhenBranchMatchedException();
            }
            outside = new OperationWindow.Outside(p1);
            i = IsEnabledMessageCompanion + 37;
            i2 = i % 128;
        }
        FlutterError = i2;
        int i6 = i % 2;
        return outside;
    }
}
