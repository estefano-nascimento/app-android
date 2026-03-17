package br.com.xp.productoperations.flow.digitalaccount.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DigitalAccountFragment_Factory implements Factory<DigitalAccountFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<DaggerViewModelFactory> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountFragment digitalAccountFragmentColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountFragmentColorUtils;
        }
        throw null;
    }

    private DigitalAccountFragment ColorUtils() {
        int i = 2 % 2;
        DigitalAccountFragment digitalAccountFragment = new DigitalAccountFragment();
        DaggerFragment_MembersInjector.FlutterError(digitalAccountFragment, this.ColorUtils.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(digitalAccountFragment, this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountFragment;
    }
}
