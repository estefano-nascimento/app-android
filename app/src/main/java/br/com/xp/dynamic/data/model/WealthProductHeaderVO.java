package br.com.xp.dynamic.data.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u0014\b\u0003\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/WealthProductHeaderVO;", "", "", "title", "", "percentage", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;FLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()F", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;FLjava/util/List;)Lbr/com/xp/dynamic/data/model/WealthProductHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", CoreConstants.Wrapper.Type.FLUTTER, "getPercentage", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WealthProductHeaderVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final List<List<String>> additionalData;
    private final float percentage;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public WealthProductHeaderVO(@JsonProperty("title") String str, @JsonProperty("percentage") float f, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.percentage = f;
        this.additionalData = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        float f = this.percentage;
        List<List<String>> list = this.additionalData;
        StringBuilder sb = new StringBuilder("WealthProductHeaderVO(title=");
        sb.append(str);
        sb.append(", percentage=");
        sb.append(f);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 != 0 ? (((iHashCode % 60) % Float.floatToIntBits(this.percentage)) >> 22) >> this.additionalData.hashCode() : (((iHashCode * 31) + Float.floatToIntBits(this.percentage)) * 31) + this.additionalData.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final float getPercentage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        float f = this.percentage;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<List<String>> list = this.additionalData;
        int i4 = i2 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((!(r7 instanceof br.com.xp.dynamic.data.model.WealthProductHeaderVO)) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r3 = r3 + 79;
        br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r7 = (br.com.xp.dynamic.data.model.WealthProductHeaderVO) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.title, r7.title) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        r7 = br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils + 109;
        br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (java.lang.Float.compare(r6.percentage, r7.percentage) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.additionalData, r7.additionalData) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        r7 = br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils + 83;
        br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if ((r7 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 41;
        br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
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
            int r1 = br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils
            int r2 = r1 + 11
            int r3 = r2 % 128
            br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 17
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 41
            int r7 = r1 % 128
            br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r7
            int r1 = r1 % r0
            return r4
        L20:
            boolean r1 = r7 instanceof br.com.xp.dynamic.data.model.WealthProductHeaderVO
            r1 = r1 ^ r4
            if (r1 == 0) goto L2d
            int r3 = r3 + 79
            int r7 = r3 % 128
            br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils = r7
            int r3 = r3 % r0
            return r5
        L2d:
            br.com.xp.dynamic.data.model.WealthProductHeaderVO r7 = (br.com.xp.dynamic.data.model.WealthProductHeaderVO) r7
            java.lang.String r1 = r6.title
            java.lang.String r2 = r7.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L43
            int r7 = br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils
            int r7 = r7 + 109
            int r1 = r7 % 128
            br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            return r5
        L43:
            float r1 = r6.percentage
            float r2 = r7.percentage
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L4e
            return r5
        L4e:
            java.util.List<java.util.List<java.lang.String>> r1 = r6.additionalData
            java.util.List<java.util.List<java.lang.String>> r7 = r7.additionalData
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 != 0) goto L65
            int r7 = br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtils
            int r7 = r7 + 83
            int r1 = r7 % 128
            br.com.xp.dynamic.data.model.WealthProductHeaderVO.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            if (r7 != 0) goto L64
            return r4
        L64:
            return r5
        L65:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.WealthProductHeaderVO.equals(java.lang.Object):boolean");
    }

    public final WealthProductHeaderVO copy(@JsonProperty("title") String title, @JsonProperty("percentage") float percentage, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        WealthProductHeaderVO wealthProductHeaderVO = new WealthProductHeaderVO(title, percentage, additionalData);
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return wealthProductHeaderVO;
    }

    public final List<List<String>> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        float f = this.percentage;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return f;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WealthProductHeaderVO copy$default(WealthProductHeaderVO wealthProductHeaderVO, String str, float f, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = wealthProductHeaderVO.title;
            int i3 = ColorUtils + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            f = wealthProductHeaderVO.percentage;
            int i5 = ColorUtils + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 % 3;
            }
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 51;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            list = wealthProductHeaderVO.additionalData;
        }
        return wealthProductHeaderVO.copy(str, f, list);
    }
}
