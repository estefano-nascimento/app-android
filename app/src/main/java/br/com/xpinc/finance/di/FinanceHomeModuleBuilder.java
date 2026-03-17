package br.com.xpinc.finance.di;

import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingRicoDigitalAccountFragment;
import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingTheDigitalAccountNowPageFragment;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment;
import br.com.xpinc.finance.digitalaccount.flutter.FinanceFlutterHomeFragment;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeFragment;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.InvestmentAccountHomeWithoutActivationFragment;
import br.com.xpinc.finance.loading.presentation.LoadingHomeFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/di/FinanceHomeModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/InvestmentAccountHomeWithoutActivationFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/InvestmentAccountHomeWithoutActivationFragment;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment;", "ColorUtils", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeFragment;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveFragment;", "FlutterError", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveFragment;", "Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragment;", "Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/loading/presentation/LoadingHomeFragment;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingTheDigitalAccountNowPageFragment;", "ToggleMessage", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingTheDigitalAccountNowPageFragment;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingRicoDigitalAccountFragment;", "WakelockPlusApi", "()Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingRicoDigitalAccountFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FinanceHomeModuleBuilder {
    @ContributesAndroidInjector
    public abstract DigitalAccountHomeFragment ColorUtils();

    @ContributesAndroidInjector
    public abstract LoadingHomeFragment ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract BiometryRegistrationIncentiveFragment FlutterError();

    @ContributesAndroidInjector
    public abstract InvestmentAccountHomeWithoutActivationFragment IsEnabledMessage();

    @ContributesAndroidInjector
    public abstract FinanceFlutterHomeFragment IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    public abstract StartUsingTheDigitalAccountNowPageFragment ToggleMessage();

    @ContributesAndroidInjector
    public abstract StartUsingRicoDigitalAccountFragment WakelockPlusApi();
}
