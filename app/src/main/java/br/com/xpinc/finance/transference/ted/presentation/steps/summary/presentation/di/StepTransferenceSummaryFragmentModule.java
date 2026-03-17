package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.ITransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.TransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.ITransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.IStepTransferenceSummaryUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryUIModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/di/StepTransferenceSummaryFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryUIModel;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/TransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/TransferenceSummaryInteractor;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/TransferenceSummaryAnalytics;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/TransferenceSummaryAnalytics;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StepTransferenceSummaryFragmentModule {
    @Binds
    public abstract IStepTransferenceSummaryUIModel ColorUtilsCompanion(StepTransferenceSummaryUIModel p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StepTransferenceSummaryViewModel p0);

    @Binds
    public abstract ITransferenceSummaryInteractor IsEnabledMessage(TransferenceSummaryInteractor p0);

    @Binds
    public abstract ITransferenceSummaryAnalytics IsEnabledMessageCompanion(TransferenceSummaryAnalytics p0);
}
