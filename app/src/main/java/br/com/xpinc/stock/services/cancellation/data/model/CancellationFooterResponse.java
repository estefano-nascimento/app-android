package br.com.xpinc.stock.services.cancellation.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFooterResponse;", "", "", "button", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "checkbox", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;)Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFooterResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getButton", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "getCheckbox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationFooterResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String button;
    private final CancellationCheckboxResponse checkbox;

    public CancellationFooterResponse(String str, CancellationCheckboxResponse cancellationCheckboxResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        this.button = str;
        this.checkbox = cancellationCheckboxResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CancellationFooterResponse(String str, CancellationCheckboxResponse cancellationCheckboxResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 35;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 58 / 0;
            }
            int i5 = i2 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 3;
            } else {
                int i7 = 2 % 2;
            }
            cancellationCheckboxResponse = null;
        }
        this(str, cancellationCheckboxResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.button;
        CancellationCheckboxResponse cancellationCheckboxResponse = this.checkbox;
        StringBuilder sb = new StringBuilder("CancellationFooterResponse(button=");
        sb.append(str);
        sb.append(", checkbox=");
        sb.append(cancellationCheckboxResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.button.hashCode();
        CancellationCheckboxResponse cancellationCheckboxResponse = this.checkbox;
        if (cancellationCheckboxResponse == null) {
            int i2 = ColorUtilsCompanion + 97;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = cancellationCheckboxResponse.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final CancellationCheckboxResponse getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.checkbox;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.button;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CancellationFooterResponse)) {
            int i4 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        CancellationFooterResponse cancellationFooterResponse = (CancellationFooterResponse) other;
        if (!Intrinsics.areEqual(this.button, cancellationFooterResponse.button)) {
            return false;
        }
        if (Intrinsics.areEqual(this.checkbox, cancellationFooterResponse.checkbox)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 77;
        int i6 = i5 % 128;
        ColorUtilsCompanion = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 47;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CancellationFooterResponse copy(String button, CancellationCheckboxResponse checkbox) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(button, "");
        CancellationFooterResponse cancellationFooterResponse = new CancellationFooterResponse(button, checkbox);
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cancellationFooterResponse;
    }

    public final CancellationCheckboxResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        CancellationCheckboxResponse cancellationCheckboxResponse = this.checkbox;
        int i4 = i2 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationCheckboxResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.button;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CancellationFooterResponse copy$default(CancellationFooterResponse cancellationFooterResponse, String str, CancellationCheckboxResponse cancellationCheckboxResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = cancellationFooterResponse.button;
                throw null;
            }
            str = cancellationFooterResponse.button;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            cancellationCheckboxResponse = cancellationFooterResponse.checkbox;
        }
        return cancellationFooterResponse.copy(str, cancellationCheckboxResponse);
    }
}
