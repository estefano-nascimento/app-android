package br.com.xpinc.pix.withdraw.search.data.repository;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawSearchRepository_Factory implements Factory<PixWithdrawSearchRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IPixRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        PixWithdrawSearchRepository pixWithdrawSearchRepositoryIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return pixWithdrawSearchRepositoryIsEnabledMessage;
        }
        throw null;
    }

    private PixWithdrawSearchRepository_Factory(Provider<IPixRequestHandler> provider) {
        this.ColorUtils = provider;
    }

    private PixWithdrawSearchRepository IsEnabledMessage() {
        int i = 2 % 2;
        PixWithdrawSearchRepository pixWithdrawSearchRepository = new PixWithdrawSearchRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchRepository;
    }

    public static PixWithdrawSearchRepository_Factory IsEnabledMessage(Provider<IPixRequestHandler> provider) {
        int i = 2 % 2;
        PixWithdrawSearchRepository_Factory pixWithdrawSearchRepository_Factory = new PixWithdrawSearchRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return pixWithdrawSearchRepository_Factory;
    }
}
