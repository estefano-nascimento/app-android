package br.com.xp.productoperations.flow.digitalaccount.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DigitalAccountFragment_MembersInjector implements MembersInjector<DigitalAccountFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((DigitalAccountFragment) obj);
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private void ColorUtilsCompanion(DigitalAccountFragment digitalAccountFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(digitalAccountFragment, this.IsEnabledMessageCompanion.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(digitalAccountFragment, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
