package br.com.xpinc.stock.management.position.positiontab.data;

import android.content.SharedPreferences;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u0018J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\f\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepositoryImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "Landroid/content/SharedPreferences;", "p1", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Landroid/content/SharedPreferences;)V", "", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "", "FlutterError", "(Ljava/lang/String;)Z", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Landroid/content/SharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionRepositoryImpl implements StockPositionRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    @Inject
    public StockPositionRepositoryImpl(ExchangeQuoteDataSource exchangeQuoteDataSource, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessage = exchangeQuoteDataSource;
        this.ColorUtilsCompanion = sharedPreferences;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final String ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.getString(p0, null);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.getString(p0, null);
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final boolean FlutterError(String p0) {
        SharedPreferences sharedPreferences;
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            sharedPreferences = this.ColorUtilsCompanion;
            z = true;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            sharedPreferences = this.ColorUtilsCompanion;
            z = false;
        }
        boolean z2 = sharedPreferences.getBoolean(p0, z);
        int i3 = ColorUtils + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return z2;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.edit().putBoolean(p0, true).apply();
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final Observable<StockExchangeConnectionStateResult> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.WakelockPlusApiCompanion();
        }
        this.IsEnabledMessage.WakelockPlusApiCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final List<StockPositionTypeColumnEnum> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listListOf = CollectionsKt.listOf((Object[]) new StockPositionTypeColumnEnum[]{StockPositionTypeColumnEnum.TOTAL_QUANTITY, StockPositionTypeColumnEnum.CURRENT_PRICE, StockPositionTypeColumnEnum.TOTAL_AVERAGE_PRICE, StockPositionTypeColumnEnum.TOTAL_POSITION, StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION, StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS, StockPositionTypeColumnEnum.OPENING_QUANTITY, StockPositionTypeColumnEnum.OPENING_AVERAGE, StockPositionTypeColumnEnum.OPENING_POSITION, StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION, StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS, StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY, StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE, StockPositionTypeColumnEnum.DAY_TRADE_POSITION, StockPositionTypeColumnEnum.DAY_TRADE_VARIATION, StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS, StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS, StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS});
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final List<StockPositionTypeColumnEnum> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listListOf = CollectionsKt.listOf((Object[]) new StockPositionTypeColumnEnum[]{StockPositionTypeColumnEnum.CURRENT_PRICE, StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY, StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE, StockPositionTypeColumnEnum.DAY_TRADE_POSITION, StockPositionTypeColumnEnum.DAY_TRADE_VARIATION, StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS, StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS, StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS});
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository
    public final List<StockPositionTypeColumnEnum> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listListOf = CollectionsKt.listOf((Object[]) new StockPositionTypeColumnEnum[]{StockPositionTypeColumnEnum.CURRENT_PRICE, StockPositionTypeColumnEnum.OPENING_QUANTITY, StockPositionTypeColumnEnum.OPENING_AVERAGE, StockPositionTypeColumnEnum.OPENING_POSITION, StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION, StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS});
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }
}
