package br.com.xp.signature.screen.presentation;

import br.com.xp.signature.screen.data.service.ElectronicSignatureService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ElectronicSignatureModule_ProvideServiceFactory implements Factory<ElectronicSignatureService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ElectronicSignatureService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureService electronicSignatureServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return electronicSignatureServiceColorUtils;
        }
        throw null;
    }

    public static ElectronicSignatureService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureService electronicSignatureService = (ElectronicSignatureService) Preconditions.IsEnabledMessage(ElectronicSignatureModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return electronicSignatureService;
        }
        throw null;
    }
}
