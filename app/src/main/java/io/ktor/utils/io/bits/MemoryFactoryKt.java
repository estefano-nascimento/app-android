package io.ktor.utils.io.bits;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.ExperimentalIoApi;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u001aB\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aB\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0006\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", ContentDisposition.Parameters.Size, "Lkotlin/Function1;", "Lio/ktor/utils/io/bits/Memory;", "block", "withMemory", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "(JLkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class MemoryFactoryKt {
    @ExperimentalIoApi
    public static final <R> R withMemory(long j, Function1<? super Memory, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        DefaultAllocator defaultAllocator = DefaultAllocator.INSTANCE;
        ByteBuffer byteBufferMo1586allocSK3TCg8 = defaultAllocator.mo1586allocSK3TCg8(j);
        try {
            return function1.invoke(Memory.m1592boximpl(byteBufferMo1586allocSK3TCg8));
        } finally {
            InlineMarker.finallyStart(1);
            defaultAllocator.mo1587free3GNKZMM(byteBufferMo1586allocSK3TCg8);
            InlineMarker.finallyEnd(1);
        }
    }

    @ExperimentalIoApi
    public static final <R> R withMemory(int i, Function1<? super Memory, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        long j = i;
        DefaultAllocator defaultAllocator = DefaultAllocator.INSTANCE;
        ByteBuffer byteBufferMo1586allocSK3TCg8 = defaultAllocator.mo1586allocSK3TCg8(j);
        try {
            return function1.invoke(Memory.m1592boximpl(byteBufferMo1586allocSK3TCg8));
        } finally {
            InlineMarker.finallyStart(1);
            defaultAllocator.mo1587free3GNKZMM(byteBufferMo1586allocSK3TCg8);
            InlineMarker.finallyEnd(1);
        }
    }
}
