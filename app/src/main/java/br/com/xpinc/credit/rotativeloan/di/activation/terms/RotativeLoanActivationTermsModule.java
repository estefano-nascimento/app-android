package br.com.xpinc.credit.rotativeloan.di.activation.terms;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationFeedbackMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanActivationTermsRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\u000f\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u000f\u0010\u0016"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/activation/terms/RotativeLoanActivationTermsModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationTermsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationTermsRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanActivationTermsModule {
    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationTermsRepository ColorUtils(RotativeLoanActivationTermsRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationTermsMapper FlutterError(RotativeLoanActivationTermsMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationTermsAnalytics FlutterError(RotativeLoanActivationTermsAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanActivationTermsViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationFeedbackMapper IsEnabledMessageCompanion(RotativeLoanActivationFeedbackMapperImpl p0);
}
