package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lokio/Throttler$sink$1;", "Lokio/ForwardingSink;", "Lokio/Buffer;", "p0", "", "p1", "", "write", "(Lokio/Buffer;J)V"}, k = 1, mv = {1, 4, 1})
public final class Throttler$sink$1 extends ForwardingSink {
    final /* synthetic */ Throttler IsEnabledMessage;

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer p0, long p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        while (p1 > 0) {
            try {
                long jIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p1);
                super.write(p0, jIsEnabledMessageCompanion);
                p1 -= jIsEnabledMessageCompanion;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
        }
    }
}
