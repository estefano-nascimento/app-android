package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.components.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentSpacingVO;", "", "", TtmlNode.LEFT, TtmlNode.RIGHT, "top", "bottom", "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentSpacingVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getLeft", "getRight", "getTop", "getBottom"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentSpacingVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public AcquisitionComponentSpacingVO(int i, int i2, int i3, int i4) {
        this.left = i;
        this.right = i2;
        this.top = i3;
        this.bottom = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionComponentSpacingVO(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i5 & 1) != 0) {
            int i6 = ColorUtils + 71;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                i = R.dimen.WakelockPlusApiCompanion;
                int i7 = 85 / 0;
            } else {
                i = R.dimen.WakelockPlusApiCompanion;
            }
            int i8 = 2 % 2;
        }
        if ((i5 & 2) != 0) {
            i2 = R.dimen.WakelockPlusApiCompanion;
            int i9 = IsEnabledMessageCompanion + 43;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 / 5;
            } else {
                int i11 = 2 % 2;
            }
        }
        this(i, i2, i3, i4);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.left;
        int i3 = this.right;
        int i4 = this.top;
        int i5 = this.bottom;
        StringBuilder sb = new StringBuilder("AcquisitionComponentSpacingVO(left=");
        sb.append(i2);
        sb.append(", right=");
        sb.append(i3);
        sb.append(", top=");
        sb.append(i4);
        sb.append(", bottom=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtils + 75;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 7 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = (((((this.left * 31) + this.right) * 31) + this.top) * 31) + this.bottom;
        int i6 = i3 + 125;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.top;
        int i6 = i2 + 37;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getRight() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.right;
            int i5 = 20 / 0;
        } else {
            i = this.right;
        }
        int i6 = i3 + 85;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 90 / 0;
        }
        return i;
    }

    public final int getLeft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.left;
        int i6 = i3 + 113;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBottom() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.bottom;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if ((r7 instanceof br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r3 = r3 + 13;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.IsEnabledMessageCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r7 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r6.left == r7.left) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r1 = r1 + 105;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r6.right == r7.right) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        if (r6.top == r7.top) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r6.bottom == r7.bottom) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 83;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r1 % 2) == 0) goto L11;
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
            int r1 = br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.IsEnabledMessageCompanion
            int r2 = r1 + 37
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 80
            int r2 = r2 / r5
            if (r6 != r7) goto L24
            goto L18
        L16:
            if (r6 != r7) goto L24
        L18:
            int r1 = r1 + 83
            int r7 = r1 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.ColorUtils = r7
            int r1 = r1 % r0
            if (r1 == 0) goto L22
            return r4
        L22:
            r7 = 0
            throw r7
        L24:
            boolean r2 = r7 instanceof br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO
            if (r2 != 0) goto L30
            int r3 = r3 + 13
            int r7 = r3 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.IsEnabledMessageCompanion = r7
            int r3 = r3 % r0
            return r5
        L30:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO r7 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO) r7
            int r2 = r6.left
            int r3 = r7.left
            if (r2 == r3) goto L40
            int r1 = r1 + 105
            int r7 = r1 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.ColorUtils = r7
            int r1 = r1 % r0
            return r5
        L40:
            int r0 = r6.right
            int r1 = r7.right
            if (r0 == r1) goto L47
            return r5
        L47:
            int r0 = r6.top
            int r1 = r7.top
            if (r0 == r1) goto L4e
            return r5
        L4e:
            int r0 = r6.bottom
            int r7 = r7.bottom
            if (r0 == r7) goto L55
            return r5
        L55:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionComponentSpacingVO copy(int left, int right, int top, int bottom) {
        int i = 2 % 2;
        AcquisitionComponentSpacingVO acquisitionComponentSpacingVO = new AcquisitionComponentSpacingVO(left, right, top, bottom);
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionComponentSpacingVO;
        }
        throw null;
    }

    public final int component4() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 43;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.bottom;
            int i5 = 80 / 0;
        } else {
            i = this.bottom;
        }
        int i6 = i4 + 83;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.top;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.right;
        int i6 = i3 + 111;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.left;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return i4;
    }

    public static /* synthetic */ AcquisitionComponentSpacingVO copy$default(AcquisitionComponentSpacingVO acquisitionComponentSpacingVO, int i, int i2, int i3, int i4, int i5, Object obj) {
        int i6 = 2 % 2;
        int i7 = ColorUtils;
        int i8 = i7 + 63;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        if ((i5 & 1) != 0) {
            i = acquisitionComponentSpacingVO.left;
        }
        if ((i5 & 2) != 0) {
            i2 = acquisitionComponentSpacingVO.right;
        }
        if ((i5 & 4) != 0) {
            i3 = acquisitionComponentSpacingVO.top;
        }
        if ((i5 & 8) != 0) {
            int i10 = i7 + 21;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i4 = acquisitionComponentSpacingVO.bottom;
        }
        AcquisitionComponentSpacingVO acquisitionComponentSpacingVOCopy = acquisitionComponentSpacingVO.copy(i, i2, i3, i4);
        int i12 = IsEnabledMessageCompanion + 17;
        ColorUtils = i12 % 128;
        if (i12 % 2 != 0) {
            return acquisitionComponentSpacingVOCopy;
        }
        throw null;
    }
}
