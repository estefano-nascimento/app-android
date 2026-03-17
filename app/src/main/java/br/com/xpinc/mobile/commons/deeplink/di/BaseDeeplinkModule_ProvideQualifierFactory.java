package br.com.xpinc.mobile.commons.deeplink.di;

import android.net.Uri;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseDeeplinkModule_ProvideQualifierFactory implements Factory<Uri> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<BaseDeeplinkActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Uri uriFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 7;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 84 / 0;
        }
        return uriFlutterError;
    }

    private BaseDeeplinkModule_ProvideQualifierFactory(Provider<BaseDeeplinkActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private Uri FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Uri uriIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i3 = FlutterError + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return uriIsEnabledMessage;
    }

    public static BaseDeeplinkModule_ProvideQualifierFactory ColorUtilsCompanion(Provider<BaseDeeplinkActivity> provider) {
        int i = 2 % 2;
        BaseDeeplinkModule_ProvideQualifierFactory baseDeeplinkModule_ProvideQualifierFactory = new BaseDeeplinkModule_ProvideQualifierFactory(provider);
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return baseDeeplinkModule_ProvideQualifierFactory;
    }

    private static Uri IsEnabledMessage(BaseDeeplinkActivity baseDeeplinkActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Uri uri = (Uri) Preconditions.IsEnabledMessage(BaseDeeplinkModule.FlutterError(baseDeeplinkActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return uri;
    }
}
