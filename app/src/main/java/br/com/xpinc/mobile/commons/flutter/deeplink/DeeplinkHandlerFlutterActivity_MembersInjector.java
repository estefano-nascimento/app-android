package br.com.xpinc.mobile.commons.flutter.deeplink;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeeplinkHandlerFlutterActivity_MembersInjector implements MembersInjector<DeeplinkHandlerFlutterActivity> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<FlutterDeeplinkHandler> flutterDeeplinkHandlerProvider;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((DeeplinkHandlerFlutterActivity) obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public DeeplinkHandlerFlutterActivity_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<FlutterDeeplinkHandler> provider2) {
        this.androidInjectorProvider = provider;
        this.flutterDeeplinkHandlerProvider = provider2;
    }

    public static MembersInjector<DeeplinkHandlerFlutterActivity> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<FlutterDeeplinkHandler> provider2) {
        int i = 2 % 2;
        DeeplinkHandlerFlutterActivity_MembersInjector deeplinkHandlerFlutterActivity_MembersInjector = new DeeplinkHandlerFlutterActivity_MembersInjector(provider, provider2);
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkHandlerFlutterActivity_MembersInjector;
    }

    public final void injectMembers(DeeplinkHandlerFlutterActivity deeplinkHandlerFlutterActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerAppCompatActivity_MembersInjector.FlutterError(deeplinkHandlerFlutterActivity, this.androidInjectorProvider.get());
            injectFlutterDeeplinkHandler(deeplinkHandlerFlutterActivity, this.flutterDeeplinkHandlerProvider.get());
        } else {
            DaggerAppCompatActivity_MembersInjector.FlutterError(deeplinkHandlerFlutterActivity, this.androidInjectorProvider.get());
            injectFlutterDeeplinkHandler(deeplinkHandlerFlutterActivity, this.flutterDeeplinkHandlerProvider.get());
            throw null;
        }
    }

    public static void injectFlutterDeeplinkHandler(DeeplinkHandlerFlutterActivity deeplinkHandlerFlutterActivity, FlutterDeeplinkHandler flutterDeeplinkHandler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        deeplinkHandlerFlutterActivity.flutterDeeplinkHandler = flutterDeeplinkHandler;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
    }
}
