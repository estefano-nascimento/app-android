package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.overdraft.OverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.SummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.DuplicityFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transfer.service.commons.strategy.CheckLimitStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.DigitalAccountValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.DigitalAccountWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.HasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.ICheckLimitStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IValidateDateRequestStrategy;
import br.com.xpinc.finance.transfer.service.commons.strategy.IWithdrawalContextRequestStrategy;
import br.com.xpinc.finance.transference.commons.pattern.command.DigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.From;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data.IInputTransferenceValueRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data.InputTransferenceValueRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics.InputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper.BusinessDayValidationMapper;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper.CheckLimitsMapper;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper.InputValueMapper;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.functions.BiFunction;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0015\u0010\u0019J)\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u0007\u0010\u001fJ#\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010\u0005\u001a\u00020 H'¢\u0006\u0004\b#\u0010$J/\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001c\u0012\u0004\u0012\u00020)0&2\u0006\u0010\u0005\u001a\u00020%H'¢\u0006\u0004\b\u000b\u0010*J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020(0,2\u0006\u0010\u0005\u001a\u00020+H'¢\u0006\u0004\b\u0007\u0010-J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001d0/2\u0006\u0010\u0005\u001a\u00020.H'¢\u0006\u0004\b\u000b\u00100J\u0017\u0010\u0015\u001a\u0002022\u0006\u0010\u0005\u001a\u000201H'¢\u0006\u0004\b\u0015\u00103J\u0017\u0010\u000b\u001a\u0002052\u0006\u0010\u0005\u001a\u000204H'¢\u0006\u0004\b\u000b\u00106J\u0017\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u000207H'¢\u0006\u0004\b9\u0010:J\u0017\u0010#\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020;H'¢\u0006\u0004\b#\u0010="}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/di/StepInputTransferenceValueFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/DigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "(Lbr/com/xpinc/finance/transference/commons/pattern/command/DigitalAccountOperationTypeValidationCommand;)Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/remoteconfig/transfer/DuplicityFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "(Lbr/com/xpinc/finance/remoteconfig/transfer/DuplicityFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/InputTransferenceValueRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/InputTransferenceValueRepository;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/InputTransferenceValueAnalytics;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/BusinessDayValidationMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/BusinessDayValidationMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/CheckLimitsMapper;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/CheckLimitsMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/InputValueMapper;", "Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/mapper/InputValueMapper;)Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountWithdrawalContextRequestStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IWithdrawalContextRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/DigitalAccountValidateDateRequestStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IValidateDateRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/CheckLimitStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;", "(Lbr/com/xpinc/finance/transfer/service/commons/strategy/CheckLimitStrategy;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/ICheckLimitStrategy;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "FlutterError", "(Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepInputTransferenceValueFragmentModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IDuplicityFeatureToggle ColorUtils(DuplicityFeatureToggle p0);

    @Binds
    public abstract IValidateDateRequestStrategy<DigitalAccountValidationDateResponse> ColorUtils(DigitalAccountValidateDateRequestStrategy p0);

    @Binds
    public abstract IInputTransferenceValueInteractor ColorUtils(InputTransferenceValueInteractor p0);

    @Binds
    public abstract IStepInputTransferenceValueUIModel ColorUtils(StepInputTransferenceValueUIModel p0);

    @Binds
    public abstract BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue> ColorUtils(InputValueMapper p0);

    @Binds
    public abstract ISummaryTEDScreenInFlutterFeatureToggle ColorUtilsCompanion(SummaryTEDScreenInFlutterFeatureToggle p0);

    @Binds
    public abstract IMapper<DigitalAccountLimitResponse, CheckLimit> ColorUtilsCompanion(CheckLimitsMapper p0);

    @Binds
    public abstract IOverdraftFeatureToggle FlutterError(OverdraftFeatureToggle p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StepInputTransferenceValueViewModel p0);

    @Binds
    public abstract IWithdrawalContextRequestStrategy<DigitalAccountTransferenceContextResponse> IsEnabledMessage(DigitalAccountWithdrawalContextRequestStrategy p0);

    @Binds
    public abstract IDigitalAccountOperationTypeValidationCommand IsEnabledMessage(DigitalAccountOperationTypeValidationCommand p0);

    @Binds
    public abstract IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation> IsEnabledMessage(BusinessDayValidationMapper p0);

    @Binds
    public abstract ICheckLimitStrategy IsEnabledMessageCompanion(CheckLimitStrategy p0);

    @Binds
    public abstract IInputTransferenceValueRepository IsEnabledMessageCompanion(InputTransferenceValueRepository p0);

    @Binds
    public abstract IInputTransferenceValueAnalytics IsEnabledMessageCompanion(InputTransferenceValueAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/di/StepInputTransferenceValueFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "FlutterError", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;)Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IHasDuplicityRequestStrategy FlutterError(ITransferenceRequestHandler p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            HasDuplicityRequestStrategy hasDuplicityRequestStrategy = new HasDuplicityRequestStrategy(p0, From.INVESTMENT_ACCOUNT);
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return hasDuplicityRequestStrategy;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IHasDuplicityRequestStrategy FlutterError(ITransferenceRequestHandler iTransferenceRequestHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IHasDuplicityRequestStrategy iHasDuplicityRequestStrategyFlutterError = INSTANCE.FlutterError(iTransferenceRequestHandler);
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHasDuplicityRequestStrategyFlutterError;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 67;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
