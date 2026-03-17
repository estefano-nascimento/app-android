package br.com.xpinc.acquisition.base.model.button;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;", "", "", "type", "label", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;)Lbr/com/xpinc/acquisition/base/model/button/AcquisitionButtonDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getLabel", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionButtonDataResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String label;
    private final AcquisitionRulesResponse rules;
    private final String type;

    public AcquisitionButtonDataResponse(String str, String str2, AcquisitionRulesResponse acquisitionRulesResponse) {
        this.type = str;
        this.label = str2;
        this.rules = acquisitionRulesResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionButtonDataResponse(String str, String str2, AcquisitionRulesResponse acquisitionRulesResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 85;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            acquisitionRulesResponse = null;
        }
        this(str, str2, acquisitionRulesResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.label;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        StringBuilder sb = new StringBuilder("AcquisitionButtonDataResponse(type=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.label;
        if (str2 == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        return (((iHashCode2 * 31) + iHashCode) * 31) + (acquisitionRulesResponse != null ? acquisitionRulesResponse.hashCode() : 0);
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionRulesResponse getRules() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rules;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionButtonDataResponse)) {
            return false;
        }
        AcquisitionButtonDataResponse acquisitionButtonDataResponse = (AcquisitionButtonDataResponse) other;
        if (!Intrinsics.areEqual(this.type, acquisitionButtonDataResponse.type)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.label, acquisitionButtonDataResponse.label))) {
            return Intrinsics.areEqual(this.rules, acquisitionButtonDataResponse.rules);
        }
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionButtonDataResponse copy(String type, String label, AcquisitionRulesResponse rules) {
        int i = 2 % 2;
        AcquisitionButtonDataResponse acquisitionButtonDataResponse = new AcquisitionButtonDataResponse(type, label, rules);
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionButtonDataResponse;
    }

    public final AcquisitionRulesResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRulesResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionButtonDataResponse copy$default(AcquisitionButtonDataResponse acquisitionButtonDataResponse, String str, String str2, AcquisitionRulesResponse acquisitionRulesResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionButtonDataResponse.type;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 71;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str2 = acquisitionButtonDataResponse.label;
                int i4 = 7 / 0;
            } else {
                str2 = acquisitionButtonDataResponse.label;
            }
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                AcquisitionRulesResponse acquisitionRulesResponse2 = acquisitionButtonDataResponse.rules;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionRulesResponse = acquisitionButtonDataResponse.rules;
        }
        return acquisitionButtonDataResponse.copy(str, str2, acquisitionRulesResponse);
    }

    public AcquisitionButtonDataResponse() {
        this(null, null, null, 7, null);
    }
}
