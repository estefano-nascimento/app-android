package io.ktor.network.util;

import io.ktor.util.InternalAPI;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0081T¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0003\u0010\u0004\" \u0010\u0005\u001a\u00020\u00008\u0001X\u0081D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0002\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\u0006\u0010\u0007\"&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\"&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0011\u0010\u000e\"\u001a\u0010\u0017\u001a\u00020\u00138GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015\" \u0010\u0019\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"", "DEFAULT_BYTE_BUFFER_BUFFER_SIZE", "I", "getDEFAULT_BYTE_BUFFER_BUFFER_SIZE$annotations", "()V", "DEFAULT_BYTE_BUFFER_POOL_SIZE", "getDEFAULT_BYTE_BUFFER_POOL_SIZE", "()I", "getDEFAULT_BYTE_BUFFER_POOL_SIZE$annotations", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "DefaultByteBufferPool", "Lio/ktor/utils/io/pool/ObjectPool;", "getDefaultByteBufferPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "getDefaultByteBufferPool$annotations", "DefaultDatagramByteBufferPool", "getDefaultDatagramByteBufferPool", "getDefaultDatagramByteBufferPool$annotations", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIoCoroutineDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "getIoCoroutineDispatcher$annotations", "ioCoroutineDispatcher", "Ljava/lang/ThreadGroup;", "ioThreadGroup", "Ljava/lang/ThreadGroup;", "getIoThreadGroup", "()Ljava/lang/ThreadGroup;", "getIoThreadGroup$annotations"}, k = 2, mv = {1, 4, 1})
public final class PoolsKt {
    public static final int DEFAULT_BYTE_BUFFER_BUFFER_SIZE = 4096;
    private static final ThreadGroup ioThreadGroup = new ThreadGroup("io-pool-group");
    private static final int DEFAULT_BYTE_BUFFER_POOL_SIZE = 4096;
    private static final ObjectPool<ByteBuffer> DefaultByteBufferPool = new io.ktor.utils.io.pool.DirectByteBufferPool(4096, 4096);
    private static final ObjectPool<ByteBuffer> DefaultDatagramByteBufferPool = new io.ktor.utils.io.pool.DirectByteBufferPool(2048, 65535);

    @InternalAPI
    public static /* synthetic */ void getDEFAULT_BYTE_BUFFER_BUFFER_SIZE$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getDEFAULT_BYTE_BUFFER_POOL_SIZE$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getDefaultByteBufferPool$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getDefaultDatagramByteBufferPool$annotations() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use Dispatchers.IO instead for both blocking and non-blocking I/O", replaceWith = @ReplaceWith(expression = "Dispatchers.IO", imports = {"kotlinx.coroutines.Dispatchers"}))
    public static /* synthetic */ void getIoCoroutineDispatcher$annotations() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This is going to be removed")
    public static /* synthetic */ void getIoThreadGroup$annotations() {
    }

    public static final ObjectPool<ByteBuffer> getDefaultDatagramByteBufferPool() {
        return DefaultDatagramByteBufferPool;
    }

    public static final ObjectPool<ByteBuffer> getDefaultByteBufferPool() {
        return DefaultByteBufferPool;
    }

    public static final int getDEFAULT_BYTE_BUFFER_POOL_SIZE() {
        return DEFAULT_BYTE_BUFFER_POOL_SIZE;
    }
}
