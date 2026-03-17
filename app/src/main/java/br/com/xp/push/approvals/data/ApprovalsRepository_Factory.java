package br.com.xp.push.approvals.data;

import br.com.xp.push.approvals.data.service.ApprovalsService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ApprovalsRepository_Factory implements Factory<ApprovalsRepository> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ApprovalsService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsRepository approvalsRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return approvalsRepositoryColorUtilsCompanion;
    }

    private ApprovalsRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        ApprovalsRepository approvalsRepository = new ApprovalsRepository(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return approvalsRepository;
    }
}
