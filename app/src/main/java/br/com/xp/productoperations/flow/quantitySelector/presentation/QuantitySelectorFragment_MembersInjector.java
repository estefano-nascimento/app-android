package br.com.xp.productoperations.flow.quantitySelector.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class QuantitySelectorFragment_MembersInjector implements MembersInjector<QuantitySelectorFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<DaggerViewModelFactory> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((QuantitySelectorFragment) obj);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(QuantitySelectorFragment quantitySelectorFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(quantitySelectorFragment, this.ColorUtilsCompanion.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(quantitySelectorFragment, this.IsEnabledMessage.get());
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
