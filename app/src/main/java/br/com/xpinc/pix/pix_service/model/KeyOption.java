package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "", "", "label", "value", "", "editable", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "Z", "getEditable", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KeyOption {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final boolean editable;
    private final String label;
    private final KeyOptionTypes type;
    private final String value;

    public KeyOption(String str, String str2, boolean z, KeyOptionTypes keyOptionTypes) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        this.label = str;
        this.value = str2;
        this.editable = z;
        this.type = keyOptionTypes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyOption(String str, String str2, boolean z, KeyOptionTypes keyOptionTypes, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 85;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(str, str2, z, keyOptionTypes);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        boolean z = this.editable;
        KeyOptionTypes keyOptionTypes = this.type;
        StringBuilder sb = new StringBuilder("KeyOption(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", editable=");
        sb.append(z);
        sb.append(", type=");
        sb.append(keyOptionTypes);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.label.hashCode();
        String str = this.value;
        if (str == null) {
            int i3 = ColorUtils + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i5 = ColorUtils + 93;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (((((iHashCode * 31) + i) * 31) + UByte$$ExternalSyntheticBackport0.m(this.editable)) * 31) + this.type.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        KeyOptionTypes keyOptionTypes = this.type;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return keyOptionTypes;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getEditable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.editable;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof KeyOption)) {
            int i4 = ColorUtils + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        KeyOption keyOption = (KeyOption) other;
        if (!Intrinsics.areEqual(this.label, keyOption.label)) {
            int i6 = ColorUtils + 83;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.value, keyOption.value)) {
            return false;
        }
        if (this.editable != keyOption.editable) {
            int i8 = ColorUtilsCompanion + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.type != keyOption.type) {
            int i10 = ColorUtilsCompanion + 95;
            ColorUtils = i10 % 128;
            return i10 % 2 == 0;
        }
        int i11 = ColorUtilsCompanion + 81;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    public final KeyOption copy(String label, String value, boolean editable, KeyOptionTypes type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(type, "");
        KeyOption keyOption = new KeyOption(label, value, editable, type);
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return keyOption;
    }

    public final KeyOptionTypes component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        KeyOptionTypes keyOptionTypes = this.type;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.editable;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ KeyOption copy$default(KeyOption keyOption, String str, String str2, boolean z, KeyOptionTypes keyOptionTypes, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 67;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = keyOption.label;
        }
        if ((i & 2) != 0) {
            str2 = keyOption.value;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            z = keyOption.editable;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 71;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            keyOptionTypes = keyOption.type;
        }
        return keyOption.copy(str, str2, z, keyOptionTypes);
    }
}
