package br.com.xpinc.mobile.soma.cards.xpcard;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyItemContent;", "ColorUtils", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXPCardBodyContent {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<SomaXPCardBodyItemContent> ColorUtilsCompanion;

    public final String toString() {
        int i = 2 % 2;
        List<SomaXPCardBodyItemContent> list = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("SomaXPCardBodyContent(ColorUtilsCompanion=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 77 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<SomaXPCardBodyItemContent> IsEnabledMessage() {
        List<SomaXPCardBodyItemContent> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.ColorUtilsCompanion;
            int i4 = 21 / 0;
        } else {
            list = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return list;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtilsCompanion + 75;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof SomaXPCardBodyContent)) {
            int i3 = ColorUtilsCompanion + 21;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((SomaXPCardBodyContent) p0).ColorUtilsCompanion)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        return i4 % 2 != 0;
    }
}
