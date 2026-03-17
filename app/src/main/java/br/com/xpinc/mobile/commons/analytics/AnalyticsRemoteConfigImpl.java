package br.com.xpinc.mobile.commons.analytics;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfigImpl;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsDataModel;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/AnalyticsDataModel;", "FlutterError", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsRemoteConfigImpl implements AnalyticsRemoteConfig {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    @Inject
    public AnalyticsRemoteConfigImpl(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.AnalyticsRemoteConfig
    public final AnalyticsDataModel ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            AnalyticsDataModel analyticsDataModel = (AnalyticsDataModel) new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build().adapter(AnalyticsDataModel.class).fromJson(this.IsEnabledMessageCompanion.getString(p0));
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return analyticsDataModel;
        } catch (Exception unused) {
            return null;
        }
    }
}
