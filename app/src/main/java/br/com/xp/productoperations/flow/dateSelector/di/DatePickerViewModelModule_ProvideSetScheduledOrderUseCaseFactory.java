package br.com.xp.productoperations.flow.dateSelector.di;

import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DatePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory implements Factory<SetScheduledOrderUseCase> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<XpRiskGeniusSdk> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        SetScheduledOrderUseCase setScheduledOrderUseCaseFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return setScheduledOrderUseCaseFlutterError;
    }

    private DatePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory(Provider<XpRiskGeniusSdk> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SetScheduledOrderUseCase FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.ColorUtilsCompanion.get());
        }
        IsEnabledMessage(this.ColorUtilsCompanion.get());
        throw null;
    }

    public static DatePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory FlutterError(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        DatePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory datePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory = new DatePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory(provider);
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 36 / 0;
        }
        return datePickerViewModelModule_ProvideSetScheduledOrderUseCaseFactory;
    }

    private static SetScheduledOrderUseCase IsEnabledMessage(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SetScheduledOrderUseCase setScheduledOrderUseCase = (SetScheduledOrderUseCase) Preconditions.IsEnabledMessage(DatePickerViewModelModule.IsEnabledMessageCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return setScheduledOrderUseCase;
    }
}
