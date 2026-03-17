package br.com.xp.push.approvals.presentation;

import android.content.Context;
import br.com.xp.push.approvals.data.service.ApprovalsService;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsModule_ProvideRepositoryFactory implements Factory<ApprovalsContract.IRepository> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<ApprovalsService> FlutterError;
    private final Provider<Moshi> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ApprovalsModule_ProvideRepositoryFactory(Provider<ApprovalsService> provider, Provider<Context> provider2, Provider<Moshi> provider3) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private ApprovalsContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    public static ApprovalsModule_ProvideRepositoryFactory IsEnabledMessageCompanion(Provider<ApprovalsService> provider, Provider<Context> provider2, Provider<Moshi> provider3) {
        int i = 2 % 2;
        ApprovalsModule_ProvideRepositoryFactory approvalsModule_ProvideRepositoryFactory = new ApprovalsModule_ProvideRepositoryFactory(provider, provider2, provider3);
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return approvalsModule_ProvideRepositoryFactory;
        }
        throw null;
    }

    private static ApprovalsContract.IRepository IsEnabledMessage(ApprovalsService approvalsService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(ApprovalsModule.ColorUtils(approvalsService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (ApprovalsContract.IRepository) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
