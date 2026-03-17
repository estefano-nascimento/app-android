package br.com.xpinc.stock.commons.otpprovider.di;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/otpprovider/di/OtpProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class OtpProviderModule {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final OtpProviderInteractor IsEnabledMessageCompanion(OtpGenerator p0, CustomerCache p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        OtpProviderInteractorImpl otpProviderInteractorImpl = new OtpProviderInteractorImpl(p0, p1);
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
        return otpProviderInteractorImpl;
    }
}
