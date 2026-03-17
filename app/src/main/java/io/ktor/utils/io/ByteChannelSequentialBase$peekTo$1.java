package io.ktor.utils.io;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0086@"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "", "destinationOffset", "offset", "min", "max", "Lkotlin/coroutines/Continuation;", "continuation", "", "peekTo"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "peekTo-vHUFkk8", ColorUtilsCompanion = "ByteChannelSequential.kt", FlutterError = "io.ktor.utils.io.ByteChannelSequentialBase", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {866}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"bytesCopied"})
final class ByteChannelSequentialBase$peekTo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ByteChannelSequentialBase this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo1581peekTovHUFkk8(null, 0L, 0L, 0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$peekTo$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.this$0 = byteChannelSequentialBase;
    }
}
