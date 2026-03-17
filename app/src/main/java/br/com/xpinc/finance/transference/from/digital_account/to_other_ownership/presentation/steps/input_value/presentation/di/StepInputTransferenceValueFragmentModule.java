package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.remoteconfig.transfer.DuplicityFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transfer.service.commons.strategy.AvailableBalanceToTransferRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.DigitalAccountValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.DigitalAccountWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.HasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IAvailableBalanceToTransferRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository.IInputTransferenceValueStepRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository.InputTransferenceValueStepRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper.BusinessDayValidationMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper.InputValueMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper.TEFSelectedDateMapper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.From;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00152\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u0018\u0010\u001dJ\u0017\u0010\u0012\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b\u0012\u0010 J\u0017\u0010\u0007\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020!H'¢\u0006\u0004\b\u0007\u0010#J\u0017\u0010\u000b\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020$H'¢\u0006\u0004\b\u000b\u0010&J)\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0005\u001a\u00020'H'¢\u0006\u0004\b\u0007\u0010*J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010\u0005\u001a\u00020+H'¢\u0006\u0004\b\u0012\u0010.J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020)002\u0006\u0010\u0005\u001a\u00020/H'¢\u0006\u0004\b1\u00102J\u0017\u0010\u0018\u001a\u0002042\u0006\u0010\u0005\u001a\u000203H'¢\u0006\u0004\b\u0018\u00105"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/di/StepInputTransferenceValueFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/DigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "(Lbr/com/xpinc/finance/transference/commons/pattern/command/DigitalAccountOperationTypeValidationCommand;)Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/remoteconfig/transfer/DuplicityFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "FlutterError", "(Lbr/com/xpinc/finance/remoteconfig/transfer/DuplicityFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/TEFSelectedDateMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Ljava/util/Date;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/TEFSelectedDateMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/InputValueMapper;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/InputValueMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/InputTransferenceValueStepRepository;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/InputTransferenceValueStepRepository;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/AvailableBalanceToTransferRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/AvailableBalanceToTransferRequestStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IAvailableBalanceToTransferRequestStrategy;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/BusinessDayValidationMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/mapper/BusinessDayValidationMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountWithdrawalContextRequestStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountValidateDateRequestStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepInputTransferenceValueFragmentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StepInputTransferenceValueViewModel p0);

    @Binds
    public abstract IAvailableBalanceToTransferRequestStrategy ColorUtils(AvailableBalanceToTransferRequestStrategy p0);

    @Binds
    public abstract IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation> ColorUtils(BusinessDayValidationMapper p0);

    @Binds
    public abstract IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> ColorUtilsCompanion(DigitalAccountValidateDateRequestStrategy p0);

    @Binds
    public abstract IDuplicityFeatureToggle FlutterError(DuplicityFeatureToggle p0);

    @Binds
    public abstract IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> FlutterError(DigitalAccountWithdrawalContextRequestStrategy p0);

    @Binds
    public abstract IInputTransferenceValueStepRepository FlutterError(InputTransferenceValueStepRepository p0);

    @Binds
    public abstract IDigitalAccountOperationTypeValidationCommand IsEnabledMessage(DigitalAccountOperationTypeValidationCommand p0);

    @Binds
    public abstract IInputTransferenceValueAnalytics IsEnabledMessage(InputTransferenceValueAnalytics p0);

    @Binds
    public abstract IInputTransferenceValueInteractor IsEnabledMessage(InputTransferenceValueInteractor p0);

    @Binds
    public abstract IStepInputTransferenceValueUIModel IsEnabledMessageCompanion(StepInputTransferenceValueUIModel p0);

    @Binds
    public abstract IMapper<AccountBalance, InputValue> IsEnabledMessageCompanion(InputValueMapper p0);

    @Binds
    public abstract IMapper<Date, BusinessDayValidation> IsEnabledMessageCompanion(TEFSelectedDateMapper p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/di/StepInputTransferenceValueFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IHasDuplicityRequestStrategy IsEnabledMessageCompanion(ITransferenceRequestHandler p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            HasDuplicityRequestStrategy hasDuplicityRequestStrategy = new HasDuplicityRequestStrategy(p0, From.INVESTMENT_ACCOUNT);
            int i2 = ColorUtilsCompanion + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return hasDuplicityRequestStrategy;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IHasDuplicityRequestStrategy ColorUtilsCompanion(ITransferenceRequestHandler iTransferenceRequestHandler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion(iTransferenceRequestHandler);
        }
        companion.IsEnabledMessageCompanion(iTransferenceRequestHandler);
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
