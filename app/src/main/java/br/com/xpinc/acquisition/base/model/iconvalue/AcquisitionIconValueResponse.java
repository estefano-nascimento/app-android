package br.com.xpinc.acquisition.base.model.iconvalue;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;", "", "", "label", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/iconvalue/AcquisitionIconValueResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionIconValueResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String icon;
    private final String label;

    public AcquisitionIconValueResponse(String str, String str2) {
        this.label = str;
        this.icon = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionIconValueResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("AcquisitionIconValueResponse(label=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        if (str == null) {
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.icon;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.icon;
            int i4 = 86 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 11 / 0;
            }
            return true;
        }
        if (!(other instanceof AcquisitionIconValueResponse)) {
            return false;
        }
        AcquisitionIconValueResponse acquisitionIconValueResponse = (AcquisitionIconValueResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionIconValueResponse.label)) {
            return false;
        }
        if (Intrinsics.areEqual(this.icon, acquisitionIconValueResponse.icon)) {
            return true;
        }
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionIconValueResponse copy(String label, String icon) {
        int i = 2 % 2;
        AcquisitionIconValueResponse acquisitionIconValueResponse = new AcquisitionIconValueResponse(label, icon);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionIconValueResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.icon;
            int i4 = 33 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionIconValueResponse copy$default(AcquisitionIconValueResponse acquisitionIconValueResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 11;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = acquisitionIconValueResponse.label;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 87;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = acquisitionIconValueResponse.icon;
        }
        AcquisitionIconValueResponse acquisitionIconValueResponseCopy = acquisitionIconValueResponse.copy(str, str2);
        int i10 = ColorUtils + 125;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return acquisitionIconValueResponseCopy;
    }

    public AcquisitionIconValueResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
