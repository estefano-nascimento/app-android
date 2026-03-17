package br.com.xpinc.mobile.soma.cards.xpcard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u000f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardBodyItemContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "ToggleMessageCompanion", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXPCardBodyItemContent {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final String ColorUtilsCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Integer IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.ColorUtils;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.FlutterError;
        Integer num = this.IsEnabledMessageCompanion;
        String str5 = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("SomaXPCardBodyItemContent(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str3);
        sb.append(", FlutterError=");
        sb.append(str4);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(num);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1 r3 r4 r5
      0x0034: PHI (r1v18 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v5 int) = (r5v0 int), (r5v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r1 r3 r5
      0x0032: PHI (r1v6 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r5v1 int) = (r5v0 int), (r5v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyItemContent.WakelockPlusApiCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyItemContent.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L21
            java.lang.String r1 = r9.IsEnabledMessage
            int r1 = r1.hashCode()
            java.lang.String r3 = r9.ColorUtils
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.ColorUtilsCompanion
            r5 = 1
            if (r4 != 0) goto L34
            goto L32
        L21:
            java.lang.String r1 = r9.IsEnabledMessage
            int r1 = r1.hashCode()
            java.lang.String r3 = r9.ColorUtils
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.ColorUtilsCompanion
            r5 = r2
            if (r4 != 0) goto L34
        L32:
            r4 = r2
            goto L38
        L34:
            int r4 = r4.hashCode()
        L38:
            java.lang.String r6 = r9.FlutterError
            if (r6 != 0) goto L3e
            r6 = r2
            goto L4b
        L3e:
            int r6 = r6.hashCode()
            int r7 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyItemContent.WakelockPlusApiCompanion
            int r7 = r7 + 21
            int r8 = r7 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyItemContent.ToggleMessage = r8
            int r7 = r7 % r0
        L4b:
            java.lang.Integer r0 = r9.IsEnabledMessageCompanion
            if (r0 != 0) goto L50
            goto L54
        L50:
            int r2 = r0.hashCode()
        L54:
            java.lang.String r0 = r9.WakelockPlusApiCompanion
            if (r0 == 0) goto L5c
            int r5 = r0.hashCode()
        L5c:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r5
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXPCardBodyItemContent.hashCode():int");
    }

    public final Integer ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.IsEnabledMessageCompanion;
        int i5 = i3 + 59;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = this.WakelockPlusApiCompanion;
        int i5 = i3 + 9;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.FlutterError;
        int i4 = i3 + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtils;
        int i5 = i3 + 113;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 119;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof SomaXPCardBodyItemContent)) {
            int i3 = ToggleMessage + 5;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        SomaXPCardBodyItemContent somaXPCardBodyItemContent = (SomaXPCardBodyItemContent) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessage, somaXPCardBodyItemContent.IsEnabledMessage) || !Intrinsics.areEqual(this.ColorUtils, somaXPCardBodyItemContent.ColorUtils)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaXPCardBodyItemContent.ColorUtilsCompanion)) {
            int i5 = WakelockPlusApiCompanion + 115;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, somaXPCardBodyItemContent.FlutterError)) {
            int i7 = WakelockPlusApiCompanion + 51;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXPCardBodyItemContent.IsEnabledMessageCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanion, somaXPCardBodyItemContent.WakelockPlusApiCompanion)) {
            return true;
        }
        int i9 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }
}
