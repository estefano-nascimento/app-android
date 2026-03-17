package br.com.xp.push.approvals.presentation;

import br.com.xp.push.approvals.data.service.ApprovalsService;
import br.com.xp.push.approvals.presentation.ApprovalsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ApprovalsModule_Companion_ProvideServiceFactory implements Factory<ApprovalsService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final ApprovalsModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ApprovalsService approvalsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return approvalsServiceIsEnabledMessageCompanion;
    }

    private ApprovalsService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.ColorUtilsCompanion, this.ColorUtils.get());
        }
        IsEnabledMessage(this.ColorUtilsCompanion, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ApprovalsService IsEnabledMessage(ApprovalsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsService approvalsService = (ApprovalsService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return approvalsService;
    }
}
