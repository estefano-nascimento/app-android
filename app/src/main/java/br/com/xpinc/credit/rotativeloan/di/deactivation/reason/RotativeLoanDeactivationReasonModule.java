package br.com.xpinc.credit.rotativeloan.di.deactivation.reason;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanDeactivationReasonRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorUseCase;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorUseCaseImpl;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics.RotativeLoanDeactivationReasonAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u000b\u0010\u0015J\u0017\u0010\u0007\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0007\u0010\u0018"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/deactivation/reason/RotativeLoanDeactivationReasonModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/RotativeLoanDeactivationReasonViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanDeactivationReasonRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanDeactivationReasonRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/deactivation/reason/analytics/RotativeLoanDeactivationReasonAnalytics;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCaseImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;", "(Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCaseImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanDeactivationReasonModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(RotativeLoanDeactivationReasonViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanDeactivationReasonMapper ColorUtilsCompanion(RotativeLoanDeactivationReasonMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanDeactivationReasonErrorUseCase ColorUtilsCompanion(RotativeLoanDeactivationReasonErrorUseCaseImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanDeactivationFeedbackMapper IsEnabledMessage(RotativeLoanDeactivationFeedbackMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanDeactivationReasonRepository IsEnabledMessage(RotativeLoanDeactivationReasonRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanDeactivationReasonAnalytics IsEnabledMessage(RotativeLoanDeactivationReasonAnalyticsImpl p0);
}
