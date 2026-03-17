package br.com.xpinc.mobile.filters.simple;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterItemVO;", "", "", "label", "", "startChecked", "tag", "<init>", "(Ljava/lang/String;ZLjava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;ZLjava/lang/Object;)Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Z", "getStartChecked", "Ljava/lang/Object;", "getTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpSimpleFilterItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String label;
    private final boolean startChecked;
    private final Object tag;

    public SomaXpSimpleFilterItemVO(String str, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.startChecked = z;
        this.tag = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpSimpleFilterItemVO(String str, boolean z, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            obj = null;
        }
        this(str, z, obj);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        boolean z = this.startChecked;
        Object obj = this.tag;
        StringBuilder sb = new StringBuilder("SomaXpSimpleFilterItemVO(label=");
        sb.append(str);
        sb.append(", startChecked=");
        sb.append(z);
        sb.append(", tag=");
        sb.append(obj);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.label.hashCode();
            UByte$$ExternalSyntheticBackport0.m(this.startChecked);
            throw null;
        }
        int iHashCode = this.label.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.startChecked);
        Object obj = this.tag;
        if (obj == null) {
            i = 0;
        } else {
            int iHashCode2 = obj.hashCode();
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode2;
        }
        return (((iHashCode * 31) + iM) * 31) + i;
    }

    public final Object getTag() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tag;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getStartChecked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.startChecked;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 99;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r2 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r6 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.label, r6.label) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (r5.startChecked == r6.startChecked) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r6 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.ColorUtilsCompanion + 57;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.tag, r6.tag) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        r6 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage + 11;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 12
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO
            if (r1 != 0) goto L28
            int r2 = r2 + 99
            int r6 = r2 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L27
            return r3
        L27:
            return r4
        L28:
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO r6 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r6
            java.lang.String r1 = r5.label
            java.lang.String r2 = r6.label
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L59
            boolean r1 = r5.startChecked
            boolean r2 = r6.startChecked
            if (r1 == r2) goto L44
            int r6 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.ColorUtilsCompanion
            int r6 = r6 + 57
            int r1 = r6 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L44:
            java.lang.Object r1 = r5.tag
            java.lang.Object r6 = r6.tag
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L58
            int r6 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.IsEnabledMessage
            int r6 = r6 + 11
            int r1 = r6 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L58:
            return r3
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO.equals(java.lang.Object):boolean");
    }

    public final SomaXpSimpleFilterItemVO copy(String label, boolean startChecked, Object tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        SomaXpSimpleFilterItemVO somaXpSimpleFilterItemVO = new SomaXpSimpleFilterItemVO(label, startChecked, tag);
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return somaXpSimpleFilterItemVO;
    }

    public final Object component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = this.tag;
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return obj;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.startChecked;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaXpSimpleFilterItemVO copy$default(SomaXpSimpleFilterItemVO somaXpSimpleFilterItemVO, String str, boolean z, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = somaXpSimpleFilterItemVO.label;
            int i6 = i3 + 7;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            z = somaXpSimpleFilterItemVO.startChecked;
        }
        if ((i & 4) != 0) {
            obj = somaXpSimpleFilterItemVO.tag;
        }
        return somaXpSimpleFilterItemVO.copy(str, z, obj);
    }
}
