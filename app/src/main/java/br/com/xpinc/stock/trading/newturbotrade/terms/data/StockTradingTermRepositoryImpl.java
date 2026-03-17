package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Ljava/util/Date;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Date;)V", "Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Ljava/util/Date;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermRepositoryImpl implements StockTradingTermRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IFirestore FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Date ColorUtilsCompanion;

    @Inject
    public StockTradingTermRepositoryImpl(IFirestore iFirestore, CustomerCache customerCache, Date date) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(date, "");
        this.FlutterError = iFirestore;
        this.ColorUtils = customerCache;
        this.ColorUtilsCompanion = date;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        Boolean boolValueOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            boolValueOf = Boolean.valueOf(documentSnapshot.exists());
            int i3 = 70 / 0;
        } else {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            boolValueOf = Boolean.valueOf(documentSnapshot.exists());
        }
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepository
    public final Single<Boolean> IsEnabledMessageCompanion() {
        String account;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils();
            throw null;
        }
        IFirestore iFirestore = this.FlutterError;
        Customer customerColorUtils = this.ColorUtils.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = "";
        }
        StringBuilder sb = new StringBuilder("xpQuickOfferTerm/");
        sb.append(account);
        Single<DocumentSnapshot> singleColorUtils = iFirestore.ColorUtils(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Boolean boolFlutterError = StockTradingTermRepositoryImpl.FlutterError((DocumentSnapshot) obj);
                int i6 = ColorUtils + 113;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return boolFlutterError;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Boolean boolIsEnabledMessageCompanion;
                int i3 = 2 % 2;
                int i4 = FlutterError + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    boolIsEnabledMessageCompanion = StockTradingTermRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                    int i5 = 10 / 0;
                } else {
                    boolIsEnabledMessageCompanion = StockTradingTermRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                }
                int i6 = ColorUtils + 77;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return boolIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i3 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return map;
        }
        throw null;
    }

    static {
        int i = ToggleMessageCompanion + 35;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtils;
    }

    public static /* synthetic */ Boolean FlutterError(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(documentSnapshot);
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return boolIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
