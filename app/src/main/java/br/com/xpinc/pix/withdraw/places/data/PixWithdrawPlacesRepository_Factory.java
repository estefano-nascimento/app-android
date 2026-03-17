package br.com.xpinc.pix.withdraw.places.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesRepository_Factory implements Factory<PixWithdrawPlacesRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IPixRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PixWithdrawPlacesRepository pixWithdrawPlacesRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            pixWithdrawPlacesRepositoryIsEnabledMessage = IsEnabledMessage();
            int i3 = 52 / 0;
        } else {
            pixWithdrawPlacesRepositoryIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixWithdrawPlacesRepositoryIsEnabledMessage;
        }
        throw null;
    }

    private PixWithdrawPlacesRepository_Factory(Provider<IPixRequestHandler> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PixWithdrawPlacesRepository IsEnabledMessage() {
        int i = 2 % 2;
        PixWithdrawPlacesRepository pixWithdrawPlacesRepository = new PixWithdrawPlacesRepository(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlacesRepository;
        }
        throw null;
    }

    public static PixWithdrawPlacesRepository_Factory IsEnabledMessageCompanion(Provider<IPixRequestHandler> provider) {
        int i = 2 % 2;
        PixWithdrawPlacesRepository_Factory pixWithdrawPlacesRepository_Factory = new PixWithdrawPlacesRepository_Factory(provider);
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesRepository_Factory;
    }
}
