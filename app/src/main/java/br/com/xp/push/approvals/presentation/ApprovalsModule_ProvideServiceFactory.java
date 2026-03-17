package br.com.xp.push.approvals.presentation;

import br.com.xp.push.approvals.data.service.ApprovalsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsModule_ProvideServiceFactory implements Factory<ApprovalsService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsService approvalsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return approvalsServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ApprovalsModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ApprovalsService IsEnabledMessageCompanion() {
        ApprovalsService approvalsServiceColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            approvalsServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
            int i3 = 32 / 0;
        } else {
            approvalsServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return approvalsServiceColorUtilsCompanion;
        }
        throw null;
    }

    public static ApprovalsModule_ProvideServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ApprovalsModule_ProvideServiceFactory approvalsModule_ProvideServiceFactory = new ApprovalsModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return approvalsModule_ProvideServiceFactory;
    }

    private static ApprovalsService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(ApprovalsModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ApprovalsService) objIsEnabledMessage;
        }
        throw null;
    }
}
