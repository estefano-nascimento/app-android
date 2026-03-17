package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.maps.android.BuildConfig;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.ChunkBufferKt;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.NumbersKt;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalIoApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\b'\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tB\u001f\b\u0000\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0015\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u001bJ\u0019\u0010\u0015\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u0015\u0010\u001dJ)\u0010\u0015\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'JD\u0010-\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\"\u0010,\u001a\u001e\u0012\u0004\u0012\u00020)\u0012\t\u0012\u00070\n¢\u0006\u0002\b*\u0012\u0004\u0012\u00020\n0(¢\u0006\u0002\b+H\u0082\b¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u0010!J\r\u00106\u001a\u00020\u000e¢\u0006\u0004\b6\u0010\tJ\u000f\u00107\u001a\u00020\u000eH$¢\u0006\u0004\b7\u0010\tJ\r\u00108\u001a\u00020\u000e¢\u0006\u0004\b8\u0010\tJ*\u00108\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\nH$ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0002¢\u0006\u0004\b?\u0010\tJ\u0017\u0010@\u001a\u00020\u000e2\u0006\u00104\u001a\u00020/H\u0011¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u000e¢\u0006\u0004\bD\u0010\tJ\u000f\u0010E\u001a\u00020\u000eH\u0017¢\u0006\u0004\bE\u0010\tJ\u0011\u0010F\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bF\u00103J/\u0010I\u001a\u00020\n2\u0006\u0010G\u001a\u00020\n2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\n0HH\u0080\bø\u0001\u0001¢\u0006\u0004\bI\u0010JJ\u0015\u0010M\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bO\u0010NJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0005H\u0000¢\u0006\u0004\bQ\u0010!J\u0015\u0010T\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u001d\u0010T\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020R2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\bT\u0010VJ\u001d\u0010T\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020R2\u0006\u0010\r\u001a\u00020W¢\u0006\u0004\bT\u0010XJ-\u0010[\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\u0005H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u001cH\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\b`\u0010dJ\u001c\u0010e\u001a\u00020\n*\u00020)2\u0006\u0010L\u001a\u00020\nH\u0082\b¢\u0006\u0004\be\u0010fR(\u0010j\u001a\u0004\u0018\u00010\u00052\b\u0010g\u001a\u0004\u0018\u00010\u00058C@CX\u0082\u000e¢\u0006\f\u001a\u0004\bh\u00103\"\u0004\bi\u0010!R$\u0010o\u001a\u00020\n2\u0006\u0010k\u001a\u00020\n8E@EX\u0084\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010\u0010R(\u0010r\u001a\u0004\u0018\u00010\u00052\b\u0010g\u001a\u0004\u0018\u00010\u00058C@CX\u0082\u000e¢\u0006\f\u001a\u0004\bp\u00103\"\u0004\bq\u0010!R0\u0010t\u001a\u00020s2\u0006\u0010g\u001a\u00020s8\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0004\bt\u0010u\u0012\u0004\bz\u0010\t\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010}\u001a\u00020\n2\u0006\u0010g\u001a\u00020\n8C@CX\u0082\u000e¢\u0006\f\u001a\u0004\b{\u0010m\"\u0004\b|\u0010\u0010R-\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u00058E@EX\u0085\u000e¢\u0006\u0014\u0012\u0005\b\u0081\u0001\u0010\t\u001a\u0004\b\u007f\u00103\"\u0005\b\u0080\u0001\u0010!R\u0015\u0010\u001f\u001a\u00020\u00058AX\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u00103R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0084\u0001R#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0005X\u0085\u0004¢\u0006\u000f\n\u0005\b\u0006\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010Y\u001a\u00020\u00058AX\u0081\u0004¢\u0006\u000e\u0012\u0005\b\u008c\u0001\u0010\t\u001a\u0005\b\u008b\u0001\u00103R'\u0010\u008f\u0001\u001a\u00020\n2\u0006\u0010g\u001a\u00020\n8A@CX\u0080\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010m\"\u0005\b\u008e\u0001\u0010\u0010R'\u0010\u0092\u0001\u001a\u00020\n2\u0006\u0010g\u001a\u00020\n8C@CX\u0082\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u0010m\"\u0005\b\u0091\u0001\u0010\u0010R,\u0010\u0097\u0001\u001a\u0002092\u0006\u0010g\u001a\u0002098A@AX\u0080\u000eø\u0001\u0002¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010\u009a\u0001\u001a\u00020\n2\u0006\u0010g\u001a\u00020\n8A@AX\u0080\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u0010m\"\u0005\b\u0099\u0001\u0010\u0010R\u0017\u0010\u009c\u0001\u001a\u00020\n8Á\u0002X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010m\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u009920\u0001\n\u0002\b!"}, d2 = {"Lio/ktor/utils/io/core/AbstractOutput;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "()V", "", "headerSizeHint", "(ILio/ktor/utils/io/pool/ObjectPool;)V", "n", "", "addSize", "(I)V", "afterBytesStolen$ktor_io", "afterHeadWrite", "", c.c, "append", "(C)Lio/ktor/utils/io/core/AbstractOutput;", "", "csq", "start", TtmlNode.END, "([CII)Ljava/lang/Appendable;", "", "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/AbstractOutput;", "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/AbstractOutput;", TtmlNode.TAG_HEAD, "appendChain$ktor_io", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "newTail", "chainedSizeDelta", "appendChainImpl", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;I)V", "appendCharFallback", "(C)V", "Lkotlin/Function2;", "Lio/ktor/utils/io/core/Buffer;", "Lkotlin/ParameterName;", "Lkotlin/ExtensionFunctionType;", "block", "appendCharsTemplate", "(IILkotlin/jvm/functions/Function2;)I", "Lio/ktor/utils/io/core/IoBuffer;", "appendNewBuffer", "()Lio/ktor/utils/io/core/IoBuffer;", "appendNewChunk", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "buffer", "appendSingleChunk$ktor_io", "close", "closeDestination", "flush", "Lio/ktor/utils/io/bits/Memory;", "source", "offset", "length", "flush-5Mw_xsg", "(Ljava/nio/ByteBuffer;II)V", "flushChain", "last$ktor_io", "(Lio/ktor/utils/io/core/IoBuffer;)V", "prepareWriteHead", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "release", "reset", "stealAll$ktor_io", ContentDisposition.Parameters.Size, "Lkotlin/Function1;", "write", "(ILkotlin/jvm/functions/Function1;)I", "", "v", "writeByte", "(B)V", "writeByteFallback", "chunkBuffer", "writeChunkBuffer$ktor_io", "Lio/ktor/utils/io/core/ByteReadPacket;", TtmlNode.TAG_P, "writePacket", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "(Lio/ktor/utils/io/core/ByteReadPacket;I)V", "", "(Lio/ktor/utils/io/core/ByteReadPacket;J)V", "tail", "foreignStolen", "writePacketMerging", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "writePacketSlowPrepend", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "cs", "writeStringUtf8", "(Ljava/lang/CharSequence;)V", "", "s", "(Ljava/lang/String;)V", "putUtf8Char", "(Lio/ktor/utils/io/core/Buffer;I)I", "value", "get_head", "set_head", "_head", "<anonymous parameter 0>", "get_size", "()I", "set_size", "_size", "get_tail", "set_tail", "_tail", "Lio/ktor/utils/io/core/ByteOrder;", "byteOrder", "Lio/ktor/utils/io/core/ByteOrder;", "getByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "getChainedSize", "setChainedSize", "chainedSize", "newValue", "getCurrentTail", "setCurrentTail", "getCurrentTail$annotations", "currentTail", "getHead$ktor_io", "I", "Lio/ktor/utils/io/pool/ObjectPool;", "getPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/AbstractOutputSharedState;", "state", "Lio/ktor/utils/io/core/AbstractOutputSharedState;", "getTail", "getTail$annotations", "getTailEndExclusive$ktor_io", "setTailEndExclusive", "tailEndExclusive", "getTailInitialPosition", "setTailInitialPosition", "tailInitialPosition", "getTailMemory-SK3TCg8$ktor_io", "()Ljava/nio/ByteBuffer;", "setTailMemory-3GNKZMM$ktor_io", "(Ljava/nio/ByteBuffer;)V", "tailMemory", "getTailPosition$ktor_io", "setTailPosition$ktor_io", "tailPosition", "getTailRemaining$ktor_io", "tailRemaining"}, k = 1, mv = {1, 4, 1})
public abstract class AbstractOutput implements Appendable, Output {
    private ByteOrder byteOrder;
    private final int headerSizeHint;
    private final ObjectPool<ChunkBuffer> pool;
    private final AbstractOutputSharedState state;

    @Deprecated(level = DeprecationLevel.ERROR, message = "This is no longer supported. All operations are big endian by default. Use readXXXLittleEndian to read primitives in little endian")
    public static /* synthetic */ void getByteOrder$annotations() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Will be removed. Override flush(buffer) properly.")
    protected static /* synthetic */ void getCurrentTail$annotations() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Will be removed in future releases.")
    public static /* synthetic */ void getTail$annotations() {
    }

    protected abstract void closeDestination();

    /* JADX INFO: renamed from: flush-5Mw_xsg, reason: not valid java name */
    protected abstract void mo1744flush5Mw_xsg(ByteBuffer source, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void reset() {
    }

    @Deprecated(message = "There is no need to update/reset this value anymore.")
    protected final void set_size(int i) {
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void fill(long j, byte b) {
        OutputKt.fill(this, j, b);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeDouble(double d) {
        OutputPrimitivesKt.writeDouble(this, d);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFloat(float f) {
        OutputPrimitivesKt.writeFloat(this, f);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(IoBuffer ioBuffer, int i) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Output.DefaultImpls.writeFully(this, ioBuffer, i);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Output.DefaultImpls.writeFully(this, byteBuffer);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Output.DefaultImpls.writeFully((Output) this, bArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(dArr, "");
        Output.DefaultImpls.writeFully(this, dArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(fArr, "");
        Output.DefaultImpls.writeFully((Output) this, fArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "");
        Output.DefaultImpls.writeFully((Output) this, iArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(jArr, "");
        Output.DefaultImpls.writeFully((Output) this, jArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeFully(short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(sArr, "");
        Output.DefaultImpls.writeFully((Output) this, sArr, i, i2);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeInt(int i) {
        OutputPrimitivesKt.writeInt(this, i);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeLong(long j) {
        OutputPrimitivesKt.writeLong(this, j);
    }

    @Override // io.ktor.utils.io.core.Output
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void writeShort(short s) {
        OutputPrimitivesKt.writeShort(this, s);
    }

    public AbstractOutput(int i, ObjectPool<ChunkBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(objectPool, "");
        this.headerSizeHint = i;
        this.pool = objectPool;
        this.state = new AbstractOutputSharedState();
        this.byteOrder = ByteOrder.BIG_ENDIAN;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractOutput(ObjectPool<ChunkBuffer> objectPool) {
        this(0, objectPool);
        Intrinsics.checkNotNullParameter(objectPool, "");
    }

    public AbstractOutput() {
        this(ChunkBuffer.INSTANCE.getPool());
    }

    private final ChunkBuffer get_head() {
        return this.state.getHead();
    }

    private final void set_head(ChunkBuffer chunkBuffer) {
        this.state.setHead(chunkBuffer);
    }

    private final ChunkBuffer get_tail() {
        return this.state.getTail();
    }

    private final void set_tail(ChunkBuffer chunkBuffer) {
        this.state.setTail(chunkBuffer);
    }

    public final ChunkBuffer getHead$ktor_io() {
        ChunkBuffer chunkBuffer = get_head();
        return chunkBuffer == null ? ChunkBuffer.INSTANCE.getEmpty() : chunkBuffer;
    }

    public final /* synthetic */ ChunkBuffer getTail() {
        return prepareWriteHead(1);
    }

    protected final ChunkBuffer getCurrentTail() {
        return prepareWriteHead(1);
    }

    protected final void setCurrentTail(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        appendChain$ktor_io(chunkBuffer);
    }

    /* JADX INFO: renamed from: getTailMemory-SK3TCg8$ktor_io, reason: not valid java name */
    public final ByteBuffer m1745getTailMemorySK3TCg8$ktor_io() {
        return this.state.getTailMemory();
    }

    /* JADX INFO: renamed from: setTailMemory-3GNKZMM$ktor_io, reason: not valid java name */
    public final void m1746setTailMemory3GNKZMM$ktor_io(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        this.state.m1748setTailMemory3GNKZMM(byteBuffer);
    }

    public final int getTailPosition$ktor_io() {
        return this.state.getTailPosition();
    }

    public final void setTailPosition$ktor_io(int i) {
        this.state.setTailPosition(i);
    }

    public final int getTailEndExclusive$ktor_io() {
        return this.state.getTailEndExclusive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTailEndExclusive(int i) {
        this.state.setTailEndExclusive(i);
    }

    private final int getTailInitialPosition() {
        return this.state.getTailInitialPosition();
    }

    private final void setTailInitialPosition(int i) {
        this.state.setTailInitialPosition(i);
    }

    private final int getChainedSize() {
        return this.state.getChainedSize();
    }

    private final void setChainedSize(int i) {
        this.state.setChainedSize(i);
    }

    public final int getTailRemaining$ktor_io() {
        return getTailEndExclusive$ktor_io() - getTailPosition$ktor_io();
    }

    protected final int get_size() {
        return getChainedSize() + (getTailPosition$ktor_io() - getTailInitialPosition());
    }

    @Override // io.ktor.utils.io.core.Output
    public final void setByteOrder(ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "");
        this.byteOrder = byteOrder;
        if (byteOrder != ByteOrder.BIG_ENDIAN) {
            throw new IllegalArgumentException("Only BIG_ENDIAN is supported. Use corresponding functions to read/writein the little endian");
        }
    }

    @Override // io.ktor.utils.io.core.Output
    public final void flush() {
        flushChain();
    }

    private final void flushChain() {
        ChunkBuffer chunkBufferStealAll$ktor_io = stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io != null) {
            ChunkBuffer next = chunkBufferStealAll$ktor_io;
            do {
                try {
                    ChunkBuffer chunkBuffer = next;
                    mo1744flush5Mw_xsg(next.getMemory(), next.getReadPosition(), chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition());
                    next = next.getNext();
                } finally {
                    BuffersKt.releaseAll(chunkBufferStealAll$ktor_io, this.pool);
                }
            } while (next != null);
        }
    }

    public final ChunkBuffer stealAll$ktor_io() {
        ChunkBuffer chunkBuffer = get_head();
        if (chunkBuffer == null) {
            return null;
        }
        ChunkBuffer chunkBuffer2 = get_tail();
        if (chunkBuffer2 != null) {
            chunkBuffer2.commitWrittenUntilIndex(getTailPosition$ktor_io());
        }
        set_head(null);
        set_tail(null);
        setTailPosition$ktor_io(0);
        setTailEndExclusive(0);
        setTailInitialPosition(0);
        setChainedSize(0);
        m1746setTailMemory3GNKZMM$ktor_io(Memory.INSTANCE.m1609getEmptySK3TCg8());
        return chunkBuffer;
    }

    public final void afterBytesStolen$ktor_io() {
        ChunkBuffer head$ktor_io = getHead$ktor_io();
        if (head$ktor_io != ChunkBuffer.INSTANCE.getEmpty()) {
            if (head$ktor_io.getNext() != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            head$ktor_io.resetForWrite();
            head$ktor_io.reserveStartGap(this.headerSizeHint);
            head$ktor_io.reserveEndGap(8);
            setTailPosition$ktor_io(head$ktor_io.getWritePosition());
            setTailInitialPosition(getTailPosition$ktor_io());
            setTailEndExclusive(head$ktor_io.getLimit());
        }
    }

    public final void appendSingleChunk$ktor_io(ChunkBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (buffer.getNext() != null) {
            throw new IllegalStateException("It should be a single buffer chunk.".toString());
        }
        appendChainImpl(buffer, buffer, 0);
    }

    public final void appendChain$ktor_io(ChunkBuffer head) {
        Intrinsics.checkNotNullParameter(head, "");
        ChunkBuffer chunkBufferFindTail = BuffersKt.findTail(head);
        ChunkBuffer chunkBuffer = chunkBufferFindTail;
        long jRemainingAll = BuffersKt.remainingAll(head) - ((long) (chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition()));
        if (jRemainingAll < 2147483647L) {
            appendChainImpl(head, chunkBufferFindTail, (int) jRemainingAll);
        } else {
            NumbersKt.failLongToIntConversion(jRemainingAll, "total size increase");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChunkBuffer appendNewChunk() {
        ChunkBuffer chunkBufferBorrow = this.pool.borrow();
        chunkBufferBorrow.reserveEndGap(8);
        appendSingleChunk$ktor_io(chunkBufferBorrow);
        return chunkBufferBorrow;
    }

    private final void appendChainImpl(ChunkBuffer head, ChunkBuffer newTail, int chainedSizeDelta) {
        ChunkBuffer chunkBuffer = get_tail();
        if (chunkBuffer == null) {
            set_head(head);
            setChainedSize(0);
        } else {
            chunkBuffer.setNext(head);
            int tailPosition$ktor_io = getTailPosition$ktor_io();
            chunkBuffer.commitWrittenUntilIndex(tailPosition$ktor_io);
            setChainedSize(getChainedSize() + (tailPosition$ktor_io - getTailInitialPosition()));
        }
        set_tail(newTail);
        setChainedSize(getChainedSize() + chainedSizeDelta);
        m1746setTailMemory3GNKZMM$ktor_io(newTail.getMemory());
        setTailPosition$ktor_io(newTail.getWritePosition());
        setTailInitialPosition(newTail.getReadPosition());
        setTailEndExclusive(newTail.getLimit());
    }

    @Override // io.ktor.utils.io.core.Output
    public final void writeByte(byte v) {
        int tailPosition$ktor_io = getTailPosition$ktor_io();
        if (tailPosition$ktor_io < getTailEndExclusive$ktor_io()) {
            setTailPosition$ktor_io(tailPosition$ktor_io + 1);
            m1745getTailMemorySK3TCg8$ktor_io().put(tailPosition$ktor_io, v);
        } else {
            writeByteFallback(v);
        }
    }

    private final void writeByteFallback(byte v) {
        appendNewChunk().writeByte(v);
        setTailPosition$ktor_io(getTailPosition$ktor_io() + 1);
    }

    @Override // io.ktor.utils.io.core.Output, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            flush();
        } finally {
            closeDestination();
        }
    }

    @Override // java.lang.Appendable
    public AbstractOutput append(char c) {
        int tailPosition$ktor_io = getTailPosition$ktor_io();
        int i = 3;
        if (getTailEndExclusive$ktor_io() - tailPosition$ktor_io >= 3) {
            ByteBuffer byteBufferM1745getTailMemorySK3TCg8$ktor_io = m1745getTailMemorySK3TCg8$ktor_io();
            if (c >= 0 && 127 >= c) {
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io, (byte) c);
                i = 1;
            } else if (128 <= c && 2047 >= c) {
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io, (byte) (((c >> 6) & 31) | 192));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 1, (byte) ((c & '?') | 128));
                i = 2;
            } else if (2048 <= c && 65535 >= c) {
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io, (byte) (((c >> '\f') & 15) | 224));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 1, (byte) (((c >> 6) & 63) | 128));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 2, (byte) ((c & '?') | 128));
            } else {
                if (0 > c || 65535 < c) {
                    UTF8Kt.malformedCodePoint(c);
                    throw new KotlinNothingValueException();
                }
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io, (byte) (((c >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 1, (byte) (((c >> '\f') & 63) | 128));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 2, (byte) (((c >> 6) & 63) | 128));
                byteBufferM1745getTailMemorySK3TCg8$ktor_io.put(tailPosition$ktor_io + 3, (byte) ((c & '?') | 128));
                i = 4;
            }
            setTailPosition$ktor_io(tailPosition$ktor_io + i);
            return this;
        }
        appendCharFallback(c);
        return this;
    }

    @Override // java.lang.Appendable
    public AbstractOutput append(CharSequence csq) {
        if (csq == null) {
            append(BuildConfig.TRAVIS, 0, 4);
        } else {
            append(csq, 0, csq.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public AbstractOutput append(CharSequence csq, int start, int end) {
        if (csq == null) {
            return append(BuildConfig.TRAVIS, start, end);
        }
        StringsKt.writeText(this, csq, start, end, Charsets.UTF_8);
        return this;
    }

    public final void writePacket(ByteReadPacket p) {
        Intrinsics.checkNotNullParameter(p, "");
        ChunkBuffer chunkBufferStealAll$ktor_io = p.stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io == null) {
            p.release();
            return;
        }
        ChunkBuffer chunkBuffer = get_tail();
        if (chunkBuffer == null) {
            appendChain$ktor_io(chunkBufferStealAll$ktor_io);
        } else {
            writePacketMerging(chunkBuffer, chunkBufferStealAll$ktor_io, p.getPool());
        }
    }

    public final void writeChunkBuffer$ktor_io(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        ChunkBuffer chunkBuffer2 = get_tail();
        if (chunkBuffer2 == null) {
            appendChain$ktor_io(chunkBuffer);
        } else {
            writePacketMerging(chunkBuffer2, chunkBuffer, this.pool);
        }
    }

    private final void writePacketMerging(ChunkBuffer tail, ChunkBuffer foreignStolen, ObjectPool<ChunkBuffer> pool) {
        tail.commitWrittenUntilIndex(getTailPosition$ktor_io());
        ChunkBuffer chunkBuffer = tail;
        int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
        ChunkBuffer chunkBuffer2 = foreignStolen;
        int writePosition2 = chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition();
        int packet_max_copy_size = PacketJVMKt.getPACKET_MAX_COPY_SIZE();
        if (writePosition2 >= packet_max_copy_size || writePosition2 > (chunkBuffer.getCapacity() - chunkBuffer.getLimit()) + (chunkBuffer.getLimit() - chunkBuffer.getWritePosition())) {
            writePosition2 = -1;
        }
        if (writePosition >= packet_max_copy_size || writePosition > foreignStolen.getStartGap() || !ChunkBufferKt.isExclusivelyOwned(foreignStolen)) {
            writePosition = -1;
        }
        if (writePosition2 == -1 && writePosition == -1) {
            appendChain$ktor_io(foreignStolen);
            return;
        }
        if (writePosition == -1 || writePosition2 <= writePosition) {
            BufferAppendKt.writeBufferAppend(chunkBuffer, chunkBuffer2, (chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) + (chunkBuffer.getCapacity() - chunkBuffer.getLimit()));
            afterHeadWrite();
            ChunkBuffer chunkBufferCleanNext = foreignStolen.cleanNext();
            if (chunkBufferCleanNext != null) {
                appendChain$ktor_io(chunkBufferCleanNext);
            }
            foreignStolen.release(pool);
            return;
        }
        if (writePosition2 == -1 || writePosition < writePosition2) {
            writePacketSlowPrepend(foreignStolen, tail);
            return;
        }
        StringBuilder sb = new StringBuilder("prep = ");
        sb.append(writePosition);
        sb.append(", app = ");
        sb.append(writePosition2);
        throw new IllegalStateException(sb.toString());
    }

    private final void writePacketSlowPrepend(ChunkBuffer foreignStolen, ChunkBuffer tail) {
        BufferAppendKt.writeBufferPrepend(foreignStolen, tail);
        ChunkBuffer chunkBuffer = get_head();
        if (chunkBuffer == null) {
            throw new IllegalStateException("head should't be null since it is already handled in the fast-path".toString());
        }
        if (chunkBuffer == tail) {
            set_head(foreignStolen);
        } else {
            while (true) {
                ChunkBuffer next = chunkBuffer.getNext();
                Intrinsics.checkNotNull(next);
                if (next == tail) {
                    break;
                } else {
                    chunkBuffer = next;
                }
            }
            chunkBuffer.setNext(foreignStolen);
        }
        tail.release(this.pool);
        set_tail(BuffersKt.findTail(foreignStolen));
    }

    public final void writePacket(ByteReadPacket p, int n) throws EOFException {
        Intrinsics.checkNotNullParameter(p, "");
        while (n > 0) {
            ByteReadPacket byteReadPacket = p;
            int headEndExclusive = byteReadPacket.getHeadEndExclusive() - byteReadPacket.getHeadPosition();
            if (headEndExclusive <= n) {
                n -= headEndExclusive;
                ChunkBuffer chunkBufferSteal$ktor_io = p.steal$ktor_io();
                if (chunkBufferSteal$ktor_io == null) {
                    throw new EOFException("Unexpected end of packet");
                }
                appendSingleChunk$ktor_io(chunkBufferSteal$ktor_io);
            } else {
                ChunkBuffer chunkBufferPrepareRead = byteReadPacket.prepareRead(1);
                if (chunkBufferPrepareRead == null) {
                    StringsKt.prematureEndOfStream(1);
                    throw new KotlinNothingValueException();
                }
                int readPosition = chunkBufferPrepareRead.getReadPosition();
                try {
                    OutputKt.writeFully(this, chunkBufferPrepareRead, n);
                    int readPosition2 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition2 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition2 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket.ensureNext(chunkBufferPrepareRead);
                        return;
                    } else {
                        byteReadPacket.setHeadPosition(readPosition2);
                        return;
                    }
                } catch (Throwable th) {
                    int readPosition3 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition3 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket.ensureNext(chunkBufferPrepareRead);
                    } else {
                        byteReadPacket.setHeadPosition(readPosition3);
                    }
                    throw th;
                }
            }
        }
    }

    public final void writePacket(ByteReadPacket p, long n) throws EOFException {
        Intrinsics.checkNotNullParameter(p, "");
        while (n > 0) {
            ByteReadPacket byteReadPacket = p;
            long headEndExclusive = byteReadPacket.getHeadEndExclusive() - byteReadPacket.getHeadPosition();
            if (headEndExclusive <= n) {
                n -= headEndExclusive;
                ChunkBuffer chunkBufferSteal$ktor_io = p.steal$ktor_io();
                if (chunkBufferSteal$ktor_io == null) {
                    throw new EOFException("Unexpected end of packet");
                }
                appendSingleChunk$ktor_io(chunkBufferSteal$ktor_io);
            } else {
                ChunkBuffer chunkBufferPrepareRead = byteReadPacket.prepareRead(1);
                if (chunkBufferPrepareRead == null) {
                    StringsKt.prematureEndOfStream(1);
                    throw new KotlinNothingValueException();
                }
                int readPosition = chunkBufferPrepareRead.getReadPosition();
                try {
                    OutputKt.writeFully(this, chunkBufferPrepareRead, (int) n);
                    int readPosition2 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition2 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition2 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket.ensureNext(chunkBufferPrepareRead);
                        return;
                    } else {
                        byteReadPacket.setHeadPosition(readPosition2);
                        return;
                    }
                } catch (Throwable th) {
                    int readPosition3 = chunkBufferPrepareRead.getReadPosition();
                    if (readPosition3 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                        byteReadPacket.ensureNext(chunkBufferPrepareRead);
                    } else {
                        byteReadPacket.setHeadPosition(readPosition3);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // io.ktor.utils.io.core.Output
    public Appendable append(char[] csq, int start, int end) {
        Intrinsics.checkNotNullParameter(csq, "");
        StringsKt.writeText(this, csq, start, end, Charsets.UTF_8);
        return this;
    }

    private final int appendCharsTemplate(int start, int end, Function2<? super Buffer, ? super Integer, Integer> block) {
        if (start >= end) {
            return start;
        }
        int iIntValue = block.invoke(prepareWriteHead(1), Integer.valueOf(start)).intValue();
        afterHeadWrite();
        while (iIntValue < end) {
            iIntValue = block.invoke(appendNewChunk(), Integer.valueOf(iIntValue)).intValue();
            afterHeadWrite();
        }
        return iIntValue;
    }

    @Deprecated(message = "Use writeText instead", replaceWith = @ReplaceWith(expression = "writeText(s)", imports = {}))
    public final void writeStringUtf8(String s) {
        Intrinsics.checkNotNullParameter(s, "");
        StringsKt.writeText$default(this, s, 0, 0, (Charset) null, 14, (Object) null);
    }

    @Deprecated(message = "Use writeText instead", replaceWith = @ReplaceWith(expression = "this.writeText(cs)", imports = {}))
    public final void writeStringUtf8(CharSequence cs) {
        Intrinsics.checkNotNullParameter(cs, "");
        StringsKt.writeText$default(this, cs, 0, 0, (Charset) null, 14, (Object) null);
    }

    private final int putUtf8Char(Buffer buffer, int i) throws InsufficientSpaceException {
        if (i > 0 && 127 >= i) {
            buffer.writeByte((byte) i);
            return 1;
        }
        if (i > 2047) {
            ByteBuffer memory = buffer.getMemory();
            int writePosition = buffer.getWritePosition();
            int limit = buffer.getLimit() - writePosition;
            if (limit < 3) {
                throw new InsufficientSpaceException("3 bytes character", 3, limit);
            }
            memory.put(writePosition, (byte) (((i >> 12) & 15) | 224));
            memory.put(writePosition + 1, (byte) (((i >> 6) & 63) | 128));
            memory.put(writePosition + 2, (byte) ((i & 63) | 128));
            buffer.commitWritten(3);
            return 3;
        }
        ByteBuffer memory2 = buffer.getMemory();
        int writePosition2 = buffer.getWritePosition();
        int limit2 = buffer.getLimit() - writePosition2;
        if (limit2 < 2) {
            throw new InsufficientSpaceException("2 bytes character", 2, limit2);
        }
        memory2.put(writePosition2, (byte) (((i >> 6) & 31) | 192));
        memory2.put(writePosition2 + 1, (byte) ((i & 63) | 128));
        buffer.commitWritten(2);
        return 2;
    }

    public final void release() {
        close();
    }

    @DangerousInternalIoApi
    public final void afterHeadWrite() {
        ChunkBuffer chunkBuffer = get_tail();
        if (chunkBuffer != null) {
            setTailPosition$ktor_io(chunkBuffer.getWritePosition());
        }
    }

    public final int write(int size, Function1<? super Buffer, Integer> block) {
        Intrinsics.checkNotNullParameter(block, "");
        try {
            int iIntValue = block.invoke(prepareWriteHead(size)).intValue();
            if (iIntValue >= 0) {
                return iIntValue;
            }
            throw new IllegalStateException("The returned value shouldn't be negative".toString());
        } finally {
            InlineMarker.finallyStart(1);
            afterHeadWrite();
            InlineMarker.finallyEnd(1);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public /* synthetic */ void last$ktor_io(IoBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        appendSingleChunk$ktor_io(buffer);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use appendNewChunk instead", replaceWith = @ReplaceWith(expression = "appendNewChunk()", imports = {}))
    public final /* synthetic */ IoBuffer appendNewBuffer() {
        ChunkBuffer chunkBufferAppendNewChunk = appendNewChunk();
        if (chunkBufferAppendNewChunk != null) {
            return (IoBuffer) chunkBufferAppendNewChunk;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.IoBuffer");
    }

    private final void appendCharFallback(char c) {
        int i = 3;
        try {
            ChunkBuffer chunkBufferPrepareWriteHead = prepareWriteHead(3);
            ByteBuffer memory = chunkBufferPrepareWriteHead.getMemory();
            int writePosition = chunkBufferPrepareWriteHead.getWritePosition();
            if (c >= 0 && 127 >= c) {
                memory.put(writePosition, (byte) c);
                i = 1;
            } else if (128 <= c && 2047 >= c) {
                memory.put(writePosition, (byte) (((c >> 6) & 31) | 192));
                memory.put(writePosition + 1, (byte) ((c & '?') | 128));
                i = 2;
            } else if (2048 <= c && 65535 >= c) {
                memory.put(writePosition, (byte) (((c >> '\f') & 15) | 224));
                memory.put(writePosition + 1, (byte) (((c >> 6) & 63) | 128));
                memory.put(writePosition + 2, (byte) ((c & '?') | 128));
            } else {
                if (0 > c || 65535 < c) {
                    UTF8Kt.malformedCodePoint(c);
                    throw new KotlinNothingValueException();
                }
                memory.put(writePosition, (byte) (((c >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                memory.put(writePosition + 1, (byte) (((c >> '\f') & 63) | 128));
                memory.put(writePosition + 2, (byte) (((c >> 6) & 63) | 128));
                memory.put(writePosition + 3, (byte) ((c & '?') | 128));
                i = 4;
            }
            chunkBufferPrepareWriteHead.commitWritten(i);
        } finally {
            afterHeadWrite();
        }
    }

    @DangerousInternalIoApi
    public final ChunkBuffer prepareWriteHead(int n) {
        ChunkBuffer chunkBuffer;
        if (getTailEndExclusive$ktor_io() - getTailPosition$ktor_io() >= n && (chunkBuffer = get_tail()) != null) {
            chunkBuffer.commitWrittenUntilIndex(getTailPosition$ktor_io());
            return chunkBuffer;
        }
        return appendNewChunk();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "There is no need to do that anymore.")
    public final /* synthetic */ void addSize(int n) {
        if (n < 0) {
            StringBuilder sb = new StringBuilder("It should be non-negative size increment: ");
            sb.append(n);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (n > getTailEndExclusive$ktor_io() - getTailPosition$ktor_io()) {
            StringBuilder sb2 = new StringBuilder("Unable to mark more bytes than available: ");
            sb2.append(n);
            sb2.append(" > ");
            sb2.append(getTailEndExclusive$ktor_io() - getTailPosition$ktor_io());
            throw new IllegalStateException(sb2.toString().toString());
        }
        setTailPosition$ktor_io(getTailPosition$ktor_io() + n);
    }

    protected final ObjectPool<ChunkBuffer> getPool() {
        return this.pool;
    }

    @Override // io.ktor.utils.io.core.Output
    public final ByteOrder getByteOrder() {
        return this.byteOrder;
    }
}
