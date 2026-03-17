package br.com.xp.base;

import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ExpandableToolbarMvvm_MembersInjector implements MembersInjector<ExpandableToolbarMvvm> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<IAdobe> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((ExpandableToolbarMvvm) obj);
        int i4 = IsEnabledMessage + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(ExpandableToolbarMvvm expandableToolbarMvvm) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(expandableToolbarMvvm, this.ColorUtilsCompanion.get());
        BaseActivity_MembersInjector.injectAdobe(expandableToolbarMvvm, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
