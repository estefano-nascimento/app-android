package br.com.xp.productoperations.flow.bankSelector;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BankSelectorFragment_MembersInjector implements MembersInjector<BankSelectorFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((BankSelectorFragment) obj);
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(BankSelectorFragment bankSelectorFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerFragment_MembersInjector.FlutterError(bankSelectorFragment, this.IsEnabledMessageCompanion.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(bankSelectorFragment, this.ColorUtilsCompanion.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(bankSelectorFragment, this.IsEnabledMessageCompanion.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(bankSelectorFragment, this.ColorUtilsCompanion.get());
            int i3 = 70 / 0;
        }
    }
}
