package io.grpc.okhttp;

import io.grpc.internal.WritableBuffer;
import io.grpc.internal.WritableBufferAllocator;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpWritableBufferAllocator implements WritableBufferAllocator {
    OkHttpWritableBufferAllocator() {
    }

    @Override // io.grpc.internal.WritableBufferAllocator
    public final WritableBuffer ColorUtils(int i) {
        return new OkHttpWritableBuffer(new Buffer(), Math.min(1048576, Math.max(4096, i)));
    }
}
