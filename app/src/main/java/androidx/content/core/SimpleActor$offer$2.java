package androidx.content.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SimpleActor.kt", FlutterError = "androidx.datastore.core.SimpleActor$offer$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {122, 122}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SimpleActor$offer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SimpleActor<T> ColorUtilsCompanion;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.IsEnabledMessage
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L60
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.IsEnabledMessageCompanion
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.datastore.core.SimpleActor<T> r6 = r5.ColorUtilsCompanion
            java.util.concurrent.atomic.AtomicInteger r6 = androidx.content.core.SimpleActor.ColorUtilsCompanion(r6)
            int r6 = r6.get()
            if (r6 <= 0) goto L6f
        L31:
            androidx.datastore.core.SimpleActor<T> r6 = r5.ColorUtilsCompanion
            kotlinx.coroutines.CoroutineScope r6 = androidx.content.core.SimpleActor.ColorUtils(r6)
            kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r6)
            androidx.datastore.core.SimpleActor<T> r6 = r5.ColorUtilsCompanion
            kotlin.jvm.functions.Function2 r1 = androidx.content.core.SimpleActor.IsEnabledMessage(r6)
            androidx.datastore.core.SimpleActor<T> r6 = r5.ColorUtilsCompanion
            kotlinx.coroutines.channels.Channel r6 = androidx.content.core.SimpleActor.FlutterError(r6)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.IsEnabledMessageCompanion = r1
            r5.IsEnabledMessage = r3
            java.lang.Object r6 = r6.FlutterError(r4)
            if (r6 != r0) goto L54
            return r0
        L54:
            r4 = 0
            r5.IsEnabledMessageCompanion = r4
            r5.IsEnabledMessage = r2
            java.lang.Object r6 = r1.invoke(r6, r5)
            if (r6 != r0) goto L60
            return r0
        L60:
            androidx.datastore.core.SimpleActor<T> r6 = r5.ColorUtilsCompanion
            java.util.concurrent.atomic.AtomicInteger r6 = androidx.content.core.SimpleActor.ColorUtilsCompanion(r6)
            int r6 = r6.decrementAndGet()
            if (r6 != 0) goto L31
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SimpleActor$offer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SimpleActor$offer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleActor$offer$2(this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SimpleActor$offer$2(SimpleActor<T> simpleActor, Continuation<? super SimpleActor$offer$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = simpleActor;
    }
}
