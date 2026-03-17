package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/reactive/ReactiveSubscriber;", "", "T", "Lorg/reactivestreams/Subscriber;", "", "p0", "Lkotlinx/coroutines/channels/BufferOverflow;", "p1", "", "p2", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;J)V", "", "onComplete", "()V", "", "onError", "(Ljava/lang/Throwable;)V", "onNext", "(Ljava/lang/Object;)V", "Lorg/reactivestreams/Subscription;", "onSubscribe", "(Lorg/reactivestreams/Subscription;)V", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "ColorUtils", "IsEnabledMessageCompanion", "J", "FlutterError", "Lorg/reactivestreams/Subscription;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ReactiveSubscriber<T> implements Subscriber<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Subscription IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Channel<T> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long FlutterError;

    public ReactiveSubscriber(int i, BufferOverflow bufferOverflow, long j) {
        this.FlutterError = j;
        this.ColorUtils = kotlinx.coroutines.channels.ChannelKt.ColorUtilsCompanion(i == 0 ? 1 : i, bufferOverflow, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super T> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.reactive.ReactiveSubscriber$takeNextOrNull$1
            if (r0 == 0) goto L14
            r0 = r5
            kotlinx.coroutines.reactive.ReactiveSubscriber$takeNextOrNull$1 r0 = (kotlinx.coroutines.reactive.ReactiveSubscriber$takeNextOrNull$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.FlutterError
            int r5 = r5 + r2
            r0.FlutterError = r5
            goto L19
        L14:
            kotlinx.coroutines.reactive.ReactiveSubscriber$takeNextOrNull$1 r0 = new kotlinx.coroutines.reactive.ReactiveSubscriber$takeNextOrNull$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.ChannelResult r5 = (kotlinx.coroutines.channels.ChannelResult) r5
            java.lang.Object r5 = r5.ColorUtils
            goto L44
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.Channel<T> r5 = r4.ColorUtils
            r0.FlutterError = r3
            java.lang.Object r5 = r5.IsEnabledMessageCompanion(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            java.lang.Throwable r0 = kotlinx.coroutines.channels.ChannelResult.FlutterError(r5)
            if (r0 != 0) goto L53
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
            if (r0 == 0) goto L52
            kotlinx.coroutines.channels.ChannelResult.FlutterError(r5)
            r5 = 0
        L52:
            return r5
        L53:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.ReactiveSubscriber.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T p0) {
        if (ChannelResult.WakelockPlusApi(this.ColorUtils.ColorUtilsCompanion(p0))) {
            return;
        }
        StringBuilder sb = new StringBuilder("Element ");
        sb.append(p0);
        sb.append(" was not added to channel because it was full, ");
        sb.append(this.ColorUtils);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        this.ColorUtils.ColorUtilsCompanion((Throwable) null);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable p0) {
        this.ColorUtils.ColorUtilsCompanion(p0);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription p0) {
        this.IsEnabledMessage = p0;
        if (p0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            p0 = null;
        }
        p0.request(this.FlutterError);
    }
}
