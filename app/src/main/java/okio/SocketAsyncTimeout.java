package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lokio/SocketAsyncTimeout;", "Lokio/AsyncTimeout;", "Ljava/net/Socket;", "p0", "<init>", "(Ljava/net/Socket;)V", "Ljava/io/IOException;", "newTimeoutException", "(Ljava/io/IOException;)Ljava/io/IOException;", "", "timedOut", "()V", "ColorUtils", "Ljava/net/Socket;", "FlutterError"}, k = 1, mv = {1, 4, 1})
final class SocketAsyncTimeout extends AsyncTimeout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Socket FlutterError;

    public SocketAsyncTimeout(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "");
        this.FlutterError = socket;
    }

    @Override // okio.AsyncTimeout
    protected final IOException newTimeoutException(IOException p0) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (p0 != null) {
            socketTimeoutException.initCause(p0);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    protected final void timedOut() {
        try {
            this.FlutterError.close();
        } catch (AssertionError e) {
            if (!Okio.IsEnabledMessage(e)) {
                throw e;
            }
            Logger logger = Okio__JvmOkioKt.IsEnabledMessage;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder("Failed to close timed out socket ");
            sb.append(this.FlutterError);
            logger.log(level, sb.toString(), (Throwable) e);
        } catch (Exception e2) {
            Logger logger2 = Okio__JvmOkioKt.IsEnabledMessage;
            Level level2 = Level.WARNING;
            StringBuilder sb2 = new StringBuilder("Failed to close timed out socket ");
            sb2.append(this.FlutterError);
            logger2.log(level2, sb2.toString(), (Throwable) e2);
        }
    }
}
