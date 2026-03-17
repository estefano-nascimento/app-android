package br.com.xpinc.mobile.commons.deeplink.di;

import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/di/CommonsBaseDeeplinkRouteModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkRouteModel;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkRouteModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsBaseDeeplinkRouteModule {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @IntoSet
    public final BaseDeeplinkRouteModel ColorUtilsCompanion() {
        int i = 2 % 2;
        BaseDeeplinkRouteModel baseDeeplinkRouteModel = new BaseDeeplinkRouteModel("", false, 2, null);
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 24 / 0;
        }
        return baseDeeplinkRouteModel;
    }
}
