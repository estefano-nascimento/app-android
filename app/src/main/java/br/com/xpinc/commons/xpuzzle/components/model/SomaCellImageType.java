package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "", "", "type", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;", "data", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageTypeData;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellImageType {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final SomaCellImageTypeData data;
    private final String type;

    public SomaCellImageType(@JsonProperty("type") String str, @JsonProperty("data") SomaCellImageTypeData somaCellImageTypeData) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
        this.data = somaCellImageTypeData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellImageType(String str, SomaCellImageTypeData somaCellImageTypeData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 7;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 77;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            somaCellImageTypeData = null;
        }
        this(str, somaCellImageTypeData);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        SomaCellImageTypeData somaCellImageTypeData = this.data;
        StringBuilder sb = new StringBuilder("SomaCellImageType(type=");
        sb.append(str);
        sb.append(", data=");
        sb.append(somaCellImageTypeData);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.type.hashCode();
        SomaCellImageTypeData somaCellImageTypeData = this.data;
        if (somaCellImageTypeData == null) {
            iHashCode = 1;
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = 0;
            }
        } else {
            iHashCode = somaCellImageTypeData.hashCode();
        }
        int i3 = (iHashCode2 * 31) + iHashCode;
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return i3;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final SomaCellImageTypeData getData() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaCellImageType)) {
            int i4 = ColorUtilsCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaCellImageType somaCellImageType = (SomaCellImageType) other;
        if (!Intrinsics.areEqual(this.type, somaCellImageType.type)) {
            int i6 = FlutterError + 49;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.data, somaCellImageType.data)) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 61;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaCellImageType copy(@JsonProperty("type") String type, @JsonProperty("data") SomaCellImageTypeData data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        SomaCellImageType somaCellImageType = new SomaCellImageType(type, data);
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return somaCellImageType;
    }

    public final SomaCellImageTypeData component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaCellImageType copy$default(SomaCellImageType somaCellImageType, String str, SomaCellImageTypeData somaCellImageTypeData, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 31;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 99;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = somaCellImageType.type;
            if (i7 != 0) {
                int i8 = 98 / 0;
            }
        }
        if ((i & 2) != 0) {
            somaCellImageTypeData = somaCellImageType.data;
        }
        return somaCellImageType.copy(str, somaCellImageTypeData);
    }

    public SomaCellImageType() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
