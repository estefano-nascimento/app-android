package br.com.xpinc.finance.activation.advertisement.presentation.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "", "", TtmlNode.TAG_LAYOUT, "closeTintRes", "dotRes", "position", "", "analyticsTag", "<init>", "(IIIILjava/lang/String;)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "copy", "(IIIILjava/lang/String;)Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getLayout", "getCloseTintRes", "getDotRes", "getPosition", "Ljava/lang/String;", "getAnalyticsTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String analyticsTag;
    private final int closeTintRes;
    private final int dotRes;
    private final int layout;
    private final int position;

    public PageVO(int i, int i2, int i3, int i4, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.layout = i;
        this.closeTintRes = i2;
        this.dotRes = i3;
        this.position = i4;
        this.analyticsTag = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.layout;
        int i3 = this.closeTintRes;
        int i4 = this.dotRes;
        int i5 = this.position;
        String str = this.analyticsTag;
        StringBuilder sb = new StringBuilder("PageVO(layout=");
        sb.append(i2);
        sb.append(", closeTintRes=");
        sb.append(i3);
        sb.append(", dotRes=");
        sb.append(i4);
        sb.append(", position=");
        sb.append(i5);
        sb.append(", analyticsTag=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i6 = FlutterError + 83;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.layout;
        return (i3 != 0 ? ((((((i4 - 120) / this.closeTintRes) << 6) - this.dotRes) % 19) >>> this.position) >>> 108 : ((((((i4 * 31) + this.closeTintRes) * 31) + this.dotRes) * 31) + this.position) * 31) + this.analyticsTag.hashCode();
    }

    public final int getPosition() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.position;
        int i6 = i3 + 83;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getLayout() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.layout;
        int i6 = i3 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDotRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dotRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCloseTintRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.closeTintRes;
        if (i3 == 0) {
            int i5 = 90 / 0;
        }
        return i4;
    }

    public final String getAnalyticsTag() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.analyticsTag;
            int i4 = 3 / 0;
        } else {
            str = this.analyticsTag;
        }
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageVO)) {
            return false;
        }
        PageVO pageVO = (PageVO) other;
        if (this.layout != pageVO.layout || this.closeTintRes != pageVO.closeTintRes) {
            return false;
        }
        if (this.dotRes == pageVO.dotRes) {
            if (this.position == pageVO.position) {
                return Intrinsics.areEqual(this.analyticsTag, pageVO.analyticsTag);
            }
            int i4 = i3 + 103;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        int i5 = i3 + 119;
        int i6 = i5 % 128;
        IsEnabledMessageCompanion = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 81;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PageVO copy(int layout, int closeTintRes, int dotRes, int position, String analyticsTag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsTag, "");
        PageVO pageVO = new PageVO(layout, closeTintRes, dotRes, position, analyticsTag);
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pageVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticsTag;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.position;
        if (i3 == 0) {
            int i5 = 80 / 0;
        }
        return i4;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.dotRes;
        if (i3 == 0) {
            int i5 = 38 / 0;
        }
        return i4;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.closeTintRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.layout;
        int i6 = i3 + 23;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PageVO copy$default(PageVO pageVO, int i, int i2, int i3, int i4, String str, int i5, Object obj) {
        int i6 = 2 % 2;
        if ((i5 & 1) != 0) {
            i = pageVO.layout;
        }
        int i7 = i;
        if ((i5 & 2) != 0) {
            int i8 = FlutterError + 31;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = pageVO.closeTintRes;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i2 = pageVO.closeTintRes;
        }
        int i10 = i2;
        if ((i5 & 4) != 0) {
            i3 = pageVO.dotRes;
        }
        int i11 = i3;
        if ((i5 & 8) != 0) {
            int i12 = IsEnabledMessageCompanion + 51;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            i4 = pageVO.position;
        }
        int i14 = i4;
        if ((i5 & 16) != 0) {
            str = pageVO.analyticsTag;
        }
        return pageVO.copy(i7, i10, i11, i14, str);
    }
}
