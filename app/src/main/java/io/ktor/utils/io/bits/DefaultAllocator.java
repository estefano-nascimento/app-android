package io.ktor.utils.io.bits;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\b\n\u0002\b!\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/DefaultAllocator;", "Lio/ktor/utils/io/bits/Allocator;", "<init>", "()V", "", ContentDisposition.Parameters.Size, "Lio/ktor/utils/io/bits/Memory;", "alloc-SK3TCg8", "(I)Ljava/nio/ByteBuffer;", "alloc", "", "(J)Ljava/nio/ByteBuffer;", "instance", "", "free-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "free"}, k = 1, mv = {1, 4, 1})
public final class DefaultAllocator implements Allocator {
    public static final DefaultAllocator INSTANCE = new DefaultAllocator();

    private DefaultAllocator() {
    }

    @Override // io.ktor.utils.io.bits.Allocator
    /* JADX INFO: renamed from: alloc-SK3TCg8 */
    public final ByteBuffer mo1585allocSK3TCg8(int size) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "");
        return Memory.m1593constructorimpl(byteBufferAllocate);
    }

    @Override // io.ktor.utils.io.bits.Allocator
    /* JADX INFO: renamed from: alloc-SK3TCg8 */
    public final ByteBuffer mo1586allocSK3TCg8(long size) {
        if (size < 2147483647L) {
            return mo1585allocSK3TCg8((int) size);
        }
        NumbersKt.failLongToIntConversion(size, ContentDisposition.Parameters.Size);
        throw new KotlinNothingValueException();
    }

    @Override // io.ktor.utils.io.bits.Allocator
    /* JADX INFO: renamed from: free-3GNKZMM */
    public final void mo1587free3GNKZMM(ByteBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "");
    }
}
