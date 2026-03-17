package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;", "", "", "description", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PortabilityWidgetStatusResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String description;
    private final String state;

    public PortabilityWidgetStatusResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.description = str;
        this.state = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.state;
        StringBuilder sb = new StringBuilder("PortabilityWidgetStatusResponse(description=");
        sb.append(str);
        sb.append(", state=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.description.hashCode() % 40) << this.state.hashCode() : (this.description.hashCode() * 31) + this.state.hashCode();
        int i3 = ColorUtilsCompanion + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.state;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 109;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof PortabilityWidgetStatusResponse)) {
            int i3 = ColorUtilsCompanion + 17;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponse = (PortabilityWidgetStatusResponse) other;
        if (!Intrinsics.areEqual(this.description, portabilityWidgetStatusResponse.description)) {
            int i5 = ColorUtilsCompanion + 41;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.state, portabilityWidgetStatusResponse.state)) {
            return true;
        }
        int i7 = ColorUtils + 23;
        ColorUtilsCompanion = i7 % 128;
        return i7 % 2 == 0;
    }

    public final PortabilityWidgetStatusResponse copy(String description, String state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(state, "");
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponse = new PortabilityWidgetStatusResponse(description, state);
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return portabilityWidgetStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.state;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PortabilityWidgetStatusResponse copy$default(PortabilityWidgetStatusResponse portabilityWidgetStatusResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = portabilityWidgetStatusResponse.description;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 107;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = portabilityWidgetStatusResponse.state;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = portabilityWidgetStatusResponse.state;
            int i6 = i3 + 53;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 5 % 4;
            }
        }
        PortabilityWidgetStatusResponse portabilityWidgetStatusResponseCopy = portabilityWidgetStatusResponse.copy(str, str2);
        int i8 = ColorUtils + 51;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return portabilityWidgetStatusResponseCopy;
    }
}
