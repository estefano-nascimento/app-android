package br.com.xpinc.finance.transference.commons.pattern.command;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/IOperationTypeValidationCommand;", "", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IOperationTypeValidationCommand {
    Single<OperationType> ColorUtilsCompanion(InputTransferenceValue p0);
}
