package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt", "kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
public final class ChannelsKt {
    public static final <E, C extends SendChannel<? super E>> Object ColorUtils(ReceiveChannel<? extends E> receiveChannel, C c, Continuation<? super C> continuation) {
        return ChannelsKt__DeprecatedKt.ColorUtils(receiveChannel, c, continuation);
    }

    public static final void ColorUtils(ReceiveChannel<?> receiveChannel, Throwable th) {
        ChannelsKt__Channels_commonKt.ColorUtils(receiveChannel, th);
    }

    public static final <E, C extends Collection<? super E>> Object IsEnabledMessage(ReceiveChannel<? extends E> receiveChannel, C c, Continuation<? super C> continuation) {
        return ChannelsKt__DeprecatedKt.IsEnabledMessage(receiveChannel, c, continuation);
    }

    public static final <E> Object IsEnabledMessage(SendChannel<? super E> sendChannel, E e) {
        return ChannelsKt__ChannelsKt.IsEnabledMessage(sendChannel, e);
    }

    public static final <K, V, M extends Map<? super K, ? super V>> Object IsEnabledMessageCompanion(ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, M m, Continuation<? super M> continuation) {
        return ChannelsKt__DeprecatedKt.IsEnabledMessageCompanion(receiveChannel, m, continuation);
    }

    public static final <E> Object WakelockPlusApiCompanionExternalSyntheticLambda0(ReceiveChannel<? extends E> receiveChannel, Continuation<? super List<? extends E>> continuation) {
        return ChannelsKt__Channels_commonKt.WakelockPlusApiCompanionExternalSyntheticLambda0(receiveChannel, continuation);
    }
}
