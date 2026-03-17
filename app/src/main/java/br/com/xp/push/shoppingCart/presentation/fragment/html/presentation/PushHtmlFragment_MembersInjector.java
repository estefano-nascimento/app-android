package br.com.xp.push.shoppingCart.presentation.fragment.html.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushHtmlFragment_MembersInjector implements MembersInjector<PushHtmlFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DaggerViewModelFactory> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((PushHtmlFragment) obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
    }

    private void ColorUtils(PushHtmlFragment pushHtmlFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(pushHtmlFragment, this.IsEnabledMessageCompanion.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushHtmlFragment, this.FlutterError.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(pushHtmlFragment, this.IsEnabledMessageCompanion.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushHtmlFragment, this.FlutterError.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
