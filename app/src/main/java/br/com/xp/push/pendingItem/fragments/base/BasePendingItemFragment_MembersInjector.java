package br.com.xp.push.pendingItem.fragments.base;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BasePendingItemFragment_MembersInjector implements MembersInjector<BasePendingItemFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((BasePendingItemFragment) obj);
        if (i3 == 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion(BasePendingItemFragment basePendingItemFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(basePendingItemFragment, this.ColorUtilsCompanion.get());
            throw null;
        }
        DaggerFragment_MembersInjector.FlutterError(basePendingItemFragment, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 65 / 0;
        }
    }
}
