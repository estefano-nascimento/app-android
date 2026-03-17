package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceData;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInputTransferenceDataInteractor {
    Single<InputBeneficiaryDataForm> ColorUtilsCompanion();

    Completable IsEnabledMessage(InputTransferenceData p0);

    Completable IsEnabledMessageCompanion();
}
