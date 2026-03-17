package okio;

import java.io.InterruptedIOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lokio/Throttler$source$1;", "Lokio/ForwardingSource;", "Lokio/Buffer;", "p0", "", "p1", "read", "(Lokio/Buffer;J)J"}, k = 1, mv = {1, 4, 1})
public final class Throttler$source$1 extends ForwardingSource {
    final /* synthetic */ Throttler IsEnabledMessage;

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer p0, long p1) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            return super.read(p0, this.IsEnabledMessage.IsEnabledMessageCompanion(p1));
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
