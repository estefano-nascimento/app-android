package br.com.xpinc.acquisition.base.model.titlevalue;

import br.com.xpinc.acquisition.base.model.AcquisitionTooltipResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionValueResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;", "", "", "label", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "value", "Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "tooltip", "", "isHidden", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "component4", "()Z", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;Z)Lbr/com/xpinc/acquisition/base/model/titlevalue/AcquisitionTitleValueDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "getValue", "Lbr/com/xpinc/acquisition/base/model/AcquisitionTooltipResponse;", "getTooltip", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionTitleValueDataResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isHidden;
    private final String label;
    private final AcquisitionTooltipResponse tooltip;
    private final AcquisitionValueResponse value;

    public AcquisitionTitleValueDataResponse(String str, AcquisitionValueResponse acquisitionValueResponse, AcquisitionTooltipResponse acquisitionTooltipResponse, boolean z) {
        this.label = str;
        this.value = acquisitionValueResponse;
        this.tooltip = acquisitionTooltipResponse;
        this.isHidden = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTitleValueDataResponse(String str, AcquisitionValueResponse acquisitionValueResponse, AcquisitionTooltipResponse acquisitionTooltipResponse, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            acquisitionValueResponse = null;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            acquisitionTooltipResponse = null;
        }
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i5 % 128;
            z = i5 % 2 == 0;
            int i6 = 2 % 2;
        }
        this(str, acquisitionValueResponse, acquisitionTooltipResponse, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionValueResponse acquisitionValueResponse = this.value;
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        boolean z = this.isHidden;
        StringBuilder sb = new StringBuilder("AcquisitionTitleValueDataResponse(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(acquisitionValueResponse);
        sb.append(", tooltip=");
        sb.append(acquisitionTooltipResponse);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isHidden() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isHidden;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v13 java.lang.String) = (r1v4 java.lang.String), (r1v15 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v5 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse.IsEnabledMessageCompanion
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.String r1 = r6.label
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r6.label
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            br.com.xpinc.acquisition.base.model.AcquisitionValueResponse r4 = r6.value
            if (r4 != 0) goto L2e
            int r4 = br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse.IsEnabledMessage
            int r4 = r4 + 77
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            goto L32
        L2e:
            int r2 = r4.hashCode()
        L32:
            br.com.xpinc.acquisition.base.model.AcquisitionTooltipResponse r0 = r6.tooltip
            if (r0 == 0) goto L3a
            int r3 = r0.hashCode()
        L3a:
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            boolean r0 = r6.isHidden
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0)
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.titlevalue.AcquisitionTitleValueDataResponse.hashCode():int");
    }

    public final AcquisitionValueResponse getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionValueResponse acquisitionValueResponse = this.value;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return acquisitionValueResponse;
    }

    public final AcquisitionTooltipResponse getTooltip() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tooltip;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 9;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionTitleValueDataResponse)) {
            return false;
        }
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse = (AcquisitionTitleValueDataResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionTitleValueDataResponse.label)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.value, acquisitionTitleValueDataResponse.value)) {
            int i6 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.tooltip, acquisitionTitleValueDataResponse.tooltip)) {
            return this.isHidden == acquisitionTitleValueDataResponse.isHidden;
        }
        int i8 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final AcquisitionTitleValueDataResponse copy(String label, AcquisitionValueResponse value, AcquisitionTooltipResponse tooltip, boolean isHidden) {
        int i = 2 % 2;
        AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse = new AcquisitionTitleValueDataResponse(label, value, tooltip, isHidden);
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionTitleValueDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isHidden;
        int i4 = i2 + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final AcquisitionTooltipResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionTooltipResponse acquisitionTooltipResponse = this.tooltip;
        int i4 = i3 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTooltipResponse;
    }

    public final AcquisitionValueResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionValueResponse acquisitionValueResponse = this.value;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionValueResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionTitleValueDataResponse copy$default(AcquisitionTitleValueDataResponse acquisitionTitleValueDataResponse, String str, AcquisitionValueResponse acquisitionValueResponse, AcquisitionTooltipResponse acquisitionTooltipResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionTitleValueDataResponse.label;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            acquisitionValueResponse = acquisitionTitleValueDataResponse.value;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                acquisitionTooltipResponse = acquisitionTitleValueDataResponse.tooltip;
                int i6 = 47 / 0;
            } else {
                acquisitionTooltipResponse = acquisitionTitleValueDataResponse.tooltip;
            }
        }
        if ((i & 8) != 0) {
            z = acquisitionTitleValueDataResponse.isHidden;
        }
        return acquisitionTitleValueDataResponse.copy(str, acquisitionValueResponse, acquisitionTooltipResponse, z);
    }

    public AcquisitionTitleValueDataResponse() {
        this(null, null, null, false, 15, null);
    }
}
