package io.ktor.network.sockets;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.appsflyer.AppsFlyerProperties;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.CoroutinesKt;
import io.ktor.utils.io.LookAheadSuspendSession;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SocketChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0011\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/channels/WritableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/ReaderJob;", "attachForWritingDirectImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/WritableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "attachForWritingImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/WritableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/ReaderJob;"}, k = 2, mv = {1, 4, 1})
public final class CIOWriterKt {
    public static /* synthetic */ ReaderJob attachForWritingImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 32) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForWritingImpl(coroutineScope, byteChannel, writableByteChannel, selectable, selectorManager, objectPool, tCPClientSocketOptions);
    }

    public static final ReaderJob attachForWritingImpl(CoroutineScope coroutineScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool<ByteBuffer> objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteChannel, "");
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(selectable, "");
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        return CoroutinesKt.reader(coroutineScope, Dispatchers.ColorUtils().plus(new CoroutineName("cio-to-nio-writer")), byteChannel, new C04821(tCPClientSocketOptions, byteChannel, objectPool.borrow(), writableByteChannel, selectable, selectorManager, objectPool, null));
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingImpl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/ReaderScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CIOWriter.kt", FlutterError = "io.ktor.network.sockets.CIOWriterKt$attachForWritingImpl$1", IsEnabledMessage = {0, 1, 1, 2, 2, 2}, IsEnabledMessageCompanion = {39, 52, 52}, ToggleMessage = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"}, ToggleMessageCompanion = {SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "rc", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "rc", "$this$withTimeout$iv"})
    static final class C04821 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool $pool;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: Code restructure failed: missing block: B:87:0x014e, code lost:
        
            r2 = r8;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bb A[Catch: all -> 0x0157, TRY_ENTER, TryCatch #2 {all -> 0x0157, blocks: (B:68:0x014a, B:69:0x014e, B:41:0x00c0, B:28:0x007c, B:31:0x0094, B:34:0x009f, B:40:0x00bb, B:43:0x00c8, B:46:0x00d6, B:48:0x00e4, B:51:0x0100, B:53:0x0108, B:56:0x010e, B:72:0x0159, B:73:0x015c, B:15:0x0039, B:18:0x0042, B:21:0x004f, B:23:0x0053, B:26:0x005f, B:8:0x0021, B:63:0x013c, B:65:0x0144, B:58:0x0112, B:60:0x0120, B:67:0x0148), top: B:84:0x000d, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c8 A[Catch: all -> 0x0157, TryCatch #2 {all -> 0x0157, blocks: (B:68:0x014a, B:69:0x014e, B:41:0x00c0, B:28:0x007c, B:31:0x0094, B:34:0x009f, B:40:0x00bb, B:43:0x00c8, B:46:0x00d6, B:48:0x00e4, B:51:0x0100, B:53:0x0108, B:56:0x010e, B:72:0x0159, B:73:0x015c, B:15:0x0039, B:18:0x0042, B:21:0x004f, B:23:0x0053, B:26:0x005f, B:8:0x0021, B:63:0x013c, B:65:0x0144, B:58:0x0112, B:60:0x0120, B:67:0x0148), top: B:84:0x000d, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00e4 A[Catch: all -> 0x0157, TryCatch #2 {all -> 0x0157, blocks: (B:68:0x014a, B:69:0x014e, B:41:0x00c0, B:28:0x007c, B:31:0x0094, B:34:0x009f, B:40:0x00bb, B:43:0x00c8, B:46:0x00d6, B:48:0x00e4, B:51:0x0100, B:53:0x0108, B:56:0x010e, B:72:0x0159, B:73:0x015c, B:15:0x0039, B:18:0x0042, B:21:0x004f, B:23:0x0053, B:26:0x005f, B:8:0x0021, B:63:0x013c, B:65:0x0144, B:58:0x0112, B:60:0x0120, B:67:0x0148), top: B:84:0x000d, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0108 A[Catch: all -> 0x0157, TryCatch #2 {all -> 0x0157, blocks: (B:68:0x014a, B:69:0x014e, B:41:0x00c0, B:28:0x007c, B:31:0x0094, B:34:0x009f, B:40:0x00bb, B:43:0x00c8, B:46:0x00d6, B:48:0x00e4, B:51:0x0100, B:53:0x0108, B:56:0x010e, B:72:0x0159, B:73:0x015c, B:15:0x0039, B:18:0x0042, B:21:0x004f, B:23:0x0053, B:26:0x005f, B:8:0x0021, B:63:0x013c, B:65:0x0144, B:58:0x0112, B:60:0x0120, B:67:0x0148), top: B:84:0x000d, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x010c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:41:0x00c0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x010a -> B:46:0x00d6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x011e -> B:63:0x013c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0139 -> B:63:0x013c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 372
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.C04821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C04821) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04821 c04821 = new C04821(this.$socketOptions, this.$channel, this.$buffer, this.$nioChannel, this.$selectable, this.$selector, this.$pool, continuation);
            c04821.L$0 = obj;
            return c04821;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04821(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ByteBuffer byteBuffer, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, Continuation continuation) {
            super(2, continuation);
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$buffer = byteBuffer;
            this.$nioChannel = writableByteChannel;
            this.$selectable = selectable;
            this.$selector = selectorManager;
            this.$pool = objectPool;
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/ReaderScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CIOWriter.kt", FlutterError = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {83}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            WritableByteChannel writableByteChannel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ReaderScope readerScope = (ReaderScope) this.L$0;
                    this.$selectable.interestOp(SelectInterest.WRITE, false);
                    ByteChannel byteChannel = this.$channel;
                    C02791 c02791 = new C02791(readerScope, null);
                    this.label = 1;
                    if (byteChannel.lookAheadSuspend(c02791, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (writableByteChannel instanceof SocketChannel) {
                    try {
                        ((SocketChannel) writableByteChannel).socket().shutdownOutput();
                    } catch (ClosedChannelException unused) {
                    }
                }
                return Unit.INSTANCE;
            } finally {
                this.$selectable.interestOp(SelectInterest.WRITE, false);
                writableByteChannel = this.$nioChannel;
                if (writableByteChannel instanceof SocketChannel) {
                    try {
                        ((SocketChannel) writableByteChannel).socket().shutdownOutput();
                    } catch (ClosedChannelException unused2) {
                    }
                }
            }
        }

        /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/LookAheadSuspendSession;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CIOWriter.kt", FlutterError = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1$1", IsEnabledMessage = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, IsEnabledMessageCompanion = {96, 108, 108}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, ToggleMessageCompanion = {"$this$lookAheadSuspend", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "$this$lookAheadSuspend", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "buffer", "rc", "$this$lookAheadSuspend", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "buffer", "rc", "$this$withTimeout$iv"})
        static final class C02791 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {
            final /* synthetic */ ReaderScope $this_reader;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x009f -> B:34:0x00c4). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ba -> B:24:0x009b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0116 -> B:39:0x00da). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0130 -> B:55:0x0158). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0155 -> B:55:0x0158). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 379
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.AnonymousClass1.C02791.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation<? super Unit> continuation) {
                return ((C02791) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Intrinsics.checkNotNullParameter(continuation, "");
                C02791 c02791 = AnonymousClass1.this.new C02791(this.$this_reader, continuation);
                c02791.L$0 = obj;
                return c02791;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02791(ReaderScope readerScope, Continuation continuation) {
                super(2, continuation);
                this.$this_reader = readerScope;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$channel, this.$socketOptions, this.$nioChannel, this.$selector, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Selectable selectable, ByteChannel byteChannel, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, WritableByteChannel writableByteChannel, SelectorManager selectorManager, Continuation continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$channel = byteChannel;
            this.$socketOptions = tCPClientSocketOptions;
            this.$nioChannel = writableByteChannel;
            this.$selector = selectorManager;
        }
    }

    public static /* synthetic */ ReaderJob attachForWritingDirectImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForWritingDirectImpl(coroutineScope, byteChannel, writableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    public static final ReaderJob attachForWritingDirectImpl(CoroutineScope coroutineScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteChannel, "");
        Intrinsics.checkNotNullParameter(writableByteChannel, "");
        Intrinsics.checkNotNullParameter(selectable, "");
        Intrinsics.checkNotNullParameter(selectorManager, "");
        return CoroutinesKt.reader(coroutineScope, Dispatchers.ColorUtils().plus(new CoroutineName("cio-to-nio-writer")), byteChannel, new AnonymousClass1(selectable, byteChannel, tCPClientSocketOptions, writableByteChannel, selectorManager, null));
    }
}
