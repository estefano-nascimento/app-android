package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/OrderVO;", "", "", "summaryTitle", "", "Lbr/com/xp/dynamic/data/model/SimpleHorizontalItemVO;", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/OrderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSummaryTitle", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final List<SimpleHorizontalItemVO> additionalData;
    private final String summaryTitle;

    @JsonCreator
    public OrderVO(@JsonProperty("summaryTitle") String str, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<SimpleHorizontalItemVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.summaryTitle = str;
        this.additionalData = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.summaryTitle;
        List<SimpleHorizontalItemVO> list = this.additionalData;
        StringBuilder sb = new StringBuilder("OrderVO(summaryTitle=");
        sb.append(str);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.summaryTitle.hashCode() * 31) + this.additionalData.hashCode();
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSummaryTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.summaryTitle;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SimpleHorizontalItemVO> getAdditionalData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<SimpleHorizontalItemVO> list = this.additionalData;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof OrderVO)) {
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        OrderVO orderVO = (OrderVO) other;
        if (!Intrinsics.areEqual(this.summaryTitle, orderVO.summaryTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.additionalData, orderVO.additionalData)) {
            int i5 = IsEnabledMessageCompanion + 73;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = IsEnabledMessageCompanion + 15;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final OrderVO copy(@JsonProperty("summaryTitle") String summaryTitle, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<SimpleHorizontalItemVO> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(summaryTitle, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        OrderVO orderVO = new OrderVO(summaryTitle, additionalData);
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return orderVO;
    }

    public final List<SimpleHorizontalItemVO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<SimpleHorizontalItemVO> list = this.additionalData;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.summaryTitle;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderVO copy$default(OrderVO orderVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = orderVO.summaryTitle;
        }
        if ((i & 2) != 0) {
            list = orderVO.additionalData;
        }
        OrderVO orderVOCopy = orderVO.copy(str, list);
        int i5 = IsEnabledMessageCompanion + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return orderVOCopy;
    }
}
