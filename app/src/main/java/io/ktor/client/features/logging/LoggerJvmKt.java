package io.ktor.client.features.logging;

import io.ktor.client.HttpClient;
import io.ktor.client.features.logging.Logger;
import io.ktor.util.KtorExperimentalAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003"}, d2 = {"Lio/ktor/client/features/logging/Logger$Companion;", "Lio/ktor/client/features/logging/Logger;", "getANDROID", "(Lio/ktor/client/features/logging/Logger$Companion;)Lio/ktor/client/features/logging/Logger;", "getANDROID$annotations", "(Lio/ktor/client/features/logging/Logger$Companion;)V", "ANDROID", "getDEFAULT", "DEFAULT"}, k = 2, mv = {1, 4, 1})
public final class LoggerJvmKt {
    @KtorExperimentalAPI
    public static /* synthetic */ void getANDROID$annotations(Logger.Companion companion) {
    }

    public static final Logger getDEFAULT(Logger.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return new Logger() { // from class: io.ktor.client.features.logging.LoggerJvmKt$DEFAULT$1
            private final org.slf4j.Logger delegate;

            {
                org.slf4j.Logger loggerColorUtils = LoggerFactory.ColorUtils(HttpClient.class);
                Intrinsics.checkNotNull(loggerColorUtils);
                this.delegate = loggerColorUtils;
            }

            @Override // io.ktor.client.features.logging.Logger
            public final void log(String message) {
                Intrinsics.checkNotNullParameter(message, "");
                this.delegate.ColorUtils(message);
            }
        };
    }

    public static final Logger getANDROID(Logger.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return new MessageLengthLimitingLogger(0, 0, null, 7, null);
    }
}
