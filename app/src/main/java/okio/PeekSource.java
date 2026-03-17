package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lokio/PeekSource;", "Lokio/Source;", "Lokio/BufferedSource;", "p0", "<init>", "(Lokio/BufferedSource;)V", "", "close", "()V", "Lokio/Buffer;", "", "p1", "read", "(Lokio/Buffer;J)J", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "ColorUtilsCompanion", "Lokio/Buffer;", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "Z", "", "FlutterError", "I", "Lokio/Segment;", "ColorUtils", "Lokio/Segment;", "J", "Messages_gKt", "Lokio/BufferedSource;", "ToggleMessage"}, k = 1, mv = {1, 4, 1})
public final class PeekSource implements Source {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Segment FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Buffer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private long ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final BufferedSource ToggleMessage;

    public PeekSource(BufferedSource bufferedSource) {
        Intrinsics.checkNotNullParameter(bufferedSource, "");
        this.ToggleMessage = bufferedSource;
        Buffer isEnabledMessage = bufferedSource.getIsEnabledMessage();
        this.IsEnabledMessageCompanion = isEnabledMessage;
        this.FlutterError = isEnabledMessage.head;
        Segment segment = isEnabledMessage.head;
        this.ColorUtilsCompanion = segment != null ? segment.pos : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0026, code lost:
    
        if (r3 == r4.pos) goto L47;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(okio.Buffer r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L8d
            boolean r3 = r8.IsEnabledMessage
            r3 = r3 ^ 1
            if (r3 == 0) goto L7f
            okio.Segment r3 = r8.FlutterError
            if (r3 == 0) goto L37
            okio.Buffer r4 = r8.IsEnabledMessageCompanion
            okio.Segment r4 = r4.head
            if (r3 != r4) goto L29
            int r3 = r8.ColorUtilsCompanion
            okio.Buffer r4 = r8.IsEnabledMessageCompanion
            okio.Segment r4 = r4.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.pos
            if (r3 != r4) goto L29
            goto L37
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L37:
            if (r2 != 0) goto L3a
            return r0
        L3a:
            okio.BufferedSource r0 = r8.ToggleMessage
            long r1 = r8.ColorUtils
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.ToggleMessage(r1)
            if (r0 != 0) goto L4a
            r9 = -1
            return r9
        L4a:
            okio.Segment r0 = r8.FlutterError
            if (r0 != 0) goto L65
            okio.Buffer r0 = r8.IsEnabledMessageCompanion
            okio.Segment r0 = r0.head
            if (r0 == 0) goto L65
            okio.Buffer r0 = r8.IsEnabledMessageCompanion
            okio.Segment r0 = r0.head
            r8.FlutterError = r0
            okio.Buffer r0 = r8.IsEnabledMessageCompanion
            okio.Segment r0 = r0.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.pos
            r8.ColorUtilsCompanion = r0
        L65:
            okio.Buffer r0 = r8.IsEnabledMessageCompanion
            long r0 = r0.size
            long r2 = r8.ColorUtils
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            okio.Buffer r2 = r8.IsEnabledMessageCompanion
            long r4 = r8.ColorUtils
            r3 = r9
            r6 = r10
            r2.ColorUtilsCompanion(r3, r4, r6)
            long r0 = r8.ColorUtils
            long r0 = r0 + r10
            r8.ColorUtils = r0
            return r10
        L7f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L8d:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "byteCount < 0: "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.read(okio.Buffer, long):long");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.ToggleMessage.getIsEnabledMessageCompanion();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.IsEnabledMessage = true;
    }
}
