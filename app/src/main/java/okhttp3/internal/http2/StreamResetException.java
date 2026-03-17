package okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    public StreamResetException(ErrorCode errorCode) {
        StringBuilder sb = new StringBuilder("stream was reset: ");
        sb.append(errorCode);
        super(sb.toString());
        this.errorCode = errorCode;
    }
}
