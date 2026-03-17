package br.com.xpinc.finance.financecomponents.allowlist.payment.di;

import br.com.xpinc.finance.financecomponents.allowlist.payment.CreditCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.ICreditCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.IPaymentLandingPageFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.IVehicularDebitsFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.IVehicularDebitsFlutterFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.PaymentLandingPageFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.VehicularDebitsFlutterFeatureFlag;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/di/PaymentsFeatureFlagModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/CreditCardFeatureFlag;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;", "FlutterError", "(Lbr/com/xpinc/finance/financecomponents/allowlist/payment/CreditCardFeatureFlag;)Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/PaymentLandingPageFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IPaymentLandingPageFlag;", "(Lbr/com/xpinc/finance/financecomponents/allowlist/payment/PaymentLandingPageFlag;)Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IPaymentLandingPageFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFeatureFlag;)Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFlutterFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFlutterFeatureFlag;", "ColorUtils", "(Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFlutterFeatureFlag;)Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFlutterFeatureFlag;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PaymentsFeatureFlagModule {
    @Binds
    public abstract IVehicularDebitsFlutterFeatureFlag ColorUtils(VehicularDebitsFlutterFeatureFlag p0);

    @Binds
    public abstract ICreditCardFeatureFlag FlutterError(CreditCardFeatureFlag p0);

    @Binds
    public abstract IPaymentLandingPageFlag FlutterError(PaymentLandingPageFlag p0);

    @Binds
    public abstract IVehicularDebitsFeatureFlag IsEnabledMessageCompanion(VehicularDebitsFeatureFlag p0);
}
