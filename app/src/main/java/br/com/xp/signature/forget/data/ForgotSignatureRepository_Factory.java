package br.com.xp.signature.forget.data;

import br.com.xp.signature.forget.data.service.ForgotSignatureService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ForgotSignatureRepository_Factory implements Factory<ForgotSignatureRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ForgotSignatureService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureRepository forgotSignatureRepositoryFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignatureRepositoryFlutterError;
    }

    private ForgotSignatureRepository FlutterError() {
        int i = 2 % 2;
        ForgotSignatureRepository forgotSignatureRepository = new ForgotSignatureRepository(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return forgotSignatureRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
