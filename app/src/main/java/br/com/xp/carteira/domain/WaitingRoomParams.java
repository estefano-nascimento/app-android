package br.com.xp.carteira.domain;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018JP\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lbr/com/xp/carteira/domain/WaitingRoomParams;", "", "enabled", "", "id", "", "privateKeyId", "time", "", "position", Constants.TIMESTAMP, "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "getPrivateKeyId", "getTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPosition", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)Lbr/com/xp/carteira/domain/WaitingRoomParams;", "equals", "other", "hashCode", "toString", "app_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WaitingRoomParams {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final String ColorUtils;
    private final Integer ColorUtilsCompanion;
    private final boolean FlutterError;
    private final Integer IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final Long ToggleMessageCompanion;

    public WaitingRoomParams(boolean z, String str, String str2, Integer num, Integer num2, Long l) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError = z;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtilsCompanion = num;
        this.IsEnabledMessage = num2;
        this.ToggleMessageCompanion = l;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WaitingRoomParams(boolean z, String str, String str2, Integer num, Integer num2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        Integer num3;
        Long l2;
        String str4 = "";
        if ((i & 2) != 0) {
            int i2 = Messages_gKt + 11;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            str3 = "";
        } else {
            str3 = str;
        }
        if ((i & 4) != 0) {
            int i4 = WakelockPlusApiCompanion + 75;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        } else {
            str4 = str2;
        }
        Integer num4 = (i & 8) != 0 ? 0 : num;
        if ((i & 16) != 0) {
            int i7 = WakelockPlusApiCompanion + 15;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            num3 = 0;
            int i9 = 2 % 2;
        } else {
            num3 = num2;
        }
        if ((i & 32) != 0) {
            l2 = 0L;
            int i10 = 2 % 2;
        } else {
            l2 = l;
        }
        this(z, str3, str4, num4, num3, l2);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.FlutterError;
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessageCompanion;
        Integer num = this.ColorUtilsCompanion;
        Integer num2 = this.IsEnabledMessage;
        Long l = this.ToggleMessageCompanion;
        StringBuilder sb = new StringBuilder("WaitingRoomParams(enabled=");
        sb.append(z);
        sb.append(", id=");
        sb.append(str);
        sb.append(", privateKeyId=");
        sb.append(str2);
        sb.append(", time=");
        sb.append(num);
        sb.append(", position=");
        sb.append(num2);
        sb.append(", timestamp=");
        sb.append(l);
        sb.append(")");
        String string = sb.toString();
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1 r3 r4 r5
      0x003e: PHI (r1v18 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r5v3 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r1 r3 r4
      0x003c: PHI (r1v6 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.domain.WaitingRoomParams.Messages_gKt
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xp.carteira.domain.WaitingRoomParams.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L26
            boolean r1 = r9.FlutterError
            int r1 = br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0.m(r1)
            java.lang.String r3 = r9.ColorUtils
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.IsEnabledMessageCompanion
            int r4 = r4.hashCode()
            java.lang.Integer r5 = r9.ColorUtilsCompanion
            if (r5 != 0) goto L3e
            goto L3c
        L26:
            boolean r1 = r9.FlutterError
            int r1 = br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0.m(r1)
            java.lang.String r3 = r9.ColorUtils
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.IsEnabledMessageCompanion
            int r4 = r4.hashCode()
            java.lang.Integer r5 = r9.ColorUtilsCompanion
            if (r5 != 0) goto L3e
        L3c:
            r5 = r2
            goto L42
        L3e:
            int r5 = r5.hashCode()
        L42:
            java.lang.Integer r6 = r9.IsEnabledMessage
            if (r6 != 0) goto L51
            int r6 = br.com.xp.carteira.domain.WaitingRoomParams.WakelockPlusApiCompanion
            int r6 = r6 + 13
            int r7 = r6 % 128
            br.com.xp.carteira.domain.WaitingRoomParams.Messages_gKt = r7
            int r6 = r6 % r0
            r6 = r2
            goto L55
        L51:
            int r6 = r6.hashCode()
        L55:
            java.lang.Long r7 = r9.ToggleMessageCompanion
            if (r7 == 0) goto L6e
            int r2 = br.com.xp.carteira.domain.WaitingRoomParams.WakelockPlusApiCompanion
            int r2 = r2 + 51
            int r8 = r2 % 128
            br.com.xp.carteira.domain.WaitingRoomParams.Messages_gKt = r8
            int r2 = r2 % r0
            if (r2 == 0) goto L69
            int r2 = r7.hashCode()
            goto L6e
        L69:
            r7.hashCode()
            r0 = 0
            throw r0
        L6e:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.domain.WaitingRoomParams.hashCode():int");
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 1;
            WakelockPlusApiCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof WaitingRoomParams)) {
            return false;
        }
        WaitingRoomParams waitingRoomParams = (WaitingRoomParams) other;
        if (this.FlutterError != waitingRoomParams.FlutterError) {
            int i6 = i3 + 31;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, waitingRoomParams.ColorUtils) || !Intrinsics.areEqual(this.IsEnabledMessageCompanion, waitingRoomParams.IsEnabledMessageCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, waitingRoomParams.ColorUtilsCompanion)) {
            return Intrinsics.areEqual(this.IsEnabledMessage, waitingRoomParams.IsEnabledMessage) && !(Intrinsics.areEqual(this.ToggleMessageCompanion, waitingRoomParams.ToggleMessageCompanion) ^ true);
        }
        int i8 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    private static WaitingRoomParams ColorUtilsCompanion(boolean z, String str, String str2, Integer num, Integer num2, Long l) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        WaitingRoomParams waitingRoomParams = new WaitingRoomParams(z, str, str2, num, num2, l);
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return waitingRoomParams;
    }

    public static /* synthetic */ WaitingRoomParams copy$default(WaitingRoomParams waitingRoomParams, boolean z, String str, String str2, Integer num, Integer num2, Long l, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 113;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            z = waitingRoomParams.FlutterError;
            int i5 = i4 + 75;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = WakelockPlusApiCompanion + 119;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            str = waitingRoomParams.ColorUtils;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = waitingRoomParams.IsEnabledMessageCompanion;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            num = waitingRoomParams.ColorUtilsCompanion;
        }
        Integer num3 = num;
        if ((i & 16) != 0) {
            num2 = waitingRoomParams.IsEnabledMessage;
        }
        Integer num4 = num2;
        if ((i & 32) != 0) {
            l = waitingRoomParams.ToggleMessageCompanion;
        }
        return ColorUtilsCompanion(z, str3, str4, num3, num4, l);
    }
}
