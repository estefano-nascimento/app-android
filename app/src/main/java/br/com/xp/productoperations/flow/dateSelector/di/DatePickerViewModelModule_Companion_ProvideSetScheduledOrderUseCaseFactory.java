package br.com.xp.productoperations.flow.dateSelector.di;

import br.com.xp.productoperations.flow.dateSelector.di.DatePickerViewModelModule;
import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DatePickerViewModelModule_Companion_ProvideSetScheduledOrderUseCaseFactory implements Factory<SetScheduledOrderUseCase> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final DatePickerViewModelModule.Companion ColorUtilsCompanion;
    private final Provider<XpRiskGeniusSdk> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SetScheduledOrderUseCase setScheduledOrderUseCaseFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return setScheduledOrderUseCaseFlutterError;
        }
        throw null;
    }

    private SetScheduledOrderUseCase FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SetScheduledOrderUseCase setScheduledOrderUseCaseFlutterError = FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        int i3 = ColorUtils + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return setScheduledOrderUseCaseFlutterError;
    }

    private static SetScheduledOrderUseCase FlutterError(DatePickerViewModelModule.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SetScheduledOrderUseCase setScheduledOrderUseCase = (SetScheduledOrderUseCase) Preconditions.IsEnabledMessage(companion.ColorUtils(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return setScheduledOrderUseCase;
    }
}
