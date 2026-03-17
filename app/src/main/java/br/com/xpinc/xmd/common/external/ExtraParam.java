package br.com.xpinc.xmd.common.external;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/xmd/common/external/ExtraParam;", "", "", "Lbr/com/xpinc/xmd/common/external/ExtraItem;", "p0", "<init>", "(Ljava/util/List;)V"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ExtraParam {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final List<ExtraItem> IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        List<ExtraItem> list = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ExtraParam(extraItems=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int i3 = FlutterError + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            int i2 = ColorUtilsCompanion + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(obj instanceof ExtraParam)) {
            int i4 = FlutterError + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ExtraParam) obj).IsEnabledMessageCompanion)) {
            int i6 = FlutterError + 101;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        int i7 = FlutterError + 123;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public ExtraParam(List<ExtraItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = list;
    }
}
