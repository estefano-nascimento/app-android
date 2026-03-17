package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000b\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ)\u0010\u000b\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u000b\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\u0014J\u0019\u0010\u000b\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000b\u0010\u0015J)\u0010\u000b\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H\u0004ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020\u0017H\u0001¢\u0006\u0004\b$\u0010\u0019J.\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010%2\u0017\u0010(\u001a\u0013\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b'\u0012\u0004\u0012\u00028\u00000&H\u0007¢\u0006\u0004\b$\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0007¢\u0006\u0004\b*\u0010\u001cJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R \u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048AX\u0080\u0004¢\u0006\f\u0012\u0004\b0\u0010\u001c\u001a\u0004\b.\u0010/R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0011\u00104\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b6\u00105R\u0011\u00109\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b7\u00108\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/BytePacketBuilderPlatformBase;", "", "headerSizeHint", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(ILio/ktor/utils/io/pool/ObjectPool;)V", "", c.c, "append", "(C)Lio/ktor/utils/io/core/BytePacketBuilder;", "", "csq", "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/BytePacketBuilder;", "start", TtmlNode.END, "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/BytePacketBuilderBase;", "(C)Lio/ktor/utils/io/core/BytePacketBuilderBase;", "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/BytePacketBuilderBase;", "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/BytePacketBuilderBase;", "Lio/ktor/utils/io/core/ByteReadPacket;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lio/ktor/utils/io/core/ByteReadPacket;", "", "closeDestination", "()V", "Lio/ktor/utils/io/bits/Memory;", "source", "offset", "length", "flush-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)V", "flush", "preview", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "block", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "reset", "", "toString", "()Ljava/lang/String;", "get_pool", "()Lio/ktor/utils/io/pool/ObjectPool;", "get_pool$annotations", "_pool", "I", "", "isEmpty", "()Z", "isNotEmpty", "getSize", "()I", ContentDisposition.Parameters.Size}, k = 1, mv = {1, 4, 1})
public final class BytePacketBuilder extends BytePacketBuilderPlatformBase {
    private int headerSizeHint;

    public static /* synthetic */ void get_pool$annotations() {
    }

    @Override // io.ktor.utils.io.core.AbstractOutput
    protected final void closeDestination() {
    }

    public /* synthetic */ BytePacketBuilder(int i, ObjectPool objectPool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, objectPool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BytePacketBuilder(int i, ObjectPool<ChunkBuffer> objectPool) {
        super(objectPool);
        Intrinsics.checkNotNullParameter(objectPool, "");
        this.headerSizeHint = i;
        if (i >= 0) {
            return;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BytePacketBuilder$$special$$inlined$require$1
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("shouldn't be negative: headerSizeHint = ");
                sb.append(this.this$0.headerSizeHint);
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }

    public final int getSize() {
        return get_size();
    }

    public final boolean isEmpty() {
        return get_size() == 0;
    }

    public final boolean isNotEmpty() {
        return get_size() > 0;
    }

    public final ObjectPool<ChunkBuffer> get_pool() {
        return getPool();
    }

    @Override // io.ktor.utils.io.core.AbstractOutput, java.lang.Appendable
    public final BytePacketBuilder append(char c) {
        AbstractOutput abstractOutputAppend = super.append(c);
        if (abstractOutputAppend != null) {
            return (BytePacketBuilder) abstractOutputAppend;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
    }

    @Override // io.ktor.utils.io.core.AbstractOutput, java.lang.Appendable
    public final BytePacketBuilder append(CharSequence csq) {
        AbstractOutput abstractOutputAppend = super.append(csq);
        if (abstractOutputAppend != null) {
            return (BytePacketBuilder) abstractOutputAppend;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
    }

    @Override // io.ktor.utils.io.core.AbstractOutput, java.lang.Appendable
    public final BytePacketBuilder append(CharSequence csq, int start, int end) {
        AbstractOutput abstractOutputAppend = super.append(csq, start, end);
        if (abstractOutputAppend != null) {
            return (BytePacketBuilder) abstractOutputAppend;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
    }

    public final ByteReadPacket build() {
        int size = getSize();
        ChunkBuffer chunkBufferStealAll$ktor_io = stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io == null) {
            return ByteReadPacket.INSTANCE.getEmpty();
        }
        return new ByteReadPacket(chunkBufferStealAll$ktor_io, size, getPool());
    }

    @Override // io.ktor.utils.io.core.AbstractOutput
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ void reset() {
        release();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ ByteReadPacket preview() {
        return PreviewKt.preview(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BytePacketBuilder(");
        sb.append(getSize());
        sb.append(" bytes written)");
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public final /* synthetic */ <R> R preview(Function1<? super ByteReadPacket, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "");
        ByteReadPacket byteReadPacketPreview = PreviewKt.preview(this);
        try {
            return block.invoke(byteReadPacketPreview);
        } finally {
            byteReadPacketPreview.release();
        }
    }

    @Override // io.ktor.utils.io.core.AbstractOutput
    /* JADX INFO: renamed from: flush-5Mw_xsg */
    protected final void mo1744flush5Mw_xsg(ByteBuffer source, int offset, int length) {
        Intrinsics.checkNotNullParameter(source, "");
    }
}
