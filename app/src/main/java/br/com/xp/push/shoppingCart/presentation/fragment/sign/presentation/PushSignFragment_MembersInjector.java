package br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSignFragment_MembersInjector implements MembersInjector<PushSignFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<DaggerViewModelFactory> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((PushSignFragment) obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(PushSignFragment pushSignFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerFragment_MembersInjector.FlutterError(pushSignFragment, this.ColorUtils.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushSignFragment, this.IsEnabledMessage.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(pushSignFragment, this.ColorUtils.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushSignFragment, this.IsEnabledMessage.get());
            int i3 = 38 / 0;
        }
    }
}
