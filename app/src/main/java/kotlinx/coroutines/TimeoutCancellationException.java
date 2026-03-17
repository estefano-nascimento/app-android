package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/coroutines/TimeoutCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "Lkotlinx/coroutines/CopyableThrowable;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Lkotlinx/coroutines/Job;", "p1", "(Ljava/lang/String;Lkotlinx/coroutines/Job;)V", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/Job;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimeoutCancellationException extends CancellationException implements CopyableThrowable<TimeoutCancellationException> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final transient Job ColorUtilsCompanion;

    public TimeoutCancellationException(String str, Job job) {
        super(str);
        this.ColorUtilsCompanion = job;
    }

    public TimeoutCancellationException(String str) {
        this(str, null);
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    public final /* synthetic */ Throwable createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.ColorUtilsCompanion);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }
}
