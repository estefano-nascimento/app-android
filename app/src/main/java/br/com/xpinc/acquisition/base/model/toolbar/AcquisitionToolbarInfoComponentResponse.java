package br.com.xpinc.acquisition.base.model.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "", "", "label", "icon", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarInfoComponentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getIcon", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarInfoComponentResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AcquisitionActionResponse androidAction;
    private final String icon;
    private final String label;

    public AcquisitionToolbarInfoComponentResponse(String str, String str2, AcquisitionActionResponse acquisitionActionResponse) {
        this.label = str;
        this.icon = str2;
        this.androidAction = acquisitionActionResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionToolbarInfoComponentResponse(String str, String str2, AcquisitionActionResponse acquisitionActionResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessage;
            int i7 = i6 + 85;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 93;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 5 % 5;
            } else {
                int i11 = 2 % 2;
            }
            acquisitionActionResponse = null;
        }
        this(str, str2, acquisitionActionResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.icon;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarInfoComponentResponse(label=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", androidAction=");
        sb.append(acquisitionActionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.label;
        if (str == null) {
            int i2 = IsEnabledMessage + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.icon;
        if (str2 == null) {
            int i4 = FlutterError + 53;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int iHashCode3 = (((iHashCode * 31) + iHashCode2) * 31) + (acquisitionActionResponse != null ? acquisitionActionResponse.hashCode() : 0);
        int i6 = FlutterError + 119;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return iHashCode3;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return str;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionActionResponse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionToolbarInfoComponentResponse)) {
            int i3 = IsEnabledMessage + 125;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = (AcquisitionToolbarInfoComponentResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionToolbarInfoComponentResponse.label)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, acquisitionToolbarInfoComponentResponse.icon)) {
            int i4 = IsEnabledMessage + 71;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.androidAction, acquisitionToolbarInfoComponentResponse.androidAction)) {
            return true;
        }
        int i5 = IsEnabledMessage + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AcquisitionToolbarInfoComponentResponse copy(String label, String icon, AcquisitionActionResponse androidAction) {
        int i = 2 % 2;
        AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse = new AcquisitionToolbarInfoComponentResponse(label, icon, androidAction);
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarInfoComponentResponse;
    }

    public final AcquisitionActionResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        return acquisitionActionResponse;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.icon;
            int i4 = 77 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionToolbarInfoComponentResponse copy$default(AcquisitionToolbarInfoComponentResponse acquisitionToolbarInfoComponentResponse, String str, String str2, AcquisitionActionResponse acquisitionActionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 75;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = acquisitionToolbarInfoComponentResponse.label;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionToolbarInfoComponentResponse.icon;
            int i5 = i4 + 57;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            acquisitionActionResponse = acquisitionToolbarInfoComponentResponse.androidAction;
            int i7 = i4 + 43;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        return acquisitionToolbarInfoComponentResponse.copy(str, str2, acquisitionActionResponse);
    }

    public AcquisitionToolbarInfoComponentResponse() {
        this(null, null, null, 7, null);
    }
}
