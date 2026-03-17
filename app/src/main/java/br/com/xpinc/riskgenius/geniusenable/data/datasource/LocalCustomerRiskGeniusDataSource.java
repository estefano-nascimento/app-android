package br.com.xpinc.riskgenius.geniusenable.data.datasource;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.reactivex.Maybe;
import java.util.Arrays;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u001b\u0010\n\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/LocalCustomerRiskGeniusDataSource;", "Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Maybe;", "", "FlutterError", "()Lio/reactivex/Maybe;", "", "(Z)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage", "", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalCustomerRiskGeniusDataSource implements CustomerRiskGeniusDataSource {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    @Inject
    public LocalCustomerRiskGeniusDataSource(ICache iCache, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessageCompanion = iCache;
        this.IsEnabledMessage = customerCache;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.LocalCustomerRiskGeniusDataSource$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String strIsEnabledMessage;
                int i = 2 % 2;
                int i2 = ColorUtils + 53;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    strIsEnabledMessage = LocalCustomerRiskGeniusDataSource.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    int i3 = 78 / 0;
                } else {
                    strIsEnabledMessage = LocalCustomerRiskGeniusDataSource.IsEnabledMessage(this.IsEnabledMessageCompanion);
                }
                int i4 = ColorUtils + 63;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return strIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.FlutterError.getValue();
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String IsEnabledMessageCompanion(LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(localCustomerRiskGeniusDataSource, "");
            Object[] objArr = new Object[1];
            objArr[1] = localCustomerRiskGeniusDataSource.IsEnabledMessage.ColorUtilsCompanion();
            str = String.format("cached_genius_enabled_%s", Arrays.copyOf(objArr, 0));
        } else {
            Intrinsics.checkNotNullParameter(localCustomerRiskGeniusDataSource, "");
            str = String.format("cached_genius_enabled_%s", Arrays.copyOf(new Object[]{localCustomerRiskGeniusDataSource.IsEnabledMessage.ColorUtilsCompanion()}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i3 = IsEnabledMessage + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource
    public final Maybe<Boolean> FlutterError() {
        int i = 2 % 2;
        Maybe<Boolean> maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.LocalCustomerRiskGeniusDataSource$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource = this.IsEnabledMessageCompanion;
                if (i4 == 0) {
                    return LocalCustomerRiskGeniusDataSource.ColorUtilsCompanion(localCustomerRiskGeniusDataSource);
                }
                LocalCustomerRiskGeniusDataSource.ColorUtilsCompanion(localCustomerRiskGeniusDataSource);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeFromCallable, "");
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return maybeFromCallable;
    }

    private static final Boolean FlutterError(LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(localCustomerRiskGeniusDataSource, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(localCustomerRiskGeniusDataSource, "");
        Boolean bool = (Boolean) localCustomerRiskGeniusDataSource.IsEnabledMessageCompanion.ColorUtils(localCustomerRiskGeniusDataSource.ColorUtilsCompanion());
        int i3 = ColorUtils + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return bool;
    }

    @Override // br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource
    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils(ColorUtilsCompanion(), Boolean.valueOf(p0));
        } else {
            this.IsEnabledMessageCompanion.ColorUtils(ColorUtilsCompanion(), Boolean.valueOf(p0));
            int i3 = 55 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/LocalCustomerRiskGeniusDataSource$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(localCustomerRiskGeniusDataSource);
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return boolFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessage(LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(localCustomerRiskGeniusDataSource);
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }
}
