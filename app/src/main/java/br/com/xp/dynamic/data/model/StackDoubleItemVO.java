package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJD\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/model/StackDoubleItemVO;", "", "", "leftTitle", "leftValue", "rightTitle", "rightValue", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/StackDoubleItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLeftTitle", "getLeftValue", "getRightTitle", "getRightValue", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StackDoubleItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final String leftTitle;
    private final String leftValue;
    private final String rightTitle;
    private final String rightValue;

    @JsonCreator
    public StackDoubleItemVO(@JsonProperty("leftTitle") String str, @JsonProperty("leftValue") String str2, @JsonProperty("rightTitle") String str3, @JsonProperty("rightValue") String str4, @JsonProperty("action") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.leftTitle = str;
        this.leftValue = str2;
        this.rightTitle = str3;
        this.rightValue = str4;
        this.action = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.leftTitle;
        String str2 = this.leftValue;
        String str3 = this.rightTitle;
        String str4 = this.rightValue;
        String str5 = this.action;
        StringBuilder sb = new StringBuilder("StackDoubleItemVO(leftTitle=");
        sb.append(str);
        sb.append(", leftValue=");
        sb.append(str2);
        sb.append(", rightTitle=");
        sb.append(str3);
        sb.append(", rightValue=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055 A[PHI: r1 r3 r4 r5 r6
      0x0055: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r5v4 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r6v4 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b A[PHI: r1 r3 r4 r5
      0x004b: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r5v2 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0049, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.StackDoubleItemVO.IsEnabledMessage
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xp.dynamic.data.model.StackDoubleItemVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L2f
            java.lang.String r1 = r8.leftTitle
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.leftValue
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.rightTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.rightValue
            int r5 = r5.hashCode()
            java.lang.String r6 = r8.action
            r7 = 75
            int r7 = r7 / r2
            if (r6 != 0) goto L55
            goto L4b
        L2f:
            java.lang.String r1 = r8.leftTitle
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.leftValue
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.rightTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.rightValue
            int r5 = r5.hashCode()
            java.lang.String r6 = r8.action
            if (r6 != 0) goto L55
        L4b:
            int r6 = br.com.xp.dynamic.data.model.StackDoubleItemVO.IsEnabledMessage
            int r6 = r6 + 93
            int r7 = r6 % 128
            br.com.xp.dynamic.data.model.StackDoubleItemVO.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            goto L59
        L55:
            int r2 = r6.hashCode()
        L59:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r2 = br.com.xp.dynamic.data.model.StackDoubleItemVO.ColorUtilsCompanion
            int r2 = r2 + 63
            int r3 = r2 % 128
            br.com.xp.dynamic.data.model.StackDoubleItemVO.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L71
            return r1
        L71:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.StackDoubleItemVO.hashCode():int");
    }

    public final String getRightValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.rightValue;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRightTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.rightTitle;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLeftValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftValue;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLeftTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.leftTitle;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackDoubleItemVO)) {
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StackDoubleItemVO stackDoubleItemVO = (StackDoubleItemVO) other;
        if (!Intrinsics.areEqual(this.leftTitle, stackDoubleItemVO.leftTitle) || !Intrinsics.areEqual(this.leftValue, stackDoubleItemVO.leftValue) || (!Intrinsics.areEqual(this.rightTitle, stackDoubleItemVO.rightTitle))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rightValue, stackDoubleItemVO.rightValue)) {
            int i4 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.action, stackDoubleItemVO.action)) {
            return false;
        }
        int i6 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StackDoubleItemVO copy(@JsonProperty("leftTitle") String leftTitle, @JsonProperty("leftValue") String leftValue, @JsonProperty("rightTitle") String rightTitle, @JsonProperty("rightValue") String rightValue, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(leftTitle, "");
        Intrinsics.checkNotNullParameter(leftValue, "");
        Intrinsics.checkNotNullParameter(rightTitle, "");
        Intrinsics.checkNotNullParameter(rightValue, "");
        StackDoubleItemVO stackDoubleItemVO = new StackDoubleItemVO(leftTitle, leftValue, rightTitle, rightValue, action);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return stackDoubleItemVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.rightValue;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.rightTitle;
            int i4 = 98 / 0;
        } else {
            str = this.rightTitle;
        }
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftValue;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftTitle;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StackDoubleItemVO copy$default(StackDoubleItemVO stackDoubleItemVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = stackDoubleItemVO.leftTitle;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = stackDoubleItemVO.leftValue;
            if (i4 != 0) {
                int i5 = 79 / 0;
            }
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = stackDoubleItemVO.rightTitle;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = stackDoubleItemVO.rightValue;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str5 = stackDoubleItemVO.action;
        }
        return stackDoubleItemVO.copy(str6, str7, str8, str9, str5);
    }
}
