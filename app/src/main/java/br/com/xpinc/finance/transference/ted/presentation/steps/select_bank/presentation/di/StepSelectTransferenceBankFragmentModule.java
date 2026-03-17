package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository.IStepSelectTransferenceBankRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository.StepSelectTransferenceBankRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.mapper.ToBankListableMapper;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.IStepSelectTransferenceBankUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.StepSelectTransferenceBankAnalytics;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0012\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b\u00150\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H'¢\u0006\u0004\b\u0016\u0010\u001aJ\u0017\u0010\u000e\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u000e\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/di/StepSelectTransferenceBankFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/StepSelectTransferenceBankInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/StepSelectTransferenceBankInteractor;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/StepSelectTransferenceBankRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;", "FlutterError", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/StepSelectTransferenceBankRepository;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/mapper/ToBankListableMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "Lkotlin/jvm/JvmSuppressWildcards;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/mapper/ToBankListableMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/StepSelectTransferenceBankAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/StepSelectTransferenceBankAnalytics;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankUIModel;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepSelectTransferenceBankFragmentModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StepSelectTransferenceBankViewModel p0);

    @Binds
    public abstract IStepSelectTransferenceBankInteractor ColorUtils(StepSelectTransferenceBankInteractor p0);

    @Binds
    public abstract IStepSelectTransferenceBankRepository FlutterError(StepSelectTransferenceBankRepository p0);

    @Binds
    public abstract IStepSelectTransferenceBankUIModel FlutterError(StepSelectTransferenceBankUIModel p0);

    @Binds
    public abstract IStepSelectTransferenceBankAnalytics IsEnabledMessageCompanion(StepSelectTransferenceBankAnalytics p0);

    @Binds
    public abstract IMapper<TEDBanksResponse, List<BankListable>> IsEnabledMessageCompanion(ToBankListableMapper p0);
}
