package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor;

import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.model.TransferenceSummary;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceSummaryInteractor {
    Completable ColorUtilsCompanion(String p0);

    Single<TransferenceSummary> IsEnabledMessageCompanion();
}
