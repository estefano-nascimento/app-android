package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ExpandableToolbar_MembersInjector implements MembersInjector<ExpandableToolbar> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IAdobe> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((ExpandableToolbar) obj);
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    private void ColorUtils(ExpandableToolbar expandableToolbar) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerAppCompatActivity_MembersInjector.FlutterError(expandableToolbar, this.IsEnabledMessageCompanion.get());
            BaseActivity_MembersInjector.injectAdobe(expandableToolbar, this.FlutterError.get());
            int i3 = 55 / 0;
        } else {
            DaggerAppCompatActivity_MembersInjector.FlutterError(expandableToolbar, this.IsEnabledMessageCompanion.get());
            BaseActivity_MembersInjector.injectAdobe(expandableToolbar, this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
