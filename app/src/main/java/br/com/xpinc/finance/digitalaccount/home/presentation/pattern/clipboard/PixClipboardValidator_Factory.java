package br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixClipboardValidator_Factory implements Factory<PixClipboardValidator> {
    private static int ColorUtils = 0;
    private static final PixClipboardValidator_Factory ColorUtilsCompanion = new PixClipboardValidator_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        PixClipboardValidator pixClipboardValidatorIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pixClipboardValidatorIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 121;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static PixClipboardValidator IsEnabledMessage() {
        int i = 2 % 2;
        PixClipboardValidator pixClipboardValidator = new PixClipboardValidator();
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return pixClipboardValidator;
    }

    public static PixClipboardValidator_Factory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
