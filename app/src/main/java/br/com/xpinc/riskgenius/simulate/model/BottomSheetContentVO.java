package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;", "", "", "title", "", "shouldForce", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/riskgenius/simulate/model/BottomSheetContentVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Z", "getShouldForce"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BottomSheetContentVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final boolean shouldForce;
    private final String title;

    public BottomSheetContentVO(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.shouldForce = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        boolean z = this.shouldForce;
        StringBuilder sb = new StringBuilder("BottomSheetContentVO(title=");
        sb.append(str);
        sb.append(", shouldForce=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (iHashCode >>> 61) - UByte$$ExternalSyntheticBackport0.m(this.shouldForce) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.shouldForce);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getShouldForce() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.shouldForce;
            int i4 = 7 / 0;
        } else {
            z = this.shouldForce;
        }
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BottomSheetContentVO)) {
            int i4 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BottomSheetContentVO bottomSheetContentVO = (BottomSheetContentVO) other;
        if (!Intrinsics.areEqual(this.title, bottomSheetContentVO.title)) {
            return false;
        }
        if (this.shouldForce != bottomSheetContentVO.shouldForce) {
            int i6 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public final BottomSheetContentVO copy(String title, boolean shouldForce) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        BottomSheetContentVO bottomSheetContentVO = new BottomSheetContentVO(title, shouldForce);
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetContentVO;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.shouldForce;
            int i4 = 67 / 0;
        } else {
            z = this.shouldForce;
        }
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return z;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 19 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return str;
    }

    public static /* synthetic */ BottomSheetContentVO copy$default(BottomSheetContentVO bottomSheetContentVO, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = bottomSheetContentVO.title;
        }
        if ((i & 2) != 0) {
            z = bottomSheetContentVO.shouldForce;
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return bottomSheetContentVO.copy(str, z);
    }
}
