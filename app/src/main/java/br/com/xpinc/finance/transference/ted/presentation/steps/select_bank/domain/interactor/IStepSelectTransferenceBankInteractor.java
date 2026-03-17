package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "p0", "ColorUtils", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IStepSelectTransferenceBankInteractor {
    Single<List<BankListable>> ColorUtils(SomaXpSimpleFilterResultVO p0);

    Single<List<BankListable>> ColorUtilsCompanion();

    Completable IsEnabledMessageCompanion(BankOption p0);

    Single<List<BankListable>> IsEnabledMessageCompanion();
}
