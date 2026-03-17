package io.ktor.client.utils;

import io.ktor.util.InternalAPI;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "unwrapCancellationException", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;"}, k = 2, mv = {1, 4, 1})
public final class ExceptionUtilsKt {
    @InternalAPI
    public static final Throwable unwrapCancellationException(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "");
        Throwable cause = th;
        while (cause instanceof CancellationException) {
            if (Intrinsics.areEqual(cause, cause.getCause())) {
                return th;
            }
            cause = cause.getCause();
        }
        return cause != null ? cause : th;
    }
}
