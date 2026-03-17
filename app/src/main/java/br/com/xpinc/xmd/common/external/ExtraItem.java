package br.com.xpinc.xmd.common.external;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/xmd/common/external/ExtraItem;", "", "Lbr/com/xpinc/xmd/common/external/XMDExtractorType;", "p0", "", "Lbr/com/xpinc/xmd/common/external/ExtraValue;", "p1", "<init>", "(Lbr/com/xpinc/xmd/common/external/XMDExtractorType;Ljava/util/List;)V"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ExtraItem {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final List<ExtraValue> FlutterError;
    public final XMDExtractorType IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        XMDExtractorType xMDExtractorType = this.IsEnabledMessageCompanion;
        List<ExtraValue> list = this.FlutterError;
        StringBuilder sb = new StringBuilder("ExtraItem(key=");
        sb.append(xMDExtractorType);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.FlutterError.hashCode() + (this.IsEnabledMessageCompanion.hashCode() * 31);
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            int i2 = ColorUtils + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(obj instanceof ExtraItem)) {
            return false;
        }
        ExtraItem extraItem = (ExtraItem) obj;
        if (this.IsEnabledMessageCompanion != extraItem.IsEnabledMessageCompanion) {
            return false;
        }
        if (Intrinsics.areEqual(this.FlutterError, extraItem.FlutterError)) {
            return true;
        }
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public ExtraItem(XMDExtractorType xMDExtractorType, List<ExtraValue> list) {
        Intrinsics.checkNotNullParameter(xMDExtractorType, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = xMDExtractorType;
        this.FlutterError = list;
    }
}
