package br.com.xpinc.mobile.soma.cards;

import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardIconContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCardFooterContent {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<SomaXPCardIconContent> ColorUtilsCompanion;
    private final List<SomaXpCardButtonContent> IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        List<SomaXPCardIconContent> list = this.ColorUtilsCompanion;
        String str = this.ColorUtils;
        List<SomaXpCardButtonContent> list2 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("SomaXpCardFooterContent(ColorUtilsCompanion=");
        sb.append(list);
        sb.append(", ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<SomaXPCardIconContent> list = this.ColorUtilsCompanion;
        int iHashCode = 0;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        String str = this.ColorUtils;
        if (str != null) {
            int i4 = FlutterError + 97;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtils;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaXPCardIconContent> IsEnabledMessageCompanion() {
        List<SomaXPCardIconContent> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.ColorUtilsCompanion;
            int i4 = 30 / 0;
        } else {
            list = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<SomaXpCardButtonContent> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<SomaXpCardButtonContent> list = this.IsEnabledMessageCompanion;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
        return list;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof SomaXpCardFooterContent)) {
            int i4 = ColorUtils + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaXpCardFooterContent somaXpCardFooterContent = (SomaXpCardFooterContent) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaXpCardFooterContent.ColorUtilsCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, somaXpCardFooterContent.ColorUtils)) {
            int i6 = ColorUtils + 49;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpCardFooterContent.IsEnabledMessageCompanion)) {
            return true;
        }
        int i8 = FlutterError + 125;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
