package io.ktor.utils.io;

import io.ktor.utils.io.ByteChannelSequentialBase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "n", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "tryAwait", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "tryAwait", ColorUtilsCompanion = "ByteChannelSequential.kt", FlutterError = "io.ktor.utils.io.ByteChannelSequentialBase$beginWriteSession$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {311}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ByteChannelSequentialBase$beginWriteSession$1$tryAwait$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ByteChannelSequentialBase.C05621 this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tryAwait(0, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$beginWriteSession$1$tryAwait$1(ByteChannelSequentialBase.C05621 c05621, Continuation continuation) {
        super(continuation);
        this.this$0 = c05621;
    }
}
