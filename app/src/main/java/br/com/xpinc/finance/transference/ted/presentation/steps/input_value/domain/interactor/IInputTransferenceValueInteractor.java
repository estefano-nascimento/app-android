package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.service.model.TedUsingAgencyAndAccountFlutter;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J#\u0010\u0004\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0004\u0010\rJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0007\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00170\u00022\u0006\u0010\t\u001a\u00020\u0016H&¢\u0006\u0004\b\u0007\u0010\u0018J)\u0010\u0004\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u0004\u0010\u001aJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002H&¢\u0006\u0004\b\u000f\u0010\u0005"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "ColorUtils", "", "p0", "", "p1", "Lio/reactivex/Completable;", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "ColorUtilsCompanion", "(Ljava/lang/Double;)Lio/reactivex/Single;", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "p2", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;DLjava/lang/Double;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInputTransferenceValueInteractor {
    Single<Calendar> ColorUtils();

    Single<OperationType> ColorUtils(InputTransferenceValue p0);

    Single<CheckLimit> ColorUtils(Double p0, String p1);

    Single<TedUsingAgencyAndAccountFlutter> ColorUtilsCompanion();

    Single<CheckLimit> ColorUtilsCompanion(Double p0);

    Single<BusinessDayValidation> FlutterError(String p0);

    Completable IsEnabledMessage(OperationType p0, double p1, Double p2);

    Completable IsEnabledMessage(Double p0, String p1);

    Single<InputValue> IsEnabledMessage();

    Single<BusinessDayValidation> IsEnabledMessageCompanion(String p0);
}
