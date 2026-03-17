package br.com.xpinc.acquisition.base.model.toolbar;

import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "component", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;)Lbr/com/xpinc/acquisition/base/model/toolbar/AcquisitionToolbarTitleComponentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "getComponent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarTitleComponentResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionComponentResponse component;

    public AcquisitionToolbarTitleComponentResponse(AcquisitionComponentResponse acquisitionComponentResponse) {
        this.component = acquisitionComponentResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionToolbarTitleComponentResponse(AcquisitionComponentResponse acquisitionComponentResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            acquisitionComponentResponse = null;
        }
        this(acquisitionComponentResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionComponentResponse acquisitionComponentResponse = this.component;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarTitleComponentResponse(component=");
        sb.append(acquisitionComponentResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionComponentResponse acquisitionComponentResponse = this.component;
        int iHashCode = acquisitionComponentResponse == null ? 0 : acquisitionComponentResponse.hashCode();
        int i3 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentResponse getComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionComponentResponse acquisitionComponentResponse = this.component;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentResponse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            return (other instanceof AcquisitionToolbarTitleComponentResponse) && Intrinsics.areEqual(this.component, ((AcquisitionToolbarTitleComponentResponse) other).component);
        }
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final AcquisitionToolbarTitleComponentResponse copy(AcquisitionComponentResponse component) {
        int i = 2 % 2;
        AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse = new AcquisitionToolbarTitleComponentResponse(component);
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarTitleComponentResponse;
    }

    public final AcquisitionComponentResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.component;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionToolbarTitleComponentResponse copy$default(AcquisitionToolbarTitleComponentResponse acquisitionToolbarTitleComponentResponse, AcquisitionComponentResponse acquisitionComponentResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 17;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                AcquisitionComponentResponse acquisitionComponentResponse2 = acquisitionToolbarTitleComponentResponse.component;
                throw null;
            }
            acquisitionComponentResponse = acquisitionToolbarTitleComponentResponse.component;
        }
        return acquisitionToolbarTitleComponentResponse.copy(acquisitionComponentResponse);
    }

    public AcquisitionToolbarTitleComponentResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
