package br.com.xpinc.stock.services.deeplinkhandler.di;

import android.net.Uri;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DeeplinkHandlerModule_ProvideDeeplinkDataFactory implements Factory<Uri> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ServicesDeeplinkHandlerActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Uri uriColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            uriColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 63 / 0;
        } else {
            uriColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return uriColorUtilsCompanion;
        }
        throw null;
    }

    private DeeplinkHandlerModule_ProvideDeeplinkDataFactory(Provider<ServicesDeeplinkHandlerActivity> provider) {
        this.ColorUtils = provider;
    }

    private Uri ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils.get());
            throw null;
        }
        Uri uriColorUtils = ColorUtils(this.ColorUtils.get());
        int i3 = FlutterError + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return uriColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static DeeplinkHandlerModule_ProvideDeeplinkDataFactory ColorUtils(Provider<ServicesDeeplinkHandlerActivity> provider) {
        int i = 2 % 2;
        DeeplinkHandlerModule_ProvideDeeplinkDataFactory deeplinkHandlerModule_ProvideDeeplinkDataFactory = new DeeplinkHandlerModule_ProvideDeeplinkDataFactory(provider);
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkHandlerModule_ProvideDeeplinkDataFactory;
    }

    private static Uri ColorUtils(ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Uri uriColorUtils = DeeplinkHandlerModule.ColorUtils(servicesDeeplinkHandlerActivity);
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        int i5 = IsEnabledMessage + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return uriColorUtils;
        }
        throw null;
    }
}
