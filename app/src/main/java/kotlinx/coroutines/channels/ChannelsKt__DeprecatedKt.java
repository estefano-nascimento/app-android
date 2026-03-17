package kotlinx.coroutines.channels;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a+\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\t\u001aC\u0010\u0003\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020\n\"\u0010\b\u0001\u0010\f*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\r\u001aA\u0010\u000f\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020\n\"\u000e\b\u0001\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u000e*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a%\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0004\u001a+\u0010\u0011\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a+\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0012\u001a%\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0004\u001aA\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0007\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u0014j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u0015H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0016\u001aA\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0007\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u0014j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u0015H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0004\u001a#\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0004\u001a%\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0004\u001a;\u0010\u0003\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0010\u001a=\u0010\b\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\f*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00028\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\r\u001aW\u0010\u000f\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u001a\"\u0004\b\u0001\u0010\u001b\"\u0018\b\u0002\u0010\u001d*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\u001c*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u00012\u0006\u0010\u0007\u001a\u00028\u0002H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"E", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "ColorUtils", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "FlutterError", "p0", "IsEnabledMessage", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", CoreConstants.Wrapper.Type.CORDOVA, "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "WakelockPlusApi", "Ljava/util/Comparator;", "Lkotlin/ColorUtilsCompanion;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "ToggleMessage", "K", "V", "", "M", "Lkotlin/Pair;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/channels/ChannelsKt")
final /* synthetic */ class ChannelsKt__DeprecatedKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #2 {all -> 0x0099, blocks: (B:25:0x0069, B:27:0x0071, B:32:0x0081, B:33:0x0098), top: B:47:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081 A[Catch: all -> 0x0099, TRY_ENTER, TryCatch #2 {all -> 0x0099, blocks: (B:25:0x0069, B:27:0x0071, B:32:0x0081, B:33:0x0098), top: B:47:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:47:0x0069). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1
            if (r0 == 0) goto L14
            r0 = r10
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessageCompanion
            int r10 = r10 + r2
            r0.IsEnabledMessageCompanion = r10
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.WakelockPlusApiCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 46
            java.lang.String r4 = "ReceiveChannel doesn't contain element at index "
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 != r5) goto L42
            int r8 = r0.ColorUtils
            int r9 = r0.ColorUtilsCompanion
            java.lang.Object r2 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r6 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            r7 = r2
            r2 = r8
            r8 = r6
            r6 = r0
            r0 = r7
            goto L69
        L3f:
            r8 = move-exception
            goto Lb7
        L42:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4a:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 < 0) goto L9d
            kotlinx.coroutines.channels.ChannelIterator r10 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> Lb2
            r2 = 0
        L54:
            r0.IsEnabledMessage = r8     // Catch: java.lang.Throwable -> Lb2
            r0.FlutterError = r10     // Catch: java.lang.Throwable -> Lb2
            r0.ColorUtilsCompanion = r9     // Catch: java.lang.Throwable -> Lb2
            r0.ColorUtils = r2     // Catch: java.lang.Throwable -> Lb2
            r0.IsEnabledMessageCompanion = r5     // Catch: java.lang.Throwable -> Lb2
            java.lang.Object r6 = r10.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r6 != r1) goto L65
            return r1
        L65:
            r7 = r0
            r0 = r10
            r10 = r6
            r6 = r7
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L99
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L99
            if (r10 == 0) goto L81
            java.lang.Object r10 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> L99
            if (r9 != r2) goto L7c
            r9 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r9)
            return r10
        L7c:
            int r2 = r2 + 1
            r10 = r0
            r0 = r6
            goto L54
        L81:
            java.lang.IndexOutOfBoundsException r10 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L99
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L99
            r0.<init>()     // Catch: java.lang.Throwable -> L99
            r0.append(r4)     // Catch: java.lang.Throwable -> L99
            r0.append(r9)     // Catch: java.lang.Throwable -> L99
            r0.append(r3)     // Catch: java.lang.Throwable -> L99
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Throwable -> L99
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L99
            throw r10     // Catch: java.lang.Throwable -> L99
        L99:
            r9 = move-exception
            r6 = r8
            r8 = r9
            goto Lb7
        L9d:
            java.lang.IndexOutOfBoundsException r10 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lb2
            r0.append(r9)     // Catch: java.lang.Throwable -> Lb2
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            r10.<init>(r9)     // Catch: java.lang.Throwable -> Lb2
            throw r10     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            r6 = r9
        Lb7:
            throw r8     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #0 {all -> 0x0084, blocks: (B:27:0x0069, B:29:0x0071, B:23:0x0054, B:22:0x004f), top: B:42:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0065 -> B:27:0x0069). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1
            if (r0 == 0) goto L14
            r0 = r9
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.FlutterError
            int r9 = r9 + r2
            r0.FlutterError = r9
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.WakelockPlusApiCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            int r7 = r0.IsEnabledMessage
            int r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r2 = r0.ColorUtils
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3c
            r6 = r2
            r2 = r7
            r7 = r5
            r5 = r0
            r0 = r6
            goto L69
        L3c:
            r7 = move-exception
            goto L89
        L3e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 >= 0) goto L4f
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r4)
            return r4
        L4f:
            kotlinx.coroutines.channels.ChannelIterator r9 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L84
            r2 = 0
        L54:
            r0.ColorUtilsCompanion = r7     // Catch: java.lang.Throwable -> L84
            r0.ColorUtils = r9     // Catch: java.lang.Throwable -> L84
            r0.IsEnabledMessageCompanion = r8     // Catch: java.lang.Throwable -> L84
            r0.IsEnabledMessage = r2     // Catch: java.lang.Throwable -> L84
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L84
            java.lang.Object r5 = r9.ColorUtils(r0)     // Catch: java.lang.Throwable -> L84
            if (r5 != r1) goto L65
            return r1
        L65:
            r6 = r0
            r0 = r9
            r9 = r5
            r5 = r6
        L69:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L84
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L84
            if (r9 == 0) goto L80
            java.lang.Object r9 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> L84
            if (r8 != r2) goto L7b
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r4)
            return r9
        L7b:
            int r2 = r2 + 1
            r9 = r0
            r0 = r5
            goto L54
        L80:
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r4)
            return r4
        L84:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            r5 = r8
        L89:
            throw r7     // Catch: java.lang.Throwable -> L8a
        L8a:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #2 {all -> 0x006d, blocks: (B:22:0x0054, B:24:0x005c, B:27:0x0065, B:28:0x006c, B:19:0x0043), top: B:39:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x006d, TRY_ENTER, TryCatch #2 {all -> 0x006d, blocks: (B:22:0x0054, B:24:0x005c, B:27:0x0065, B:28:0x006c, B:19:0x0043), top: B:39:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtils
            int r6 = r6 + r2
            r0.ColorUtils = r6
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r0 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r0 = (kotlinx.coroutines.channels.ReceiveChannel) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L36
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L54
        L36:
            r5 = move-exception
            goto L70
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.ChannelIterator r6 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L6d
            r0.IsEnabledMessage = r5     // Catch: java.lang.Throwable -> L6d
            r0.ColorUtilsCompanion = r6     // Catch: java.lang.Throwable -> L6d
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r6.ColorUtils(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != r1) goto L54
            return r1
        L54:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L65
            java.lang.Object r6 = r6.IsEnabledMessage()     // Catch: java.lang.Throwable -> L6d
            r0 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r0)
            return r6
        L65:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = "ReceiveChannel is empty."
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L6d
            throw r6     // Catch: java.lang.Throwable -> L6d
        L6d:
            r6 = move-exception
            r0 = r5
            r5 = r6
        L70:
            throw r5     // Catch: java.lang.Throwable -> L71
        L71:
            r6 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessageCompanion
            int r6 = r6 + r2
            r0.IsEnabledMessageCompanion = r6
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r0 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r0 = (kotlinx.coroutines.channels.ReceiveChannel) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L36
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L54
        L36:
            r5 = move-exception
            goto L6c
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.ChannelIterator r6 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L69
            r0.IsEnabledMessage = r5     // Catch: java.lang.Throwable -> L69
            r0.FlutterError = r6     // Catch: java.lang.Throwable -> L69
            r0.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L69
            java.lang.Object r0 = r6.ColorUtils(r0)     // Catch: java.lang.Throwable -> L69
            if (r0 != r1) goto L54
            return r1
        L54:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L69
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L69
            r1 = 0
            if (r0 != 0) goto L61
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r1)
            return r1
        L61:
            java.lang.Object r6 = r6.IsEnabledMessage()     // Catch: java.lang.Throwable -> L69
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r1)
            return r6
        L69:
            r6 = move-exception
            r0 = r5
            r5 = r6
        L6c:
            throw r5     // Catch: java.lang.Throwable -> L6d
        L6d:
            r6 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:24:0x0067, B:26:0x0070, B:28:0x007a, B:31:0x0084, B:20:0x0052, B:32:0x008c, B:19:0x004e), top: B:41:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #0 {all -> 0x0097, blocks: (B:24:0x0067, B:26:0x0070, B:28:0x007a, B:31:0x0084, B:20:0x0052, B:32:0x008c, B:19:0x004e), top: B:41:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0063 -> B:24:0x0067). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel r7, java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1
            if (r0 == 0) goto L14
            r0 = r9
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.IsEnabledMessageCompanion
            int r9 = r9 + r2
            r0.IsEnabledMessageCompanion = r9
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.ToggleMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r7 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r8 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8
            java.lang.Object r2 = r0.ColorUtils
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.IsEnabledMessage
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3c
            r6 = r4
            r4 = r7
            r7 = r8
            r8 = r6
            goto L67
        L3c:
            r7 = move-exception
            goto L9b
        L3e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
            r9.<init>()
            kotlinx.coroutines.channels.ChannelIterator r2 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L97
        L52:
            r0.IsEnabledMessage = r8     // Catch: java.lang.Throwable -> L97
            r0.ColorUtils = r9     // Catch: java.lang.Throwable -> L97
            r0.FlutterError = r7     // Catch: java.lang.Throwable -> L97
            r0.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> L97
            r0.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L97
            java.lang.Object r4 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L97
            if (r4 != r1) goto L63
            return r1
        L63:
            r6 = r2
            r2 = r9
            r9 = r4
            r4 = r6
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L97
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L97
            r5 = 0
            if (r9 == 0) goto L8c
            java.lang.Object r9 = r4.IsEnabledMessage()     // Catch: java.lang.Throwable -> L97
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)     // Catch: java.lang.Throwable -> L97
            if (r9 == 0) goto L84
            int r8 = r2.element     // Catch: java.lang.Throwable -> L97
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)     // Catch: java.lang.Throwable -> L97
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r5)
            return r8
        L84:
            int r9 = r2.element     // Catch: java.lang.Throwable -> L97
            int r9 = r9 + r3
            r2.element = r9     // Catch: java.lang.Throwable -> L97
            r9 = r2
            r2 = r4
            goto L52
        L8c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L97
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r5)
            r7 = -1
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            return r7
        L97:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L9b:
            throw r7     // Catch: java.lang.Throwable -> L9c
        L9c:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:35:0x008c, B:37:0x0094), top: B:54:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0088 -> B:54:0x008c). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtilsCompanion
            int r7 = r7 + r2
            r0.ColorUtilsCompanion = r7
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L59
            if (r2 == r4) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r4 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L3c
            r5 = r2
            r2 = r6
            r6 = r4
            r4 = r0
            r0 = r5
            goto L8c
        L3c:
            r6 = move-exception
            goto Lb6
        L3f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L47:
            java.lang.Object r6 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r2 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L57
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L6d
        L57:
            r6 = move-exception
            goto Laf
        L59:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ChannelIterator r7 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> Lb1
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> Lb1
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> Lb1
            r0.ColorUtilsCompanion = r4     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r2 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r2 != r1) goto L6d
            return r1
        L6d:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> Lac
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto La4
            java.lang.Object r2 = r7.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lac
        L79:
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> Lb1
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> Lb1
            r0.FlutterError = r2     // Catch: java.lang.Throwable -> Lb1
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r4 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r4 != r1) goto L88
            return r1
        L88:
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r5
        L8c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> La0
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> La0
            if (r7 == 0) goto L9b
            java.lang.Object r2 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> La0
            r7 = r0
            r0 = r4
            goto L79
        L9b:
            r7 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r7)
            return r2
        La0:
            r7 = move-exception
            r4 = r6
            r6 = r7
            goto Lb6
        La4:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "ReceiveChannel is empty."
            r7.<init>(r0)     // Catch: java.lang.Throwable -> Lac
            throw r7     // Catch: java.lang.Throwable -> Lac
        Lac:
            r7 = move-exception
            r2 = r6
            r6 = r7
        Laf:
            r4 = r2
            goto Lb6
        Lb1:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
            r4 = r7
        Lb6:
            throw r6     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:24:0x0075, B:26:0x007d, B:28:0x0087, B:29:0x008b, B:20:0x005e, B:30:0x0093, B:19:0x005a), top: B:39:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:24:0x0075, B:26:0x007d, B:28:0x0087, B:29:0x008b, B:20:0x005e, B:30:0x0093, B:19:0x005a), top: B:39:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0071 -> B:24:0x0075). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object FlutterError(kotlinx.coroutines.channels.ReceiveChannel r7, java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1
            if (r0 == 0) goto L14
            r0 = r9
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1) r0
            int r1 = r0.Messages_gKt
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.Messages_gKt
            int r9 = r9 + r2
            r0.Messages_gKt = r9
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.ToggleMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.Messages_gKt
            r3 = 1
            if (r2 == 0) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r7 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r8 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8
            java.lang.Object r2 = r0.ColorUtilsCompanion
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.FlutterError
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            java.lang.Object r5 = r0.IsEnabledMessageCompanion
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L40
            r6 = r5
            r5 = r7
            r7 = r8
            r8 = r6
            goto L75
        L40:
            r7 = move-exception
            goto La4
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
            r9.<init>()
            r2 = -1
            r9.element = r2
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            kotlinx.coroutines.channels.ChannelIterator r4 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> La0
        L5e:
            r0.IsEnabledMessageCompanion = r8     // Catch: java.lang.Throwable -> La0
            r0.FlutterError = r9     // Catch: java.lang.Throwable -> La0
            r0.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> La0
            r0.ColorUtils = r7     // Catch: java.lang.Throwable -> La0
            r0.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> La0
            r0.Messages_gKt = r3     // Catch: java.lang.Throwable -> La0
            java.lang.Object r5 = r4.ColorUtils(r0)     // Catch: java.lang.Throwable -> La0
            if (r5 != r1) goto L71
            return r1
        L71:
            r6 = r4
            r4 = r9
            r9 = r5
            r5 = r6
        L75:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> La0
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> La0
            if (r9 == 0) goto L93
            java.lang.Object r9 = r5.IsEnabledMessage()     // Catch: java.lang.Throwable -> La0
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)     // Catch: java.lang.Throwable -> La0
            if (r9 == 0) goto L8b
            int r9 = r2.element     // Catch: java.lang.Throwable -> La0
            r4.element = r9     // Catch: java.lang.Throwable -> La0
        L8b:
            int r9 = r2.element     // Catch: java.lang.Throwable -> La0
            int r9 = r9 + r3
            r2.element = r9     // Catch: java.lang.Throwable -> La0
            r9 = r4
            r4 = r5
            goto L5e
        L93:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La0
            r8 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r8)
            int r7 = r4.element
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            return r7
        La0:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La4:
            throw r7     // Catch: java.lang.Throwable -> La5
        La5:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.FlutterError(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099 A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:37:0x0091, B:39:0x0099), top: B:56:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x008d -> B:56:0x0091). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object WakelockPlusApi(kotlinx.coroutines.channels.ReceiveChannel r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessage
            int r8 = r8 + r2
            r0.IsEnabledMessage = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r7 = r0.ColorUtils
            java.lang.Object r2 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r4 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3d
            r6 = r2
            r2 = r7
            r7 = r4
            r4 = r0
            r0 = r6
            goto L91
        L3d:
            r7 = move-exception
            goto Lb2
        L40:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L48:
            java.lang.Object r7 = r0.FlutterError
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r2 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L58
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r6
            goto L6e
        L58:
            r7 = move-exception
            goto Lab
        L5a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.ChannelIterator r8 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> Lad
            r0.ColorUtilsCompanion = r7     // Catch: java.lang.Throwable -> Lad
            r0.FlutterError = r8     // Catch: java.lang.Throwable -> Lad
            r0.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r2 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lad
            if (r2 != r1) goto L6e
            return r1
        L6e:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> La8
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> La8
            if (r2 != 0) goto L7a
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r5)
            return r5
        L7a:
            java.lang.Object r2 = r8.IsEnabledMessage()     // Catch: java.lang.Throwable -> La8
        L7e:
            r0.ColorUtilsCompanion = r7     // Catch: java.lang.Throwable -> Lad
            r0.FlutterError = r8     // Catch: java.lang.Throwable -> Lad
            r0.ColorUtils = r2     // Catch: java.lang.Throwable -> Lad
            r0.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r4 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lad
            if (r4 != r1) goto L8d
            return r1
        L8d:
            r6 = r0
            r0 = r8
            r8 = r4
            r4 = r6
        L91:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> La4
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> La4
            if (r8 == 0) goto La0
            java.lang.Object r2 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> La4
            r8 = r0
            r0 = r4
            goto L7e
        La0:
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r5)
            return r2
        La4:
            r8 = move-exception
            r4 = r7
            r7 = r8
            goto Lb2
        La8:
            r8 = move-exception
            r2 = r7
            r7 = r8
        Lab:
            r4 = r2
            goto Lb2
        Lad:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
            r4 = r8
        Lb2:
            throw r7     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.WakelockPlusApi(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:34:0x007f, B:38:0x008c, B:39:0x0093), top: B:53:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object WakelockPlusApiCompanion(kotlinx.coroutines.channels.ReceiveChannel r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.FlutterError
            int r7 = r7 + r2
            r0.FlutterError = r7
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            java.lang.Object r0 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r0 = (kotlinx.coroutines.channels.ReceiveChannel) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L33
            goto L7f
        L33:
            r6 = move-exception
            goto La4
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L4e
            r5 = r7
            r7 = r6
            r6 = r2
            r2 = r5
            goto L64
        L4e:
            r6 = move-exception
            goto L9f
        L50:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ChannelIterator r7 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> La1
            r0.IsEnabledMessage = r6     // Catch: java.lang.Throwable -> La1
            r0.IsEnabledMessageCompanion = r7     // Catch: java.lang.Throwable -> La1
            r0.FlutterError = r4     // Catch: java.lang.Throwable -> La1
            java.lang.Object r2 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> La1
            if (r2 != r1) goto L64
            return r1
        L64:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L9c
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L9c
            if (r2 == 0) goto L94
            java.lang.Object r2 = r7.IsEnabledMessage()     // Catch: java.lang.Throwable -> L9c
            r0.IsEnabledMessage = r6     // Catch: java.lang.Throwable -> L9c
            r0.IsEnabledMessageCompanion = r2     // Catch: java.lang.Throwable -> L9c
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r7 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> L9c
            if (r7 != r1) goto L7d
            return r1
        L7d:
            r0 = r6
            r6 = r2
        L7f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L33
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L33
            if (r7 != 0) goto L8c
            r7 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r7)
            return r6
        L8c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L33
            java.lang.String r7 = "ReceiveChannel has more than one element."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L33
            throw r6     // Catch: java.lang.Throwable -> L33
        L94:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = "ReceiveChannel is empty."
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L9c
            throw r7     // Catch: java.lang.Throwable -> L9c
        L9c:
            r7 = move-exception
            r2 = r6
            r6 = r7
        L9f:
            r0 = r2
            goto La4
        La1:
            r7 = move-exception
            r0 = r6
            r6 = r7
        La4:
            throw r6     // Catch: java.lang.Throwable -> La5
        La5:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.WakelockPlusApiCompanion(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ToggleMessage(kotlinx.coroutines.channels.ReceiveChannel r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtilsCompanion
            int r8 = r8 + r2
            r0.ColorUtilsCompanion = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L51
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            java.lang.Object r0 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r0 = (kotlinx.coroutines.channels.ReceiveChannel) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L34
            goto L84
        L34:
            r7 = move-exception
            goto L9c
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L4f
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r6
            goto L65
        L4f:
            r7 = move-exception
            goto L97
        L51:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.ChannelIterator r8 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L99
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> L99
            r0.IsEnabledMessageCompanion = r8     // Catch: java.lang.Throwable -> L99
            r0.ColorUtilsCompanion = r4     // Catch: java.lang.Throwable -> L99
            java.lang.Object r2 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> L99
            if (r2 != r1) goto L65
            return r1
        L65:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L94
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L94
            if (r2 != 0) goto L71
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r5)
            return r5
        L71:
            java.lang.Object r2 = r8.IsEnabledMessage()     // Catch: java.lang.Throwable -> L94
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> L94
            r0.IsEnabledMessageCompanion = r2     // Catch: java.lang.Throwable -> L94
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L94
            java.lang.Object r8 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> L94
            if (r8 != r1) goto L82
            return r1
        L82:
            r0 = r7
            r7 = r2
        L84:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L34
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r8 == 0) goto L90
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r5)
            return r5
        L90:
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r5)
            return r7
        L94:
            r8 = move-exception
            r2 = r7
            r7 = r8
        L97:
            r0 = r2
            goto L9c
        L99:
            r8 = move-exception
            r0 = r7
            r7 = r8
        L9c:
            throw r7     // Catch: java.lang.Throwable -> L9d
        L9d:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r0, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ToggleMessage(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[Catch: all -> 0x007a, TryCatch #0 {all -> 0x007a, blocks: (B:25:0x005f, B:27:0x0067, B:29:0x006d, B:21:0x004c, B:31:0x0073, B:20:0x0048), top: B:40:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:25:0x005f, B:27:0x0067, B:29:0x006d, B:21:0x004c, B:31:0x0073, B:20:0x0048), top: B:40:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005b -> B:14:0x0039). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel r5, java.util.Collection r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.FlutterError
            int r7 = r7 + r2
            r0.FlutterError = r7
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r5 = r0.ColorUtils
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L3b
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r2
        L39:
            r2 = r4
            goto L5f
        L3b:
            r5 = move-exception
            goto L7e
        L3d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L7a
        L4c:
            r0.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L7a
            r0.ColorUtilsCompanion = r5     // Catch: java.lang.Throwable -> L7a
            r0.ColorUtils = r7     // Catch: java.lang.Throwable -> L7a
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r2 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> L7a
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L39
        L5f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L7a
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L7a
            if (r7 == 0) goto L73
            java.lang.Object r7 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> L7a
            if (r7 == 0) goto L70
            r6.add(r7)     // Catch: java.lang.Throwable -> L7a
        L70:
            r7 = r0
            r0 = r2
            goto L4c
        L73:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
            r7 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r7)
            return r6
        L7a:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L7e:
            throw r5     // Catch: java.lang.Throwable -> L7f
        L7f:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:13:0x0035, B:28:0x0071, B:30:0x0079, B:32:0x007f, B:35:0x008e, B:18:0x0050), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:13:0x0035, B:28:0x0071, B:30:0x0079, B:32:0x007f, B:35:0x008e, B:18:0x0050), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007d -> B:14:0x0038). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008b -> B:14:0x0038). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel r6, kotlinx.coroutines.channels.SendChannel r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.FlutterError
            int r8 = r8 + r2
            r0.FlutterError = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r2 = r0.ColorUtils
            kotlinx.coroutines.channels.SendChannel r2 = (kotlinx.coroutines.channels.SendChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L54
        L38:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L5d
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r2 = r0.ColorUtils
            kotlinx.coroutines.channels.SendChannel r2 = (kotlinx.coroutines.channels.SendChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L54
            goto L71
        L54:
            r6 = move-exception
            goto L99
        L56:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.ChannelIterator r8 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L95
        L5d:
            r0.ColorUtils = r7     // Catch: java.lang.Throwable -> L95
            r0.IsEnabledMessage = r6     // Catch: java.lang.Throwable -> L95
            r0.IsEnabledMessageCompanion = r8     // Catch: java.lang.Throwable -> L95
            r0.FlutterError = r4     // Catch: java.lang.Throwable -> L95
            java.lang.Object r2 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> L95
            if (r2 != r1) goto L6c
            return r1
        L6c:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L71:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L54
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L54
            if (r8 == 0) goto L8e
            java.lang.Object r8 = r6.IsEnabledMessage()     // Catch: java.lang.Throwable -> L54
            if (r8 == 0) goto L38
            r0.ColorUtils = r2     // Catch: java.lang.Throwable -> L54
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> L54
            r0.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L54
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L54
            java.lang.Object r8 = r2.IsEnabledMessage(r8, r0)     // Catch: java.lang.Throwable -> L54
            if (r8 != r1) goto L38
            return r1
        L8e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
            r6 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r6)
            return r2
        L95:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L99:
            throw r6     // Catch: java.lang.Throwable -> L9a
        L9a:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0035, B:28:0x0071, B:30:0x0079, B:33:0x008c, B:18:0x0050), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0035, B:28:0x0071, B:30:0x0079, B:33:0x008c, B:18:0x0050), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends kotlinx.coroutines.channels.SendChannel<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0089 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel<? super E>> java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel<? extends E> r6, C r7, kotlin.coroutines.Continuation<? super C> r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.FlutterError
            int r8 = r8 + r2
            r0.FlutterError = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r6 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.SendChannel r2 = (kotlinx.coroutines.channels.SendChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L54
        L38:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L5d
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            java.lang.Object r6 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.SendChannel r2 = (kotlinx.coroutines.channels.SendChannel) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L54
            goto L71
        L54:
            r6 = move-exception
            goto L97
        L56:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.ChannelIterator r8 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L93
        L5d:
            r0.IsEnabledMessage = r7     // Catch: java.lang.Throwable -> L93
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> L93
            r0.ColorUtilsCompanion = r8     // Catch: java.lang.Throwable -> L93
            r0.FlutterError = r4     // Catch: java.lang.Throwable -> L93
            java.lang.Object r2 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> L93
            if (r2 != r1) goto L6c
            return r1
        L6c:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L71:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L54
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L54
            if (r8 == 0) goto L8c
            java.lang.Object r8 = r6.IsEnabledMessage()     // Catch: java.lang.Throwable -> L54
            r0.IsEnabledMessage = r2     // Catch: java.lang.Throwable -> L54
            r0.ColorUtils = r7     // Catch: java.lang.Throwable -> L54
            r0.ColorUtilsCompanion = r6     // Catch: java.lang.Throwable -> L54
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L54
            java.lang.Object r8 = r2.IsEnabledMessage(r8, r0)     // Catch: java.lang.Throwable -> L54
            if (r8 != r1) goto L38
            return r1
        L8c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L54
            r6 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r6)
            return r2
        L93:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L97:
            throw r6     // Catch: java.lang.Throwable -> L98
        L98:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:25:0x005f, B:27:0x0067, B:21:0x004c, B:28:0x0071, B:20:0x0048), top: B:37:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {all -> 0x0078, blocks: (B:25:0x005f, B:27:0x0067, B:21:0x004c, B:28:0x0071, B:20:0x0048), top: B:37:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005b -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel<? extends E> r5, C r6, kotlin.coroutines.Continuation<? super C> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.FlutterError
            int r7 = r7 + r2
            r0.FlutterError = r7
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r5 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.ColorUtils
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L3b
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r2
        L39:
            r2 = r4
            goto L5f
        L3b:
            r5 = move-exception
            goto L7c
        L3d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L78
        L4c:
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> L78
            r0.IsEnabledMessage = r5     // Catch: java.lang.Throwable -> L78
            r0.ColorUtilsCompanion = r7     // Catch: java.lang.Throwable -> L78
            r0.FlutterError = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r2 = r7.ColorUtils(r0)     // Catch: java.lang.Throwable -> L78
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L39
        L5f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L78
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L78
            if (r7 == 0) goto L71
            java.lang.Object r7 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> L78
            r6.add(r7)     // Catch: java.lang.Throwable -> L78
            r7 = r0
            r0 = r2
            goto L4c
        L71:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L78
            r7 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r7)
            return r6
        L78:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L7c:
            throw r5     // Catch: java.lang.Throwable -> L7d
        L7d:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessage(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:25:0x005f, B:27:0x0067, B:21:0x004c, B:28:0x007b, B:20:0x0048), top: B:37:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:25:0x005f, B:27:0x0067, B:21:0x004c, B:28:0x007b, B:20:0x0048), top: B:37:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005b -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel<? extends kotlin.Pair<? extends K, ? extends V>> r6, M r7, kotlin.coroutines.Continuation<? super M> r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtilsCompanion
            int r8 = r8 + r2
            r0.ColorUtilsCompanion = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.ColorUtils
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r2 = r0.FlutterError
            java.util.Map r2 = (java.util.Map) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3b
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r2
        L39:
            r2 = r5
            goto L5f
        L3b:
            r6 = move-exception
            goto L86
        L3d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.ChannelIterator r8 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L82
        L4c:
            r0.FlutterError = r7     // Catch: java.lang.Throwable -> L82
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> L82
            r0.IsEnabledMessageCompanion = r8     // Catch: java.lang.Throwable -> L82
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r2 = r8.ColorUtils(r0)     // Catch: java.lang.Throwable -> L82
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r5 = r0
            r0 = r8
            r8 = r2
            goto L39
        L5f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L82
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L82
            if (r8 == 0) goto L7b
            java.lang.Object r8 = r0.IsEnabledMessage()     // Catch: java.lang.Throwable -> L82
            kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: java.lang.Throwable -> L82
            java.lang.Object r4 = r8.getFirst()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r8 = r8.getSecond()     // Catch: java.lang.Throwable -> L82
            r7.put(r4, r8)     // Catch: java.lang.Throwable -> L82
            r8 = r0
            r0 = r2
            goto L4c
        L7b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L82
            r8 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r8)
            return r7
        L82:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L86:
            throw r6     // Catch: java.lang.Throwable -> L87
        L87:
            r8 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.IsEnabledMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1
            if (r0 == 0) goto L14
            r0 = r5
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.IsEnabledMessage
            int r5 = r5 + r2
            r0.IsEnabledMessage = r5
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L4d
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.ChannelIterator r5 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L4d
            r0.FlutterError = r4     // Catch: java.lang.Throwable -> L4d
            r0.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r5 = r5.ColorUtils(r0)     // Catch: java.lang.Throwable -> L4d
            if (r5 != r1) goto L48
            return r1
        L48:
            r0 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r0)
            return r5
        L4d:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L4f
        L4f:
            r0 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:23:0x005f, B:25:0x0067, B:20:0x0050, B:26:0x0070, B:19:0x004b), top: B:39:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #2 {all -> 0x007d, blocks: (B:23:0x005f, B:25:0x0067, B:20:0x0050, B:26:0x0070, B:19:0x004b), top: B:39:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:23:0x005f). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object FlutterError(kotlinx.coroutines.channels.ReceiveChannel r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtilsCompanion
            int r7 = r7 + r2
            r0.ColorUtilsCompanion = r7
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r2 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            java.lang.Object r4 = r0.ColorUtils
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L39
            r5 = r2
            r2 = r6
            r6 = r5
            goto L5f
        L39:
            r6 = move-exception
            goto L80
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            kotlinx.coroutines.channels.ChannelIterator r2 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L7d
            r4 = r7
        L50:
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L7d
            r0.FlutterError = r6     // Catch: java.lang.Throwable -> L7d
            r0.IsEnabledMessageCompanion = r2     // Catch: java.lang.Throwable -> L7d
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r7 = r2.ColorUtils(r0)     // Catch: java.lang.Throwable -> L7d
            if (r7 != r1) goto L5f
            return r1
        L5f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L7d
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L7d
            if (r7 == 0) goto L70
            r2.IsEnabledMessage()     // Catch: java.lang.Throwable -> L7d
            int r7 = r4.element     // Catch: java.lang.Throwable -> L7d
            int r7 = r7 + r3
            r4.element = r7     // Catch: java.lang.Throwable -> L7d
            goto L50
        L70:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7d
            r7 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r6, r7)
            int r6 = r4.element
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            return r6
        L7d:
            r7 = move-exception
            r2 = r6
            r6 = r7
        L80:
            throw r6     // Catch: java.lang.Throwable -> L81
        L81:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.FlutterError(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, blocks: (B:37:0x009a, B:39:0x00a2, B:34:0x0089, B:25:0x0064), top: B:55:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0097 -> B:37:0x009a). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtils(kotlinx.coroutines.channels.ReceiveChannel r8, java.util.Comparator r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1
            if (r0 == 0) goto L14
            r0 = r10
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.ColorUtils
            int r10 = r10 + r2
            r0.ColorUtils = r10
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.WakelockPlusApiCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L61
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r8 = r0.FlutterError
            java.lang.Object r9 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r9 = (kotlinx.coroutines.channels.ChannelIterator) r9
            java.lang.Object r2 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            java.lang.Object r4 = r0.ColorUtilsCompanion
            java.util.Comparator r4 = (java.util.Comparator) r4
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            r7 = r2
            r2 = r8
            r8 = r7
            goto L9a
        L3f:
            r8 = move-exception
            goto Lbb
        L42:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4a:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9
            java.lang.Object r2 = r0.ColorUtilsCompanion
            java.util.Comparator r2 = (java.util.Comparator) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5f
            r7 = r10
            r10 = r8
            r8 = r9
            r9 = r2
            r2 = r7
            goto L77
        L5f:
            r8 = move-exception
            goto Lba
        L61:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.channels.ChannelIterator r10 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> Lb6
            r0.ColorUtilsCompanion = r9     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessage = r8     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessageCompanion = r10     // Catch: java.lang.Throwable -> Lb6
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r2 = r10.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r2 != r1) goto L77
            return r1
        L77:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> Lb2
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Lb2
            if (r2 != 0) goto L83
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r5)
            return r5
        L83:
            java.lang.Object r2 = r10.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb2
            r4 = r9
            r9 = r10
        L89:
            r0.ColorUtilsCompanion = r4     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessage = r8     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessageCompanion = r9     // Catch: java.lang.Throwable -> Lb6
            r0.FlutterError = r2     // Catch: java.lang.Throwable -> Lb6
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r10 = r9.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r10 != r1) goto L9a
            return r1
        L9a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb6
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto Lae
            java.lang.Object r10 = r9.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb6
            int r6 = r4.compare(r2, r10)     // Catch: java.lang.Throwable -> Lb6
            if (r6 >= 0) goto L89
            r2 = r10
            goto L89
        Lae:
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r5)
            return r2
        Lb2:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto Lbb
        Lb6:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        Lba:
            r2 = r9
        Lbb:
            throw r8     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtils(kotlinx.coroutines.channels.ReceiveChannel, java.util.Comparator, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #1 {all -> 0x00b6, blocks: (B:37:0x009a, B:39:0x00a2, B:34:0x0089, B:25:0x0064), top: B:55:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0097 -> B:37:0x009a). Please report as a decompilation issue!!! */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel r8, java.util.Comparator r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1
            if (r0 == 0) goto L14
            r0 = r10
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessageCompanion
            int r10 = r10 + r2
            r0.IsEnabledMessageCompanion = r10
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.WakelockPlusApiCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L61
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r8 = r0.ColorUtilsCompanion
            java.lang.Object r9 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r9 = (kotlinx.coroutines.channels.ChannelIterator) r9
            java.lang.Object r2 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2
            java.lang.Object r4 = r0.ColorUtils
            java.util.Comparator r4 = (java.util.Comparator) r4
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3f
            r7 = r2
            r2 = r8
            r8 = r7
            goto L9a
        L3f:
            r8 = move-exception
            goto Lbb
        L42:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4a:
            java.lang.Object r8 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r0.FlutterError
            kotlinx.coroutines.channels.ReceiveChannel r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9
            java.lang.Object r2 = r0.ColorUtils
            java.util.Comparator r2 = (java.util.Comparator) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5f
            r7 = r10
            r10 = r8
            r8 = r9
            r9 = r2
            r2 = r7
            goto L77
        L5f:
            r8 = move-exception
            goto Lba
        L61:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.channels.ChannelIterator r10 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> Lb6
            r0.ColorUtils = r9     // Catch: java.lang.Throwable -> Lb6
            r0.FlutterError = r8     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessage = r10     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessageCompanion = r4     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r2 = r10.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r2 != r1) goto L77
            return r1
        L77:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> Lb2
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Lb2
            if (r2 != 0) goto L83
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r5)
            return r5
        L83:
            java.lang.Object r2 = r10.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb2
            r4 = r9
            r9 = r10
        L89:
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> Lb6
            r0.FlutterError = r8     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessage = r9     // Catch: java.lang.Throwable -> Lb6
            r0.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> Lb6
            r0.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r10 = r9.ColorUtils(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r10 != r1) goto L9a
            return r1
        L9a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb6
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto Lae
            java.lang.Object r10 = r9.IsEnabledMessage()     // Catch: java.lang.Throwable -> Lb6
            int r6 = r4.compare(r2, r10)     // Catch: java.lang.Throwable -> Lb6
            if (r6 <= 0) goto L89
            r2 = r10
            goto L89
        Lae:
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r8, r5)
            return r2
        Lb2:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto Lbb
        Lb6:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        Lba:
            r2 = r9
        Lbb:
            throw r8     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r9 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r2, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ColorUtilsCompanion(kotlinx.coroutines.channels.ReceiveChannel, java.util.Comparator, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ToggleMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1
            if (r0 == 0) goto L14
            r0 = r5
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.IsEnabledMessage
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L58
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.ChannelIterator r5 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L58
            r0.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> L58
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L58
            java.lang.Object r5 = r5.ColorUtils(r0)     // Catch: java.lang.Throwable -> L58
            if (r5 != r1) goto L48
            return r1
        L48:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L58
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L58
            r5 = r5 ^ r3
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Throwable -> L58
            r0 = 0
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r0)
            return r5
        L58:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L5a
        L5a:
            r0 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.ToggleMessageCompanion(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
