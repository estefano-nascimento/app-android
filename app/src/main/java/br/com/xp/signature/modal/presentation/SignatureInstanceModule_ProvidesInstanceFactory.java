package br.com.xp.signature.modal.presentation;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class SignatureInstanceModule_ProvidesInstanceFactory implements Factory<SignatureView> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final SignatureInstanceModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SignatureView signatureViewIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return signatureViewIsEnabledMessage;
    }

    private SignatureView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessage);
            throw null;
        }
        SignatureView signatureViewColorUtils = ColorUtils(this.IsEnabledMessage);
        int i3 = ColorUtils + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return signatureViewColorUtils;
    }

    public static SignatureView ColorUtils(SignatureInstanceModule signatureInstanceModule) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SignatureView signatureView = (SignatureView) Preconditions.IsEnabledMessage(signatureInstanceModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return signatureView;
    }
}
