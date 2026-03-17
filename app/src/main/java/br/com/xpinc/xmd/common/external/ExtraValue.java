package br.com.xpinc.xmd.common.external;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/xmd/common/external/ExtraValue;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ExtraValue {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final String ColorUtilsCompanion;
    public final String FlutterError;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        String str2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("ExtraValue(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.FlutterError.hashCode() + (this.ColorUtilsCompanion.hashCode() * 31);
        int i4 = IsEnabledMessage + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == obj) {
            int i6 = i4 + 7;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(obj instanceof ExtraValue)) {
            int i8 = i2 + 69;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        ExtraValue extraValue = (ExtraValue) obj;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, extraValue.ColorUtilsCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.FlutterError, extraValue.FlutterError)) {
            return true;
        }
        int i10 = ColorUtils + 73;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public ExtraValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str;
        this.FlutterError = str2;
    }
}
