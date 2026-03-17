package br.com.xpinc.acquisition.base.model.inputquantity;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;", "", "", "label", "", "initialValue", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "", "disabled", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Z)Lbr/com/xpinc/acquisition/base/model/inputquantity/AcquisitionInputQuantityDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Ljava/lang/Double;", "getInitialValue", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules", "Z", "getDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputQuantityDataResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final boolean disabled;
    private final Double initialValue;
    private final String label;
    private final AcquisitionRulesResponse rules;

    public AcquisitionInputQuantityDataResponse(String str, Double d, AcquisitionRulesResponse acquisitionRulesResponse, boolean z) {
        this.label = str;
        this.initialValue = d;
        this.rules = acquisitionRulesResponse;
        this.disabled = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInputQuantityDataResponse(String str, Double d, AcquisitionRulesResponse acquisitionRulesResponse, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            d = null;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 49;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            acquisitionRulesResponse = null;
        }
        if ((i & 8) != 0) {
            int i7 = FlutterError + 75;
            IsEnabledMessage = i7 % 128;
            z = i7 % 2 == 0;
            int i8 = 2 % 2;
        }
        this(str, d, acquisitionRulesResponse, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        Double d = this.initialValue;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        boolean z = this.disabled;
        StringBuilder sb = new StringBuilder("AcquisitionInputQuantityDataResponse(label=");
        sb.append(str);
        sb.append(", initialValue=");
        sb.append(d);
        sb.append(", rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(", disabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.label;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = FlutterError + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Double d = this.initialValue;
        if (d == null) {
            int i4 = IsEnabledMessage + 119;
            FlutterError = i4 % 128;
            iHashCode2 = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        if (acquisitionRulesResponse != null) {
            int i5 = IsEnabledMessage + 9;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = acquisitionRulesResponse.hashCode();
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + UByte$$ExternalSyntheticBackport0.m(this.disabled);
    }

    public final AcquisitionRulesResponse getRules() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
        return acquisitionRulesResponse;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getInitialValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.initialValue;
        int i4 = i2 + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean getDisabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.disabled;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputQuantityDataResponse)) {
            int i2 = FlutterError + 75;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse = (AcquisitionInputQuantityDataResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionInputQuantityDataResponse.label) || !Intrinsics.areEqual((Object) this.initialValue, (Object) acquisitionInputQuantityDataResponse.initialValue)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rules, acquisitionInputQuantityDataResponse.rules)) {
            int i3 = IsEnabledMessage + 85;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (this.disabled == acquisitionInputQuantityDataResponse.disabled) {
            return true;
        }
        int i4 = FlutterError + 101;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 == 0;
    }

    public final AcquisitionInputQuantityDataResponse copy(String label, Double initialValue, AcquisitionRulesResponse rules, boolean disabled) {
        int i = 2 % 2;
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse = new AcquisitionInputQuantityDataResponse(label, initialValue, rules, disabled);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionInputQuantityDataResponse;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.disabled;
        }
        throw null;
    }

    public final AcquisitionRulesResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rules;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.initialValue;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionInputQuantityDataResponse copy$default(AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponse, String str, Double d, AcquisitionRulesResponse acquisitionRulesResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionInputQuantityDataResponse.label;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Double d2 = acquisitionInputQuantityDataResponse.initialValue;
                throw null;
            }
            d = acquisitionInputQuantityDataResponse.initialValue;
        }
        if ((i & 4) != 0) {
            acquisitionRulesResponse = acquisitionInputQuantityDataResponse.rules;
        }
        if ((i & 8) != 0) {
            int i4 = FlutterError + 79;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                boolean z2 = acquisitionInputQuantityDataResponse.disabled;
                obj2.hashCode();
                throw null;
            }
            z = acquisitionInputQuantityDataResponse.disabled;
        }
        AcquisitionInputQuantityDataResponse acquisitionInputQuantityDataResponseCopy = acquisitionInputQuantityDataResponse.copy(str, d, acquisitionRulesResponse, z);
        int i5 = IsEnabledMessage + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 98 / 0;
        }
        return acquisitionInputQuantityDataResponseCopy;
    }

    public AcquisitionInputQuantityDataResponse() {
        this(null, null, null, false, 15, null);
    }
}
