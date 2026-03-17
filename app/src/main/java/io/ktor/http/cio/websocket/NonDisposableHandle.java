package io.ktor.http.cio.websocket;

import kotlin.Metadata;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/http/cio/websocket/NonDisposableHandle;", "Lkotlinx/coroutines/DisposableHandle;", "<init>", "()V", "", "dispose", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 4, 1})
public final class NonDisposableHandle implements DisposableHandle {
    public static final NonDisposableHandle INSTANCE = new NonDisposableHandle();

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
    }

    private NonDisposableHandle() {
    }

    public final String toString() {
        return "NonDisposableHandle";
    }
}
