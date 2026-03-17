package br.com.xpinc.riskgenius.geniusenable.data;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepositoryImpl;", "Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "p1", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;)V", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtils", "Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "FlutterError", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusEnabledRepositoryImpl implements RiskGeniusEnabledRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerRiskGeniusDataSource FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfig ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerRiskGeniusDataSource ColorUtilsCompanion;

    @Inject
    public RiskGeniusEnabledRepositoryImpl(RemoteConfig remoteConfig, CustomerRiskGeniusDataSource customerRiskGeniusDataSource, CustomerRiskGeniusDataSource customerRiskGeniusDataSource2) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(customerRiskGeniusDataSource, "");
        Intrinsics.checkNotNullParameter(customerRiskGeniusDataSource2, "");
        this.ColorUtils = remoteConfig;
        this.FlutterError = customerRiskGeniusDataSource;
        this.ColorUtilsCompanion = customerRiskGeniusDataSource2;
    }

    private static final Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    @Override // br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository
    public final Single<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        Maybe<Boolean> maybeSwitchIfEmpty = this.ColorUtilsCompanion.FlutterError().switchIfEmpty(this.FlutterError.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = RiskGeniusEnabledRepositoryImpl.ColorUtils(this.ColorUtils, (Boolean) obj);
                int i5 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolColorUtils;
                }
                throw null;
            }
        };
        Single<Boolean> single = maybeSwitchIfEmpty.map(new Function() { // from class: br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return RiskGeniusEnabledRepositoryImpl.ColorUtilsCompanion(function12, obj);
                }
                RiskGeniusEnabledRepositoryImpl.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toSingle();
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static final Boolean ColorUtilsCompanion(RiskGeniusEnabledRepositoryImpl riskGeniusEnabledRepositoryImpl, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(riskGeniusEnabledRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(bool, "");
            riskGeniusEnabledRepositoryImpl.ColorUtilsCompanion.FlutterError(bool.booleanValue());
            return bool;
        }
        Intrinsics.checkNotNullParameter(riskGeniusEnabledRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(bool, "");
        riskGeniusEnabledRepositoryImpl.ColorUtilsCompanion.FlutterError(bool.booleanValue());
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Boolean ColorUtils(RiskGeniusEnabledRepositoryImpl riskGeniusEnabledRepositoryImpl, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(riskGeniusEnabledRepositoryImpl, bool);
        int i4 = FlutterError + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return boolColorUtilsCompanion;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
