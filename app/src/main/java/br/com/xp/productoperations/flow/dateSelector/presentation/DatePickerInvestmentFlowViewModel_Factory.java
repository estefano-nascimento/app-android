package br.com.xp.productoperations.flow.dateSelector.presentation;

import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DatePickerInvestmentFlowViewModel_Factory implements Factory<DatePickerInvestmentFlowViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<SetScheduledOrderUseCase> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DatePickerInvestmentFlowViewModel datePickerInvestmentFlowViewModelFlutterError = FlutterError();
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return datePickerInvestmentFlowViewModelFlutterError;
    }

    private DatePickerInvestmentFlowViewModel_Factory(Provider<SetScheduledOrderUseCase> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private DatePickerInvestmentFlowViewModel FlutterError() {
        int i = 2 % 2;
        DatePickerInvestmentFlowViewModel datePickerInvestmentFlowViewModel = new DatePickerInvestmentFlowViewModel(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return datePickerInvestmentFlowViewModel;
    }

    public static DatePickerInvestmentFlowViewModel_Factory FlutterError(Provider<SetScheduledOrderUseCase> provider) {
        int i = 2 % 2;
        DatePickerInvestmentFlowViewModel_Factory datePickerInvestmentFlowViewModel_Factory = new DatePickerInvestmentFlowViewModel_Factory(provider);
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return datePickerInvestmentFlowViewModel_Factory;
        }
        throw null;
    }
}
