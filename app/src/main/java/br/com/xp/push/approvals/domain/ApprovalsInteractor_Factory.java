package br.com.xp.push.approvals.domain;

import br.com.xp.push.approvals.domain.ApprovalsContract;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsInteractor_Factory implements Factory<ApprovalsInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ApprovalsContract.IRepository> ColorUtils;
    private final Provider<FirebaseRemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsInteractor approvalsInteractorColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return approvalsInteractorColorUtils;
    }

    private ApprovalsInteractor_Factory(Provider<ApprovalsContract.IRepository> provider, Provider<FirebaseRemoteConfig> provider2) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
    }

    private ApprovalsInteractor ColorUtils() {
        int i = 2 % 2;
        ApprovalsInteractor approvalsInteractor = new ApprovalsInteractor(this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return approvalsInteractor;
    }

    public static ApprovalsInteractor_Factory IsEnabledMessage(Provider<ApprovalsContract.IRepository> provider, Provider<FirebaseRemoteConfig> provider2) {
        int i = 2 % 2;
        ApprovalsInteractor_Factory approvalsInteractor_Factory = new ApprovalsInteractor_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return approvalsInteractor_Factory;
        }
        throw null;
    }
}
