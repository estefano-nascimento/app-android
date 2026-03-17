package br.com.xp.productoperations.redemption.presentation;

import android.content.Context;
import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvideRepositoryFactory implements Factory<RedemptionFlowContract.IRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> FlutterError;
    private final Provider<RedemptionFlowService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private RedemptionFlowModule_ProvideRepositoryFactory(Provider<RedemptionFlowService> provider, Provider<Context> provider2, Provider<Moshi> provider3) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
    }

    private RedemptionFlowContract.IRepository IsEnabledMessage() {
        RedemptionFlowContract.IRepository iRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iRepositoryIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
            int i3 = 98 / 0;
        } else {
            iRepositoryIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
        }
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    public static RedemptionFlowModule_ProvideRepositoryFactory ColorUtilsCompanion(Provider<RedemptionFlowService> provider, Provider<Context> provider2, Provider<Moshi> provider3) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvideRepositoryFactory redemptionFlowModule_ProvideRepositoryFactory = new RedemptionFlowModule_ProvideRepositoryFactory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return redemptionFlowModule_ProvideRepositoryFactory;
    }

    private static RedemptionFlowContract.IRepository IsEnabledMessage(RedemptionFlowService redemptionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IRepository iRepository = (RedemptionFlowContract.IRepository) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessage(redemptionFlowService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return iRepository;
    }
}
