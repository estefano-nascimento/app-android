package br.com.xp.signature.screen.data;

import br.com.xp.signature.screen.data.service.ElectronicSignatureService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ElectronicSignatureRepository_Factory implements Factory<ElectronicSignatureRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ElectronicSignatureService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        ElectronicSignatureRepository electronicSignatureRepositoryIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return electronicSignatureRepositoryIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private ElectronicSignatureRepository IsEnabledMessage() {
        int i = 2 % 2;
        ElectronicSignatureRepository electronicSignatureRepository = new ElectronicSignatureRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
        return electronicSignatureRepository;
    }
}
