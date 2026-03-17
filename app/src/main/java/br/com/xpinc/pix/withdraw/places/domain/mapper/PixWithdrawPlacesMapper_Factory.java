package br.com.xpinc.pix.withdraw.places.domain.mapper;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixCoordinatesResponse;
import br.com.xpinc.pix.pix_service.model.PixPlaceTypeResponse;
import br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates;
import br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesMapper_Factory implements Factory<PixWithdrawPlacesMapper> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IMapper<PixCoordinatesResponse, PixCoordinates>> ColorUtilsCompanion;
    private final Provider<IMapper<PixPlaceTypeResponse, PixPlaceType>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlacesMapper pixWithdrawPlacesMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pixWithdrawPlacesMapperIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixWithdrawPlacesMapper_Factory(Provider<IMapper<PixPlaceTypeResponse, PixPlaceType>> provider, Provider<IMapper<PixCoordinatesResponse, PixCoordinates>> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PixWithdrawPlacesMapper IsEnabledMessage() {
        int i = 2 % 2;
        PixWithdrawPlacesMapper pixWithdrawPlacesMapper = new PixWithdrawPlacesMapper(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return pixWithdrawPlacesMapper;
    }

    public static PixWithdrawPlacesMapper_Factory ColorUtils(Provider<IMapper<PixPlaceTypeResponse, PixPlaceType>> provider, Provider<IMapper<PixCoordinatesResponse, PixCoordinates>> provider2) {
        int i = 2 % 2;
        PixWithdrawPlacesMapper_Factory pixWithdrawPlacesMapper_Factory = new PixWithdrawPlacesMapper_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawPlacesMapper_Factory;
        }
        throw null;
    }
}
