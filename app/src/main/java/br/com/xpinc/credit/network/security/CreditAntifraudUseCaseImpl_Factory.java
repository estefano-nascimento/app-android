package br.com.xpinc.credit.network.security;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudUseCaseImpl_Factory implements Factory<CreditAntifraudUseCaseImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AntifraudSDK> ColorUtils;
    private final Provider<UserSessionManager> ColorUtilsCompanion;
    private final Provider<AppCompatActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CreditAntifraudUseCaseImpl creditAntifraudUseCaseImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return creditAntifraudUseCaseImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CreditAntifraudUseCaseImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CreditAntifraudUseCaseImpl creditAntifraudUseCaseImpl = new CreditAntifraudUseCaseImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return creditAntifraudUseCaseImpl;
    }
}
