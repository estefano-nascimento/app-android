package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/InputValueMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputValueMapper implements IMapper<AccountBalance, InputValue> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public InputValueMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ InputValue IsEnabledMessageCompanion(AccountBalance accountBalance) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        AccountBalance accountBalance2 = accountBalance;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(accountBalance2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InputValue inputValueColorUtilsCompanion = ColorUtilsCompanion(accountBalance2);
        int i3 = FlutterError + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return inputValueColorUtilsCompanion;
    }

    private static InputValue ColorUtilsCompanion(AccountBalance p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InputValue inputValue = new InputValue(new InfoSheetVO("Saldo disponível para transferência", p0.getAmountFormatted()), FinanceStringExtKt.IsEnabledMessage(p0.getAmount()));
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return inputValue;
    }
}
