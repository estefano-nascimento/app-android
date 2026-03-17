package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nR\u0016\u0010\u0019\u001a\u00020\u00018\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lokio/ForwardingTimeout;", "Lokio/Timeout;", "p0", "<init>", "(Lokio/Timeout;)V", "clearDeadline", "()Lokio/Timeout;", "clearTimeout", "", "deadlineNanoTime", "()J", "(J)Lokio/Timeout;", "", "hasDeadline", "()Z", "", "throwIfReached", "()V", "Ljava/util/concurrent/TimeUnit;", "p1", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "(JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;", "timeoutNanos", "IsEnabledMessage", "Lokio/Timeout;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 1})
public class ForwardingTimeout extends Timeout {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Timeout ColorUtilsCompanion;

    public ForwardingTimeout(Timeout timeout) {
        Intrinsics.checkNotNullParameter(timeout, "");
        this.ColorUtilsCompanion = timeout;
    }

    @Override // okio.Timeout
    public Timeout timeout(long p0, TimeUnit p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        return this.ColorUtilsCompanion.timeout(p0, p1);
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: timeoutNanos */
    public long getTimeoutNanos() {
        return this.ColorUtilsCompanion.getTimeoutNanos();
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: hasDeadline */
    public boolean getHasDeadline() {
        return this.ColorUtilsCompanion.getHasDeadline();
    }

    @Override // okio.Timeout
    public long deadlineNanoTime() {
        return this.ColorUtilsCompanion.deadlineNanoTime();
    }

    @Override // okio.Timeout
    public Timeout deadlineNanoTime(long p0) {
        return this.ColorUtilsCompanion.deadlineNanoTime(p0);
    }

    @Override // okio.Timeout
    public Timeout clearTimeout() {
        return this.ColorUtilsCompanion.clearTimeout();
    }

    @Override // okio.Timeout
    public Timeout clearDeadline() {
        return this.ColorUtilsCompanion.clearDeadline();
    }

    @Override // okio.Timeout
    public void throwIfReached() throws IOException {
        this.ColorUtilsCompanion.throwIfReached();
    }
}
