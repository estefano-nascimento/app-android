package br.com.xpinc.pix.withdraw.places.domain.interactor;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.withdraw.places.data.IPixWithdrawPlacesRepository;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesInteractor_Factory implements Factory<PixWithdrawPlacesInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IPixWithdrawPlacesRepository> ColorUtils;
    private final Provider<IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlacesInteractor pixWithdrawPlacesInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return pixWithdrawPlacesInteractorIsEnabledMessageCompanion;
    }

    private PixWithdrawPlacesInteractor_Factory(Provider<IPixWithdrawPlacesRepository> provider, Provider<IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces>> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private PixWithdrawPlacesInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixWithdrawPlacesInteractor pixWithdrawPlacesInteractor = new PixWithdrawPlacesInteractor(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesInteractor;
    }

    public static PixWithdrawPlacesInteractor_Factory ColorUtilsCompanion(Provider<IPixWithdrawPlacesRepository> provider, Provider<IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces>> provider2) {
        int i = 2 % 2;
        PixWithdrawPlacesInteractor_Factory pixWithdrawPlacesInteractor_Factory = new PixWithdrawPlacesInteractor_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlacesInteractor_Factory;
        }
        throw null;
    }
}
