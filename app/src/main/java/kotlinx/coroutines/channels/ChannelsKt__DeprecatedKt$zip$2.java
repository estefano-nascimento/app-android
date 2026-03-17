package kotlinx.coroutines.channels;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@"}, d2 = {"E", CoreConstants.Wrapper.Type.REACT_NATIVE, "V", "Lkotlinx/coroutines/channels/ProducerScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, IsEnabledMessageCompanion = {487, 469, 471}, ToggleMessage = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"}, ToggleMessageCompanion = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"})
final class ChannelsKt__DeprecatedKt$zip$2<V> extends SuspendLambda implements Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<E, R, V> ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ ReceiveChannel<E> IsEnabledMessage;
    final /* synthetic */ ReceiveChannel<R> IsEnabledMessageCompanion;
    Object Messages_gKt;
    Object ToggleMessage;
    int ToggleMessageCompanion;
    Object WakelockPlusApi;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0081, code lost:
    
        r1 = r6;
        r6 = r7;
        r7 = r8;
        r8 = r9;
        r9 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e A[Catch: all -> 0x00e9, TryCatch #2 {all -> 0x00e9, blocks: (B:23:0x0096, B:25:0x009e, B:29:0x00be, B:31:0x00c6, B:37:0x00eb, B:13:0x0048), top: B:50:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6 A[Catch: all -> 0x00e9, TryCatch #2 {all -> 0x00e9, blocks: (B:23:0x0096, B:25:0x009e, B:29:0x00be, B:31:0x00c6, B:37:0x00eb, B:13:0x0048), top: B:50:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #2 {all -> 0x00e9, blocks: (B:23:0x0096, B:25:0x009e, B:29:0x00be, B:31:0x00c6, B:37:0x00eb, B:13:0x0048), top: B:50:0x0048 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create((ProducerScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, continuation);
        channelsKt__DeprecatedKt$zip$2.WakelockPlusApiCompanion = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private ChannelsKt__DeprecatedKt$zip$2(ReceiveChannel<? extends R> receiveChannel, ReceiveChannel<? extends E> receiveChannel2, Function2<? super E, ? super R, ? extends V> function2, Continuation<? super ChannelsKt__DeprecatedKt$zip$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = receiveChannel;
        this.IsEnabledMessage = receiveChannel2;
        this.ColorUtils = function2;
    }
}
