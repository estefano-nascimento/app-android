package br.com.xpinc.widgets.shared.deeplink.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/widgets/shared/deeplink/model/DigitalAccountDeeplink;", "", "", "schema", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/widgets/shared/deeplink/model/DigitalAccountDeeplink;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink", "deeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountDeeplink {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String schema;

    public DigitalAccountDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.schema = str;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        String str = this.schema;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/");
        String string = sb.toString();
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.schema;
        StringBuilder sb = new StringBuilder("DigitalAccountDeeplink(schema=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.schema.hashCode();
            int i3 = 76 / 0;
        } else {
            iHashCode = this.schema.hashCode();
        }
        int i4 = ColorUtils + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof DigitalAccountDeeplink)) {
            int i4 = ColorUtils + 41;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 80 / 0;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.schema, ((DigitalAccountDeeplink) other).schema)) {
            return true;
        }
        int i6 = IsEnabledMessage + 33;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final DigitalAccountDeeplink copy(String schema) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schema, "");
        DigitalAccountDeeplink digitalAccountDeeplink = new DigitalAccountDeeplink(schema);
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountDeeplink;
    }

    public static /* synthetic */ DigitalAccountDeeplink copy$default(DigitalAccountDeeplink digitalAccountDeeplink, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 11;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 55;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str2 = digitalAccountDeeplink.schema;
                throw null;
            }
            str = digitalAccountDeeplink.schema;
        }
        DigitalAccountDeeplink digitalAccountDeeplinkCopy = digitalAccountDeeplink.copy(str);
        int i7 = ColorUtils + 93;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return digitalAccountDeeplinkCopy;
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.schema;
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
