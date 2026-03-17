package io.ktor.http.cio;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelJVMKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.LookAheadSession;
import io.ktor.utils.io.LookAheadSuspendSession;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.OutputArraysJVMKt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0087@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aY\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b!\u0010 \u001a-\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b&\u0010'\u001a7\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b&\u0010)\u001a7\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b&\u0010+\u001aA\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140-2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0087@ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a=\u00100\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0087@ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a=\u00102\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b2\u00101\u001a\u001b\u00103\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a\u001b\u00105\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b5\u00104\u001a5\u00107\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u0002062\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0087@ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a5\u00109\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u0002062\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b9\u00108\u001a#\u0010:\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b:\u0010\u0006\u001a\u001b\u0010<\u001a\u00020\u001c*\u00020\u00002\u0006\u0010;\u001a\u00020\u0000H\u0002¢\u0006\u0004\b<\u0010=\u001a'\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$*\u00020>2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b&\u0010?\u001a1\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$*\u00020>2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b&\u0010@\u001a3\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$*\u00020>2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b&\u0010A\u001a\u001f\u0010C\u001a\u00020\u0004*\u00020\u00022\u0006\u0010B\u001a\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a%\u0010G\u001a\u00020\u0004*\u00020\u00002\u0006\u0010E\u001a\u00020\u00002\b\b\u0002\u0010F\u001a\u00020\u001cH\u0002¢\u0006\u0004\bG\u0010H\u001a\u001b\u0010J\u001a\u00020\u001c*\u00020I2\u0006\u0010B\u001a\u00020\u0000H\u0002¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010L\u001a\u00020\u001c*\u00020I2\u0006\u0010B\u001a\u00020\u0000H\u0002¢\u0006\u0004\bL\u0010K\u001a\u001f\u0010M\u001a\u00020\u0004*\u00020\u00022\u0006\u0010B\u001a\u00020\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\bM\u0010D\"\u0014\u0010N\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O\"\u0014\u0010P\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010O\"\u0014\u0010R\u001a\u00020Q8\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010S\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "", "boundary", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "copyMultipart", "(Lio/ktor/http/cio/HttpHeadersMap;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "name", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "writeFully", "", "limit", "copyUntilBoundary", "(Ljava/lang/String;Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expectMultipart", "(Lio/ktor/http/cio/HttpHeadersMap;)Z", "", "contentType", "", "findBoundary", "(Ljava/lang/CharSequence;)I", "parseBoundary", "(Ljava/lang/CharSequence;)Ljava/nio/ByteBuffer;", "parseBoundaryInternal", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lio/ktor/http/cio/MultipartEvent;", "parseMultipart", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/HttpHeadersMap;)Lkotlinx/coroutines/channels/ReceiveChannel;", "contentLength", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;)Lkotlinx/coroutines/channels/ReceiveChannel;", "totalLength", "(Lkotlin/coroutines/CoroutineContext;Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Long;)Lkotlinx/coroutines/channels/ReceiveChannel;", "output", "Lkotlin/Pair;", "parsePart", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parsePartBody", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/http/cio/HttpHeadersMap;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parsePartBodyImpl", "parsePartHeaders", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parsePartHeadersImpl", "Lio/ktor/utils/io/core/BytePacketBuilder;", "parsePreamble", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/BytePacketBuilder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parsePreambleImpl", "skipBoundary", "sub", "indexOfPartial", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/HttpHeadersMap;)Lkotlinx/coroutines/channels/ReceiveChannel;", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;)Lkotlinx/coroutines/channels/ReceiveChannel;", "(Lkotlinx/coroutines/CoroutineScope;Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Long;)Lkotlinx/coroutines/channels/ReceiveChannel;", TtmlNode.RUBY_DELIMITER, "skipDelimiterOrEof", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefix", "prefixSkip", "startsWith", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)Z", "Lio/ktor/utils/io/LookAheadSession;", "startsWithDelimiter", "(Lio/ktor/utils/io/LookAheadSession;Ljava/nio/ByteBuffer;)I", "tryEnsureDelimiter", "trySkipDelimiterSuspend", "BoundaryTrailingBuffer", "Ljava/nio/ByteBuffer;", "CrLf", "", "PrefixChar", "B"}, k = 2, mv = {1, 4, 1})
public final class MultipartKt {
    private static final ByteBuffer BoundaryTrailingBuffer;
    private static final ByteBuffer CrLf;
    private static final byte PrefixChar = 45;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Simply copy required number of bytes from input to output instead")
    public static final /* synthetic */ Object copyMultipart(HttpHeadersMap httpHeadersMap, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Long lBoxLong;
        CharSequence charSequence = httpHeadersMap.get(HttpHeaders.CONTENT_LENGTH);
        Object objCopyTo = ByteReadChannelJVMKt.copyTo(byteReadChannel, byteWriteChannel, (charSequence == null || (lBoxLong = Boxing.boxLong(CharsKt.parseDecLong(charSequence))) == null) ? Long.MAX_VALUE : lBoxLong.longValue(), continuation);
        return objCopyTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCopyTo : Unit.INSTANCE;
    }

    public static /* synthetic */ Object parsePreamble$default(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, BytePacketBuilder bytePacketBuilder, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePreamble(byteBuffer, byteReadChannel, bytePacketBuilder, j, continuation);
    }

    @Deprecated(message = "This is going to be removed. Use parseMultipart instead.")
    public static final Object parsePreamble(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, BytePacketBuilder bytePacketBuilder, long j, Continuation<? super Long> continuation) {
        return parsePreambleImpl(byteBuffer, byteReadChannel, bytePacketBuilder, j, continuation);
    }

    static /* synthetic */ Object parsePreambleImpl$default(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, BytePacketBuilder bytePacketBuilder, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePreambleImpl(byteBuffer, byteReadChannel, bytePacketBuilder, j, continuation);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePreambleImpl$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/nio/ByteBuffer;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt$parsePreambleImpl$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ByteBuffer, Continuation<? super Unit>, Object> {
        final /* synthetic */ BytePacketBuilder $output;
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OutputArraysJVMKt.writeFully(this.$output, (ByteBuffer) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ByteBuffer byteBuffer, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(byteBuffer, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$output, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BytePacketBuilder bytePacketBuilder, Continuation continuation) {
            super(2, continuation);
            this.$output = bytePacketBuilder;
        }
    }

    static final /* synthetic */ Object parsePreambleImpl(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, BytePacketBuilder bytePacketBuilder, long j, Continuation<? super Long> continuation) {
        return copyUntilBoundary("preamble/prologue", byteBuffer, byteReadChannel, new AnonymousClass2(bytePacketBuilder, null), j, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v1, types: [io.ktor.http.cio.HttpHeadersMap] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    @kotlin.Deprecated(message = "This is going to be removed. Use parseMultipart instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object parsePart(java.nio.ByteBuffer r8, io.ktor.utils.io.ByteReadChannel r9, io.ktor.utils.io.ByteWriteChannel r10, long r11, kotlin.coroutines.Continuation<? super kotlin.Pair<io.ktor.http.cio.HttpHeadersMap, java.lang.Long>> r13) throws java.lang.Throwable {
        /*
            boolean r0 = r13 instanceof io.ktor.http.cio.MultipartKt.C04581
            if (r0 == 0) goto L14
            r0 = r13
            io.ktor.http.cio.MultipartKt$parsePart$1 r0 = (io.ktor.http.cio.MultipartKt.C04581) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 + r2
            r0.label = r13
            goto L19
        L14:
            io.ktor.http.cio.MultipartKt$parsePart$1 r0 = new io.ktor.http.cio.MultipartKt$parsePart$1
            r0.<init>(r13)
        L19:
            r7 = r0
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4e
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r8 = r7.L$0
            io.ktor.http.cio.HttpHeadersMap r8 = (io.ktor.http.cio.HttpHeadersMap) r8
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L8a
            goto L7a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            long r11 = r7.J$0
            java.lang.Object r8 = r7.L$2
            r10 = r8
            io.ktor.utils.io.ByteWriteChannel r10 = (io.ktor.utils.io.ByteWriteChannel) r10
            java.lang.Object r8 = r7.L$1
            r9 = r8
            io.ktor.utils.io.ByteReadChannel r9 = (io.ktor.utils.io.ByteReadChannel) r9
            java.lang.Object r8 = r7.L$0
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            kotlin.ResultKt.throwOnFailure(r13)
            goto L62
        L4e:
            kotlin.ResultKt.throwOnFailure(r13)
            r7.L$0 = r8
            r7.L$1 = r9
            r7.L$2 = r10
            r7.J$0 = r11
            r7.label = r3
            java.lang.Object r13 = parsePartHeadersImpl(r9, r7)
            if (r13 != r0) goto L62
            return r0
        L62:
            r1 = r8
            r3 = r10
            r5 = r11
            r8 = r13
            io.ktor.http.cio.HttpHeadersMap r8 = (io.ktor.http.cio.HttpHeadersMap) r8
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L8a
            r10 = 0
            r7.L$1 = r10     // Catch: java.lang.Throwable -> L8a
            r7.L$2 = r10     // Catch: java.lang.Throwable -> L8a
            r7.label = r2     // Catch: java.lang.Throwable -> L8a
            r2 = r9
            r4 = r8
            java.lang.Object r13 = parsePartBodyImpl(r1, r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L8a
            if (r13 != r0) goto L7a
            return r0
        L7a:
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Throwable -> L8a
            long r9 = r13.longValue()     // Catch: java.lang.Throwable -> L8a
            kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> L8a
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r9)     // Catch: java.lang.Throwable -> L8a
            r11.<init>(r8, r9)     // Catch: java.lang.Throwable -> L8a
            return r11
        L8a:
            r9 = move-exception
            r8.release()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.parsePart(java.nio.ByteBuffer, io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object parsePart$default(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePart(byteBuffer, byteReadChannel, byteWriteChannel, j, continuation);
    }

    @Deprecated(message = "This is going to be removed. Use parseMultipart instead.")
    public static final Object parsePartHeaders(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) {
        return parsePartHeadersImpl(byteReadChannel, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object parsePartHeadersImpl(io.ktor.utils.io.ByteReadChannel r8, kotlin.coroutines.Continuation<? super io.ktor.http.cio.HttpHeadersMap> r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof io.ktor.http.cio.MultipartKt.C04601
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1 r0 = (io.ktor.http.cio.MultipartKt.C04601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1 r0 = new io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1
            r0.<init>(r9)
        L19:
            r4 = r0
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r8 = r4.L$0
            io.ktor.http.cio.internals.CharArrayBuilder r8 = (io.ktor.http.cio.internals.CharArrayBuilder) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2f
            goto L55
        L2f:
            r9 = move-exception
            goto L64
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            io.ktor.http.cio.internals.CharArrayBuilder r9 = new io.ktor.http.cio.internals.CharArrayBuilder
            r1 = 0
            r9.<init>(r1, r2, r1)
            r4.L$0 = r9     // Catch: java.lang.Throwable -> L68
            r4.label = r2     // Catch: java.lang.Throwable -> L68
            r3 = 0
            r5 = 4
            r6 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r8 = io.ktor.http.cio.HttpParserKt.parseHeaders$default(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            if (r8 != r0) goto L52
            return r0
        L52:
            r7 = r9
            r9 = r8
            r8 = r7
        L55:
            io.ktor.http.cio.HttpHeadersMap r9 = (io.ktor.http.cio.HttpHeadersMap) r9     // Catch: java.lang.Throwable -> L2f
            if (r9 == 0) goto L5a
            return r9
        L5a:
            java.io.EOFException r9 = new java.io.EOFException     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = "Failed to parse multipart headers: unexpected end of stream"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Throwable r9 = (java.lang.Throwable) r9     // Catch: java.lang.Throwable -> L2f
            throw r9     // Catch: java.lang.Throwable -> L2f
        L64:
            r7 = r9
            r9 = r8
            r8 = r7
            goto L69
        L68:
            r8 = move-exception
        L69:
            r9.release()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.parsePartHeadersImpl(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object parsePartBody$default(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePartBody(byteBuffer, byteReadChannel, byteWriteChannel, httpHeadersMap, j, continuation);
    }

    @Deprecated(message = "This is going to be removed. Use parseMultipart instead.")
    public static final Object parsePartBody(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j, Continuation<? super Long> continuation) {
        return parsePartBodyImpl(byteBuffer, byteReadChannel, byteWriteChannel, httpHeadersMap, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object parsePartBodyImpl(java.nio.ByteBuffer r8, io.ktor.utils.io.ByteReadChannel r9, io.ktor.utils.io.ByteWriteChannel r10, io.ktor.http.cio.HttpHeadersMap r11, long r12, kotlin.coroutines.Continuation<? super java.lang.Long> r14) throws java.lang.Throwable {
        /*
            boolean r0 = r14 instanceof io.ktor.http.cio.MultipartKt.C04591
            if (r0 == 0) goto L14
            r0 = r14
            io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1 r0 = (io.ktor.http.cio.MultipartKt.C04591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 + r2
            r0.label = r14
            goto L19
        L14:
            io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1 r0 = new io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1
            r0.<init>(r14)
        L19:
            r7 = r0
            java.lang.Object r14 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L45
            if (r1 == r3) goto L3c
            if (r1 != r2) goto L34
            java.lang.Object r8 = r7.L$0
            r10 = r8
            io.ktor.utils.io.ByteWriteChannel r10 = (io.ktor.utils.io.ByteWriteChannel) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lb6
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r8 = r7.L$0
            r10 = r8
            io.ktor.utils.io.ByteWriteChannel r10 = (io.ktor.utils.io.ByteWriteChannel) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto L74
        L45:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.String r14 = "Content-Length"
            java.lang.CharSequence r11 = r11.get(r14)
            r14 = 0
            if (r11 == 0) goto L5a
            long r4 = io.ktor.http.cio.internals.CharsKt.parseDecLong(r11)
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            goto L5b
        L5a:
            r11 = r14
        L5b:
            if (r11 == 0) goto L9e
            long r1 = r11.longValue()
            int r8 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r8 > 0) goto L7b
            long r11 = r11.longValue()
            r7.L$0 = r10
            r7.label = r3
            java.lang.Object r14 = io.ktor.utils.io.ByteReadChannelJVMKt.copyTo(r9, r10, r11, r7)
            if (r14 != r0) goto L74
            return r0
        L74:
            java.lang.Number r14 = (java.lang.Number) r14
            long r8 = r14.longValue()
            goto Lbc
        L7b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Multipart part content length limit of "
            r8.<init>(r9)
            r8.append(r12)
            java.lang.String r9 = " exceeded (actual size is "
            r8.append(r9)
            r8.append(r11)
            r9 = 41
            r8.append(r9)
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L9e:
            io.ktor.http.cio.MultipartKt$parsePartBodyImpl$size$1 r11 = new io.ktor.http.cio.MultipartKt$parsePartBodyImpl$size$1
            r11.<init>(r10, r14)
            r4 = r11
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r7.L$0 = r10
            r7.label = r2
            java.lang.String r1 = "part"
            r2 = r8
            r3 = r9
            r5 = r12
            java.lang.Object r14 = copyUntilBoundary(r1, r2, r3, r4, r5, r7)
            if (r14 != r0) goto Lb6
            return r0
        Lb6:
            java.lang.Number r14 = (java.lang.Number) r14
            long r8 = r14.longValue()
        Lbc:
            r10.flush()
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.parsePartBodyImpl(java.nio.ByteBuffer, io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, io.ktor.http.cio.HttpHeadersMap, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object parsePartBodyImpl$default(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePartBodyImpl(byteBuffer, byteReadChannel, byteWriteChannel, httpHeadersMap, j, continuation);
    }

    @Deprecated(message = "This is going to be removed. Use parseMultipart instead.")
    public static final Object boundary(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, Continuation<? super Boolean> continuation) {
        return skipBoundary(byteBuffer, byteReadChannel, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object skipBoundary(java.nio.ByteBuffer r5, io.ktor.utils.io.ByteReadChannel r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.http.cio.MultipartKt.C04611
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.http.cio.MultipartKt$skipBoundary$1 r0 = (io.ktor.http.cio.MultipartKt.C04611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.http.cio.MultipartKt$skipBoundary$1 r0 = new io.ktor.http.cio.MultipartKt$skipBoundary$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r5 = (kotlin.jvm.internal.Ref.BooleanRef) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L78
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            r6 = r5
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = skipDelimiterOrEof(r6, r5, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            if (r5 != 0) goto L5d
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r5
        L5d:
            kotlin.jvm.internal.Ref$BooleanRef r5 = new kotlin.jvm.internal.Ref$BooleanRef
            r5.<init>()
            r7 = 0
            r5.element = r7
            io.ktor.http.cio.MultipartKt$skipBoundary$2 r7 = new io.ktor.http.cio.MultipartKt$skipBoundary$2
            r2 = 0
            r7.<init>(r5, r2)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.lookAheadSuspend(r7, r0)
            if (r6 != r1) goto L78
            return r1
        L78:
            boolean r5 = r5.element
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.skipBoundary(java.nio.ByteBuffer, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$skipBoundary$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/LookAheadSuspendSession;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt$skipBoundary$2", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {212, 223}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$lookAheadSuspend", "$this$lookAheadSuspend"})
    static final class C04622 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.io.IOException {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                java.lang.String r2 = "Failed to pass multipart boundary: unexpected end of stream"
                r3 = 45
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2b
                if (r1 == r5) goto L22
                if (r1 != r4) goto L1a
                java.lang.Object r0 = r7.L$0
                io.ktor.utils.io.LookAheadSuspendSession r0 = (io.ktor.utils.io.LookAheadSuspendSession) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L78
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L22:
                java.lang.Object r1 = r7.L$0
                io.ktor.utils.io.LookAheadSuspendSession r1 = (io.ktor.utils.io.LookAheadSuspendSession) r1
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r1
                goto L3d
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                io.ktor.utils.io.LookAheadSuspendSession r8 = (io.ktor.utils.io.LookAheadSuspendSession) r8
                r7.L$0 = r8
                r7.label = r5
                java.lang.Object r1 = r8.awaitAtLeast(r5, r7)
                if (r1 != r0) goto L3d
                return r0
            L3d:
                r1 = 0
                java.nio.ByteBuffer r1 = r8.request(r1, r5)
                if (r1 == 0) goto L9d
                int r6 = r1.position()
                byte r6 = r1.get(r6)
                if (r6 == r3) goto L51
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L51:
                int r6 = r1.remaining()
                if (r6 <= r5) goto L6c
                int r6 = r1.position()
                int r6 = r6 + r5
                byte r1 = r1.get(r6)
                if (r1 != r3) goto L6c
                kotlin.jvm.internal.Ref$BooleanRef r0 = r7.$result
                r0.element = r5
                r8.consumed(r4)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L6c:
                r7.L$0 = r8
                r7.label = r4
                java.lang.Object r1 = r8.awaitAtLeast(r4, r7)
                if (r1 != r0) goto L77
                return r0
            L77:
                r0 = r8
            L78:
                java.nio.ByteBuffer r8 = r0.request(r5, r5)
                if (r8 == 0) goto L95
                int r1 = r8.position()
                byte r8 = r8.get(r1)
                if (r8 != r3) goto L92
                kotlin.jvm.internal.Ref$BooleanRef r8 = r7.$result
                r8.element = r5
                r0.consumed(r4)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L92:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L95:
                java.io.IOException r8 = new java.io.IOException
                r8.<init>(r2)
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                throw r8
            L9d:
                java.io.IOException r8 = new java.io.IOException
                r8.<init>(r2)
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.C04622.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation<? super Unit> continuation) {
            return ((C04622) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04622 c04622 = new C04622(this.$result, continuation);
            c04622.L$0 = obj;
            return c04622;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04622(Ref.BooleanRef booleanRef, Continuation continuation) {
            super(2, continuation);
            this.$result = booleanRef;
        }
    }

    @Deprecated(message = "This is going to be removed.")
    public static final boolean expectMultipart(HttpHeadersMap httpHeadersMap) {
        Intrinsics.checkNotNullParameter(httpHeadersMap, "");
        CharSequence charSequence = httpHeadersMap.get("Content-Type");
        if (charSequence != null) {
            return StringsKt.startsWith$default(charSequence, (CharSequence) "multipart/", false, 2, (Object) null);
        }
        return false;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Specify CoroutineScope explicitly")
    public static final /* synthetic */ ReceiveChannel<MultipartEvent> parseMultipart(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap) {
        Intrinsics.checkNotNullParameter(coroutineContext, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(httpHeadersMap, "");
        return parseMultipart(CoroutineScopeKt.IsEnabledMessage(coroutineContext), byteReadChannel, httpHeadersMap);
    }

    public static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap) throws IOException {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(httpHeadersMap, "");
        CharSequence charSequence = httpHeadersMap.get("Content-Type");
        if (charSequence == null) {
            throw new IOException("Failed to parse multipart: no Content-Type header");
        }
        CharSequence charSequence2 = httpHeadersMap.get(HttpHeaders.CONTENT_LENGTH);
        return parseMultipart(coroutineScope, byteReadChannel, charSequence, charSequence2 != null ? Long.valueOf(CharsKt.parseDecLong(charSequence2)) : null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Specify coroutine scope explicitly")
    public static final /* synthetic */ ReceiveChannel<MultipartEvent> parseMultipart(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l) {
        Intrinsics.checkNotNullParameter(coroutineContext, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        return parseMultipart(CoroutineScopeKt.IsEnabledMessage(coroutineContext), byteReadChannel, charSequence, l);
    }

    public static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l) throws IOException {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (!StringsKt.startsWith$default(charSequence, (CharSequence) "multipart/", false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder("Failed to parse multipart: Content-Type should be multipart/* but it is ");
            sb.append(charSequence);
            throw new IOException(sb.toString());
        }
        return parseMultipart(coroutineScope, parseBoundaryInternal(charSequence), byteReadChannel, l);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use parseMultipart with coroutine scope specified")
    public static final /* synthetic */ ReceiveChannel<MultipartEvent> parseMultipart(CoroutineContext coroutineContext, ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, Long l) {
        Intrinsics.checkNotNullParameter(coroutineContext, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        return parseMultipart(CoroutineScopeKt.IsEnabledMessage(coroutineContext), byteBuffer, byteReadChannel, l);
    }

    @Deprecated(message = "This is going to be removed. Use parseMultipart(contentType) instead.")
    public static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, Long l) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        return ProduceKt.IsEnabledMessageCompanion(coroutineScope, null, 0, new C04571(byteReadChannel, byteBuffer, l, null), 3);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parseMultipart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/http/cio/MultipartEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt$parseMultipart$1", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 12}, IsEnabledMessageCompanion = {324, 327, 330, 337, 340, 343, 348, 352, 357, 367, 375, 375, 378, 380}, ToggleMessage = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "J$0", "L$0"}, ToggleMessageCompanion = {"$this$produce", "firstBoundary", "preamble", "readBeforeParse", "$this$produce", "firstBoundary", "readBeforeParse", "$this$produce", "readBeforeParse", "$this$produce", "trailingBuffer", "readBeforeParse", "$this$produce", "trailingBuffer", "readBeforeParse", "$this$produce", "trailingBuffer", "readBeforeParse", "$this$produce", "trailingBuffer", "body", "headers", "readBeforeParse", "$this$produce", "trailingBuffer", "body", "headers", "hh", "readBeforeParse", "$this$produce", "trailingBuffer", "body", "headers", "hh", "readBeforeParse", "$this$produce", "trailingBuffer", "readBeforeParse", "$this$produce"})
    static final class C04571 extends SuspendLambda implements Function2<ProducerScope<? super MultipartEvent>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $boundaryPrefixed;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0085: MOVE (r14 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:17:0x0085 */
        /* JADX WARN: Removed duplicated region for block: B:101:0x031b  */
        /* JADX WARN: Removed duplicated region for block: B:102:0x031f  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0353  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x017c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0185  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0188  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x01ad A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01c6 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x020b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0229 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0237 A[Catch: all -> 0x0332, TRY_LEAVE, TryCatch #1 {all -> 0x0332, blocks: (B:64:0x0231, B:66:0x0237), top: B:124:0x0231 }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0294 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x029d  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x02e1 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0306  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0292 -> B:75:0x0295). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 896
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.C04571.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super MultipartEvent> producerScope, Continuation<? super Unit> continuation) {
            return ((C04571) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04571 c04571 = new C04571(this.$input, this.$boundaryPrefixed, this.$totalLength, continuation);
            c04571.L$0 = obj;
            return c04571;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04571(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Long l, Continuation continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
            this.$boundaryPrefixed = byteBuffer;
            this.$totalLength = l;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #2 {all -> 0x007c, blocks: (B:13:0x0045, B:27:0x00c4, B:29:0x00cc, B:32:0x00d8, B:18:0x0078), top: B:51:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8 A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x007c, blocks: (B:13:0x0045, B:27:0x00c4, B:29:0x00cc, B:32:0x00d8, B:18:0x0078), top: B:51:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f4 -> B:36:0x00fe). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object copyUntilBoundary(java.lang.String r19, java.nio.ByteBuffer r20, io.ktor.utils.io.ByteReadChannel r21, kotlin.jvm.functions.Function2<? super java.nio.ByteBuffer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r22, long r23, kotlin.coroutines.Continuation<? super java.lang.Long> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.copyUntilBoundary(java.lang.String, java.nio.ByteBuffer, io.ktor.utils.io.ByteReadChannel, kotlin.jvm.functions.Function2, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object copyUntilBoundary$default(String str, ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, Function2 function2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyUntilBoundary(str, byteBuffer, byteReadChannel, function2, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int findBoundary(java.lang.CharSequence r12) {
        /*
            int r0 = r12.length()
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        L8:
            if (r2 >= r0) goto L5d
            char r5 = r12.charAt(r2)
            r6 = 59
            r7 = 1
            if (r3 == 0) goto L56
            r8 = 44
            r9 = 2
            if (r3 == r7) goto L34
            r10 = 3
            r11 = 34
            if (r3 == r9) goto L2b
            r6 = 4
            if (r3 == r10) goto L23
            if (r3 == r6) goto L32
            goto L5a
        L23:
            if (r5 == r11) goto L58
            r7 = 92
            if (r5 != r7) goto L5a
            r3 = r6
            goto L5a
        L2b:
            if (r5 == r11) goto L32
            if (r5 == r8) goto L54
            if (r5 == r6) goto L58
            goto L5a
        L32:
            r3 = r10
            goto L5a
        L34:
            r10 = 61
            if (r5 != r10) goto L3a
            r3 = r9
            goto L5a
        L3a:
            if (r5 != r6) goto L3e
            r4 = r1
            goto L5a
        L3e:
            if (r5 == r8) goto L54
            r6 = 32
            if (r5 == r6) goto L5a
            if (r4 != 0) goto L51
            java.lang.String r5 = "boundary="
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = kotlin.text.StringsKt.startsWith(r12, r5, r2, r7)
            if (r5 == 0) goto L51
            return r2
        L51:
            int r4 = r4 + 1
            goto L5a
        L54:
            r3 = r1
            goto L5a
        L56:
            if (r5 != r6) goto L5a
        L58:
            r4 = r1
            r3 = r7
        L5a:
            int r2 = r2 + 1
            goto L8
        L5d:
            r12 = -1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.findBoundary(java.lang.CharSequence):int");
    }

    @Deprecated(message = "This is going to become internal. Use parseMultipart instead or file a ticket explaining why do you need this function.")
    public static final ByteBuffer parseBoundary(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        return parseBoundaryInternal(charSequence);
    }

    public static final ByteBuffer parseBoundaryInternal(CharSequence charSequence) throws IOException {
        Intrinsics.checkNotNullParameter(charSequence, "");
        int iFindBoundary = findBoundary(charSequence);
        if (iFindBoundary == -1) {
            throw new IOException("Failed to parse multipart: Content-Type's boundary parameter is missing");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(74);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "");
        byteBufferAllocate.put(Ascii.CR);
        byteBufferAllocate.put((byte) 10);
        byteBufferAllocate.put(PrefixChar);
        byteBufferAllocate.put(PrefixChar);
        int length = charSequence.length();
        char c = 0;
        for (int i = iFindBoundary + 9; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            int i2 = 65535 & cCharAt;
            if (i2 > 127) {
                StringBuilder sb = new StringBuilder("Failed to parse multipart: wrong boundary byte 0x");
                String string = Integer.toString(i2, kotlin.text.CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "");
                sb.append(string);
                sb.append(" - should be 7bit character");
                throw new IOException(sb.toString());
            }
            if (c != 0) {
                if (c == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    if (byteBufferAllocate.hasRemaining()) {
                        byteBufferAllocate.put((byte) i2);
                    } else {
                        throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
                    }
                } else if (c == 2) {
                    if (cCharAt != '\\') {
                        if (cCharAt == '\"') {
                            break;
                        }
                        if (byteBufferAllocate.hasRemaining()) {
                            byteBufferAllocate.put((byte) i2);
                        } else {
                            throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
                        }
                    } else {
                        c = 3;
                    }
                } else if (c != 3) {
                    continue;
                } else if (byteBufferAllocate.hasRemaining()) {
                    byteBufferAllocate.put((byte) i2);
                    c = 2;
                } else {
                    throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                byteBufferAllocate.put((byte) i2);
                c = 1;
            }
        }
        byteBufferAllocate.flip();
        if (byteBufferAllocate.remaining() != 4) {
            return byteBufferAllocate;
        }
        throw new IOException("Empty multipart boundary is not allowed");
    }

    public static final Object skipDelimiterOrEof(ByteReadChannel byteReadChannel, final ByteBuffer byteBuffer, Continuation<? super Boolean> continuation) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (byteBuffer.remaining() > 8192) {
            StringBuilder sb = new StringBuilder("Delimiter of ");
            sb.append(byteBuffer.remaining());
            sb.append(" bytes is too long: at most 8192 bytes could be checked");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        byteReadChannel.lookAhead(new Function1<LookAheadSession, Unit>() { // from class: io.ktor.http.cio.MultipartKt.skipDelimiterOrEof.3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LookAheadSession lookAheadSession) {
                Intrinsics.checkNotNullParameter(lookAheadSession, "");
                booleanRef.element = MultipartKt.tryEnsureDelimiter(lookAheadSession, byteBuffer) == byteBuffer.remaining();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(LookAheadSession lookAheadSession) {
                invoke2(lookAheadSession);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        if (booleanRef.element) {
            return Boxing.boxBoolean(true);
        }
        return trySkipDelimiterSuspend(byteReadChannel, byteBuffer, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object trySkipDelimiterSuspend(io.ktor.utils.io.ByteReadChannel r5, java.nio.ByteBuffer r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.http.cio.MultipartKt.C04631
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$1 r0 = (io.ktor.http.cio.MultipartKt.C04631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$1 r0 = new io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r5 = (kotlin.jvm.internal.Ref.BooleanRef) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            r7.element = r3
            io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$2 r2 = new io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$2
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.lookAheadSuspend(r2, r0)
            if (r5 != r1) goto L53
            return r1
        L53:
            r5 = r7
        L54:
            boolean r5 = r5.element
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.trySkipDelimiterSuspend(io.ktor.utils.io.ByteReadChannel, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/LookAheadSuspendSession;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$2", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {600, 600}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$lookAheadSuspend", "$this$lookAheadSuspend"})
    static final class C04642 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $delimiter;
        final /* synthetic */ Ref.BooleanRef $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.io.IOException {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r5.L$0
                io.ktor.utils.io.LookAheadSuspendSession r0 = (io.ktor.utils.io.LookAheadSuspendSession) r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L55
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                java.lang.Object r1 = r5.L$0
                io.ktor.utils.io.LookAheadSuspendSession r1 = (io.ktor.utils.io.LookAheadSuspendSession) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L41
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                io.ktor.utils.io.LookAheadSuspendSession r6 = (io.ktor.utils.io.LookAheadSuspendSession) r6
                java.nio.ByteBuffer r1 = r5.$delimiter
                int r1 = r1.remaining()
                r5.L$0 = r6
                r5.label = r3
                java.lang.Object r1 = r6.awaitAtLeast(r1, r5)
                if (r1 != r0) goto L3e
                return r0
            L3e:
                r4 = r1
                r1 = r6
                r6 = r4
            L41:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L66
                r5.L$0 = r1
                r5.label = r2
                java.lang.Object r6 = r1.awaitAtLeast(r3, r5)
                if (r6 != r0) goto L54
                return r0
            L54:
                r0 = r1
            L55:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L65
                kotlin.jvm.internal.Ref$BooleanRef r6 = r5.$result
                r0 = 0
                r6.element = r0
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L65:
                r1 = r0
            L66:
                io.ktor.utils.io.LookAheadSession r1 = (io.ktor.utils.io.LookAheadSession) r1
                java.nio.ByteBuffer r6 = r5.$delimiter
                int r6 = io.ktor.http.cio.MultipartKt.access$tryEnsureDelimiter(r1, r6)
                java.nio.ByteBuffer r0 = r5.$delimiter
                int r0 = r0.remaining()
                if (r6 != r0) goto L79
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L79:
                java.io.IOException r6 = new java.io.IOException
                java.lang.String r0 = "Broken delimiter occurred"
                r6.<init>(r0)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.C04642.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation<? super Unit> continuation) {
            return ((C04642) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04642 c04642 = new C04642(this.$delimiter, this.$result, continuation);
            c04642.L$0 = obj;
            return c04642;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04642(ByteBuffer byteBuffer, Ref.BooleanRef booleanRef, Continuation continuation) {
            super(2, continuation);
            this.$delimiter = byteBuffer;
            this.$result = booleanRef;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int tryEnsureDelimiter(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) throws IOException {
        int iStartsWithDelimiter = startsWithDelimiter(lookAheadSession, byteBuffer);
        if (iStartsWithDelimiter == -1) {
            throw new IOException("Failed to skip delimiter: actual bytes differ from delimiter bytes");
        }
        if (iStartsWithDelimiter < byteBuffer.remaining()) {
            return iStartsWithDelimiter;
        }
        lookAheadSession.consumed(byteBuffer.remaining());
        return byteBuffer.remaining();
    }

    static /* synthetic */ boolean startsWith$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return startsWith(byteBuffer, byteBuffer2, i);
    }

    private static final boolean startsWith(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining() - i);
        if (iMin <= 0) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int iPosition2 = byteBuffer2.position();
        for (int i2 = 0; i2 < iMin; i2++) {
            if (byteBuffer.get(iPosition + i2) != byteBuffer2.get(iPosition2 + i + i2)) {
                return false;
            }
        }
        return true;
    }

    private static final int startsWithDelimiter(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferRequest = lookAheadSession.request(0, 1);
        if (byteBufferRequest == null) {
            return 0;
        }
        int iIndexOfPartial = indexOfPartial(byteBufferRequest, byteBuffer);
        if (iIndexOfPartial != 0) {
            return -1;
        }
        int iMin = Math.min(byteBufferRequest.remaining() - iIndexOfPartial, byteBuffer.remaining());
        int iRemaining = byteBuffer.remaining() - iMin;
        if (iRemaining > 0) {
            ByteBuffer byteBufferRequest2 = lookAheadSession.request(iIndexOfPartial + iMin, iRemaining);
            if (byteBufferRequest2 == null) {
                return iMin;
            }
            if (!startsWith(byteBufferRequest2, byteBuffer, iMin)) {
                return -1;
            }
        }
        return byteBuffer.remaining();
    }

    private static final int indexOfPartial(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int i;
        int iPosition = byteBuffer2.position();
        int iRemaining = byteBuffer2.remaining();
        byte b = byteBuffer2.get(iPosition);
        int iLimit = byteBuffer.limit();
        loop0: for (int iPosition2 = byteBuffer.position(); iPosition2 < iLimit; iPosition2++) {
            if (byteBuffer.get(iPosition2) == b) {
                while (i < iRemaining) {
                    int i2 = iPosition2 + i;
                    if (i2 == iLimit) {
                        break loop0;
                    }
                    i = byteBuffer.get(i2) == byteBuffer2.get(iPosition + i) ? i + 1 : 1;
                }
                return iPosition2 - byteBuffer.position();
            }
        }
        return -1;
    }

    static {
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, "\r\n", 0, 2));
        Intrinsics.checkNotNull(byteBufferWrap);
        CrLf = byteBufferWrap;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
        Intrinsics.checkNotNull(byteBufferAllocate);
        BoundaryTrailingBuffer = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$copyUntilBoundary$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0082@"}, d2 = {"", "name", "Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "writeFully", "", "limit", "continuation", "copyUntilBoundary"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "copyUntilBoundary", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, IsEnabledMessageCompanion = {401, WalletConstants.ERROR_CODE_INVALID_PARAMETERS}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "I$0"}, ToggleMessageCompanion = {"name", "boundaryPrefixed", "input", "writeFully", "buffer", "limit", "copied", "name", "boundaryPrefixed", "input", "writeFully", "buffer", "limit", "copied", "rc"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.copyUntilBoundary(null, null, null, null, 0L, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\bH\u0087@"}, d2 = {"Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", "limit", "Lkotlin/coroutines/Continuation;", "Lkotlin/Pair;", "Lio/ktor/http/cio/HttpHeadersMap;", "continuation", "", "parsePart"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "parsePart", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0, 0, 0, 0, 1}, IsEnabledMessageCompanion = {126, 128}, ToggleMessage = {"L$0", "L$1", "L$2", "J$0", "L$0"}, ToggleMessageCompanion = {"boundaryPrefixed", "input", "output", "limit", "headers"})
    static final class C04581 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePart(null, null, null, 0L, this);
        }

        C04581(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0082@"}, d2 = {"Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "", "limit", "Lkotlin/coroutines/Continuation;", "continuation", "", "parsePartBodyImpl"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "parsePartBodyImpl", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {182, 184}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"output", "output"})
    static final class C04591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartBodyImpl(null, null, null, null, 0L, this);
        }

        C04591(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lkotlin/coroutines/Continuation;", "Lio/ktor/http/cio/HttpHeadersMap;", "continuation", "", "parsePartHeadersImpl", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "parsePartHeadersImpl", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {151}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"builder"})
    static final class C04601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartHeadersImpl(null, this);
        }

        C04601(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$skipBoundary$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "skipBoundary", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "skipBoundary", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {205, Primes.SMALL_FACTOR_LIMIT}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"input", "result"})
    static final class C04611 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.skipBoundary(null, null, this);
        }

        C04611(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$trySkipDelimiterSuspend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/ByteBuffer;", TtmlNode.RUBY_DELIMITER, "Lkotlin/coroutines/Continuation;", "", "continuation", "", "trySkipDelimiterSuspend", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "trySkipDelimiterSuspend", ColorUtilsCompanion = "Multipart.kt", FlutterError = "io.ktor.http.cio.MultipartKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {599}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"result"})
    static final class C04631 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.trySkipDelimiterSuspend(null, null, this);
        }

        C04631(Continuation continuation) {
            super(continuation);
        }
    }
}
