package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Landroidx/paging/multicast/ChannelManager$ChannelEntry;", "p0", "Lkotlin/coroutines/Continuation;", "", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/paging/multicast/ChannelManager$ChannelEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "addEntry", ColorUtilsCompanion = "ChannelManager.kt", FlutterError = "androidx.paging.multicast.ChannelManager$Actor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {248}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"entry"})
final class ChannelManager$Actor$addEntry$1 extends ContinuationImpl {
    final /* synthetic */ ChannelManager.Actor ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.ColorUtils.IsEnabledMessageCompanion((ChannelManager.ChannelEntry) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelManager$Actor$addEntry$1(ChannelManager.Actor actor, Continuation continuation) {
        super(continuation);
        this.ColorUtils = actor;
    }
}
