package br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard;

import android.content.ClipboardManager;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ClipboardStrategy_Factory implements Factory<ClipboardStrategy> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Set<IClipboardValidator>> ColorUtils;
    private final Provider<ICache> FlutterError;
    private final Provider<ClipboardManager> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClipboardStrategy clipboardStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return clipboardStrategyIsEnabledMessageCompanion;
    }

    private ClipboardStrategy_Factory(Provider<ClipboardManager> provider, Provider<Set<IClipboardValidator>> provider2, Provider<ICache> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private ClipboardStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ClipboardStrategy clipboardStrategy = new ClipboardStrategy(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return clipboardStrategy;
    }

    public static ClipboardStrategy_Factory ColorUtils(Provider<ClipboardManager> provider, Provider<Set<IClipboardValidator>> provider2, Provider<ICache> provider3) {
        int i = 2 % 2;
        ClipboardStrategy_Factory clipboardStrategy_Factory = new ClipboardStrategy_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return clipboardStrategy_Factory;
    }
}
