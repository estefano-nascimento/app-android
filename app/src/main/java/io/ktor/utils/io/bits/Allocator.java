package io.ktor.utils.io.bits;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H&ø\u0001\u0001¢\u0006\u0004\b\f\u0010\r\u0082\u0002\b\n\u0002\b!\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/bits/Allocator;", "", "", ContentDisposition.Parameters.Size, "Lio/ktor/utils/io/bits/Memory;", "alloc-SK3TCg8", "(I)Ljava/nio/ByteBuffer;", "alloc", "", "(J)Ljava/nio/ByteBuffer;", "instance", "", "free-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "free"}, k = 1, mv = {1, 4, 1})
@DangerousInternalIoApi
public interface Allocator {
    /* JADX INFO: renamed from: alloc-SK3TCg8, reason: not valid java name */
    ByteBuffer mo1585allocSK3TCg8(int size);

    /* JADX INFO: renamed from: alloc-SK3TCg8, reason: not valid java name */
    ByteBuffer mo1586allocSK3TCg8(long size);

    /* JADX INFO: renamed from: free-3GNKZMM, reason: not valid java name */
    void mo1587free3GNKZMM(ByteBuffer instance);
}
