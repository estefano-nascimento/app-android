package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;", "actions", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionNavigationActionResponse;", "getActions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionNavigationResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionNavigationActionResponse actions;

    public AcquisitionNavigationResponse(AcquisitionNavigationActionResponse acquisitionNavigationActionResponse) {
        this.actions = acquisitionNavigationActionResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionNavigationResponse(AcquisitionNavigationActionResponse acquisitionNavigationActionResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 49;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 3;
            } else {
                int i7 = 2 % 2;
            }
            acquisitionNavigationActionResponse = null;
        }
        this(acquisitionNavigationActionResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponse = this.actions;
        StringBuilder sb = new StringBuilder("AcquisitionNavigationResponse(actions=");
        sb.append(acquisitionNavigationActionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponse = this.actions;
        if (acquisitionNavigationActionResponse != null) {
            return acquisitionNavigationActionResponse.hashCode();
        }
        int i5 = i3 + 101;
        int i6 = i5 % 128;
        IsEnabledMessageCompanion = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 101;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return 0;
    }

    public final AcquisitionNavigationActionResponse getActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponse = this.actions;
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionNavigationActionResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionNavigationResponse)) {
            int i4 = FlutterError + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.actions, ((AcquisitionNavigationResponse) other).actions)) {
            return true;
        }
        int i6 = FlutterError + 121;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionNavigationResponse copy(AcquisitionNavigationActionResponse actions) {
        int i = 2 % 2;
        AcquisitionNavigationResponse acquisitionNavigationResponse = new AcquisitionNavigationResponse(actions);
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionNavigationResponse;
    }

    public final AcquisitionNavigationActionResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionNavigationActionResponse acquisitionNavigationActionResponse = this.actions;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionNavigationActionResponse;
    }

    public static /* synthetic */ AcquisitionNavigationResponse copy$default(AcquisitionNavigationResponse acquisitionNavigationResponse, AcquisitionNavigationActionResponse acquisitionNavigationActionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            acquisitionNavigationActionResponse = acquisitionNavigationResponse.actions;
            int i5 = i4 + 7;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return acquisitionNavigationResponse.copy(acquisitionNavigationActionResponse);
    }

    public AcquisitionNavigationResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
