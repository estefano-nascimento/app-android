package br.com.xpinc.mobile.commons.deeplink.presentation;

import android.net.Uri;
import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCase;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseDeeplinkViewModel_Factory implements Factory<BaseDeeplinkViewModel> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<BaseDeeplinkUseCase> IsEnabledMessage;
    private final Provider<Uri> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseDeeplinkViewModel baseDeeplinkViewModelColorUtils = ColorUtils();
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return baseDeeplinkViewModelColorUtils;
    }

    private BaseDeeplinkViewModel_Factory(Provider<BaseDeeplinkUseCase> provider, Provider<Uri> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private BaseDeeplinkViewModel ColorUtils() {
        int i = 2 % 2;
        BaseDeeplinkViewModel baseDeeplinkViewModel = new BaseDeeplinkViewModel(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseDeeplinkViewModel;
    }

    public static BaseDeeplinkViewModel_Factory IsEnabledMessageCompanion(Provider<BaseDeeplinkUseCase> provider, Provider<Uri> provider2) {
        int i = 2 % 2;
        BaseDeeplinkViewModel_Factory baseDeeplinkViewModel_Factory = new BaseDeeplinkViewModel_Factory(provider, provider2);
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return baseDeeplinkViewModel_Factory;
        }
        throw null;
    }
}
