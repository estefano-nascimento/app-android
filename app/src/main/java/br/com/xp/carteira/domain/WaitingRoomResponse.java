package br.com.xp.carteira.domain;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xp/carteira/domain/WaitingRoomResponse;", "", "", "enabled", "", "time", "position", "", Constants.TIMESTAMP, "<init>", "(ZIIJ)V", "component1", "()Z", "component2", "()I", "component3", "component4", "()J", "copy", "(ZIIJ)Lbr/com/xp/carteira/domain/WaitingRoomResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Z", "getEnabled", "I", "getTime", "getPosition", "J", "getTimestamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WaitingRoomResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean enabled;
    private final int position;
    private final int time;
    private final long timestamp;

    public WaitingRoomResponse(@Json(name = "enabled") boolean z, @Json(name = "time") int i, @Json(name = "position") int i2, @Json(name = Constants.TIMESTAMP) long j) {
        this.enabled = z;
        this.time = i;
        this.position = i2;
        this.timestamp = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WaitingRoomResponse(boolean z, int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = 0;
        if ((i3 & 1) != 0) {
            int i5 = FlutterError + 17;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            z = false;
        }
        int i7 = (i3 & 2) != 0 ? 0 : i;
        if ((i3 & 4) != 0) {
            int i8 = 2 % 2;
        } else {
            i4 = i2;
        }
        if ((i3 & 8) != 0) {
            int i9 = FlutterError + 97;
            IsEnabledMessage = i9 % 128;
            j = i9 % 2 != 0 ? 1L : 0L;
            int i10 = 2 % 2;
        }
        this(z, i7, i4, j);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.enabled;
        int i2 = this.time;
        int i3 = this.position;
        long j = this.timestamp;
        StringBuilder sb = new StringBuilder("WaitingRoomResponse(enabled=");
        sb.append(z);
        sb.append(", time=");
        sb.append(i2);
        sb.append(", position=");
        sb.append(i3);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((ResponseStatus$$ExternalSyntheticBackport0.m(this.enabled) * 31) + this.time) * 31) + this.position) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.timestamp);
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getTimestamp() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.timestamp;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return j;
    }

    public final int getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.time;
        int i6 = i3 + 107;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPosition() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.position;
        }
        throw null;
    }

    public final boolean getEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r9 instanceof br.com.xp.carteira.domain.WaitingRoomResponse)) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        r9 = (br.com.xp.carteira.domain.WaitingRoomResponse) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r8.enabled == r9.enabled) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r1 = r1 + 95;
        br.com.xp.carteira.domain.WaitingRoomResponse.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r8.time == r9.time) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r8.position == r9.position) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r8.timestamp == r9.timestamp) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r3 = r3 + 81;
        br.com.xp.carteira.domain.WaitingRoomResponse.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.domain.WaitingRoomResponse.IsEnabledMessage
            int r2 = r1 + 41
            int r3 = r2 % 128
            br.com.xp.carteira.domain.WaitingRoomResponse.FlutterError = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 27
            int r2 = r2 / r5
            if (r8 != r9) goto L19
            goto L18
        L16:
            if (r8 != r9) goto L19
        L18:
            return r4
        L19:
            boolean r2 = r9 instanceof br.com.xp.carteira.domain.WaitingRoomResponse
            r2 = r2 ^ r4
            if (r2 == 0) goto L1f
            return r5
        L1f:
            br.com.xp.carteira.domain.WaitingRoomResponse r9 = (br.com.xp.carteira.domain.WaitingRoomResponse) r9
            boolean r2 = r8.enabled
            boolean r6 = r9.enabled
            if (r2 == r6) goto L2f
            int r1 = r1 + 95
            int r9 = r1 % 128
            br.com.xp.carteira.domain.WaitingRoomResponse.FlutterError = r9
            int r1 = r1 % r0
            return r5
        L2f:
            int r1 = r8.time
            int r2 = r9.time
            if (r1 == r2) goto L36
            return r5
        L36:
            int r1 = r8.position
            int r2 = r9.position
            if (r1 == r2) goto L3d
            return r5
        L3d:
            long r1 = r8.timestamp
            long r6 = r9.timestamp
            int r9 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r9 == 0) goto L46
            return r5
        L46:
            int r3 = r3 + 81
            int r9 = r3 % 128
            br.com.xp.carteira.domain.WaitingRoomResponse.IsEnabledMessage = r9
            int r3 = r3 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.domain.WaitingRoomResponse.equals(java.lang.Object):boolean");
    }

    public final WaitingRoomResponse copy(@Json(name = "enabled") boolean enabled, @Json(name = "time") int time, @Json(name = "position") int position, @Json(name = Constants.TIMESTAMP) long timestamp) {
        int i = 2 % 2;
        WaitingRoomResponse waitingRoomResponse = new WaitingRoomResponse(enabled, time, position, timestamp);
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return waitingRoomResponse;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.timestamp;
        int i4 = i2 + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return j;
        }
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.position;
            int i5 = 54 / 0;
        } else {
            i = this.position;
        }
        int i6 = i3 + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.time;
        int i6 = i2 + 19;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ WaitingRoomResponse copy$default(WaitingRoomResponse waitingRoomResponse, boolean z, int i, int i2, long j, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            z = waitingRoomResponse.enabled;
        }
        boolean z2 = z;
        if ((i3 & 2) != 0) {
            i = waitingRoomResponse.time;
        }
        int i5 = i;
        if ((i3 & 4) != 0) {
            int i6 = FlutterError + 85;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i2 = waitingRoomResponse.position;
            if (i7 != 0) {
                int i8 = 59 / 0;
            }
        }
        int i9 = i2;
        if ((i3 & 8) != 0) {
            int i10 = IsEnabledMessage + 9;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            j = waitingRoomResponse.timestamp;
        }
        return waitingRoomResponse.copy(z2, i5, i9, j);
    }

    public WaitingRoomResponse() {
        this(false, 0, 0, 0L, 15, null);
    }
}
