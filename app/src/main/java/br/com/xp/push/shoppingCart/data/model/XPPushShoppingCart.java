package br.com.xp.push.shoppingCart.data.model;

import br.com.xp.notificationcenter.domain.model.XPPushDynamicType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "", "", "Lbr/com/xp/notificationcenter/domain/model/XPPushDynamicType;", "steps", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "sign", "<init>", "(Ljava/util/List;Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "copy", "(Ljava/util/List;Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;)Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getSteps", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "getSign"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPPushShoppingCart {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPPushSignContent sign;
    private final List<XPPushDynamicType> steps;

    @JsonCreator
    public XPPushShoppingCart(@JsonProperty("steps") List<XPPushDynamicType> list, @JsonProperty("sign") XPPushSignContent xPPushSignContent) {
        this.steps = list;
        this.sign = xPPushSignContent;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPPushShoppingCart(List list, XPPushSignContent xPPushSignContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            list = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils;
            int i6 = i5 + 33;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 51;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            xPPushSignContent = null;
        }
        this(list, xPPushSignContent);
    }

    public final String toString() {
        int i = 2 % 2;
        List<XPPushDynamicType> list = this.steps;
        XPPushSignContent xPPushSignContent = this.sign;
        StringBuilder sb = new StringBuilder("XPPushShoppingCart(steps=");
        sb.append(list);
        sb.append(", sign=");
        sb.append(xPPushSignContent);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        List<XPPushDynamicType> list;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int iHashCode2 = 0;
        if (i2 % 2 != 0) {
            list = this.steps;
            iHashCode = 1;
            if (list != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = list.hashCode();
            }
        } else {
            list = this.steps;
            if (list == null) {
                iHashCode = 0;
            } else {
                iHashCode = iHashCode2;
                iHashCode2 = list.hashCode();
            }
        }
        XPPushSignContent xPPushSignContent = this.sign;
        if (xPPushSignContent != null) {
            int i3 = ColorUtils + 97;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = xPPushSignContent.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final List<XPPushDynamicType> getSteps() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<XPPushDynamicType> list = this.steps;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final XPPushSignContent getSign() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        XPPushSignContent xPPushSignContent = this.sign;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xPPushSignContent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 121;
        br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r7 = (br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.steps, r7.steps) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.sign, r7.sign) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 119;
        br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.ColorUtils = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.ColorUtils
            int r2 = r1 + 35
            int r3 = r2 % 128
            br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 48
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 119
            int r7 = r3 % 128
            br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.ColorUtils = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart
            if (r2 != 0) goto L2c
            int r1 = r1 + 121
            int r7 = r1 % 128
            br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.IsEnabledMessageCompanion = r7
            int r1 = r1 % r0
            return r5
        L2c:
            br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart r7 = (br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart) r7
            java.util.List<br.com.xp.notificationcenter.domain.model.XPPushDynamicType> r0 = r6.steps
            java.util.List<br.com.xp.notificationcenter.domain.model.XPPushDynamicType> r1 = r7.steps
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L39
            return r5
        L39:
            br.com.xp.push.shoppingCart.data.model.XPPushSignContent r0 = r6.sign
            br.com.xp.push.shoppingCart.data.model.XPPushSignContent r7 = r7.sign
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L44
            return r5
        L44:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart.equals(java.lang.Object):boolean");
    }

    public final XPPushShoppingCart copy(@JsonProperty("steps") List<XPPushDynamicType> steps, @JsonProperty("sign") XPPushSignContent sign) {
        int i = 2 % 2;
        XPPushShoppingCart xPPushShoppingCart = new XPPushShoppingCart(steps, sign);
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return xPPushShoppingCart;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPPushSignContent component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPPushSignContent xPPushSignContent = this.sign;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return xPPushSignContent;
    }

    public final List<XPPushDynamicType> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<XPPushDynamicType> list = this.steps;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPPushShoppingCart copy$default(XPPushShoppingCart xPPushShoppingCart, List list, XPPushSignContent xPPushSignContent, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 17;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            list = xPPushShoppingCart.steps;
        }
        if ((i & 2) != 0) {
            xPPushSignContent = xPPushShoppingCart.sign;
        }
        return xPPushShoppingCart.copy(list, xPPushSignContent);
    }

    @JsonCreator
    public XPPushShoppingCart() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
