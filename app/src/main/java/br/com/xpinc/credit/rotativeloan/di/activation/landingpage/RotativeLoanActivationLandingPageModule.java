package br.com.xpinc.credit.rotativeloan.di.activation.landingpage;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanActivationLandingPageRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationLandingPageRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/activation/landingpage/RotativeLoanActivationLandingPageModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationLandingPageRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationLandingPageRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationLandingPageMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanActivationLandingPageModule {
    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationLandingPageMapper FlutterError(RotativeLoanActivationLandingPageMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationLandingPageRepository FlutterError(RotativeLoanActivationLandingPageRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanActivationLandingPageAnalytics FlutterError(RotativeLoanActivationLandingPageAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanActivationLandingPageViewModel p0);
}
