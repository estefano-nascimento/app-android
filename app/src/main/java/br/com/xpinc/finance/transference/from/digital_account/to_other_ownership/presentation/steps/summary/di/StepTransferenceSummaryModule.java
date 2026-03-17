package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.IStepTransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.StepTransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.IStepTransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.StepTransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.IStepTransferenceSummaryUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryUIModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH!¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH!¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/di/StepTransferenceSummaryModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/StepTransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/StepTransferenceSummaryInteractor;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/StepTransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/StepTransferenceSummaryAnalytics;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepTransferenceSummaryModule {
    @Binds
    public abstract IStepTransferenceSummaryUIModel ColorUtils(StepTransferenceSummaryUIModel p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(StepTransferenceSummaryViewModel p0);

    @Binds
    public abstract IStepTransferenceSummaryAnalytics FlutterError(StepTransferenceSummaryAnalytics p0);

    @Binds
    public abstract IStepTransferenceSummaryInteractor IsEnabledMessageCompanion(StepTransferenceSummaryInteractor p0);
}
