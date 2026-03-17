package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActorKt {
    public static /* synthetic */ SendChannel IsEnabledMessageCompanion(CoroutineScope coroutineScope, CoroutineContext coroutineContext, int i, CoroutineStart coroutineStart, Function2 function2, int i2) {
        LazyActorCoroutine actorCoroutine;
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineContext coroutineContextFlutterError = CoroutineContextKt.FlutterError(coroutineScope, coroutineContext);
        Channel channelColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(i, null, 6);
        if (coroutineStart == CoroutineStart.LAZY) {
            actorCoroutine = new LazyActorCoroutine(coroutineContextFlutterError, channelColorUtilsCompanion, function2);
        } else {
            actorCoroutine = new ActorCoroutine(coroutineContextFlutterError, channelColorUtilsCompanion, true);
        }
        actorCoroutine.IsEnabledMessage(coroutineStart, actorCoroutine, (Function2<? super ActorCoroutine, ? super Continuation<? super T>, ? extends Object>) function2);
        return actorCoroutine;
    }
}
