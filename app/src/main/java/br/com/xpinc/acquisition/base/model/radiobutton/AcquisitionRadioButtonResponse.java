package br.com.xpinc.acquisition.base.model.radiobutton;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "", "label", "", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules", "Ljava/lang/String;", "getLabel", "Ljava/util/List;", "getButtons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<AcquisitionRadioButtonButtonsResponse> buttons;
    private final String label;
    private final AcquisitionRulesResponse rules;

    public AcquisitionRadioButtonResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, List<AcquisitionRadioButtonButtonsResponse> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.rules = acquisitionRulesResponse;
        this.label = str;
        this.buttons = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRadioButtonResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 87 / 0;
            }
            acquisitionRulesResponse = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = null;
        }
        this(acquisitionRulesResponse, str, list);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        String str = this.label;
        List<AcquisitionRadioButtonButtonsResponse> list = this.buttons;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonResponse(rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(", label=");
        sb.append(str);
        sb.append(", buttons=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        AcquisitionRulesResponse acquisitionRulesResponse;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int iHashCode2 = 0;
        if (i2 % 2 == 0) {
            acquisitionRulesResponse = this.rules;
            iHashCode = 1;
            if (acquisitionRulesResponse != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = acquisitionRulesResponse.hashCode();
            }
        } else {
            acquisitionRulesResponse = this.rules;
            if (acquisitionRulesResponse == null) {
                iHashCode = 0;
            } else {
                iHashCode = iHashCode2;
                iHashCode2 = acquisitionRulesResponse.hashCode();
            }
        }
        String str = this.label;
        if (str != null) {
            int i3 = IsEnabledMessage + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = str.hashCode();
            int i5 = IsEnabledMessage + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + this.buttons.hashCode();
    }

    public final AcquisitionRulesResponse getRules() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionRulesResponse;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<AcquisitionRadioButtonButtonsResponse> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<AcquisitionRadioButtonButtonsResponse> list = this.buttons;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 / 0;
            }
            return true;
        }
        if (!(other instanceof AcquisitionRadioButtonResponse)) {
            return false;
        }
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse = (AcquisitionRadioButtonResponse) other;
        if (Intrinsics.areEqual(this.rules, acquisitionRadioButtonResponse.rules)) {
            return Intrinsics.areEqual(this.label, acquisitionRadioButtonResponse.label) && Intrinsics.areEqual(this.buttons, acquisitionRadioButtonResponse.buttons);
        }
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AcquisitionRadioButtonResponse copy(AcquisitionRulesResponse rules, String label, List<AcquisitionRadioButtonButtonsResponse> buttons) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buttons, "");
        AcquisitionRadioButtonResponse acquisitionRadioButtonResponse = new AcquisitionRadioButtonResponse(rules, label, buttons);
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonResponse;
    }

    public final List<AcquisitionRadioButtonButtonsResponse> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<AcquisitionRadioButtonButtonsResponse> list = this.buttons;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionRulesResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRulesResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionRadioButtonResponse copy$default(AcquisitionRadioButtonResponse acquisitionRadioButtonResponse, AcquisitionRulesResponse acquisitionRulesResponse, String str, List list, int i, Object obj) {
        AcquisitionRulesResponse acquisitionRulesResponse2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 3;
            int i7 = i6 % 128;
            IsEnabledMessage = i7;
            if (i6 % 2 == 0) {
                acquisitionRulesResponse2 = acquisitionRadioButtonResponse.rules;
                int i8 = 18 / 0;
            } else {
                acquisitionRulesResponse2 = acquisitionRadioButtonResponse.rules;
            }
            int i9 = i7 + 35;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 3 % 5;
            }
            acquisitionRulesResponse = acquisitionRulesResponse2;
        }
        if ((i & 2) != 0) {
            str = acquisitionRadioButtonResponse.label;
        }
        if ((i & 4) != 0) {
            list = acquisitionRadioButtonResponse.buttons;
        }
        return acquisitionRadioButtonResponse.copy(acquisitionRulesResponse, str, list);
    }
}
