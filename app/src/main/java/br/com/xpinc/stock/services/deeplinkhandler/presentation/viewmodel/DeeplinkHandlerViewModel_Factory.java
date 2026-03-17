package br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel;

import android.net.Uri;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DeeplinkHandlerViewModel_Factory implements Factory<DeeplinkHandlerViewModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Uri> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkHandlerViewModel deeplinkHandlerViewModelColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return deeplinkHandlerViewModelColorUtils;
    }

    private DeeplinkHandlerViewModel_Factory(Provider<Uri> provider) {
        this.FlutterError = provider;
    }

    private DeeplinkHandlerViewModel ColorUtils() {
        int i = 2 % 2;
        DeeplinkHandlerViewModel deeplinkHandlerViewModel = new DeeplinkHandlerViewModel(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkHandlerViewModel;
    }

    public static DeeplinkHandlerViewModel_Factory IsEnabledMessageCompanion(Provider<Uri> provider) {
        int i = 2 % 2;
        DeeplinkHandlerViewModel_Factory deeplinkHandlerViewModel_Factory = new DeeplinkHandlerViewModel_Factory(provider);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return deeplinkHandlerViewModel_Factory;
    }
}
