package br.com.xpinc.financecomponenents.recycler.home.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "", "", "bottom", "top", "start", TtmlNode.END, "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getBottom", "getTop", "getStart", "getEnd"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OutRectSpacing {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    public OutRectSpacing(int i, int i2, int i3, int i4) {
        this.bottom = i;
        this.top = i2;
        this.start = i3;
        this.end = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OutRectSpacing(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i5 & 1) != 0) {
            int i6 = IsEnabledMessageCompanion + 119;
            ColorUtils = i6 % 128;
            i = i6 % 2 != 0 ? 1 : 0;
            int i7 = 2 % 2;
        }
        if ((i5 & 2) != 0) {
            int i8 = ColorUtils + 55;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i2 = 0;
        }
        i3 = (i5 & 4) != 0 ? 0 : i3;
        if ((i5 & 8) != 0) {
            int i10 = IsEnabledMessageCompanion + 111;
            ColorUtils = i10 % 128;
            i4 = i10 % 2 != 0 ? 1 : 0;
            int i11 = 2 % 2;
        }
        this(i, i2, i3, i4);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.bottom;
        int i3 = this.top;
        int i4 = this.start;
        int i5 = this.end;
        StringBuilder sb = new StringBuilder("OutRectSpacing(bottom=");
        sb.append(i2);
        sb.append(", top=");
        sb.append(i3);
        sb.append(", start=");
        sb.append(i4);
        sb.append(", end=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtils + 111;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 25 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2 != 0 ? (((((this.bottom >> 26) - this.top) % 66) + this.start) % 16) << this.end : (((((this.bottom * 31) + this.top) * 31) + this.start) * 31) + this.end;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final int getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.top;
        if (i3 != 0) {
            int i5 = 64 / 0;
        }
        return i4;
    }

    public final int getStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.start;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getEnd() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.end;
        int i6 = i3 + 89;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bottom;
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
        if (!(other instanceof OutRectSpacing)) {
            return false;
        }
        OutRectSpacing outRectSpacing = (OutRectSpacing) other;
        if (this.bottom != outRectSpacing.bottom) {
            int i2 = ColorUtils + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.top != outRectSpacing.top) {
            return false;
        }
        if (this.start != outRectSpacing.start) {
            int i4 = ColorUtils + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.end == outRectSpacing.end) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 119;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OutRectSpacing copy(int bottom, int top, int start, int end) {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(bottom, top, start, end);
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return outRectSpacing;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.end;
        if (i3 == 0) {
            int i5 = 25 / 0;
        }
        return i4;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.start;
        int i6 = i2 + 93;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.top;
        int i6 = i3 + 25;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bottom;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OutRectSpacing copy$default(OutRectSpacing outRectSpacing, int i, int i2, int i3, int i4, int i5, Object obj) {
        int i6 = 2 % 2;
        int i7 = ColorUtils + 99;
        int i8 = i7 % 128;
        IsEnabledMessageCompanion = i8;
        if (i7 % 2 != 0 ? (i5 & 1) != 0 : (i5 & 1) != 0) {
            i = outRectSpacing.bottom;
            int i9 = i8 + 97;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        if ((i5 & 2) != 0) {
            int i11 = i8 + 63;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            i2 = outRectSpacing.top;
        }
        if ((i5 & 4) != 0) {
            i3 = outRectSpacing.start;
        }
        if ((i5 & 8) != 0) {
            i4 = outRectSpacing.end;
        }
        return outRectSpacing.copy(i, i2, i3, i4);
    }

    public OutRectSpacing() {
        this(0, 0, 0, 0, 15, null);
    }
}
