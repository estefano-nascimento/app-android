package br.com.xpinc.finance.activation.termsandcondition.presentation.di;

import androidx.appcompat.app.AppCompatActivity;
import androidx.view.ViewModel;
import br.com.xpinc.finance.activation.termsandcondition.domain.DigitalAccountTermsAndConditionsInteractor;
import br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor;
import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity;
import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsUIModel;
import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel;
import br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel;
import br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.DigitalAccountTermsAndConditionsAnalytics;
import br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics;
import br.com.xpinc.finance.financecomponents.otp.IOtpCommand;
import br.com.xpinc.finance.financecomponents.otp.OtpCommand;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u000b\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/di/DigitalAccountTermsAndConditionsModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/DigitalAccountTermsAndConditionsInteractor;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/DigitalAccountTermsAndConditionsInteractor;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;", "Lbr/com/xpinc/finance/financecomponents/otp/OtpCommand;", "Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/financecomponents/otp/OtpCommand;)Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsUIModel;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsUIModel;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/DigitalAccountTermsAndConditionsAnalytics;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/IDigitalAccountTermsAndConditionsAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/DigitalAccountTermsAndConditionsAnalytics;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/IDigitalAccountTermsAndConditionsAnalytics;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;)Landroidx/appcompat/app/AppCompatActivity;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountTermsAndConditionsModule {
    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtils(DigitalAccountTermsAndConditionsViewModel p0);

    @Binds
    public abstract IDigitalAccountTermsAndConditionsInteractor ColorUtilsCompanion(DigitalAccountTermsAndConditionsInteractor p0);

    @Binds
    public abstract IDigitalAccountTermsAndConditionsUIModel ColorUtilsCompanion(DigitalAccountTermsAndConditionsUIModel p0);

    @Binds
    public abstract IDigitalAccountTermsAndConditionsAnalytics IsEnabledMessage(DigitalAccountTermsAndConditionsAnalytics p0);

    @Binds
    public abstract AppCompatActivity IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsActivity p0);

    @Binds
    public abstract IOtpCommand IsEnabledMessageCompanion(OtpCommand p0);
}
