package br.com.xp.signature.modal.presentation;

import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureInstanceModule;", "", "<init>", "()V", "Lbr/com/xp/signature/modal/presentation/SignatureView;", "ColorUtils", "()Lbr/com/xp/signature/modal/presentation/SignatureView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class SignatureInstanceModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final SignatureView ColorUtils() {
        int i = 2 % 2;
        SignatureView signatureView = new SignatureView();
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signatureView;
    }
}
