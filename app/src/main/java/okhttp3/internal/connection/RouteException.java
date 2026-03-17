package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class RouteException extends RuntimeException {
    private IOException firstException;
    private IOException lastException;

    RouteException(IOException iOException) {
        super(iOException);
        this.firstException = iOException;
        this.lastException = iOException;
    }

    final void addConnectException(IOException iOException) {
        Util.addSuppressedIfPossible(this.firstException, iOException);
        this.lastException = iOException;
    }

    public final IOException getLastConnectException() {
        return this.lastException;
    }

    public final IOException getFirstConnectException() {
        return this.firstException;
    }
}
