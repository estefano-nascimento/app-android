package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0016J\"\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fR\u0016\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u001a8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u001d8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/Modifier$Node;", "p0", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p1", "<init>", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "", "n_", "()V", "ToggleMessage", "Landroidx/compose/ui/unit/Velocity;", "ColorUtils", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JI)J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Lkotlinx/coroutines/CoroutineScope;", "Messages_gKt", "()Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "FlutterError", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "IsEnabledMessage", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollNode extends Modifier.Node implements ModifierLocalModifierNode, NestedScrollConnection, DelegatableNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public NestedScrollConnection ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    NestedScrollDispatcher FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ModifierLocalMap IsEnabledMessage;

    public NestedScrollNode(NestedScrollConnection nestedScrollConnection, NestedScrollDispatcher nestedScrollDispatcher) {
        this.ColorUtilsCompanion = nestedScrollConnection;
        this.FlutterError = nestedScrollDispatcher == null ? new NestedScrollDispatcher() : nestedScrollDispatcher;
        this.IsEnabledMessage = ModifierLocalModifierNodeKt.IsEnabledMessageCompanion(TuplesKt.to(NestedScrollNodeKt.FlutterError(), this));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        long jIsEnabledMessageCompanion;
        long jColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0, p1, p2);
        NestedScrollConnection nestedScrollConnection = getToggleMessage() ? (NestedScrollConnection) ColorUtilsCompanion(NestedScrollNodeKt.FlutterError()) : null;
        if (nestedScrollConnection != null) {
            jIsEnabledMessageCompanion = nestedScrollConnection.ColorUtilsCompanion(Offset.ColorUtils(p0, jColorUtilsCompanion), Offset.ColorUtilsCompanion(p1, jColorUtilsCompanion), p2);
        } else {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
        }
        return Offset.ColorUtils(jColorUtilsCompanion, jIsEnabledMessageCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r8, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessage
            int r10 = r10 + r2
            r0.IsEnabledMessage = r10
            goto L19
        L14:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            r0.<init>(r7, r10)
        L19:
            java.lang.Object r10 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L38
            if (r2 != r3) goto L30
            long r8 = r0.ColorUtils
            kotlin.ResultKt.throwOnFailure(r10)
            goto L89
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            long r8 = r0.ColorUtils
            java.lang.Object r2 = r0.FlutterError
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L69
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r7.getToggleMessage()
            if (r10 == 0) goto L58
            androidx.compose.ui.modifier.ProvidableModifierLocal r10 = androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.FlutterError()
            androidx.compose.ui.modifier.ModifierLocal r10 = (androidx.compose.ui.modifier.ModifierLocal) r10
            java.lang.Object r10 = r7.ColorUtilsCompanion(r10)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r10 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r10
            goto L59
        L58:
            r10 = r4
        L59:
            if (r10 == 0) goto L6e
            r0.FlutterError = r7
            r0.ColorUtils = r8
            r0.IsEnabledMessage = r5
            java.lang.Object r10 = r10.ColorUtils(r8, r0)
            if (r10 != r1) goto L68
            return r1
        L68:
            r2 = r7
        L69:
            androidx.compose.ui.unit.Velocity r10 = (androidx.compose.ui.unit.Velocity) r10
            long r5 = r10.IsEnabledMessage
            goto L75
        L6e:
            androidx.compose.ui.unit.Velocity$Companion r10 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r5 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
            r2 = r7
        L75:
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r10 = r2.ColorUtilsCompanion
            long r8 = androidx.compose.ui.unit.Velocity.FlutterError(r8, r5)
            r0.FlutterError = r4
            r0.ColorUtils = r5
            r0.IsEnabledMessage = r3
            java.lang.Object r10 = r10.ColorUtils(r8, r0)
            if (r10 != r1) goto L88
            return r1
        L88:
            r8 = r5
        L89:
            androidx.compose.ui.unit.Velocity r10 = (androidx.compose.ui.unit.Velocity) r10
            long r0 = r10.IsEnabledMessage
            long r8 = androidx.compose.ui.unit.Velocity.ColorUtils(r8, r0)
            androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.FlutterError(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.ColorUtils(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r18, long r20, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) r2
            int r3 = r2.IsEnabledMessage
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.IsEnabledMessage
            int r1 = r1 + r4
            r2.IsEnabledMessage = r1
            goto L1d
        L18:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r2 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            r2.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r2.ColorUtils
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.IsEnabledMessage
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L4a
            if (r3 == r4) goto L3c
            if (r3 != r10) goto L34
            long r2 = r2.FlutterError
            kotlin.ResultKt.throwOnFailure(r1)
            goto L9e
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3c:
            long r3 = r2.IsEnabledMessageCompanion
            long r5 = r2.FlutterError
            java.lang.Object r7 = r2.ColorUtilsCompanion
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r7 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r7
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r3
            r11 = r5
            goto L68
        L4a:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = r0.ColorUtilsCompanion
            r2.ColorUtilsCompanion = r0
            r11 = r18
            r2.FlutterError = r11
            r13 = r20
            r2.IsEnabledMessageCompanion = r13
            r2.IsEnabledMessage = r4
            r4 = r18
            r6 = r20
            r8 = r2
            java.lang.Object r1 = r3.ColorUtils(r4, r6, r8)
            if (r1 != r9) goto L67
            return r9
        L67:
            r7 = r0
        L68:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r4 = r1.IsEnabledMessage
            boolean r1 = r7.getToggleMessage()
            r3 = 0
            if (r1 == 0) goto L80
            androidx.compose.ui.modifier.ProvidableModifierLocal r1 = androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.FlutterError()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            java.lang.Object r1 = r7.ColorUtilsCompanion(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r1
            goto L81
        L80:
            r1 = r3
        L81:
            if (r1 == 0) goto La6
            long r6 = androidx.compose.ui.unit.Velocity.ColorUtils(r11, r4)
            long r11 = androidx.compose.ui.unit.Velocity.FlutterError(r13, r4)
            r2.ColorUtilsCompanion = r3
            r2.FlutterError = r4
            r2.IsEnabledMessage = r10
            r3 = r1
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.ColorUtils(r4, r6, r8)
            if (r1 != r9) goto L9d
            return r9
        L9d:
            r2 = r13
        L9e:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r4 = r1.IsEnabledMessage
            r15 = r2
            r1 = r4
            r4 = r15
            goto Laf
        La6:
            r13 = r4
            androidx.compose.ui.unit.Velocity$Companion r1 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r4 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
            r1 = r4
            r4 = r13
        Laf:
            long r1 = androidx.compose.ui.unit.Velocity.ColorUtils(r4, r1)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.FlutterError(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.ColorUtils(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        if (this.FlutterError.FlutterError == this) {
            this.FlutterError.FlutterError = null;
        }
    }

    final void IsEnabledMessageCompanion() {
        this.FlutterError.FlutterError = this;
        this.FlutterError.IsEnabledMessageCompanion = new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollNode$updateDispatcherFields$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final CoroutineScope invoke() {
                return this.ColorUtils.Messages_gKt();
            }

            {
                super(0);
            }
        };
        this.FlutterError.ColorUtils = CoroutineDebuggingKt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope Messages_gKt() {
        CoroutineScope coroutineScopeMessages_gKt;
        NestedScrollNode nestedScrollNode = getToggleMessage() ? (NestedScrollNode) ColorUtilsCompanion(NestedScrollNodeKt.FlutterError()) : null;
        if ((nestedScrollNode == null || (coroutineScopeMessages_gKt = nestedScrollNode.Messages_gKt()) == null) && (coroutineScopeMessages_gKt = this.FlutterError.ColorUtils) == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return coroutineScopeMessages_gKt;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        long jIsEnabledMessageCompanion;
        NestedScrollConnection nestedScrollConnection = getToggleMessage() ? (NestedScrollConnection) ColorUtilsCompanion(NestedScrollNodeKt.FlutterError()) : null;
        if (nestedScrollConnection != null) {
            jIsEnabledMessageCompanion = nestedScrollConnection.ColorUtils(p0, p1);
        } else {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
        }
        return Offset.ColorUtils(jIsEnabledMessageCompanion, this.ColorUtilsCompanion.ColorUtils(Offset.ColorUtilsCompanion(p0, jIsEnabledMessageCompanion), p1));
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ModifierLocalMap getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
