package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lokio/Pipe$source$1;", "Lokio/Source;", "", "close", "()V", "Lokio/Buffer;", "p0", "", "p1", "read", "(Lokio/Buffer;J)J", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "FlutterError", "Lokio/Timeout;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 1})
public final class Pipe$source$1 implements Source {
    final /* synthetic */ Pipe ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Timeout IsEnabledMessageCompanion;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.ColorUtilsCompanion.ColorUtils) {
            this.ColorUtilsCompanion.ToggleMessage = true;
            Buffer buffer = this.ColorUtilsCompanion.ColorUtils;
            if (buffer != null) {
                buffer.notifyAll();
                Unit unit = Unit.INSTANCE;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
            }
        }
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        synchronized (this.ColorUtilsCompanion.ColorUtils) {
            if (!(!this.ColorUtilsCompanion.ToggleMessage)) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.ColorUtilsCompanion.FlutterError) {
                throw new IOException("canceled");
            }
            while (this.ColorUtilsCompanion.ColorUtils.size == 0) {
                if (this.ColorUtilsCompanion.ToggleMessageCompanion) {
                    return -1L;
                }
                this.IsEnabledMessageCompanion.waitUntilNotified(this.ColorUtilsCompanion.ColorUtils);
                if (this.ColorUtilsCompanion.FlutterError) {
                    throw new IOException("canceled");
                }
            }
            long j = this.ColorUtilsCompanion.ColorUtils.read(p0, p1);
            Buffer buffer = this.ColorUtilsCompanion.ColorUtils;
            if (buffer != null) {
                buffer.notifyAll();
                return j;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout, reason: from getter */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
