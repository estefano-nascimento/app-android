package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\t"}, d2 = {"Lokio/Throttler;", "", "<init>", "()V", "", "p0", "(J)V", "IsEnabledMessageCompanion", "(J)J", "J", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 4, 1})
public final class Throttler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private long IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private long ColorUtils;
    private long IsEnabledMessageCompanion;

    private Throttler(long j) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        this.FlutterError = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    public Throttler() {
        this(System.nanoTime());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessageCompanion(long r19) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L7f
            monitor-enter(r18)
        Lb:
            long r6 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L7c
            long r8 = r1.ColorUtils     // Catch: java.lang.Throwable -> L7c
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 != 0) goto L16
            goto L35
        L16:
            long r8 = r1.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L7c
            long r8 = r8 - r6
            long r8 = java.lang.Math.max(r8, r4)     // Catch: java.lang.Throwable -> L7c
            long r10 = r1.FlutterError     // Catch: java.lang.Throwable -> L7c
            long r12 = r1.ColorUtils     // Catch: java.lang.Throwable -> L7c
            long r14 = r8 * r12
            r16 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r14 = r14 / r16
            long r14 = r10 - r14
            int r0 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r0 < 0) goto L37
            long r6 = r6 + r8
            long r8 = r2 * r16
            long r8 = r8 / r12
            long r6 = r6 + r8
            r1.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L7c
        L35:
            r14 = r2
            goto L63
        L37:
            long r4 = r1.IsEnabledMessage     // Catch: java.lang.Throwable -> L7c
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 < 0) goto L46
            long r10 = r10 * r16
            long r10 = r10 / r12
            long r6 = r6 + r10
            r1.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L7c
        L43:
            r4 = 0
            goto L63
        L46:
            long r14 = java.lang.Math.min(r4, r2)     // Catch: java.lang.Throwable -> L7c
            long r4 = r1.FlutterError     // Catch: java.lang.Throwable -> L7c
            long r10 = r14 - r4
            long r12 = r1.ColorUtils     // Catch: java.lang.Throwable -> L7c
            long r10 = r10 * r16
            long r10 = r10 / r12
            long r8 = r8 + r10
            r10 = 0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 != 0) goto L61
            long r4 = r4 * r16
            long r4 = r4 / r12
            long r6 = r6 + r4
            r1.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L7c
            goto L43
        L61:
            long r14 = -r8
            goto L43
        L63:
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 < 0) goto L69
            monitor-exit(r18)
            return r14
        L69:
            long r6 = -r14
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r10 = r6 / r8
            r0 = r1
            java.lang.Object r0 = (java.lang.Object) r0     // Catch: java.lang.Throwable -> L7c
            java.lang.Long.signum(r10)
            long r8 = r8 * r10
            long r6 = r6 - r8
            int r6 = (int) r6
            r0.wait(r10, r6)     // Catch: java.lang.Throwable -> L7c
            goto Lb
        L7c:
            r0 = move-exception
            monitor-exit(r18)
            throw r0
        L7f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Throttler.IsEnabledMessageCompanion(long):long");
    }
}
