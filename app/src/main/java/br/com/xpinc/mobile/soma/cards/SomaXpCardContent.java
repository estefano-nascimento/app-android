package br.com.xpinc.mobile.soma.cards;

import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyContent;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardHeaderContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0013\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "ColorUtils", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "()Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "()Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyContent;", "FlutterError", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;", "()Lbr/com/xpinc/mobile/soma/cards/SomaXpCardFooterContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCardContent {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaXPCardHeaderContent IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaXpCardFooterContent IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaXPCardBodyContent FlutterError;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        SomaXPCardHeaderContent somaXPCardHeaderContent = this.IsEnabledMessageCompanion;
        SomaXPCardBodyContent somaXPCardBodyContent = this.FlutterError;
        SomaXpCardFooterContent somaXpCardFooterContent = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("SomaXpCardContent(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(somaXPCardHeaderContent);
        sb.append(", FlutterError=");
        sb.append(somaXPCardBodyContent);
        sb.append(", IsEnabledMessage=");
        sb.append(somaXpCardFooterContent);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            int i4 = i2 + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((iHashCode * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final SomaXPCardHeaderContent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaXPCardHeaderContent somaXPCardHeaderContent = this.IsEnabledMessageCompanion;
        int i4 = i2 + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return somaXPCardHeaderContent;
    }

    public final SomaXpCardFooterContent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final SomaXPCardBodyContent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        SomaXPCardBodyContent somaXPCardBodyContent = this.FlutterError;
        int i5 = i2 + 117;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return somaXPCardBodyContent;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            int i5 = i3 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(p0 instanceof SomaXpCardContent)) {
            return false;
        }
        SomaXpCardContent somaXpCardContent = (SomaXpCardContent) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaXpCardContent.ColorUtilsCompanion)) {
            int i7 = WakelockPlusApi + 61;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpCardContent.IsEnabledMessageCompanion)) {
            return Intrinsics.areEqual(this.FlutterError, somaXpCardContent.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, somaXpCardContent.IsEnabledMessage);
        }
        int i9 = WakelockPlusApi + 85;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
