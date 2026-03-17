package br.com.xp.signature.modal.data;

import br.com.xp.signature.modal.data.service.SignatureService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SignatureRepository_Factory implements Factory<SignatureRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SignatureService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        SignatureRepository signatureRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return signatureRepositoryIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private SignatureRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SignatureRepository signatureRepository = new SignatureRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signatureRepository;
    }
}
