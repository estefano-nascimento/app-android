package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.IDigitalAccountWaitListFeedbackDataSource;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountWaitListRepository_Factory implements Factory<DigitalAccountWaitListRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IActivationRequestHandler> ColorUtils;
    private final Provider<IDigitalAccountWaitListFeedbackDataSource> FlutterError;
    private final Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DigitalAccountWaitListRepository digitalAccountWaitListRepositoryIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            digitalAccountWaitListRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 19 / 0;
        } else {
            digitalAccountWaitListRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListRepositoryIsEnabledMessageCompanion;
    }

    private DigitalAccountWaitListRepository_Factory(Provider<IActivationRequestHandler> provider, Provider<IDigitalAccountWaitListFeedbackDataSource> provider2, Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> provider3) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
    }

    private DigitalAccountWaitListRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountWaitListRepository digitalAccountWaitListRepository = new DigitalAccountWaitListRepository(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListRepository;
    }

    public static DigitalAccountWaitListRepository_Factory IsEnabledMessage(Provider<IActivationRequestHandler> provider, Provider<IDigitalAccountWaitListFeedbackDataSource> provider2, Provider<IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback>> provider3) {
        int i = 2 % 2;
        DigitalAccountWaitListRepository_Factory digitalAccountWaitListRepository_Factory = new DigitalAccountWaitListRepository_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListRepository_Factory;
    }
}
