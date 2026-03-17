package br.com.xpinc.riskgenius.recommendation.di;

import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.SimulateRepository;
import br.com.xpinc.riskgenius.simulate.service.SimulateApi;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/recommendation/di/SimulateRecommendationModule;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;", "p0", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;)Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "Lretrofit2/Retrofit;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class SimulateRecommendationModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final ISimulateRepository ColorUtilsCompanion(SimulateApi p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SimulateRepository simulateRepository = new SimulateRepository(p0);
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simulateRepository;
    }

    @Provides
    public final SimulateApi IsEnabledMessage(Retrofit p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object objIsEnabledMessage = p0.IsEnabledMessage(SimulateApi.class);
        Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
        SimulateApi simulateApi = (SimulateApi) objIsEnabledMessage;
        int i4 = FlutterError + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return simulateApi;
    }
}
