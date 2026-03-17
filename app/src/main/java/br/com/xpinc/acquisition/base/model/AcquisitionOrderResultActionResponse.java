package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultActionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderResultActionResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionActionResponse androidAction;

    public AcquisitionOrderResultActionResponse(AcquisitionActionResponse acquisitionActionResponse) {
        Intrinsics.checkNotNullParameter(acquisitionActionResponse, "");
        this.androidAction = acquisitionActionResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        StringBuilder sb = new StringBuilder("AcquisitionOrderResultActionResponse(androidAction=");
        sb.append(acquisitionActionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.androidAction.hashCode();
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return acquisitionActionResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof AcquisitionOrderResultActionResponse) {
            if (!Intrinsics.areEqual(this.androidAction, ((AcquisitionOrderResultActionResponse) other).androidAction)) {
                return false;
            }
            int i4 = IsEnabledMessage + 65;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = IsEnabledMessage + 13;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionOrderResultActionResponse copy(AcquisitionActionResponse androidAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(androidAction, "");
        AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse = new AcquisitionOrderResultActionResponse(androidAction);
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionOrderResultActionResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionActionResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return acquisitionActionResponse;
    }

    public static /* synthetic */ AcquisitionOrderResultActionResponse copy$default(AcquisitionOrderResultActionResponse acquisitionOrderResultActionResponse, AcquisitionActionResponse acquisitionActionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
            acquisitionActionResponse = acquisitionOrderResultActionResponse.androidAction;
            int i6 = i3 + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return acquisitionOrderResultActionResponse.copy(acquisitionActionResponse);
    }
}
