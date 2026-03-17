package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Ljava/util/Date;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Date;)V", "Lio/reactivex/Single;", "", "IsEnabledMessage", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "FlutterError", "Ljava/util/Date;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingTermRepositoryImpl implements StockTurboTradingTermRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Date FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IFirestore ColorUtils;

    @Inject
    public StockTurboTradingTermRepositoryImpl(IFirestore iFirestore, CustomerCache customerCache, Date date) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(date, "");
        this.ColorUtils = iFirestore;
        this.IsEnabledMessageCompanion = customerCache;
        this.FlutterError = date;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Boolean ColorUtils(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        Boolean boolValueOf = Boolean.valueOf(documentSnapshot.exists());
        int i4 = ColorUtils + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return boolValueOf;
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<java.lang.Boolean> IsEnabledMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl.ColorUtilsCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L37
            br.com.xpinc.mobile.commons.firestore.IFirestore r1 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L27
            int r3 = br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl.ColorUtilsCompanion
            int r3 = r3 + 47
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl.ColorUtils = r4
            int r3 = r3 % r0
            java.lang.String r0 = r2.getAccount()
            if (r0 != 0) goto L29
        L27:
            java.lang.String r0 = ""
        L29:
            br.com.xpinc.stock.trading.newturbotrade.terms.domain.model.Term r2 = new br.com.xpinc.stock.trading.newturbotrade.terms.domain.model.Term
            java.util.Date r3 = r5.FlutterError
            r2.<init>(r3)
            java.lang.String r3 = "xpQuickOfferTerm/"
            io.reactivex.Single r0 = r1.FlutterError(r3, r0, r2)
            return r0
        L37:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r0 = r5.IsEnabledMessageCompanion
            r0.ColorUtils()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl.IsEnabledMessage():io.reactivex.Single");
    }

    static {
        int i = ToggleMessage + 3;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        int i5 = ColorUtilsCompanion + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return boolFlutterError;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(documentSnapshot);
        }
        ColorUtils(documentSnapshot);
        throw null;
    }
}
