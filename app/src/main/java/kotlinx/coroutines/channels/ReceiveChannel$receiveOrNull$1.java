package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "receiveOrNull", ColorUtilsCompanion = "Channel.kt", FlutterError = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", IsEnabledMessage = {}, IsEnabledMessageCompanion = {372}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ReceiveChannel$receiveOrNull$1<E> extends ContinuationImpl {
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return ReceiveChannel.DefaultImpls.ColorUtils(null, this);
    }

    ReceiveChannel$receiveOrNull$1(Continuation<? super ReceiveChannel$receiveOrNull$1> continuation) {
        super(continuation);
    }
}
