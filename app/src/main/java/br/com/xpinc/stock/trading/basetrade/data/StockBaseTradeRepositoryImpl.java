package br.com.xpinc.stock.trading.basetrade.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "Landroid/content/SharedPreferences;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "IsEnabledMessage", "()Z", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeRepositoryImpl implements StockBaseTradeRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    @Inject
    public StockBaseTradeRepositoryImpl(SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = sharedPreferences;
        this.ColorUtils = customerCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    @Override // br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            android.content.SharedPreferences r1 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L25
            int r3 = br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl.ColorUtilsCompanion
            int r3 = r3 + 109
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl.ColorUtils = r4
            int r3 = r3 % r0
            java.lang.String r0 = r2.getAccount()
            if (r0 != 0) goto L2a
        L25:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "market_trading_onboarding_visible_"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 1
            boolean r0 = r1.getBoolean(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl.IsEnabledMessage():boolean");
    }

    @Override // br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepository
    public final void ColorUtils() {
        Object account;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = this.IsEnabledMessage.edit();
        Customer customerColorUtils = this.ColorUtils.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = 0;
            int i4 = ColorUtils + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        StringBuilder sb = new StringBuilder("market_trading_onboarding_visible_");
        sb.append(account);
        editorEdit.putBoolean(sb.toString(), false).apply();
    }
}
