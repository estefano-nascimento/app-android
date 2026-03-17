package br.com.xpinc.finance.digitalaccount.home.presentation.di;

import android.content.ClipboardManager;
import android.content.Context;
import br.com.xpinc.finance.digitalaccount.home.presentation.di.DigitalAccountHomeModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountHomeModule_Companion_ProvideClipboardManagerFactory implements Factory<ClipboardManager> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> FlutterError;
    private final DigitalAccountHomeModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ClipboardManager ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get());
            throw null;
        }
        ClipboardManager clipboardManagerIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return clipboardManagerIsEnabledMessage;
    }

    private static ClipboardManager IsEnabledMessage(DigitalAccountHomeModule.Companion companion, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClipboardManager clipboardManager = (ClipboardManager) Preconditions.IsEnabledMessage(companion.FlutterError(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return clipboardManager;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
