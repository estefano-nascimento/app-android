package br.com.xp.push.pendingItem.fragments.html.presentation;

import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedirectingSubscriptionActivity_MembersInjector implements MembersInjector<RedirectingSubscriptionActivity> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Navigator> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((RedirectingSubscriptionActivity) obj);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        int i5 = ColorUtils + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(RedirectingSubscriptionActivity redirectingSubscriptionActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerAppCompatActivity_MembersInjector.FlutterError(redirectingSubscriptionActivity, this.IsEnabledMessageCompanion.get());
            IsEnabledMessage(redirectingSubscriptionActivity, this.FlutterError.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DaggerAppCompatActivity_MembersInjector.FlutterError(redirectingSubscriptionActivity, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(redirectingSubscriptionActivity, this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public static void IsEnabledMessage(RedirectingSubscriptionActivity redirectingSubscriptionActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        redirectingSubscriptionActivity.navDirecionNavigator = navigator;
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
    }
}
