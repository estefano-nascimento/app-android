package io.ktor.util;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.CoroutinesKt;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0012\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0017\u0010\u0015\u001a\u00020\u00148\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u0019\u001a\u00020\u00008\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u001a\u0010\u001b\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "flag", "", "has", "(II)Z", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "source", "gzip", "inflate", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Z)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/util/zip/Inflater;", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/ByteBuffer;", "buffer", "Ljava/util/zip/Checksum;", "checksum", "inflateTo", "(Ljava/util/zip/Inflater;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Ljava/util/zip/Checksum;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/Encoder;", "Deflate", "Lio/ktor/util/Encoder;", "getDeflate", "()Lio/ktor/util/Encoder;", "GZIP_HEADER_SIZE", "I", "GZip", "getGZip"}, k = 2, mv = {1, 4, 1})
public final class EncodersJvmKt {
    private static final int GZIP_HEADER_SIZE = 10;
    private static final Encoder Deflate = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
        @Override // io.ktor.util.Encoder
        public final ByteReadChannel encode(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel) {
            Intrinsics.checkNotNullParameter(coroutineScope, "");
            Intrinsics.checkNotNullParameter(byteReadChannel, "");
            return DeflaterKt.deflated$default(byteReadChannel, true, (ObjectPool) null, coroutineScope.getCoroutineContext(), 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public final ByteReadChannel decode(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel) {
            Intrinsics.checkNotNullParameter(coroutineScope, "");
            Intrinsics.checkNotNullParameter(byteReadChannel, "");
            return EncodersJvmKt.inflate(coroutineScope, byteReadChannel, false);
        }
    };
    private static final Encoder GZip = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
        @Override // io.ktor.util.Encoder
        public final ByteReadChannel encode(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel) {
            Intrinsics.checkNotNullParameter(coroutineScope, "");
            Intrinsics.checkNotNullParameter(byteReadChannel, "");
            return DeflaterKt.deflated$default(byteReadChannel, true, (ObjectPool) null, coroutineScope.getCoroutineContext(), 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public final ByteReadChannel decode(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel) {
            Intrinsics.checkNotNullParameter(coroutineScope, "");
            Intrinsics.checkNotNullParameter(byteReadChannel, "");
            return EncodersJvmKt.inflate$default(coroutineScope, byteReadChannel, false, 2, null);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(int i, int i2) {
        return (i & i2) != 0;
    }

    static /* synthetic */ ByteReadChannel inflate$default(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return inflate(coroutineScope, byteReadChannel, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel inflate(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, boolean z) {
        return CoroutinesKt.writer$default(coroutineScope, (CoroutineContext) null, false, (Function2) new AnonymousClass1(z, byteReadChannel, null), 3, (Object) null).getChannel();
    }

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflate$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/WriterScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "EncodersJvm.kt", FlutterError = "io.ktor.util.EncodersJvmKt$inflate$1", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, IsEnabledMessageCompanion = {59, 76, 155, 158, 94, 100, 114}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, ToggleMessageCompanion = {"$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "extraLen", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "n$iv", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ByteReadChannel $source;
        byte B$0;
        byte B$1;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        short S$0;
        int label;

        /* JADX WARN: Not initialized variable reg: 10, insn: 0x0450: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:128:0x044f */
        /* JADX WARN: Not initialized variable reg: 11, insn: 0x0451: MOVE (r9 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:128:0x044f */
        /* JADX WARN: Not initialized variable reg: 9, insn: 0x044f: MOVE (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:128:0x044f */
        /* JADX WARN: Removed duplicated region for block: B:101:0x035c A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:106:0x039b A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0168  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x01b2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x01e0  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x01e8  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x022f  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0286  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x02b9 A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x02dc  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x02dd A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x02f5 A[Catch: all -> 0x0088, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0341 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #2 {all -> 0x0088, blocks: (B:7:0x0037, B:105:0x0382, B:99:0x0356, B:101:0x035c, B:106:0x039b, B:108:0x039f, B:110:0x03a7, B:112:0x03c5, B:115:0x03ca, B:116:0x03f0, B:117:0x03f1, B:118:0x03fe, B:119:0x03ff, B:120:0x0424, B:121:0x0425, B:126:0x0441, B:127:0x044e, B:10:0x005e, B:89:0x0323, B:81:0x02ef, B:83:0x02f5, B:85:0x02fb, B:90:0x033c, B:72:0x02b1, B:74:0x02b9, B:77:0x02d4, B:80:0x02dd, B:91:0x0341, B:94:0x0347, B:97:0x0350, B:98:0x0351, B:13:0x0081), top: B:138:0x000e }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x037f -> B:105:0x0382). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x02dc -> B:72:0x02b1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02dd -> B:81:0x02ef). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x031e -> B:89:0x0323). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.io.EOFException {
            /*
                Method dump skipped, instruction units count: 1150
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gzip, this.$source, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, ByteReadChannel byteReadChannel, Continuation continuation) {
            super(2, continuation);
            this.$gzip = z;
            this.$source = byteReadChannel;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ java.lang.Object inflateTo(java.util.zip.Inflater r5, io.ktor.utils.io.ByteWriteChannel r6, java.nio.ByteBuffer r7, java.util.zip.Checksum r8, kotlin.coroutines.Continuation<? super java.lang.Integer> r9) throws java.util.zip.DataFormatException {
        /*
            boolean r0 = r9 instanceof io.ktor.util.EncodersJvmKt.C04971
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.util.EncodersJvmKt$inflateTo$1 r0 = (io.ktor.util.EncodersJvmKt.C04971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.util.EncodersJvmKt$inflateTo$1 r0 = new io.ktor.util.EncodersJvmKt$inflateTo$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            r7.clear()
            byte[] r9 = r7.array()
            int r2 = r7.position()
            int r4 = r7.remaining()
            int r5 = r5.inflate(r9, r2, r4)
            int r9 = r7.position()
            int r9 = r9 + r5
            r7.position(r9)
            r7.flip()
            io.ktor.util.DeflaterKt.updateKeepPosition(r8, r7)
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.writeFully(r7, r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt.inflateTo(java.util.zip.Inflater, io.ktor.utils.io.ByteWriteChannel, java.nio.ByteBuffer, java.util.zip.Checksum, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflateTo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Ljava/util/zip/Inflater;", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/ByteBuffer;", "buffer", "Ljava/util/zip/Checksum;", "checksum", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "inflateTo", "(Ljava/util/zip/Inflater;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Ljava/util/zip/Checksum;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "inflateTo", ColorUtilsCompanion = "EncodersJvm.kt", FlutterError = "io.ktor.util.EncodersJvmKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {151}, ToggleMessage = {"I$0"}, ToggleMessageCompanion = {"inflated"})
    static final class C04971 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncodersJvmKt.inflateTo(null, null, null, null, this);
        }

        C04971(Continuation continuation) {
            super(continuation);
        }
    }

    public static final Encoder getGZip() {
        return GZip;
    }

    public static final Encoder getDeflate() {
        return Deflate;
    }
}
