package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushOrderFragment_MembersInjector implements MembersInjector<PushOrderFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DaggerViewModelFactory> ColorUtils;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((PushOrderFragment) obj);
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(pushOrderFragment, this.ColorUtilsCompanion.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushOrderFragment, this.ColorUtils.get());
            obj.hashCode();
            throw null;
        }
        DaggerFragment_MembersInjector.FlutterError(pushOrderFragment, this.ColorUtilsCompanion.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(pushOrderFragment, this.ColorUtils.get());
        int i3 = FlutterError + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
