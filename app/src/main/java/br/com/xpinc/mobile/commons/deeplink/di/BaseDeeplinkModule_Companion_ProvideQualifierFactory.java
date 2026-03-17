package br.com.xpinc.mobile.commons.deeplink.di;

import android.net.Uri;
import br.com.xpinc.mobile.commons.deeplink.di.BaseDeeplinkModule;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BaseDeeplinkModule_Companion_ProvideQualifierFactory implements Factory<Uri> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<BaseDeeplinkActivity> ColorUtilsCompanion;
    private final BaseDeeplinkModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        Uri uriIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return uriIsEnabledMessageCompanion;
        }
        throw null;
    }

    private Uri IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri uriIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uriIsEnabledMessage;
    }

    private static Uri IsEnabledMessage(BaseDeeplinkModule.Companion companion, BaseDeeplinkActivity baseDeeplinkActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri uri = (Uri) Preconditions.IsEnabledMessage(companion.FlutterError(baseDeeplinkActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return uri;
        }
        throw null;
    }
}
