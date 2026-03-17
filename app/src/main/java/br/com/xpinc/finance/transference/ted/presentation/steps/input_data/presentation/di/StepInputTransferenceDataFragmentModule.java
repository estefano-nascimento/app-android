package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.SummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.IInputTransferenceDataRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.InputTransferenceDataRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.IInputTransferenceDataAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.InputTransferenceDataAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.InputTransferenceDataInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.mapper.InputBeneficiaryFormMapper;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.DocumentValidationCommand;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.IDocumentValidationCommand;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.TransferenceToOtherOwnershipFormValidationStrategy;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.TransferenceToSameOwnershipFormValidationStrategy;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.functions.BiFunction;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0007\u0010\u0015J4\u0010\u001d\u001a\u001f\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b\u001a0\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u000b\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001fH'¢\u0006\u0004\b\u000b\u0010!"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/di/StepInputTransferenceDataFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/InputTransferenceDataInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/InputTransferenceDataInteractor;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/InputTransferenceDataRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/InputTransferenceDataRepository;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/InputTransferenceDataAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/InputTransferenceDataAnalytics;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/DocumentValidationCommand;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/DocumentValidationCommand;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/mapper/InputBeneficiaryFormMapper;", "Lio/reactivex/functions/BiFunction;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/mapper/InputBeneficiaryFormMapper;)Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepInputTransferenceDataFragmentModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StepInputTransferenceDataStepViewModel p0);

    @Binds
    public abstract IInputTransferenceDataRepository ColorUtils(InputTransferenceDataRepository p0);

    @Binds
    public abstract IDocumentValidationCommand ColorUtils(DocumentValidationCommand p0);

    @Binds
    public abstract ISummaryTEDScreenInFlutterFeatureToggle IsEnabledMessage(SummaryTEDScreenInFlutterFeatureToggle p0);

    @Binds
    public abstract IInputTransferenceDataAnalytics IsEnabledMessage(InputTransferenceDataAnalytics p0);

    @Binds
    public abstract IInputTransferenceDataInteractor IsEnabledMessage(InputTransferenceDataInteractor p0);

    @Binds
    public abstract BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm> IsEnabledMessageCompanion(InputBeneficiaryFormMapper p0);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/di/StepInputTransferenceDataFragmentModule$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "p1", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;", "IsEnabledMessage", "(ZLbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITransferenceFormValidationStrategy IsEnabledMessage(boolean p0, IDocumentValidationCommand p1) {
            TransferenceToOtherOwnershipFormValidationStrategy transferenceToOtherOwnershipFormValidationStrategy;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0) {
                transferenceToOtherOwnershipFormValidationStrategy = new TransferenceToSameOwnershipFormValidationStrategy();
            } else {
                if (p0) {
                    throw new NoWhenBranchMatchedException();
                }
                transferenceToOtherOwnershipFormValidationStrategy = new TransferenceToOtherOwnershipFormValidationStrategy(p1);
                int i4 = FlutterError + 3;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = ColorUtilsCompanion + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return transferenceToOtherOwnershipFormValidationStrategy;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITransferenceFormValidationStrategy FlutterError(boolean z, IDocumentValidationCommand iDocumentValidationCommand) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceFormValidationStrategy iTransferenceFormValidationStrategyIsEnabledMessage = INSTANCE.IsEnabledMessage(z, iDocumentValidationCommand);
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iTransferenceFormValidationStrategyIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 23;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
