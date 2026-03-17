package br.com.xp.dynamic.data.model;

import br.com.xp.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012JB\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/data/model/BookVO;", "Lbr/com/xp/dynamic/domain/DynamicComparable;", "", "purchaseQuantity", "purchaseValue", "sellQuantity", "sellValue", "", FirebaseAnalytics.Param.INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "other", "", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xp/dynamic/data/model/BookVO;", "toString", "Ljava/lang/String;", "getPurchaseQuantity", "getPurchaseValue", "getSellQuantity", "getSellValue", "I", "getIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BookVO implements DynamicComparable {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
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

    @Override // br.com.xp.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            boolean z = false;
            if (!Intrinsics.areEqual(this, other)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "");
            BookVO bookVO = (BookVO) other;
            if (Intrinsics.areEqual(this.purchaseQuantity, bookVO.purchaseQuantity)) {
                int i3 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (!(!Intrinsics.areEqual(this.purchaseValue, bookVO.purchaseValue)) && Intrinsics.areEqual(this.sellQuantity, bookVO.sellQuantity) && Intrinsics.areEqual(this.sellValue, bookVO.sellValue) && this.index == bookVO.index) {
                    z = true;
                }
            }
            int i5 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            throw null;
        }
        Intrinsics.areEqual(this, other);
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        Class<?> cls = getClass();
        Class<?> cls2 = null;
        if (other != null) {
            int i3 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                other.getClass();
                throw null;
            }
            cls2 = other.getClass();
        }
        if (!Intrinsics.areEqual(cls, cls2)) {
            int i4 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        if (this.index == ((BookVO) other).index) {
            return true;
        }
        int i6 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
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
        int i3 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 89;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0) {
            i = this.index;
            int i5 = 15 / 0;
        } else {
            i = this.index;
        }
        int i6 = i4 + 49;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getSellValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sellValue;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSellQuantity() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.sellQuantity;
            int i4 = 44 / 0;
        } else {
            str = this.sellQuantity;
        }
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String getPurchaseValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.purchaseValue;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPurchaseQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.purchaseQuantity;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.index;
        if (i3 != 0) {
            int i5 = 0 / 0;
        }
        return i4;
    }

    public final BookVO copy(@JsonProperty("purchaseQuantity") String purchaseQuantity, @JsonProperty("purchaseValue") String purchaseValue, @JsonProperty("sellQuantity") String sellQuantity, @JsonProperty("sellValue") String sellValue, @JsonProperty(FirebaseAnalytics.Param.INDEX) int index) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(purchaseQuantity, "");
        Intrinsics.checkNotNullParameter(purchaseValue, "");
        Intrinsics.checkNotNullParameter(sellQuantity, "");
        Intrinsics.checkNotNullParameter(sellValue, "");
        BookVO bookVO = new BookVO(purchaseQuantity, purchaseValue, sellQuantity, sellValue, index);
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bookVO;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.index;
        int i6 = i2 + 19;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sellValue;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.sellQuantity;
        int i4 = i3 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.purchaseValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.purchaseQuantity;
            int i4 = 21 / 0;
        } else {
            str = this.purchaseQuantity;
        }
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ BookVO copy$default(BookVO bookVO, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 3;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            str = bookVO.purchaseQuantity;
        }
        String str5 = str;
        if ((i2 & 2) != 0) {
            str2 = bookVO.purchaseValue;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            int i6 = i5 + 53;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = bookVO.sellQuantity;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str8 = bookVO.sellValue;
                throw null;
            }
            str4 = bookVO.sellValue;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            int i9 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i = bookVO.index;
        }
        return bookVO.copy(str5, str6, str7, str9, i);
    }
}
