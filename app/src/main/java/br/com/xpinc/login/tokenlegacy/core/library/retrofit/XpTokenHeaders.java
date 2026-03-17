package br.com.xpinc.login.tokenlegacy.core.library.retrofit;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/retrofit/XpTokenHeaders;", "", "", "", "p0", "<init>", "(Ljava/util/Map;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/Map;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XpTokenHeaders {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<String, String> ColorUtilsCompanion;

    private XpTokenHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtilsCompanion = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XpTokenHeaders(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            map = MapsKt.emptyMap();
            int i4 = ColorUtilsCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this(map);
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, String> map = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("XpTokenHeaders(ColorUtilsCompanion=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.hashCode();
            throw null;
        }
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i3 = ColorUtilsCompanion + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof XpTokenHeaders)) {
            int i5 = i3 + 33;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 41 / 0;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((XpTokenHeaders) p0).ColorUtilsCompanion)) {
            return true;
        }
        int i7 = FlutterError + 103;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public XpTokenHeaders() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
