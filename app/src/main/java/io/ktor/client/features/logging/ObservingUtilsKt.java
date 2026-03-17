package io.ktor.client.features.logging;

import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.CoroutinesKt;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Lio/ktor/utils/io/ByteWriteChannel;", "log", "observe", "(Lio/ktor/http/content/OutgoingContent;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "Lio/ktor/utils/io/ByteReadChannel;", "toReadChannel", "(Lio/ktor/http/content/OutgoingContent$WriteChannelContent;)Lio/ktor/utils/io/ByteReadChannel;"}, k = 2, mv = {1, 4, 1})
public final class ObservingUtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object observe(io.ktor.http.content.OutgoingContent r4, io.ktor.utils.io.ByteWriteChannel r5, kotlin.coroutines.Continuation<? super io.ktor.http.content.OutgoingContent> r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.client.features.logging.ObservingUtilsKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r6
            io.ktor.client.features.logging.ObservingUtilsKt$observe$1 r0 = (io.ktor.client.features.logging.ObservingUtilsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 + r2
            r0.label = r6
            goto L19
        L14:
            io.ktor.client.features.logging.ObservingUtilsKt$observe$1 r0 = new io.ktor.client.features.logging.ObservingUtilsKt$observe$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            r5 = r4
            io.ktor.utils.io.ByteWriteChannel r5 = (io.ktor.utils.io.ByteWriteChannel) r5
            java.lang.Object r4 = r0.L$0
            io.ktor.http.content.OutgoingContent r4 = (io.ktor.http.content.OutgoingContent) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r4 instanceof io.ktor.http.content.OutgoingContent.ByteArrayContent
            if (r6 == 0) goto L5a
            r6 = r4
            io.ktor.http.content.OutgoingContent$ByteArrayContent r6 = (io.ktor.http.content.OutgoingContent.ByteArrayContent) r6
            byte[] r6 = r6.getBytes()
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = io.ktor.utils.io.ByteWriteChannelKt.writeFully(r5, r6, r0)
            if (r6 != r1) goto L56
            return r1
        L56:
            io.ktor.utils.io.ByteWriteChannelKt.close(r5)
            goto L9f
        L5a:
            boolean r6 = r4 instanceof io.ktor.http.content.OutgoingContent.ReadChannelContent
            r0 = 0
            r1 = 0
            if (r6 == 0) goto L7c
            io.ktor.utils.io.ByteChannel r6 = io.ktor.utils.io.ByteChannelKt.ByteChannel$default(r1, r3, r0)
            r0 = r4
            io.ktor.http.content.OutgoingContent$ReadChannelContent r0 = (io.ktor.http.content.OutgoingContent.ReadChannelContent) r0
            io.ktor.utils.io.ByteReadChannel r0 = r0.getChannel()
            r1 = r6
            io.ktor.utils.io.ByteWriteChannel r1 = (io.ktor.utils.io.ByteWriteChannel) r1
            io.ktor.util.ByteChannelsKt.copyToBoth(r0, r5, r1)
            io.ktor.client.features.logging.LoggedContent r5 = new io.ktor.client.features.logging.LoggedContent
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            r5.<init>(r4, r6)
            r4 = r5
            io.ktor.http.content.OutgoingContent r4 = (io.ktor.http.content.OutgoingContent) r4
            goto L9f
        L7c:
            boolean r6 = r4 instanceof io.ktor.http.content.OutgoingContent.WriteChannelContent
            if (r6 == 0) goto L9c
            io.ktor.utils.io.ByteChannel r6 = io.ktor.utils.io.ByteChannelKt.ByteChannel$default(r1, r3, r0)
            r0 = r4
            io.ktor.http.content.OutgoingContent$WriteChannelContent r0 = (io.ktor.http.content.OutgoingContent.WriteChannelContent) r0
            io.ktor.utils.io.ByteReadChannel r0 = toReadChannel(r0)
            r1 = r6
            io.ktor.utils.io.ByteWriteChannel r1 = (io.ktor.utils.io.ByteWriteChannel) r1
            io.ktor.util.ByteChannelsKt.copyToBoth(r0, r5, r1)
            io.ktor.client.features.logging.LoggedContent r5 = new io.ktor.client.features.logging.LoggedContent
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            r5.<init>(r4, r6)
            r4 = r5
            io.ktor.http.content.OutgoingContent r4 = (io.ktor.http.content.OutgoingContent) r4
            goto L9f
        L9c:
            io.ktor.utils.io.ByteWriteChannelKt.close(r5)
        L9f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.logging.ObservingUtilsKt.observe(io.ktor.http.content.OutgoingContent, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.client.features.logging.ObservingUtilsKt$toReadChannel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/utils/io/WriterScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ObservingUtils.kt", FlutterError = "io.ktor.client.features.logging.ObservingUtilsKt$toReadChannel$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {39}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C04071 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ OutgoingContent.WriteChannelContent $this_toReadChannel;
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                OutgoingContent.WriteChannelContent writeChannelContent = this.$this_toReadChannel;
                ByteWriteChannel channel = writerScope.getChannel();
                this.label = 1;
                if (writeChannelContent.writeTo(channel, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C04071) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            C04071 c04071 = new C04071(this.$this_toReadChannel, continuation);
            c04071.L$0 = obj;
            return c04071;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04071(OutgoingContent.WriteChannelContent writeChannelContent, Continuation continuation) {
            super(2, continuation);
            this.$this_toReadChannel = writeChannelContent;
        }
    }

    private static final ByteReadChannel toReadChannel(OutgoingContent.WriteChannelContent writeChannelContent) {
        return CoroutinesKt.writer$default((CoroutineScope) GlobalScope.INSTANCE, (CoroutineContext) Dispatchers.ColorUtils(), false, (Function2) new C04071(writeChannelContent, null), 2, (Object) null).getChannel();
    }

    /* JADX INFO: renamed from: io.ktor.client.features.logging.ObservingUtilsKt$observe$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Lio/ktor/utils/io/ByteWriteChannel;", "log", "Lkotlin/coroutines/Continuation;", "continuation", "", "observe", "(Lio/ktor/http/content/OutgoingContent;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "observe", ColorUtilsCompanion = "ObservingUtils.kt", FlutterError = "io.ktor.client.features.logging.ObservingUtilsKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {14}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$observe", "log"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ObservingUtilsKt.observe(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
