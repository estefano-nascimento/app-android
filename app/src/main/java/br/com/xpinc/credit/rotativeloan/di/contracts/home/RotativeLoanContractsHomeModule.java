package br.com.xpinc.credit.rotativeloan.di.contracts.home;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanContractsHomeRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanContractsHomeAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/contracts/home/RotativeLoanContractsHomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanContractsHomeAnalytics;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsHomeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsHomeRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanContractsHomeModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(RotativeLoanContractsHomeViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsHomeAnalytics ColorUtilsCompanion(RotativeLoanContractsHomeAnalyticsImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsHomeRepository IsEnabledMessage(RotativeLoanContractsHomeRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsHomeMapper IsEnabledMessageCompanion(RotativeLoanContractsHomeMapperImpl p0);
}
