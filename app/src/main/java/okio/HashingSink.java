package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lokio/HashingSink;", "Lokio/ForwardingSink;", "Lokio/Sink;", "Lokio/Buffer;", "p0", "", "p1", "", "write", "(Lokio/Buffer;J)V", "Ljavax/crypto/Mac;", "FlutterError", "Ljavax/crypto/Mac;", "Ljava/security/MessageDigest;", "IsEnabledMessageCompanion", "Ljava/security/MessageDigest;", "Companion"}, k = 1, mv = {1, 4, 1})
public final class HashingSink extends ForwardingSink implements Sink {
    private final Mac FlutterError;
    private final MessageDigest IsEnabledMessageCompanion;

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        Util.IsEnabledMessageCompanion(p0.size, 0L, p1);
        Segment segment = p0.head;
        Intrinsics.checkNotNull(segment);
        long j = 0;
        while (j < p1) {
            int iMin = (int) Math.min(p1 - j, segment.limit - segment.pos);
            MessageDigest messageDigest = this.IsEnabledMessageCompanion;
            if (messageDigest != null) {
                messageDigest.update(segment.data, segment.pos, iMin);
            } else {
                Mac mac = this.FlutterError;
                Intrinsics.checkNotNull(mac);
                mac.update(segment.data, segment.pos, iMin);
            }
            j += (long) iMin;
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        }
        super.write(p0, p1);
    }
}
