package br.com.xp.signature.screen.domain;

import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ElectronicSignatureInteractor_Factory implements Factory<ElectronicSignatureInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ElectronicSignatureContract.IRepository> ColorUtils;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureInteractor electronicSignatureInteractorFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return electronicSignatureInteractorFlutterError;
    }

    private ElectronicSignatureInteractor FlutterError() {
        int i = 2 % 2;
        ElectronicSignatureInteractor electronicSignatureInteractor = new ElectronicSignatureInteractor(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return electronicSignatureInteractor;
        }
        throw null;
    }
}
