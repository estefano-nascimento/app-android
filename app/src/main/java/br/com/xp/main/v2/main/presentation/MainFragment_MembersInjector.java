package br.com.xp.main.v2.main.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainFragment_MembersInjector implements MembersInjector<MainFragment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;
    private final Provider<Integer> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((MainFragment) obj);
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(MainFragment mainFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(mainFragment, this.IsEnabledMessageCompanion.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(mainFragment, this.ColorUtilsCompanion.get());
        IsEnabledMessage(mainFragment, this.IsEnabledMessage.get().intValue());
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessage(MainFragment mainFragment, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        mainFragment.navigationGraphId = i;
        if (i4 != 0) {
            throw null;
        }
        int i5 = ColorUtils + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
