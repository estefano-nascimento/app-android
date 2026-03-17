package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExceptionsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\t\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\bH\u0087Hø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\bH\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u000b\u001a)\u0010\r\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\f*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/ReceiveChannel;", "", "p0", "", "ColorUtils", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V", "E", "Lkotlinx/coroutines/channels/BroadcastChannel;", "Lkotlin/Function1;", "ColorUtilsCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Messages_gKt", "", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class ChannelsKt__Channels_commonKt {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public static final /* synthetic */ Object Messages_gKt(ReceiveChannel receiveChannel, Continuation continuation) {
        Intrinsics.checkNotNull(receiveChannel, "");
        return receiveChannel.ColorUtils(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <E> java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel<? extends E> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessageCompanion
            int r6 = r6 + r2
            r0.IsEnabledMessageCompanion = r6
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L6c
            if (r2 != r3) goto L64
            java.lang.Object r5 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            java.lang.Object r4 = r0.ColorUtils
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L62
        L35:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L62
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L62
            if (r6 == 0) goto L53
            java.lang.Object r6 = r5.IsEnabledMessage()     // Catch: java.lang.Throwable -> L62
            r4.invoke(r6)     // Catch: java.lang.Throwable -> L62
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L62
            r0.IsEnabledMessage = r2     // Catch: java.lang.Throwable -> L62
            r0.ColorUtilsCompanion = r5     // Catch: java.lang.Throwable -> L62
            r0.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r6 = r5.ColorUtils(r0)     // Catch: java.lang.Throwable -> L62
            if (r6 != r1) goto L35
            return r1
        L53:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            r5 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L62:
            r5 = move-exception
            goto L78
        L64:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L6c:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.NullPointerException r6 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L75
            r6.<init>()     // Catch: java.lang.Throwable -> L75
            throw r6     // Catch: java.lang.Throwable -> L75
        L75:
            r6 = move-exception
            r2 = r5
            r5 = r6
        L78:
            throw r5     // Catch: java.lang.Throwable -> L79
        L79:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:23:0x0065, B:25:0x006d, B:20:0x0054, B:26:0x0075, B:19:0x004e), top: B:35:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:23:0x0065, B:25:0x006d, B:20:0x0054, B:26:0x0075, B:19:0x004e), top: B:35:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0062 -> B:23:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <E> java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda0(kotlinx.coroutines.channels.ReceiveChannel<? extends E> r7, kotlin.coroutines.Continuation<? super java.util.List<? extends E>> r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessageCompanion
            int r8 = r8 + r2
            r0.IsEnabledMessageCompanion = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$toList$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.ToggleMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r7 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            java.lang.Object r4 = r0.ColorUtilsCompanion
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r0.ColorUtils
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3d
            r6 = r2
            r2 = r7
            r7 = r6
            goto L65
        L3d:
            r7 = move-exception
            goto L83
        L3f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List r8 = kotlin.collections.CollectionsKt.createListBuilder()
            kotlinx.coroutines.channels.ChannelIterator r2 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L80
            r4 = r8
            r5 = r4
        L54:
            r0.ColorUtils = r5     // Catch: java.lang.Throwable -> L80
            r0.ColorUtilsCompanion = r4     // Catch: java.lang.Throwable -> L80
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> L80
            r0.FlutterError = r2     // Catch: java.lang.Throwable -> L80
            r0.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L80
            java.lang.Object r8 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L80
            if (r8 != r1) goto L65
            return r1
        L65:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L80
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L80
            if (r8 == 0) goto L75
            java.lang.Object r8 = r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L80
            r4.add(r8)     // Catch: java.lang.Throwable -> L80
            goto L54
        L75:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L80
            r8 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r8)
            java.util.List r7 = kotlin.collections.CollectionsKt.build(r5)
            return r7
        L80:
            r8 = move-exception
            r2 = r7
            r7 = r8
        L83:
            throw r7     // Catch: java.lang.Throwable -> L84
        L84:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.WakelockPlusApiCompanionExternalSyntheticLambda0(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <E> java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3 r0 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessage
            int r6 = r6 + r2
            r0.IsEnabledMessage = r6
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3 r0 = new kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$consumeEach$3
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            if (r2 == 0) goto L75
            r3 = 1
            if (r2 != r3) goto L6d
            java.lang.Object r2 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r4 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            java.lang.Object r5 = r0.FlutterError
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L53
        L35:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L53
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L53
            if (r6 == 0) goto L55
            java.lang.Object r6 = r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L53
            r5.invoke(r6)     // Catch: java.lang.Throwable -> L53
            r0.FlutterError = r5     // Catch: java.lang.Throwable -> L53
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L53
            r0.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> L53
            r0.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> L53
            java.lang.Object r6 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L53
            if (r6 != r1) goto L35
            return r1
        L53:
            r6 = move-exception
            goto L63
        L55:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L53
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.IsEnabledMessage(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L63:
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.IsEnabledMessage(r4)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r6
        L6d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L75:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void ColorUtils(ReceiveChannel<?> receiveChannel, Throwable th) {
        if (th != null) {
            cancellationExceptionIsEnabledMessage = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionIsEnabledMessage == null) {
                cancellationExceptionIsEnabledMessage = ExceptionsKt.IsEnabledMessage("Channel was consumed, consumer had failed", th);
            }
        }
        receiveChannel.cancel(cancellationExceptionIsEnabledMessage);
    }
}
