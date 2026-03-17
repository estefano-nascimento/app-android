package br.com.xpinc.riskgenius.remoteconfig.datasource;

import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.JsonAdapter;
import io.reactivex.Maybe;
import java.io.IOException;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSourceRemote;", "Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "<init>", "(Lcom/squareup/moshi/JsonAdapter;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "Lio/reactivex/Maybe;", "ColorUtils", "()Lio/reactivex/Maybe;", "Lcom/squareup/moshi/JsonAdapter;", "FlutterError", "IsEnabledMessageCompanion", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusRemoteConfigDataSourceRemote implements RiskGeniusRemoteConfigDataSource {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final JsonAdapter<RiskGeniusRemoteConfigContentVO> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    public RiskGeniusRemoteConfigDataSourceRemote(JsonAdapter<RiskGeniusRemoteConfigContentVO> jsonAdapter, FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(jsonAdapter, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.FlutterError = jsonAdapter;
        this.IsEnabledMessage = firebaseRemoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSourceRemote$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource
    public final Maybe<RiskGeniusRemoteConfigContentVO> ColorUtils() {
        int i = 2 % 2;
        Maybe<RiskGeniusRemoteConfigContentVO> maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSourceRemote$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RiskGeniusRemoteConfigDataSourceRemote.IsEnabledMessageCompanion(this.FlutterError);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVOIsEnabledMessageCompanion = RiskGeniusRemoteConfigDataSourceRemote.IsEnabledMessageCompanion(this.FlutterError);
                int i4 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return riskGeniusRemoteConfigContentVOIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeFromCallable, "");
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return maybeFromCallable;
    }

    private static final RiskGeniusRemoteConfigContentVO FlutterError(RiskGeniusRemoteConfigDataSourceRemote riskGeniusRemoteConfigDataSourceRemote) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigDataSourceRemote, "");
        RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVOFromJson = riskGeniusRemoteConfigDataSourceRemote.FlutterError.fromJson(riskGeniusRemoteConfigDataSourceRemote.IsEnabledMessage.getString("genius_properties"));
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return riskGeniusRemoteConfigContentVOFromJson;
        }
        throw null;
    }

    static {
        int i = WakelockPlusApi + 113;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RiskGeniusRemoteConfigContentVO IsEnabledMessageCompanion(RiskGeniusRemoteConfigDataSourceRemote riskGeniusRemoteConfigDataSourceRemote) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVOFlutterError = FlutterError(riskGeniusRemoteConfigDataSourceRemote);
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusRemoteConfigContentVOFlutterError;
    }
}
