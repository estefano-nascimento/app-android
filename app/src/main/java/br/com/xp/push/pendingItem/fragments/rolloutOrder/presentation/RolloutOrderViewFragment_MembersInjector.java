package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RolloutOrderViewFragment_MembersInjector implements MembersInjector<RolloutOrderViewFragment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<RolloutOrderViewContract.IPresenter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((RolloutOrderViewFragment) obj);
        int i4 = FlutterError + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(RolloutOrderViewFragment rolloutOrderViewFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(rolloutOrderViewFragment, this.ColorUtilsCompanion.get());
        IsEnabledMessage(rolloutOrderViewFragment, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(RolloutOrderViewFragment rolloutOrderViewFragment, RolloutOrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        rolloutOrderViewFragment.presenter = iPresenter;
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
