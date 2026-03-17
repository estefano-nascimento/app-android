package br.com.xpinc.commons.biometric.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/TypeResult;", "", "", "type", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/commons/biometric/model/TypeResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TypeResult {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String type;

    public TypeResult(@Json(name = "type") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        StringBuilder sb = new StringBuilder("TypeResult(type=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.type.hashCode();
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return iHashCode;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TypeResult)) {
            int i4 = FlutterError + 81;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!(!Intrinsics.areEqual(this.type, ((TypeResult) other).type))) {
            return true;
        }
        int i5 = ColorUtils + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final TypeResult copy(@Json(name = "type") String type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        TypeResult typeResult = new TypeResult(type);
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return typeResult;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ TypeResult copy$default(TypeResult typeResult, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 13;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 67;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = typeResult.type;
            if (i7 != 0) {
                int i8 = 90 / 0;
            }
        }
        return typeResult.copy(str);
    }
}
