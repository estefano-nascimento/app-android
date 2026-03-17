package io.ktor.client.features.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/client/features/logging/SimpleLogger;", "Lio/ktor/client/features/logging/Logger;", "<init>", "()V", "", "message", "", "log", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 4, 1})
final class SimpleLogger implements Logger {
    @Override // io.ktor.client.features.logging.Logger
    public final void log(String message) {
        Intrinsics.checkNotNullParameter(message, "");
        StringBuilder sb = new StringBuilder("HttpClient: ");
        sb.append(message);
        System.out.println((Object) sb.toString());
    }
}
