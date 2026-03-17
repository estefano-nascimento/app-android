package br.com.xpinc.finance.activation.termsandcondition.presentation.di;

import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV2UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.DigitalActivationTermsAndConditionsUseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV1UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV2UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/di/DigitalAccountTermsAndConditionsUseCaseModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV1UseCase;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV1UseCase;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV2UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV2UseCase;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/DigitalActivationTermsAndConditionsUseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/DigitalActivationTermsAndConditionsUseCase;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountTermsAndConditionsUseCaseModule {
    @Binds
    public abstract IActivateDigitalAccountV1UseCase ColorUtils(ActivateDigitalAccountV1UseCase p0);

    @Binds
    public abstract IDigitalActivationTermsAndConditionsUseCase ColorUtilsCompanion(DigitalActivationTermsAndConditionsUseCase p0);

    @Binds
    public abstract IActivateDigitalAccountV2UseCase IsEnabledMessage(ActivateDigitalAccountV2UseCase p0);
}
