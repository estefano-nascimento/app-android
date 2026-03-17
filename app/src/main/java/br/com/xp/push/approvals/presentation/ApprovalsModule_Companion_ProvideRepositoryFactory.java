package br.com.xp.push.approvals.presentation;

import android.content.Context;
import br.com.xp.push.approvals.data.service.ApprovalsService;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.approvals.presentation.ApprovalsModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ApprovalsModule_Companion_ProvideRepositoryFactory implements Factory<ApprovalsContract.IRepository> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final ApprovalsModule.Companion FlutterError;
    private final Provider<ApprovalsService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ApprovalsContract.IRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        }
        int i3 = 35 / 0;
        return FlutterError(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
    }

    private static ApprovalsContract.IRepository FlutterError(ApprovalsModule.Companion companion, ApprovalsService approvalsService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsContract.IRepository iRepository = (ApprovalsContract.IRepository) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(approvalsService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepository;
        }
        throw null;
    }
}
