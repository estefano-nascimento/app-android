package kotlinx.coroutines.channels;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.ChannelIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = LinkHeader.Rel.Next, ColorUtilsCompanion = "Channel.kt", FlutterError = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {589}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this"})
final class ChannelIterator$next0$1<E> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return ChannelIterator.DefaultImpls.IsEnabledMessageCompanion(null, this);
    }

    ChannelIterator$next0$1(Continuation<? super ChannelIterator$next0$1> continuation) {
        super(continuation);
    }
}
