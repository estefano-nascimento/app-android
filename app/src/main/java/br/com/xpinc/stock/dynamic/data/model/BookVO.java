package br.com.xpinc.stock.dynamic.data.model;

import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012JB\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/BookVO;", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComparable;", "", "purchaseQuantity", "purchaseValue", "sellQuantity", "sellValue", "", FirebaseAnalytics.Param.INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "other", "", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/stock/dynamic/data/model/BookVO;", "toString", "Ljava/lang/String;", "getPurchaseQuantity", "getPurchaseValue", "getSellQuantity", "getSellValue", "I", "getIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BookVO implements DynamicComparable {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int index;
    private final String purchaseQuantity;
    private final String purchaseValue;
    private final String sellQuantity;
    private final String sellValue;

    @JsonCreator
    public BookVO(@JsonProperty("purchaseQuantity") String str, @JsonProperty("purchaseValue") String str2, @JsonProperty("sellQuantity") String str3, @JsonProperty("sellValue") String str4, @JsonProperty(FirebaseAnalytics.Param.INDEX) int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.purchaseQuantity = str;
        this.purchaseValue = str2;
        this.sellQuantity = str3;
        this.sellValue = str4;
        this.index = i;
    }

    @Override // br.com.xpinc.stock.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(this, other);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this, other)) {
            int i3 = ColorUtils + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        BookVO bookVO = (BookVO) other;
        if (!Intrinsics.areEqual(this.purchaseQuantity, bookVO.purchaseQuantity) || (!Intrinsics.areEqual(this.purchaseValue, bookVO.purchaseValue))) {
            return false;
        }
        int i5 = ColorUtils + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (!Intrinsics.areEqual(this.sellQuantity, bookVO.sellQuantity) || !Intrinsics.areEqual(this.sellValue, bookVO.sellValue)) {
            return false;
        }
        int i7 = IsEnabledMessageCompanion + 125;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            if (this.index != bookVO.index) {
                return false;
            }
        } else if (this.index != bookVO.index) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        Class<?> cls = getClass();
        Class<?> cls2 = null;
        if (other != null) {
            int i3 = IsEnabledMessageCompanion + 61;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                other.getClass();
                throw null;
            }
            cls2 = other.getClass();
        }
        if (!Intrinsics.areEqual(cls, cls2)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (this.index == ((BookVO) other).index) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        return i4 % 2 == 0;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.purchaseQuantity;
        String str2 = this.purchaseValue;
        String str3 = this.sellQuantity;
        String str4 = this.sellValue;
        int i2 = this.index;
        StringBuilder sb = new StringBuilder("BookVO(purchaseQuantity=");
        sb.append(str);
        sb.append(", purchaseValue=");
        sb.append(str2);
        sb.append(", sellQuantity=");
        sb.append(str3);
        sb.append(", sellValue=");
        sb.append(str4);
        sb.append(", index=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.index;
        int i6 = i3 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSellValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.sellValue;
            int i4 = 20 / 0;
        } else {
            str = this.sellValue;
        }
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSellQuantity() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.sellQuantity;
            int i4 = 36 / 0;
        } else {
            str = this.sellQuantity;
        }
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getPurchaseValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.purchaseValue;
            int i4 = 11 / 0;
        } else {
            str = this.purchaseValue;
        }
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String getPurchaseQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.purchaseQuantity;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.index;
        int i6 = i3 + 95;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final BookVO copy(@JsonProperty("purchaseQuantity") String purchaseQuantity, @JsonProperty("purchaseValue") String purchaseValue, @JsonProperty("sellQuantity") String sellQuantity, @JsonProperty("sellValue") String sellValue, @JsonProperty(FirebaseAnalytics.Param.INDEX) int index) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(purchaseQuantity, "");
        Intrinsics.checkNotNullParameter(purchaseValue, "");
        Intrinsics.checkNotNullParameter(sellQuantity, "");
        Intrinsics.checkNotNullParameter(sellValue, "");
        BookVO bookVO = new BookVO(purchaseQuantity, purchaseValue, sellQuantity, sellValue, index);
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bookVO;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.index;
        int i6 = i2 + 47;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sellValue;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sellQuantity;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.purchaseValue;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.purchaseQuantity;
        }
        throw null;
    }

    public static /* synthetic */ BookVO copy$default(BookVO bookVO, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        String str5;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            String str6 = bookVO.purchaseQuantity;
            int i7 = i4 + 91;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str5 = str6;
        } else {
            str5 = str;
        }
        if ((i2 & 2) != 0) {
            int i9 = ColorUtils + 103;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            str2 = bookVO.purchaseValue;
            if (i10 != 0) {
                int i11 = 22 / 0;
            }
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            str3 = bookVO.sellQuantity;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            str4 = bookVO.sellValue;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            i = bookVO.index;
        }
        return bookVO.copy(str5, str7, str8, str9, i);
    }
}
