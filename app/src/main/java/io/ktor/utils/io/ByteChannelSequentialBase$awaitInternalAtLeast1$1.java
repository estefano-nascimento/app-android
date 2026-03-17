package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0080@"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "continuation", "", "awaitInternalAtLeast1"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "awaitInternalAtLeast1$ktor_io", ColorUtilsCompanion = "ByteChannelSequential.kt", FlutterError = "io.ktor.utils.io.ByteChannelSequentialBase", IsEnabledMessage = {}, IsEnabledMessageCompanion = {649}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ByteChannelSequentialBase$awaitInternalAtLeast1$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ByteChannelSequentialBase this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitInternalAtLeast1$ktor_io(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$awaitInternalAtLeast1$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.this$0 = byteChannelSequentialBase;
    }
}
