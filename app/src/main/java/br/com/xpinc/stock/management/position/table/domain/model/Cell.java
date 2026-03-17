package br.com.xpinc.stock.management.position.table.domain.model;

import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;", "", "", "value", "", "colorText", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "typeColumnEnum", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getColorText", "()Ljava/lang/Integer;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "getTypeColumnEnum", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Cell {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Integer colorText;
    private final StockPositionTypeColumnEnum typeColumnEnum;
    private final String value;

    public Cell(String str, Integer num, StockPositionTypeColumnEnum stockPositionTypeColumnEnum) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockPositionTypeColumnEnum, "");
        this.value = str;
        this.colorText = num;
        this.typeColumnEnum = stockPositionTypeColumnEnum;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Cell(String str, Integer num, StockPositionTypeColumnEnum stockPositionTypeColumnEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 9 / 0;
            }
            int i4 = 2 % 2;
            num = null;
        }
        this(str, num, stockPositionTypeColumnEnum);
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final StockPositionTypeColumnEnum getTypeColumnEnum() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = this.typeColumnEnum;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionTypeColumnEnum;
    }

    public final Integer getColorText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.colorText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
