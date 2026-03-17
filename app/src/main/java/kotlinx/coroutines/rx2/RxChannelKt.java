package kotlinx.coroutines.rx2;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a7\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0086Hø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"T", "Lio/reactivex/MaybeSource;", "Lkotlin/Function1;", "", "p0", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/reactivex/ObservableSource;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RxChannelKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx2.RxChannelKt$collect$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.rx2.RxChannelKt$collect$1 r0 = (kotlinx.coroutines.rx2.RxChannelKt$collect$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.IsEnabledMessageCompanion
            int r7 = r7 + r2
            r0.IsEnabledMessageCompanion = r7
            goto L19
        L14:
            kotlinx.coroutines.rx2.RxChannelKt$collect$1 r0 = new kotlinx.coroutines.rx2.RxChannelKt$collect$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 0
            if (r2 == 0) goto L78
            r4 = 1
            if (r2 != r4) goto L70
            java.lang.Object r2 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r6 = r0.ColorUtils
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L54
        L36:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L54
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L54
            if (r7 == 0) goto L56
            java.lang.Object r7 = r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L54
            r6.invoke(r7)     // Catch: java.lang.Throwable -> L54
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> L54
            r0.FlutterError = r5     // Catch: java.lang.Throwable -> L54
            r0.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> L54
            r0.IsEnabledMessageCompanion = r4     // Catch: java.lang.Throwable -> L54
            java.lang.Object r7 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L54
            if (r7 != r1) goto L36
            return r1
        L54:
            r7 = move-exception
            goto L64
        L56:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L64:
            throw r7     // Catch: java.lang.Throwable -> L65
        L65:
            r0 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r7)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r0
        L70:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L78:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.rx2.SubscriptionChannel r7 = new kotlinx.coroutines.rx2.SubscriptionChannel
            r7.<init>()
            io.reactivex.MaybeObserver r7 = (io.reactivex.MaybeObserver) r7
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx2.RxChannelKt$collect$2
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.rx2.RxChannelKt$collect$2 r0 = (kotlinx.coroutines.rx2.RxChannelKt$collect$2) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtils
            int r7 = r7 + r2
            r0.ColorUtils = r7
            goto L19
        L14:
            kotlinx.coroutines.rx2.RxChannelKt$collect$2 r0 = new kotlinx.coroutines.rx2.RxChannelKt$collect$2
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 0
            if (r2 == 0) goto L78
            r4 = 1
            if (r2 != r4) goto L70
            java.lang.Object r2 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r6 = r0.ColorUtilsCompanion
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L54
        L36:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L54
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L54
            if (r7 == 0) goto L56
            java.lang.Object r7 = r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L54
            r6.invoke(r7)     // Catch: java.lang.Throwable -> L54
            r0.ColorUtilsCompanion = r6     // Catch: java.lang.Throwable -> L54
            r0.IsEnabledMessageCompanion = r5     // Catch: java.lang.Throwable -> L54
            r0.FlutterError = r2     // Catch: java.lang.Throwable -> L54
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L54
            java.lang.Object r7 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L54
            if (r7 != r1) goto L36
            return r1
        L54:
            r7 = move-exception
            goto L64
        L56:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L64:
            throw r7     // Catch: java.lang.Throwable -> L65
        L65:
            r0 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r7)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r0
        L70:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L78:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.rx2.SubscriptionChannel r7 = new kotlinx.coroutines.rx2.SubscriptionChannel
            r7.<init>()
            io.reactivex.Observer r7 = (io.reactivex.Observer) r7
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxChannelKt.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
