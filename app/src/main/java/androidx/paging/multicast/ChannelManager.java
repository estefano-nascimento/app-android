package androidx.paging.multicast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\"#$B`\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\f0\u0012R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R3\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/multicast/ChannelManager;", "T", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "", "p1", "", "p2", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "p3", "p4", "Lkotlinx/coroutines/flow/Flow;", "p5", "<init>", "(Lkotlinx/coroutines/CoroutineScope;IZLkotlin/jvm/functions/Function2;ZLkotlinx/coroutines/flow/Flow;)V", "Landroidx/paging/multicast/ChannelManager$Actor;", "ColorUtils", "Landroidx/paging/multicast/ChannelManager$Actor;", "IsEnabledMessageCompanion", "I", "FlutterError", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "Lkotlin/jvm/functions/Function2;", "Messages_gKt", "Lkotlinx/coroutines/CoroutineScope;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Lkotlinx/coroutines/flow/Flow;", "WakelockPlusApi", "Actor", "ChannelEntry", "Message"}, k = 1, mv = {1, 4, 2})
public final class ChannelManager<T> {
    public final ChannelManager<T>.Actor ColorUtils;
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function2<T, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CoroutineScope ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Flow<T> WakelockPlusApi;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelManager(CoroutineScope coroutineScope, int i, boolean z, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, boolean z2, Flow<? extends T> flow) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(flow, "");
        this.ToggleMessageCompanion = coroutineScope;
        this.FlutterError = i;
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = function2;
        this.ColorUtilsCompanion = z2;
        this.WakelockPlusApi = flow;
        this.ColorUtils = new Actor();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\r\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0010J'\u0010\u0012\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0007R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0016\u0010\u0014\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Actor;", "Landroidx/paging/multicast/StoreRealActor;", "Landroidx/paging/multicast/ChannelManager$Message;", "<init>", "(Landroidx/paging/multicast/ChannelManager;)V", "", "ColorUtilsCompanion", "()V", "Landroidx/paging/multicast/ChannelManager$ChannelEntry;", "p0", "IsEnabledMessageCompanion", "(Landroidx/paging/multicast/ChannelManager$ChannelEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/multicast/ChannelManager$Message$AddChannel;", "ColorUtils", "(Landroidx/paging/multicast/ChannelManager$Message$AddChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "(Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "IsEnabledMessage", "(Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "(Landroidx/paging/multicast/ChannelManager$Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/multicast/Buffer;", "Landroidx/paging/multicast/Buffer;", "", "Ljava/util/List;", "", "Z", "Lkotlinx/coroutines/CompletableDeferred;", "ToggleMessageCompanion", "Lkotlinx/coroutines/CompletableDeferred;", "Landroidx/paging/multicast/SharedFlowProducer;", "ToggleMessage", "Landroidx/paging/multicast/SharedFlowProducer;"}, k = 1, mv = {1, 4, 2})
    public final class Actor extends StoreRealActor<Message<T>> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final List<ChannelEntry<T>> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private boolean FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Buffer<T> ColorUtilsCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private SharedFlowProducer<T> IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private CompletableDeferred<Unit> IsEnabledMessageCompanion;

        public Actor() {
            super(ChannelManager.this.ToggleMessageCompanion);
            this.ColorUtilsCompanion = ChannelManagerKt.ColorUtils(ChannelManager.this.FlutterError);
            this.ColorUtils = new ArrayList();
        }

        /* JADX WARN: Removed duplicated region for block: B:86:0x0014  */
        @Override // androidx.paging.multicast.StoreRealActor
        /* JADX INFO: renamed from: FlutterError */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessageCompanion(androidx.paging.multicast.ChannelManager.Message<T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                Method dump skipped, instruction units count: 286
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.IsEnabledMessageCompanion(androidx.paging.multicast.ChannelManager$Message, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.paging.multicast.StoreRealActor
        public final void IsEnabledMessageCompanion() {
            Iterator<T> it = this.ColorUtils.iterator();
            while (it.hasNext()) {
                ((ChannelEntry) it.next()).IsEnabledMessageCompanion.ColorUtilsCompanion((Throwable) null);
            }
            this.ColorUtils.clear();
            SharedFlowProducer<T> sharedFlowProducer = this.IsEnabledMessage;
            if (sharedFlowProducer != null) {
                sharedFlowProducer.ColorUtils.cancel((CancellationException) null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x0014  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0089  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final /* synthetic */ java.lang.Object ColorUtils(androidx.paging.multicast.ChannelManager.Message.Dispatch.Value<T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1) r0
                int r1 = r0.ColorUtilsCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r8 = r0.ColorUtilsCompanion
                int r8 = r8 + r2
                r0.ColorUtilsCompanion = r8
                goto L19
            L14:
                androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doDispatchValue$1
                r0.<init>(r6, r8)
            L19:
                java.lang.Object r8 = r0.IsEnabledMessage
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.ColorUtilsCompanion
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L49
                if (r2 == r4) goto L3d
                if (r2 != r3) goto L35
                java.lang.Object r7 = r0.ColorUtils
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r2 = r0.FlutterError
                androidx.paging.multicast.ChannelManager$Message$Dispatch$Value r2 = (androidx.paging.multicast.ChannelManager.Message.Dispatch.Value) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L83
            L35:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3d:
                java.lang.Object r7 = r0.ColorUtils
                androidx.paging.multicast.ChannelManager$Message$Dispatch$Value r7 = (androidx.paging.multicast.ChannelManager.Message.Dispatch.Value) r7
                java.lang.Object r2 = r0.FlutterError
                androidx.paging.multicast.ChannelManager$Actor r2 = (androidx.paging.multicast.ChannelManager.Actor) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L64
            L49:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.paging.multicast.ChannelManager r8 = androidx.paging.multicast.ChannelManager.this
                kotlin.jvm.functions.Function2 r8 = androidx.paging.multicast.ChannelManager.IsEnabledMessage(r8)
                java.lang.Object r2 = r7.IsEnabledMessage()
                r0.FlutterError = r6
                r0.ColorUtils = r7
                r0.ColorUtilsCompanion = r4
                java.lang.Object r8 = r8.invoke(r2, r0)
                if (r8 != r1) goto L63
                return r1
            L63:
                r2 = r6
            L64:
                androidx.paging.multicast.Buffer<T> r8 = r2.ColorUtilsCompanion
                r8.IsEnabledMessageCompanion(r7)
                r2.FlutterError = r4
                androidx.paging.multicast.Buffer<T> r8 = r2.ColorUtilsCompanion
                boolean r8 = r8.IsEnabledMessageCompanion()
                if (r8 == 0) goto L79
                kotlinx.coroutines.CompletableDeferred r8 = r7.IsEnabledMessageCompanion()
                r2.IsEnabledMessageCompanion = r8
            L79:
                java.util.List<androidx.paging.multicast.ChannelManager$ChannelEntry<T>> r8 = r2.ColorUtils
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.Iterator r8 = r8.iterator()
                r2 = r7
                r7 = r8
            L83:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto La9
                java.lang.Object r8 = r7.next()
                androidx.paging.multicast.ChannelManager$ChannelEntry r8 = (androidx.paging.multicast.ChannelManager.ChannelEntry) r8
                r0.FlutterError = r2
                r0.ColorUtils = r7
                r0.ColorUtilsCompanion = r3
                r8.ColorUtils = r4
                kotlinx.coroutines.channels.SendChannel<androidx.paging.multicast.ChannelManager$Message$Dispatch$Value<T>> r8 = r8.IsEnabledMessageCompanion
                java.lang.Object r8 = r8.IsEnabledMessage(r2, r0)
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r5) goto La4
                goto La6
            La4:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
            La6:
                if (r8 != r1) goto L83
                return r1
            La9:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.ColorUtils(androidx.paging.multicast.ChannelManager$Message$Dispatch$Value, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final /* synthetic */ java.lang.Object IsEnabledMessage(kotlinx.coroutines.channels.SendChannel<? super androidx.paging.multicast.ChannelManager.Message.Dispatch.Value<T>> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof androidx.paging.multicast.ChannelManager$Actor$doRemove$1
                if (r0 == 0) goto L14
                r0 = r9
                androidx.paging.multicast.ChannelManager$Actor$doRemove$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doRemove$1) r0
                int r1 = r0.ColorUtilsCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r9 = r0.ColorUtilsCompanion
                int r9 = r9 + r2
                r0.ColorUtilsCompanion = r9
                goto L19
            L14:
                androidx.paging.multicast.ChannelManager$Actor$doRemove$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doRemove$1
                r0.<init>(r7, r9)
            L19:
                java.lang.Object r9 = r0.IsEnabledMessageCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.ColorUtilsCompanion
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                kotlin.ResultKt.throwOnFailure(r9)
                goto L93
            L2b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L33:
                kotlin.ResultKt.throwOnFailure(r9)
                java.util.List<androidx.paging.multicast.ChannelManager$ChannelEntry<T>> r9 = r7.ColorUtils
                java.util.Iterator r9 = r9.iterator()
                r2 = 0
                r4 = r2
            L3e:
                boolean r5 = r9.hasNext()
                if (r5 == 0) goto L63
                java.lang.Object r5 = r9.next()
                androidx.paging.multicast.ChannelManager$ChannelEntry r5 = (androidx.paging.multicast.ChannelManager.ChannelEntry) r5
                java.lang.String r6 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
                kotlinx.coroutines.channels.SendChannel<androidx.paging.multicast.ChannelManager$Message$Dispatch$Value<T>> r5 = r5.IsEnabledMessageCompanion
                if (r5 != r8) goto L55
                r5 = r3
                goto L56
            L55:
                r5 = r2
            L56:
                java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L64
                int r4 = r4 + 1
                goto L3e
            L63:
                r4 = -1
            L64:
                if (r4 < 0) goto L93
                java.util.List<androidx.paging.multicast.ChannelManager$ChannelEntry<T>> r8 = r7.ColorUtils
                r8.remove(r4)
                java.util.List<androidx.paging.multicast.ChannelManager$ChannelEntry<T>> r8 = r7.ColorUtils
                boolean r8 = r8.isEmpty()
                if (r8 == 0) goto L93
                androidx.paging.multicast.ChannelManager r8 = androidx.paging.multicast.ChannelManager.this
                boolean r8 = androidx.paging.multicast.ChannelManager.ColorUtilsCompanion(r8)
                if (r8 != 0) goto L93
                androidx.paging.multicast.SharedFlowProducer<T> r8 = r7.IsEnabledMessage
                if (r8 == 0) goto L93
                r0.ColorUtilsCompanion = r3
                kotlinx.coroutines.Job r8 = r8.ColorUtils
                java.lang.Object r8 = kotlinx.coroutines.JobKt.IsEnabledMessageCompanion(r8, r0)
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r9) goto L8e
                goto L90
            L8e:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
            L90:
                if (r8 != r1) goto L93
                return r1
            L93:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.IsEnabledMessage(kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final /* synthetic */ java.lang.Object ColorUtils(androidx.paging.multicast.ChannelManager.Message.AddChannel<T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.multicast.ChannelManager$Actor$doAdd$1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.paging.multicast.ChannelManager$Actor$doAdd$1 r0 = (androidx.paging.multicast.ChannelManager$Actor$doAdd$1) r0
                int r1 = r0.IsEnabledMessageCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r8 = r0.IsEnabledMessageCompanion
                int r8 = r8 + r2
                r0.IsEnabledMessageCompanion = r8
                goto L19
            L14:
                androidx.paging.multicast.ChannelManager$Actor$doAdd$1 r0 = new androidx.paging.multicast.ChannelManager$Actor$doAdd$1
                r0.<init>(r6, r8)
            L19:
                java.lang.Object r8 = r0.ColorUtilsCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessageCompanion
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r7 = r0.IsEnabledMessage
                androidx.paging.multicast.ChannelManager$Actor r7 = (androidx.paging.multicast.ChannelManager.Actor) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L51
            L2e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L36:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.channels.SendChannel r7 = r7.IsEnabledMessage()
                androidx.paging.multicast.ChannelManager$ChannelEntry r8 = new androidx.paging.multicast.ChannelManager$ChannelEntry
                r2 = 2
                r4 = 0
                r5 = 0
                r8.<init>(r7, r5, r2, r4)
                r0.IsEnabledMessage = r6
                r0.IsEnabledMessageCompanion = r3
                java.lang.Object r7 = r6.IsEnabledMessageCompanion(r8, r0)
                if (r7 != r1) goto L50
                return r1
            L50:
                r7 = r6
            L51:
                r7.ColorUtilsCompanion()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.ColorUtils(androidx.paging.multicast.ChannelManager$Message$AddChannel, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final /* synthetic */ java.lang.Object IsEnabledMessageCompanion(androidx.paging.multicast.ChannelManager.ChannelEntry<T> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.ChannelManager.Actor.IsEnabledMessageCompanion(androidx.paging.multicast.ChannelManager$ChannelEntry, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private final void ColorUtilsCompanion() {
            if (this.IsEnabledMessage == null) {
                SharedFlowProducer<T> sharedFlowProducer = new SharedFlowProducer<>(ChannelManager.this.ToggleMessageCompanion, ChannelManager.this.WakelockPlusApi, new ChannelManager$Actor$newProducer$1(this));
                this.IsEnabledMessage = sharedFlowProducer;
                this.FlutterError = false;
                Intrinsics.checkNotNull(sharedFlowProducer);
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(sharedFlowProducer.FlutterError, null, null, new SharedFlowProducer$start$1(sharedFlowProducer, null), 3, null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/paging/multicast/ChannelManager$ChannelEntry;", "T", "", "Lkotlinx/coroutines/channels/SendChannel;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "", "p1", "<init>", "(Lkotlinx/coroutines/channels/SendChannel;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "ColorUtils", "FlutterError", "Lkotlinx/coroutines/channels/SendChannel;"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class ChannelEntry<T> {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final SendChannel<Message.Dispatch.Value<T>> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        boolean ColorUtils;

        /* JADX WARN: Multi-variable type inference failed */
        private ChannelEntry(SendChannel<? super Message.Dispatch.Value<T>> sendChannel, boolean z) {
            Intrinsics.checkNotNullParameter(sendChannel, "");
            this.IsEnabledMessageCompanion = sendChannel;
            this.ColorUtils = z;
        }

        public /* synthetic */ ChannelEntry(SendChannel sendChannel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(sendChannel, (i & 2) != 0 ? false : z);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChannelEntry(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(")");
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            SendChannel<Message.Dispatch.Value<T>> sendChannel = this.IsEnabledMessageCompanion;
            int iHashCode = sendChannel != null ? sendChannel.hashCode() : 0;
            boolean z = this.ColorUtils;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return (iHashCode * 31) + r1;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ChannelEntry)) {
                return false;
            }
            ChannelEntry channelEntry = (ChannelEntry) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, channelEntry.IsEnabledMessageCompanion) && this.ColorUtils == channelEntry.ColorUtils;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message;", "T", "", "<init>", "()V", "AddChannel", "Dispatch", "RemoveChannel", "Landroidx/paging/multicast/ChannelManager$Message$AddChannel;", "Landroidx/paging/multicast/ChannelManager$Message$RemoveChannel;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch;"}, k = 1, mv = {1, 4, 2})
    public static abstract class Message<T> {
        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$AddChannel;", "T", "Landroidx/paging/multicast/ChannelManager$Message;", "Lkotlinx/coroutines/channels/SendChannel;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "<init>", "(Lkotlinx/coroutines/channels/SendChannel;)V", "IsEnabledMessage", "Lkotlinx/coroutines/channels/SendChannel;", "()Lkotlinx/coroutines/channels/SendChannel;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
        public static final class AddChannel<T> extends Message<T> {

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final SendChannel<Dispatch.Value<T>> IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AddChannel(SendChannel<? super Dispatch.Value<T>> sendChannel) {
                super(null);
                Intrinsics.checkNotNullParameter(sendChannel, "");
                this.IsEnabledMessageCompanion = sendChannel;
            }

            public final SendChannel<Dispatch.Value<T>> IsEnabledMessage() {
                return this.IsEnabledMessageCompanion;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$RemoveChannel;", "T", "Landroidx/paging/multicast/ChannelManager$Message;", "Lkotlinx/coroutines/channels/SendChannel;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "<init>", "(Lkotlinx/coroutines/channels/SendChannel;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/channels/SendChannel;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/channels/SendChannel;"}, k = 1, mv = {1, 4, 2})
        public static final class RemoveChannel<T> extends Message<T> {

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final SendChannel<Dispatch.Value<T>> IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RemoveChannel(SendChannel<? super Dispatch.Value<T>> sendChannel) {
                super(null);
                Intrinsics.checkNotNullParameter(sendChannel, "");
                this.IsEnabledMessageCompanion = sendChannel;
            }

            public final SendChannel<Dispatch.Value<T>> IsEnabledMessageCompanion() {
                return this.IsEnabledMessageCompanion;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$Dispatch;", "T", "Landroidx/paging/multicast/ChannelManager$Message;", "<init>", "()V", "Error", "UpstreamFinished", "Value", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Error;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$UpstreamFinished;"}, k = 1, mv = {1, 4, 2})
        public static abstract class Dispatch<T> extends Message<T> {
            private Dispatch() {
                super(null);
            }

            public /* synthetic */ Dispatch(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00028\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "T", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch;", "p0", "Lkotlinx/coroutines/CompletableDeferred;", "", "p1", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/CompletableDeferred;)V", "IsEnabledMessage", "Lkotlinx/coroutines/CompletableDeferred;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/CompletableDeferred;", "ColorUtils", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 2})
            public static final class Value<T> extends Dispatch<T> {

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final T ColorUtilsCompanion;

                /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
                private final CompletableDeferred<Unit> ColorUtils;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Value(T t, CompletableDeferred<Unit> completableDeferred) {
                    super(null);
                    Intrinsics.checkNotNullParameter(completableDeferred, "");
                    this.ColorUtilsCompanion = t;
                    this.ColorUtils = completableDeferred;
                }

                public final T IsEnabledMessage() {
                    return this.ColorUtilsCompanion;
                }

                public final CompletableDeferred<Unit> IsEnabledMessageCompanion() {
                    return this.ColorUtils;
                }
            }

            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Error;", "T", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Ljava/lang/Throwable;", "IsEnabledMessage", "()Ljava/lang/Throwable;"}, k = 1, mv = {1, 4, 2})
            public static final class Error<T> extends Dispatch<T> {
                private final Throwable ColorUtilsCompanion;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Error(Throwable th) {
                    super(null);
                    Intrinsics.checkNotNullParameter(th, "");
                    this.ColorUtilsCompanion = th;
                }

                /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
                public final Throwable getColorUtilsCompanion() {
                    return this.ColorUtilsCompanion;
                }
            }

            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u00028\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00030\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t"}, d2 = {"Landroidx/paging/multicast/ChannelManager$Message$Dispatch$UpstreamFinished;", "T", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch;", "Landroidx/paging/multicast/SharedFlowProducer;", "p0", "<init>", "(Landroidx/paging/multicast/SharedFlowProducer;)V", "IsEnabledMessageCompanion", "Landroidx/paging/multicast/SharedFlowProducer;", "()Landroidx/paging/multicast/SharedFlowProducer;"}, k = 1, mv = {1, 4, 2})
            public static final class UpstreamFinished<T> extends Dispatch<T> {
                private final SharedFlowProducer<T> IsEnabledMessageCompanion;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public UpstreamFinished(SharedFlowProducer<T> sharedFlowProducer) {
                    super(null);
                    Intrinsics.checkNotNullParameter(sharedFlowProducer, "");
                    this.IsEnabledMessageCompanion = sharedFlowProducer;
                }

                public final SharedFlowProducer<T> IsEnabledMessageCompanion() {
                    return this.IsEnabledMessageCompanion;
                }
            }
        }
    }
}
