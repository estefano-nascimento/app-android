package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011J\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lokio/HashingSource;", "Lokio/ForwardingSource;", "Lokio/Source;", "Lokio/Buffer;", "p0", "", "p1", "read", "(Lokio/Buffer;J)J", "Ljavax/crypto/Mac;", "IsEnabledMessage", "Ljavax/crypto/Mac;", "IsEnabledMessageCompanion", "Ljava/security/MessageDigest;", "FlutterError", "Ljava/security/MessageDigest;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 4, 1})
public final class HashingSource extends ForwardingSource implements Source {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MessageDigest ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Mac IsEnabledMessageCompanion;

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        long j = super.read(p0, p1);
        if (j != -1) {
            long j2 = p0.size - j;
            long j3 = p0.size;
            Segment segment = p0.head;
            Intrinsics.checkNotNull(segment);
            while (j3 > j2) {
                segment = segment.prev;
                Intrinsics.checkNotNull(segment);
                j3 -= (long) (segment.limit - segment.pos);
            }
            while (j3 < p0.size) {
                int i = (int) ((((long) segment.pos) + j2) - j3);
                MessageDigest messageDigest = this.ColorUtilsCompanion;
                if (messageDigest != null) {
                    messageDigest.update(segment.data, i, segment.limit - i);
                } else {
                    Mac mac = this.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNull(mac);
                    mac.update(segment.data, i, segment.limit - i);
                }
                j3 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                j2 = j3;
            }
        }
        return j;
    }
}
