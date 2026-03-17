package br.com.xpinc.finance.activation.termsandcondition.presentation.di;

import br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountActivationRepository;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountTermsAndConditionsRepository;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.DigitalAccountFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/di/DigitalAccountTermsAndConditionsRepositoryModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountTermsAndConditionsRepository;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountTermsAndConditionsRepository;)Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "FlutterError", "(Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountActivationRepository;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountActivationRepository;)Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository;)Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountTermsAndConditionsRepositoryModule {
    @Binds
    public abstract IDigitalAccountActivationRepository ColorUtils(DigitalAccountActivationRepository p0);

    @Binds
    public abstract IDigitalAccountActivationAntiFraudRepository ColorUtilsCompanion(DigitalAccountActivationAntiFraudRepository p0);

    @Binds
    public abstract IDigitalAccountFeatureToggle FlutterError(DigitalAccountFeatureToggle p0);

    @Binds
    public abstract IDigitalAccountTermsAndConditionsRepository IsEnabledMessage(DigitalAccountTermsAndConditionsRepository p0);
}
