package io.ktor.client.features.logging;

import io.ktor.client.features.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003"}, d2 = {"Lio/ktor/client/features/logging/Logger$Companion;", "Lio/ktor/client/features/logging/Logger;", "getEMPTY", "(Lio/ktor/client/features/logging/Logger$Companion;)Lio/ktor/client/features/logging/Logger;", "EMPTY", "getSIMPLE", "SIMPLE"}, k = 2, mv = {1, 4, 1})
public final class LoggerKt {
    public static final Logger getSIMPLE(Logger.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return new SimpleLogger();
    }

    public static final Logger getEMPTY(Logger.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return new Logger() { // from class: io.ktor.client.features.logging.LoggerKt$EMPTY$1
            @Override // io.ktor.client.features.logging.Logger
            public final void log(String message) {
                Intrinsics.checkNotNullParameter(message, "");
            }
        };
    }
}
