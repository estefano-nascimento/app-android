package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J#\u0010\u0004\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0004\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u0006\u0010\t\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u0006\u0010\t\u001a\u00020\u000eH&¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010\t\u001a\u00020\u0013H&¢\u0006\u0004\b\u0007\u0010\u0015J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0014H&¢\u0006\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "ColorUtilsCompanion", "", "p0", "", "p1", "Lio/reactivex/Completable;", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Completable;", "Ljava/util/Date;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "FlutterError", "(Ljava/util/Date;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInputTransferenceValueInteractor {
    Single<Calendar> ColorUtilsCompanion();

    Single<OperationType> ColorUtilsCompanion(InputTransferenceValue p0);

    Single<BusinessDayValidation> FlutterError(Date p0);

    Completable IsEnabledMessage(Double p0, String p1);

    Single<InputValue> IsEnabledMessage();

    Completable IsEnabledMessageCompanion(OperationType p0);

    Single<BusinessDayValidation> IsEnabledMessageCompanion(Date p0);
}
