package br.com.xpinc.stock.trading.warranty.domain;

import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepository;
import br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractorImpl;", "Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "p0", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;Ljava/lang/String;)V", "", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(D)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(D)Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "()Ljava/lang/String;", "Messages_gKt", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;", "FlutterError", "Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "D", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingWarrantyInteractorImpl implements StockTradingWarrantyInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTradingWarrantyRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private double ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Quote FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Warranty IsEnabledMessage;

    @Inject
    public StockTradingWarrantyInteractorImpl(Warranty warranty, StockTradingWarrantyRepository stockTradingWarrantyRepository, String str) {
        Intrinsics.checkNotNullParameter(warranty, "");
        Intrinsics.checkNotNullParameter(stockTradingWarrantyRepository, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = warranty;
        this.IsEnabledMessageCompanion = stockTradingWarrantyRepository;
        this.ColorUtilsCompanion = str;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 27;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSource;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor
    public final Single<Warranty> ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        this.ColorUtils = p0;
        Single<StockTradingWarrantyInfosResponse> singleColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = StockTradingWarrantyInteractorImpl.FlutterError(this.IsEnabledMessageCompanion, (StockTradingWarrantyInfosResponse) obj);
                int i5 = ColorUtils + 113;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockTradingWarrantyInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 99;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource IsEnabledMessage(StockTradingWarrantyInteractorImpl stockTradingWarrantyInteractorImpl, StockTradingWarrantyInfosResponse stockTradingWarrantyInfosResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingWarrantyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(stockTradingWarrantyInfosResponse, "");
        stockTradingWarrantyInteractorImpl.WakelockPlusApiCompanion = stockTradingWarrantyInfosResponse.getStress();
        Warranty warranty = stockTradingWarrantyInteractorImpl.IsEnabledMessage;
        warranty.setValueLimit(KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(stockTradingWarrantyInfosResponse.getWarrantiesAvailable())));
        warranty.setValueRequired(stockTradingWarrantyInteractorImpl.IsEnabledMessageCompanion());
        Single singleJust = Single.just(stockTradingWarrantyInteractorImpl.IsEnabledMessage);
        int i4 = ToggleMessage + 81;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    @Override // br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor
    public final Warranty IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Warranty warranty = this.IsEnabledMessage;
        this.ColorUtils = p0;
        warranty.setValueRequired(IsEnabledMessageCompanion());
        int i4 = ToggleMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return warranty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor
    public final Warranty ColorUtils(Quote p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            this.IsEnabledMessage.setValueRequired(IsEnabledMessageCompanion());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        Warranty warranty = this.IsEnabledMessage;
        warranty.setValueRequired(IsEnabledMessageCompanion());
        int i3 = ToggleMessage + 57;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return warranty;
        }
        obj.hashCode();
        throw null;
    }

    private final String IsEnabledMessageCompanion() {
        Double multiplier;
        Double previousClosing;
        Double value;
        Double currencyIndex;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Quote quote = this.FlutterError;
        if (quote == null || (multiplier = quote.getMultiplier()) == null) {
            return Global.HYPHEN;
        }
        double dDoubleValue = multiplier.doubleValue();
        Quote quote2 = this.FlutterError;
        if (quote2 == null || (previousClosing = quote2.getPreviousClosing()) == null) {
            return Global.HYPHEN;
        }
        int i3 = ToggleMessage + 65;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            previousClosing.doubleValue();
            obj.hashCode();
            throw null;
        }
        double dDoubleValue2 = previousClosing.doubleValue();
        Quote quote3 = this.FlutterError;
        if (quote3 == null) {
            return Global.HYPHEN;
        }
        int i4 = ToggleMessageCompanion + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            value = quote3.getValue();
            int i5 = 39 / 0;
            if (value == null) {
                return Global.HYPHEN;
            }
        } else {
            value = quote3.getValue();
            if (value == null) {
                return Global.HYPHEN;
            }
        }
        double dDoubleValue3 = value.doubleValue();
        Quote quote4 = this.FlutterError;
        double dDoubleValue4 = (quote4 == null || (currencyIndex = quote4.getCurrencyIndex()) == null) ? 1.0d : currencyIndex.doubleValue();
        if (dDoubleValue3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i6 = ToggleMessage + 31;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 14 / 0;
            }
            dDoubleValue2 = dDoubleValue3;
        }
        double d = this.ColorUtils * dDoubleValue2 * dDoubleValue * this.WakelockPlusApiCompanion * dDoubleValue4;
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return Global.HYPHEN;
        }
        int i8 = ToggleMessage + 99;
        ToggleMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(d));
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleSource FlutterError(StockTradingWarrantyInteractorImpl stockTradingWarrantyInteractorImpl, StockTradingWarrantyInfosResponse stockTradingWarrantyInfosResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(stockTradingWarrantyInteractorImpl, stockTradingWarrantyInfosResponse);
        }
        IsEnabledMessage(stockTradingWarrantyInteractorImpl, stockTradingWarrantyInfosResponse);
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ToggleMessageCompanion + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }
}
