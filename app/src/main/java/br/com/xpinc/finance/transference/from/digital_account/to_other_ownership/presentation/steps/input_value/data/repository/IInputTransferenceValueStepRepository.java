package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository;

import br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u0006"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInputTransferenceValueStepRepository extends IHasDuplicityRequestStrategy, IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse>, IValidateDateRequestStrategy<DigitalAccountValidationDateResponse>, IAvailableBalanceToTransferRequestStrategy {
}
