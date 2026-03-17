package br.com.xp.signature.screen.presentation;

import br.com.xp.signature.screen.data.service.ElectronicSignatureService;
import br.com.xp.signature.screen.presentation.ElectronicSignatureModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ElectronicSignatureModule_Companion_ProvideServiceFactory implements Factory<ElectronicSignatureService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ElectronicSignatureModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureService electronicSignatureServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return electronicSignatureServiceFlutterError;
    }

    private ElectronicSignatureService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        int i3 = 38 / 0;
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
    }

    private static ElectronicSignatureService IsEnabledMessageCompanion(ElectronicSignatureModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureService electronicSignatureService = (ElectronicSignatureService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return electronicSignatureService;
    }
}
