package br.com.xp.productoperations.flow.bankSelector;

import br.com.xp.productoperations.flow.bankSelector.data.BankSelectorRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankSelectorViewModel_Factory implements Factory<BankSelectorViewModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<BankSelectorRepository> FlutterError;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankSelectorViewModel bankSelectorViewModelColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bankSelectorViewModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BankSelectorViewModel_Factory(Provider<BankSelectorRepository> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private BankSelectorViewModel ColorUtils() {
        int i = 2 % 2;
        BankSelectorViewModel bankSelectorViewModel = new BankSelectorViewModel(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankSelectorViewModel;
    }

    public static BankSelectorViewModel_Factory IsEnabledMessage(Provider<BankSelectorRepository> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3) {
        int i = 2 % 2;
        BankSelectorViewModel_Factory bankSelectorViewModel_Factory = new BankSelectorViewModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bankSelectorViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
