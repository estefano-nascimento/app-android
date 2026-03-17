package io.ktor.util;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lorg/slf4j/Logger;", "", Constants.EXCEPTION, "", com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(Lorg/slf4j/Logger;Ljava/lang/Throwable;)V"}, k = 2, mv = {1, 4, 1})
public final class LoggingKt {
    public static final void error(Logger logger, Throwable th) {
        Intrinsics.checkNotNullParameter(logger, "");
        Intrinsics.checkNotNullParameter(th, "");
        String message = th.getMessage();
        if (message == null) {
            StringBuilder sb = new StringBuilder("Exception of type ");
            sb.append(th.getClass());
            message = sb.toString();
        }
        logger.ColorUtils(message, th);
    }
}
