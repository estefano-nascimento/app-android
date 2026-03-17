package io.ktor.client.engine;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineDispatcher;", "", "close", "(Lkotlinx/coroutines/CoroutineDispatcher;)Lkotlin/Unit;"}, k = 2, mv = {1, 4, 1})
public final class HttpClientEngineBaseKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close(CoroutineDispatcher coroutineDispatcher) {
        boolean z = coroutineDispatcher instanceof Closeable;
        Object obj = coroutineDispatcher;
        if (!z) {
            obj = null;
        }
        try {
            Closeable closeable = (Closeable) obj;
            if (closeable == null) {
                return null;
            }
            closeable.close();
            return Unit.INSTANCE;
        } catch (Throwable unused) {
            return Unit.INSTANCE;
        }
    }
}
