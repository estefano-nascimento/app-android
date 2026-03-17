package br.com.xpinc.acquisition.base.model.bounds;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "", "", "top", "start", "bottom", TtmlNode.END, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/base/model/bounds/BoundsDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getTop", "getStart", "getBottom", "getEnd"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BoundsDataResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer bottom;
    private final Integer end;
    private final Integer start;
    private final Integer top;

    public BoundsDataResponse(Integer num, Integer num2, Integer num3, Integer num4) {
        this.top = num;
        this.start = num2;
        this.bottom = num3;
        this.end = num4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BoundsDataResponse(Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 / 4;
            } else {
                int i4 = 2 % 2;
            }
            num = null;
        }
        num2 = (i & 2) != 0 ? null : num2;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 25;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 67;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            num3 = null;
        }
        if ((i & 8) != 0) {
            int i10 = 2 % 2;
            num4 = null;
        }
        this(num, num2, num3, num4);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.top;
        Integer num2 = this.start;
        Integer num3 = this.bottom;
        Integer num4 = this.end;
        StringBuilder sb = new StringBuilder("BoundsDataResponse(top=");
        sb.append(num);
        sb.append(", start=");
        sb.append(num2);
        sb.append(", bottom=");
        sb.append(num3);
        sb.append(", end=");
        sb.append(num4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v13 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v15 java.lang.Integer) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v5 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessageCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.Integer r1 = r7.top
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.Integer r1 = r7.top
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.Integer r4 = r7.start
            if (r4 != 0) goto L2f
            int r4 = br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessage
            int r4 = r4 + 69
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            r4 = r2
            goto L3c
        L2f:
            int r4 = r4.hashCode()
            int r5 = br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessage
            int r5 = r5 + 51
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
        L3c:
            java.lang.Integer r5 = r7.bottom
            if (r5 != 0) goto L4a
            int r5 = br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessage
            int r5 = r5 + 123
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            goto L4e
        L4a:
            int r2 = r5.hashCode()
        L4e:
            java.lang.Integer r0 = r7.end
            if (r0 == 0) goto L56
            int r3 = r0.hashCode()
        L56:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.bounds.BoundsDataResponse.hashCode():int");
    }

    public final Integer getTop() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.top;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.start;
        int i5 = i2 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 82 / 0;
        }
        return num;
    }

    public final Integer getEnd() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.end;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer getBottom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.bottom;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundsDataResponse)) {
            int i4 = i3 + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BoundsDataResponse boundsDataResponse = (BoundsDataResponse) other;
        if (!Intrinsics.areEqual(this.top, boundsDataResponse.top) || !Intrinsics.areEqual(this.start, boundsDataResponse.start)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bottom, boundsDataResponse.bottom)) {
            return !(Intrinsics.areEqual(this.end, boundsDataResponse.end) ^ true);
        }
        int i6 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final BoundsDataResponse copy(Integer top, Integer start, Integer bottom, Integer end) {
        int i = 2 % 2;
        BoundsDataResponse boundsDataResponse = new BoundsDataResponse(top, start, bottom, end);
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return boundsDataResponse;
        }
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.end;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.bottom;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.start;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.top;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public static /* synthetic */ BoundsDataResponse copy$default(BoundsDataResponse boundsDataResponse, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 11;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            num = boundsDataResponse.top;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 69;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                Integer num5 = boundsDataResponse.start;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            num2 = boundsDataResponse.start;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            num3 = boundsDataResponse.bottom;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            num4 = boundsDataResponse.end;
        }
        return boundsDataResponse.copy(num, num2, num3, num4);
    }

    public BoundsDataResponse() {
        this(null, null, null, null, 15, null);
    }
}
