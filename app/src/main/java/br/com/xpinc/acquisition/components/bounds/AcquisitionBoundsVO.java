package br.com.xpinc.acquisition.components.bounds;

import br.com.xpinc.acquisition.components.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "", "", "top", "start", "bottom", TtmlNode.END, "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getTop", "getStart", "getBottom", "getEnd", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionBoundsVO {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionBoundsVO DEFAULT = new AcquisitionBoundsVO(R.dimen.ICustomTabsCallback, R.dimen._CREATION, R.dimen.ICustomTabsCallback, R.dimen._CREATION);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    public AcquisitionBoundsVO(int i, int i2, int i3, int i4) {
        this.top = i;
        this.start = i2;
        this.bottom = i3;
        this.end = i4;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionBoundsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return AcquisitionBoundsVO.access$getDEFAULT$cp();
            }
            AcquisitionBoundsVO.access$getDEFAULT$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.top;
        int i3 = this.start;
        int i4 = this.bottom;
        int i5 = this.end;
        StringBuilder sb = new StringBuilder("AcquisitionBoundsVO(top=");
        sb.append(i2);
        sb.append(", start=");
        sb.append(i3);
        sb.append(", bottom=");
        sb.append(i4);
        sb.append(", end=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = FlutterError + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = (((((this.top * 31) + this.start) * 31) + this.bottom) * 31) + this.end;
        int i6 = i3 + 89;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.top;
        }
        throw null;
    }

    public final int getStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.start;
        int i6 = i2 + 1;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getEnd() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.end;
        if (i3 == 0) {
            int i5 = 4 / 0;
        }
        return i4;
    }

    public final int getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.bottom;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionBoundsVO)) {
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        AcquisitionBoundsVO acquisitionBoundsVO = (AcquisitionBoundsVO) other;
        if (this.top != acquisitionBoundsVO.top) {
            return false;
        }
        if (this.start == acquisitionBoundsVO.start) {
            return this.bottom == acquisitionBoundsVO.bottom && this.end == acquisitionBoundsVO.end;
        }
        int i3 = FlutterError + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final AcquisitionBoundsVO copy(int top, int start, int bottom, int end) {
        int i = 2 % 2;
        AcquisitionBoundsVO acquisitionBoundsVO = new AcquisitionBoundsVO(top, start, bottom, end);
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBoundsVO;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.end;
        int i6 = i2 + 111;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bottom;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.start;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.top;
        if (i3 != 0) {
            int i5 = 49 / 0;
        }
        return i4;
    }

    public static /* synthetic */ AcquisitionBoundsVO copy$default(AcquisitionBoundsVO acquisitionBoundsVO, int i, int i2, int i3, int i4, int i5, Object obj) {
        int i6 = 2 % 2;
        if ((i5 & 1) != 0) {
            i = acquisitionBoundsVO.top;
        }
        if ((i5 & 2) != 0) {
            i2 = acquisitionBoundsVO.start;
            int i7 = FlutterError + 7;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i5 & 4) != 0) {
            i3 = acquisitionBoundsVO.bottom;
            int i9 = IsEnabledMessage + 111;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        if ((i5 & 8) != 0) {
            int i11 = IsEnabledMessage + 33;
            FlutterError = i11 % 128;
            if (i11 % 2 == 0) {
                i4 = acquisitionBoundsVO.end;
                int i12 = 60 / 0;
            } else {
                i4 = acquisitionBoundsVO.end;
            }
        }
        return acquisitionBoundsVO.copy(i, i2, i3, i4);
    }

    public static final /* synthetic */ AcquisitionBoundsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionBoundsVO acquisitionBoundsVO = DEFAULT;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionBoundsVO;
    }
}
