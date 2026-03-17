package br.com.xpinc.pix.withdraw.search.domain.interactor;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawSearchInteractor_Factory implements Factory<PixWithdrawSearchInteractor> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IPixWithdrawSearchRepository> ColorUtilsCompanion;
    private final Provider<IMapper<PixWithdrawStateResponse, PixWithdrawState>> IsEnabledMessage;
    private final Provider<IMapper<PixWithdrawCityResponse, PixWithdrawCity>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PixWithdrawSearchInteractor pixWithdrawSearchInteractorIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            pixWithdrawSearchInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 86 / 0;
        } else {
            pixWithdrawSearchInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return pixWithdrawSearchInteractorIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixWithdrawSearchInteractor_Factory(Provider<IPixWithdrawSearchRepository> provider, Provider<IMapper<PixWithdrawStateResponse, PixWithdrawState>> provider2, Provider<IMapper<PixWithdrawCityResponse, PixWithdrawCity>> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private PixWithdrawSearchInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixWithdrawSearchInteractor pixWithdrawSearchInteractor = new PixWithdrawSearchInteractor(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchInteractor;
    }

    public static PixWithdrawSearchInteractor_Factory FlutterError(Provider<IPixWithdrawSearchRepository> provider, Provider<IMapper<PixWithdrawStateResponse, PixWithdrawState>> provider2, Provider<IMapper<PixWithdrawCityResponse, PixWithdrawCity>> provider3) {
        int i = 2 % 2;
        PixWithdrawSearchInteractor_Factory pixWithdrawSearchInteractor_Factory = new PixWithdrawSearchInteractor_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawSearchInteractor_Factory;
        }
        throw null;
    }
}
