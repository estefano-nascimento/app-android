package br.com.xpinc.stock.management.position.table.data;

import android.content.res.Resources;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/data/StockTableRepositoryImpl;", "Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "ColorUtilsCompanion", "()Ljava/util/List;", "Landroid/content/res/Resources;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTableRepositoryImpl implements StockTableRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public StockTableRepositoryImpl(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = resources;
    }

    @Override // br.com.xpinc.stock.management.position.table.data.StockTableRepository
    public final List<ColumnHeader> ColorUtilsCompanion() {
        int i = 2 % 2;
        String string = this.ColorUtils.getString(StockPositionTypeColumnEnum.TOTAL_QUANTITY.getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtils.getString(StockPositionTypeColumnEnum.CURRENT_PRICE.getTitle());
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtils.getString(StockPositionTypeColumnEnum.TOTAL_AVERAGE_PRICE.getTitle());
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ColorUtils.getString(StockPositionTypeColumnEnum.TOTAL_POSITION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.ColorUtils.getString(StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ColorUtils.getString(StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS.getTitle());
        Intrinsics.checkNotNullExpressionValue(string6, "");
        String string7 = this.ColorUtils.getString(StockPositionTypeColumnEnum.OPENING_QUANTITY.getTitle());
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String string8 = this.ColorUtils.getString(StockPositionTypeColumnEnum.OPENING_AVERAGE.getTitle());
        Intrinsics.checkNotNullExpressionValue(string8, "");
        String string9 = this.ColorUtils.getString(StockPositionTypeColumnEnum.OPENING_POSITION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string9, "");
        String string10 = this.ColorUtils.getString(StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string10, "");
        String string11 = this.ColorUtils.getString(StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS.getTitle());
        Intrinsics.checkNotNullExpressionValue(string11, "");
        String string12 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY.getTitle());
        Intrinsics.checkNotNullExpressionValue(string12, "");
        String string13 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE.getTitle());
        Intrinsics.checkNotNullExpressionValue(string13, "");
        String string14 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_POSITION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string14, "");
        String string15 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_VARIATION.getTitle());
        Intrinsics.checkNotNullExpressionValue(string15, "");
        String string16 = this.ColorUtils.getString(StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS.getTitle());
        Intrinsics.checkNotNullExpressionValue(string16, "");
        String string17 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS.getTitle());
        Intrinsics.checkNotNullExpressionValue(string17, "");
        String string18 = this.ColorUtils.getString(StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS.getTitle());
        Intrinsics.checkNotNullExpressionValue(string18, "");
        List<ColumnHeader> listListOf = CollectionsKt.listOf((Object[]) new ColumnHeader[]{new ColumnHeader(string, StockPositionTypeColumnEnum.TOTAL_QUANTITY), new ColumnHeader(string2, StockPositionTypeColumnEnum.CURRENT_PRICE), new ColumnHeader(string3, StockPositionTypeColumnEnum.TOTAL_AVERAGE_PRICE), new ColumnHeader(string4, StockPositionTypeColumnEnum.TOTAL_POSITION), new ColumnHeader(string5, StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION), new ColumnHeader(string6, StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS), new ColumnHeader(string7, StockPositionTypeColumnEnum.OPENING_QUANTITY), new ColumnHeader(string8, StockPositionTypeColumnEnum.OPENING_AVERAGE), new ColumnHeader(string9, StockPositionTypeColumnEnum.OPENING_POSITION), new ColumnHeader(string10, StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION), new ColumnHeader(string11, StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS), new ColumnHeader(string12, StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY), new ColumnHeader(string13, StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE), new ColumnHeader(string14, StockPositionTypeColumnEnum.DAY_TRADE_POSITION), new ColumnHeader(string15, StockPositionTypeColumnEnum.DAY_TRADE_VARIATION), new ColumnHeader(string16, StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS), new ColumnHeader(string17, StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS), new ColumnHeader(string18, StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS)});
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }
}
