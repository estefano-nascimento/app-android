package br.com.xpinc.riskgenius.availability.di;

import android.content.Context;
import android.content.res.Resources;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepositoryImpl;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSourceLocal;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSourceRemote;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/availability/di/RiskGeniusAvailabilityDependencyModule;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "p0", "p1", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;)Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "ColorUtils", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "Landroid/content/Context;", "ColorUtilsCompanion", "(Landroid/content/Context;)Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class RiskGeniusAvailabilityDependencyModule {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Provides
    public final RiskGeniusRemoteConfigRepository IsEnabledMessageCompanion(RiskGeniusRemoteConfigDataSource p0, RiskGeniusRemoteConfigDataSource p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RiskGeniusRemoteConfigRepositoryImpl riskGeniusRemoteConfigRepositoryImpl = new RiskGeniusRemoteConfigRepositoryImpl(p0, p1);
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigRepositoryImpl;
    }

    @Provides
    public final RiskGeniusRemoteConfigDataSource ColorUtils(FirebaseRemoteConfig p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build().adapter(RiskGeniusRemoteConfigContentVO.class);
        Intrinsics.checkNotNull(jsonAdapterAdapter);
        RiskGeniusRemoteConfigDataSourceRemote riskGeniusRemoteConfigDataSourceRemote = new RiskGeniusRemoteConfigDataSourceRemote(jsonAdapterAdapter, p0);
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigDataSourceRemote;
    }

    @Provides
    public final RiskGeniusRemoteConfigDataSource ColorUtilsCompanion(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Resources resources = p0.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        RiskGeniusRemoteConfigDataSourceLocal riskGeniusRemoteConfigDataSourceLocal = new RiskGeniusRemoteConfigDataSourceLocal(resources);
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigDataSourceLocal;
    }
}
