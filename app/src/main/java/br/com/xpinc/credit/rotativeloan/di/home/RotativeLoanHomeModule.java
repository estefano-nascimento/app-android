package br.com.xpinc.credit.rotativeloan.di.home;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanHomeRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000e\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/home/RotativeLoanHomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanHomeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanHomeRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanHomeMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanHomeModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(RotativeLoanHomeViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanHomeAnalytics ColorUtilsCompanion(RotativeLoanHomeAnalyticsImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanHomeMapper IsEnabledMessageCompanion(RotativeLoanHomeMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanHomeRepository IsEnabledMessageCompanion(RotativeLoanHomeRepositoryImpl p0);
}
