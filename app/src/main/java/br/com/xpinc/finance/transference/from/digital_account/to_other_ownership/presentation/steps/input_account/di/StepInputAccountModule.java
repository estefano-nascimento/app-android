package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data.AccountDetailsRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.data.IAccountDetailsRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics.IStepInputAccountAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics.StepInputAccountAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.AccountDetailsInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor.IAccountDetailsInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.mapper.ToBeneficiaryInformationMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u0007\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0007\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/di/StepInputAccountModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/presentation/StepInputAccountViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/AccountDetailsRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/AccountDetailsRepository;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/data/IAccountDetailsRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/AccountDetailsInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/AccountDetailsInteractor;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/interactor/IAccountDetailsInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/mapper/ToBeneficiaryInformationMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/mapper/ToBeneficiaryInformationMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/StepInputAccountAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/IStepInputAccountAnalytics;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/StepInputAccountAnalytics;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/analytics/IStepInputAccountAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepInputAccountModule {
    @Binds
    public abstract IAccountDetailsInteractor ColorUtilsCompanion(AccountDetailsInteractor p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StepInputAccountViewModel p0);

    @Binds
    public abstract IStepInputAccountAnalytics IsEnabledMessage(StepInputAccountAnalytics p0);

    @Binds
    public abstract IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation> IsEnabledMessage(ToBeneficiaryInformationMapper p0);

    @Binds
    public abstract IAccountDetailsRepository IsEnabledMessageCompanion(AccountDetailsRepository p0);
}
