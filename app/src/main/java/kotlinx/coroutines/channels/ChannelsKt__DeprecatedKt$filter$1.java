package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@"}, d2 = {"E", "Lkotlinx/coroutines/channels/ProducerScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", IsEnabledMessage = {0, 1, 1, 2}, IsEnabledMessageCompanion = {198, 199, 199}, ToggleMessage = {"L$0", "L$0", "L$2", "L$0"}, ToggleMessageCompanion = {"$this$produce", "$this$produce", "e", "$this$produce"})
final class ChannelsKt__DeprecatedKt$filter$1<E> extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<E> ColorUtils;
    final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private /* synthetic */ Object ToggleMessage;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0053, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.IsEnabledMessageCompanion
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L45
            if (r1 == r5) goto L37
            if (r1 == r4) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r1 = r9.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r9.ToggleMessage
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L53
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L26:
            java.lang.Object r1 = r9.FlutterError
            java.lang.Object r6 = r9.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r9.ToggleMessage
            kotlinx.coroutines.channels.ProducerScope r7 = (kotlinx.coroutines.channels.ProducerScope) r7
            kotlin.ResultKt.throwOnFailure(r10)
        L33:
            r8 = r6
            r6 = r1
            r1 = r8
            goto L82
        L37:
            java.lang.Object r1 = r9.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r6 = r9.ToggleMessage
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            kotlin.ResultKt.throwOnFailure(r10)
        L42:
            r7 = r6
            r6 = r1
            goto L65
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.ToggleMessage
            r6 = r10
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            kotlinx.coroutines.channels.ReceiveChannel<E> r10 = r9.ColorUtils
            kotlinx.coroutines.channels.ChannelIterator r1 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1()
        L53:
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.ToggleMessage = r6
            r9.IsEnabledMessage = r1
            r9.FlutterError = r3
            r9.IsEnabledMessageCompanion = r5
            java.lang.Object r10 = r1.ColorUtils(r10)
            if (r10 != r0) goto L42
            return r0
        L65:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9e
            java.lang.Object r1 = r6.IsEnabledMessage()
            kotlin.jvm.functions.Function2<E, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r10 = r9.ColorUtilsCompanion
            r9.ToggleMessage = r7
            r9.IsEnabledMessage = r6
            r9.FlutterError = r1
            r9.IsEnabledMessageCompanion = r4
            java.lang.Object r10 = r10.invoke(r1, r9)
            if (r10 != r0) goto L33
            return r0
        L82:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9c
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.ToggleMessage = r7
            r9.IsEnabledMessage = r1
            r9.FlutterError = r3
            r9.IsEnabledMessageCompanion = r2
            java.lang.Object r10 = r7.IsEnabledMessage(r6, r10)
            if (r10 != r0) goto L9c
            return r0
        L9c:
            r6 = r7
            goto L53
        L9e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create((ProducerScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1 = new ChannelsKt__DeprecatedKt$filter$1(this.ColorUtils, this.ColorUtilsCompanion, continuation);
        channelsKt__DeprecatedKt$filter$1.ToggleMessage = obj;
        return channelsKt__DeprecatedKt$filter$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private ChannelsKt__DeprecatedKt$filter$1(ReceiveChannel<? extends E> receiveChannel, Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super ChannelsKt__DeprecatedKt$filter$1> continuation) {
        super(2, continuation);
        this.ColorUtils = receiveChannel;
        this.ColorUtilsCompanion = function2;
    }
}
