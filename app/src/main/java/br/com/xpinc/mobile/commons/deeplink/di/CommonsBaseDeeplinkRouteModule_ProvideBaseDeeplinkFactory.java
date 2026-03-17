package br.com.xpinc.mobile.commons.deeplink.di;

import br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory implements Factory<BaseDeeplinkRouteModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CommonsBaseDeeplinkRouteModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BaseDeeplinkRouteModel baseDeeplinkRouteModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return baseDeeplinkRouteModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory(CommonsBaseDeeplinkRouteModule commonsBaseDeeplinkRouteModule) {
        this.IsEnabledMessageCompanion = commonsBaseDeeplinkRouteModule;
    }

    private BaseDeeplinkRouteModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
            throw null;
        }
        BaseDeeplinkRouteModel baseDeeplinkRouteModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        int i3 = ColorUtilsCompanion + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return baseDeeplinkRouteModelIsEnabledMessageCompanion;
    }

    public static CommonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory ColorUtilsCompanion(CommonsBaseDeeplinkRouteModule commonsBaseDeeplinkRouteModule) {
        int i = 2 % 2;
        CommonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory commonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory = new CommonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory(commonsBaseDeeplinkRouteModule);
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsBaseDeeplinkRouteModule_ProvideBaseDeeplinkFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BaseDeeplinkRouteModel IsEnabledMessageCompanion(CommonsBaseDeeplinkRouteModule commonsBaseDeeplinkRouteModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(commonsBaseDeeplinkRouteModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (BaseDeeplinkRouteModel) objIsEnabledMessage;
        }
        throw null;
    }
}
