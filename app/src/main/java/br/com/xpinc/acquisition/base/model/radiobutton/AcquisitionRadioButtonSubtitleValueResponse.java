package br.com.xpinc.acquisition.base.model.radiobutton;

import br.com.xpinc.acquisition.base.model.AcquisitionValueResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "", "", "label", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "value", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;)Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonSubtitleValueResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String label;
    private final AcquisitionValueResponse value;

    public AcquisitionRadioButtonSubtitleValueResponse(String str, AcquisitionValueResponse acquisitionValueResponse) {
        this.label = str;
        this.value = acquisitionValueResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRadioButtonSubtitleValueResponse(String str, AcquisitionValueResponse acquisitionValueResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 59;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 61;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 99 / 0;
            }
            acquisitionValueResponse = null;
        }
        this(str, acquisitionValueResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionValueResponse acquisitionValueResponse = this.value;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonSubtitleValueResponse(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(acquisitionValueResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i2 + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        AcquisitionValueResponse acquisitionValueResponse = this.value;
        if (acquisitionValueResponse != null) {
            int i7 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = acquisitionValueResponse.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final AcquisitionValueResponse getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof AcquisitionRadioButtonSubtitleValueResponse)) {
            return false;
        }
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = (AcquisitionRadioButtonSubtitleValueResponse) other;
        if (Intrinsics.areEqual(this.label, acquisitionRadioButtonSubtitleValueResponse.label)) {
            return Intrinsics.areEqual(this.value, acquisitionRadioButtonSubtitleValueResponse.value);
        }
        int i3 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i3 % 128;
        return i3 % 2 != 0;
    }

    public final AcquisitionRadioButtonSubtitleValueResponse copy(String label, AcquisitionValueResponse value) {
        int i = 2 % 2;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = new AcquisitionRadioButtonSubtitleValueResponse(label, value);
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonSubtitleValueResponse;
    }

    public final AcquisitionValueResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionRadioButtonSubtitleValueResponse copy$default(AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse, String str, AcquisitionValueResponse acquisitionValueResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = acquisitionRadioButtonSubtitleValueResponse.label;
        }
        if ((i & 2) != 0) {
            acquisitionValueResponse = acquisitionRadioButtonSubtitleValueResponse.value;
            int i6 = i3 + 99;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponseCopy = acquisitionRadioButtonSubtitleValueResponse.copy(str, acquisitionValueResponse);
        int i8 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return acquisitionRadioButtonSubtitleValueResponseCopy;
    }

    public AcquisitionRadioButtonSubtitleValueResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
