package br.com.xpinc.mobile.soma.sliders;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;", "", "", "start", TtmlNode.END, "top", "bottom", "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getStart", "getEnd", "getTop", "getBottom"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MarginsVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    public MarginsVO(int i, int i2, int i3, int i4) {
        this.start = i;
        this.end = i2;
        this.top = i3;
        this.bottom = i4;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.start;
        int i3 = this.end;
        int i4 = this.top;
        int i5 = this.bottom;
        StringBuilder sb = new StringBuilder("MarginsVO(start=");
        sb.append(i2);
        sb.append(", end=");
        sb.append(i3);
        sb.append(", top=");
        sb.append(i4);
        sb.append(", bottom=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = FlutterError + 119;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = (((((this.start * 31) + this.end) * 31) + this.top) * 31) + this.bottom;
        int i6 = i3 + 51;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.top;
        int i6 = i2 + 43;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.start;
        if (i3 != 0) {
            int i5 = 6 / 0;
        }
        return i4;
    }

    public final int getEnd() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.end;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final int getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bottom;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r7 instanceof br.com.xpinc.mobile.soma.sliders.MarginsVO) == true) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r7 = (br.com.xpinc.mobile.soma.sliders.MarginsVO) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r6.start == r7.start) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r2 = r2 + 37;
        br.com.xpinc.mobile.soma.sliders.MarginsVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r6.end == r7.end) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r6.top == r7.top) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        if (r6.bottom == r7.bottom) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        r2 = r2 + 95;
        br.com.xpinc.mobile.soma.sliders.MarginsVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.mobile.soma.sliders.MarginsVO.IsEnabledMessage
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.MarginsVO.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 46
            int r1 = r1 / r4
            if (r6 != r7) goto L19
            goto L18
        L16:
            if (r6 != r7) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r7 instanceof br.com.xpinc.mobile.soma.sliders.MarginsVO
            if (r1 == r3) goto L1e
            return r4
        L1e:
            br.com.xpinc.mobile.soma.sliders.MarginsVO r7 = (br.com.xpinc.mobile.soma.sliders.MarginsVO) r7
            int r1 = r6.start
            int r5 = r7.start
            if (r1 == r5) goto L2e
            int r2 = r2 + 37
            int r7 = r2 % 128
            br.com.xpinc.mobile.soma.sliders.MarginsVO.IsEnabledMessage = r7
            int r2 = r2 % r0
            return r4
        L2e:
            int r1 = r6.end
            int r5 = r7.end
            if (r1 == r5) goto L35
            return r4
        L35:
            int r1 = r6.top
            int r5 = r7.top
            if (r1 == r5) goto L3c
            return r4
        L3c:
            int r1 = r6.bottom
            int r7 = r7.bottom
            if (r1 == r7) goto L4a
            int r2 = r2 + 95
            int r7 = r2 % 128
            br.com.xpinc.mobile.soma.sliders.MarginsVO.IsEnabledMessage = r7
            int r2 = r2 % r0
            return r4
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sliders.MarginsVO.equals(java.lang.Object):boolean");
    }

    public final MarginsVO copy(int start, int end, int top, int bottom) {
        int i = 2 % 2;
        MarginsVO marginsVO = new MarginsVO(start, end, top, bottom);
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return marginsVO;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bottom;
        int i6 = i2 + 47;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 44 / 0;
        }
        return i5;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.top;
        int i6 = i3 + 73;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.end;
        int i6 = i3 + 65;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.start;
        }
        throw null;
    }

    public static /* synthetic */ MarginsVO copy$default(MarginsVO marginsVO, int i, int i2, int i3, int i4, int i5, Object obj) {
        int i6 = 2 % 2;
        if ((i5 & 1) != 0) {
            int i7 = IsEnabledMessage + 117;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            i = marginsVO.start;
        }
        if ((i5 & 2) != 0) {
            i2 = marginsVO.end;
        }
        if ((i5 & 4) != 0) {
            int i9 = IsEnabledMessage + 31;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = marginsVO.top;
                throw null;
            }
            i3 = marginsVO.top;
        }
        if ((i5 & 8) != 0) {
            i4 = marginsVO.bottom;
        }
        return marginsVO.copy(i, i2, i3, i4);
    }
}
