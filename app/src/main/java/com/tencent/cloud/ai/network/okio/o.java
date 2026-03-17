package com.tencent.cloud.ai.network.okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class o extends c {
    public final /* synthetic */ Socket ColorUtilsCompanion;

    public o(Socket socket) {
        this.ColorUtilsCompanion = socket;
    }

    @Override // com.tencent.cloud.ai.network.okio.c
    public final void ColorUtils() {
        try {
            this.ColorUtilsCompanion.close();
        } catch (AssertionError e) {
            if (!n.ColorUtils(e)) {
                throw e;
            }
            Logger logger = n.FlutterError;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder("Failed to close timed out socket ");
            sb.append(this.ColorUtilsCompanion);
            logger.log(level, sb.toString(), (Throwable) e);
        } catch (Exception e2) {
            Logger logger2 = n.FlutterError;
            Level level2 = Level.WARNING;
            StringBuilder sb2 = new StringBuilder("Failed to close timed out socket ");
            sb2.append(this.ColorUtilsCompanion);
            logger2.log(level2, sb2.toString(), (Throwable) e2);
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.c
    public final IOException ColorUtilsCompanion(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
