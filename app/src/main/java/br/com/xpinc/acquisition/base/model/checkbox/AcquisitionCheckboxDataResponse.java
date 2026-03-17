package br.com.xpinc.acquisition.base.model.checkbox;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "", "label", "", "isChecked", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Boolean;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/base/model/checkbox/AcquisitionCheckboxDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules", "Ljava/lang/String;", "getLabel", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCheckboxDataResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Boolean isChecked;
    private final String label;
    private final AcquisitionRulesResponse rules;

    public AcquisitionCheckboxDataResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, Boolean bool) {
        this.rules = acquisitionRulesResponse;
        this.label = str;
        this.isChecked = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCheckboxDataResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            acquisitionRulesResponse = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 87;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        this(acquisitionRulesResponse, str, (i & 4) != 0 ? null : bool);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        String str = this.label;
        Boolean bool = this.isChecked;
        StringBuilder sb = new StringBuilder("AcquisitionCheckboxDataResponse(rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(", label=");
        sb.append(str);
        sb.append(", isChecked=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return string;
    }

    public final Boolean isChecked() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.isChecked;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int iHashCode3 = 0;
        if (acquisitionRulesResponse == null) {
            int i2 = FlutterError + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = acquisitionRulesResponse.hashCode();
        }
        String str = this.label;
        if (str == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
            int i4 = IsEnabledMessage + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        Boolean bool = this.isChecked;
        if (bool != null) {
            int i6 = IsEnabledMessage + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = bool.hashCode();
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final AcquisitionRulesResponse getRules() {
        AcquisitionRulesResponse acquisitionRulesResponse;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionRulesResponse = this.rules;
            int i4 = 4 / 0;
        } else {
            acquisitionRulesResponse = this.rules;
        }
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRulesResponse;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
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
            return true;
        }
        if (!(other instanceof AcquisitionCheckboxDataResponse)) {
            return false;
        }
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = (AcquisitionCheckboxDataResponse) other;
        if (!Intrinsics.areEqual(this.rules, acquisitionCheckboxDataResponse.rules)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.label, acquisitionCheckboxDataResponse.label)) {
            int i2 = FlutterError + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.isChecked, acquisitionCheckboxDataResponse.isChecked)) {
            return true;
        }
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionCheckboxDataResponse copy(AcquisitionRulesResponse rules, String label, Boolean isChecked) {
        int i = 2 % 2;
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse = new AcquisitionCheckboxDataResponse(rules, label, isChecked);
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxDataResponse;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isChecked;
        int i4 = i3 + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionRulesResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionRulesResponse;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionCheckboxDataResponse copy$default(AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponse, AcquisitionRulesResponse acquisitionRulesResponse, String str, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            acquisitionRulesResponse = acquisitionCheckboxDataResponse.rules;
        }
        if ((i & 2) != 0) {
            str = acquisitionCheckboxDataResponse.label;
        }
        if ((i & 4) != 0) {
            bool = acquisitionCheckboxDataResponse.isChecked;
        }
        AcquisitionCheckboxDataResponse acquisitionCheckboxDataResponseCopy = acquisitionCheckboxDataResponse.copy(acquisitionRulesResponse, str, bool);
        int i5 = IsEnabledMessage + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionCheckboxDataResponseCopy;
        }
        throw null;
    }

    public AcquisitionCheckboxDataResponse() {
        this(null, null, null, 7, null);
    }
}
