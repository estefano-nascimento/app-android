package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern;

import br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\nH&¢\u0006\u0004\b\u0004\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/finance/transference/commons/pattern/builder/ITransferenceBuilder;", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IUsingXPAccountTransferenceBuilder extends ITransferenceBuilder {
    IUsingXPAccountTransferenceBuilder ColorUtils(BeneficiaryInformation p0);

    IUsingXPAccountTransferenceBuilder IsEnabledMessage(String p0);

    UsingAnXPAccount IsEnabledMessageCompanion();

    IUsingXPAccountTransferenceBuilder IsEnabledMessageCompanion(String p0);
}
