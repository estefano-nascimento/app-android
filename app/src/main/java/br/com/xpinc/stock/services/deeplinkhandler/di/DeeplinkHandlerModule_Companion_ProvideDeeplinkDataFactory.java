package br.com.xpinc.stock.services.deeplinkhandler.di;

import android.net.Uri;
import br.com.xpinc.stock.services.deeplinkhandler.di.DeeplinkHandlerModule;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class DeeplinkHandlerModule_Companion_ProvideDeeplinkDataFactory implements Factory<Uri> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ServicesDeeplinkHandlerActivity> ColorUtils;
    private final DeeplinkHandlerModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Uri uriFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return uriFlutterError;
        }
        throw null;
    }

    private Uri FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
            throw null;
        }
        Uri uriIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        int i3 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return uriIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static Uri IsEnabledMessage(DeeplinkHandlerModule.Companion companion, ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return companion.ColorUtils(servicesDeeplinkHandlerActivity);
        }
        companion.ColorUtils(servicesDeeplinkHandlerActivity);
        throw null;
    }
}
