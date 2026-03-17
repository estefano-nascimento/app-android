package br.com.xpinc.credit.rotativeloan.di.automaticpayment;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanAutomaticPaymentRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u000b\u0010\u0016"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/automaticpayment/RotativeLoanAutomaticPaymentModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanAutomaticPaymentRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanAutomaticPaymentRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanAutomaticPaymentModule {
    @Binds
    @ActivityScope
    public abstract RotativeLoanAutomaticPaymentRepository FlutterError(RotativeLoanAutomaticPaymentRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanAutomaticPaymentEnablementMapper IsEnabledMessage(RotativeLoanAutomaticPaymentEnablementMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanAutomaticPaymentAnalytics IsEnabledMessage(RotativeLoanAutomaticPaymentAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanAutomaticPaymentMapper IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentMapperImpl p0);
}
