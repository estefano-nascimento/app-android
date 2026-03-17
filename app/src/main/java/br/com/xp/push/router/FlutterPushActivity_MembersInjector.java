package br.com.xp.push.router;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FlutterPushActivity_MembersInjector implements MembersInjector<FlutterPushActivity> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FlutterCrossingManager> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((FlutterPushActivity) obj);
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
    }

    private void FlutterError(FlutterPushActivity flutterPushActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(flutterPushActivity, this.FlutterError.get());
        ColorUtilsCompanion(flutterPushActivity, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(FlutterPushActivity flutterPushActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        flutterPushActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
