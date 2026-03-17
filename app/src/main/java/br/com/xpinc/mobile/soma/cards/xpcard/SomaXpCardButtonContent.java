package br.com.xpinc.mobile.soma.cards.xpcard;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "Z", "()Z", "Lbr/com/xpinc/mobile/soma/cards/xpcard/CardButtonStyle;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/cards/xpcard/CardButtonStyle;", "()Lbr/com/xpinc/mobile/soma/cards/xpcard/CardButtonStyle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCardButtonContent {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final boolean FlutterError;
    private final CardButtonStyle IsEnabledMessage;

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.ColorUtilsCompanion;
        boolean z = this.FlutterError;
        CardButtonStyle cardButtonStyle = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("SomaXpCardButtonContent(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", FlutterError=");
        sb.append(z);
        sb.append(", IsEnabledMessage=");
        sb.append(cardButtonStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.FlutterError;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + this.IsEnabledMessage.hashCode();
        int i4 = ToggleMessageCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return iHashCode;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CardButtonStyle IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardButtonStyle cardButtonStyle = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return cardButtonStyle;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaXpCardButtonContent)) {
            return false;
        }
        SomaXpCardButtonContent somaXpCardButtonContent = (SomaXpCardButtonContent) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpCardButtonContent.IsEnabledMessageCompanion) || !Intrinsics.areEqual(this.ColorUtilsCompanion, somaXpCardButtonContent.ColorUtilsCompanion)) {
            return false;
        }
        if (this.FlutterError == somaXpCardButtonContent.FlutterError) {
            return this.IsEnabledMessage == somaXpCardButtonContent.IsEnabledMessage;
        }
        int i4 = IsEnabledMessageCompanion + 83;
        ToggleMessageCompanion = i4 % 128;
        return i4 % 2 == 0;
    }
}
