package br.com.xp.push.pendingItem.fragments.html.presentation;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class HtmlViewFragment_MembersInjector implements MembersInjector<HtmlViewFragment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;
    private final Provider<HtmlViewPresenter> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((HtmlViewFragment) obj);
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(HtmlViewFragment htmlViewFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(htmlViewFragment, this.ColorUtilsCompanion.get());
            ColorUtilsCompanion(htmlViewFragment, this.IsEnabledMessage.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(htmlViewFragment, this.ColorUtilsCompanion.get());
            ColorUtilsCompanion(htmlViewFragment, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static void ColorUtilsCompanion(HtmlViewFragment htmlViewFragment, HtmlViewPresenter htmlViewPresenter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        htmlViewFragment.presenter = htmlViewPresenter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
