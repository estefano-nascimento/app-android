package br.com.xpinc.finance.digitalaccount.home.presentation.di;

import android.content.ClipboardManager;
import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeModule_ProvideClipboardManagerFactory implements Factory<ClipboardManager> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClipboardManager clipboardManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return clipboardManagerIsEnabledMessageCompanion;
    }

    private DigitalAccountHomeModule_ProvideClipboardManagerFactory(Provider<Context> provider) {
        this.IsEnabledMessage = provider;
    }

    private ClipboardManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClipboardManager clipboardManagerFlutterError = FlutterError(this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return clipboardManagerFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountHomeModule_ProvideClipboardManagerFactory IsEnabledMessage(Provider<Context> provider) {
        int i = 2 % 2;
        DigitalAccountHomeModule_ProvideClipboardManagerFactory digitalAccountHomeModule_ProvideClipboardManagerFactory = new DigitalAccountHomeModule_ProvideClipboardManagerFactory(provider);
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return digitalAccountHomeModule_ProvideClipboardManagerFactory;
    }

    private static ClipboardManager FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClipboardManager clipboardManager = (ClipboardManager) Preconditions.IsEnabledMessage(DigitalAccountHomeModule.ColorUtils(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return clipboardManager;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
