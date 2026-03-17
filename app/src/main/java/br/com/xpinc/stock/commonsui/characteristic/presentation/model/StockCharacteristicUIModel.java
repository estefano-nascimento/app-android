package br.com.xpinc.stock.commonsui.characteristic.presentation.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "", "", "title", "info", "", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getInfo", "Ljava/lang/Integer;", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockCharacteristicUIModel {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Integer color;
    private final String info;
    private final String title;

    public StockCharacteristicUIModel(String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.info = str2;
        this.color = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockCharacteristicUIModel(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 25;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num = null;
        }
        this(str, str2, num);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.info;
        Integer num = this.color;
        StringBuilder sb = new StringBuilder("StockCharacteristicUIModel(title=");
        sb.append(str);
        sb.append(", info=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.title.hashCode();
            this.info.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.info.hashCode();
        Integer num = this.color;
        if (num == null) {
            int i3 = ColorUtils + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.info;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.color;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockCharacteristicUIModel)) {
            return false;
        }
        StockCharacteristicUIModel stockCharacteristicUIModel = (StockCharacteristicUIModel) other;
        if (!Intrinsics.areEqual(this.title, stockCharacteristicUIModel.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.info, stockCharacteristicUIModel.info)) {
            if (!Intrinsics.areEqual(this.color, stockCharacteristicUIModel.color)) {
                return false;
            }
            int i4 = ColorUtilsCompanion + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = ColorUtilsCompanion + 123;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockCharacteristicUIModel copy(String title, String info, Integer color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(info, "");
        StockCharacteristicUIModel stockCharacteristicUIModel = new StockCharacteristicUIModel(title, info, color);
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockCharacteristicUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.color;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.info;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockCharacteristicUIModel copy$default(StockCharacteristicUIModel stockCharacteristicUIModel, String str, String str2, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 95;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = stockCharacteristicUIModel.title;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = stockCharacteristicUIModel.info;
        }
        if ((i & 4) != 0) {
            num = stockCharacteristicUIModel.color;
        }
        return stockCharacteristicUIModel.copy(str, str2, num);
    }
}
