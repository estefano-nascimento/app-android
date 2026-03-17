package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00148\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00168AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Velocity;", "p0", "p1", "FlutterError", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "(JJI)J", "IsEnabledMessageCompanion", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "(JI)J", "Lkotlin/Function0;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "IsEnabledMessage", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Lkotlinx/coroutines/CoroutineScope;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollDispatcher {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function0<? extends CoroutineScope> IsEnabledMessageCompanion = new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final CoroutineScope invoke() {
            return this.IsEnabledMessage.ColorUtils;
        }

        {
            super(0);
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    CoroutineScope ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    ModifierLocalModifierNode FlutterError;

    private NestedScrollConnection IsEnabledMessage() {
        ModifierLocalModifierNode modifierLocalModifierNode = this.FlutterError;
        return modifierLocalModifierNode != null ? (NestedScrollNode) modifierLocalModifierNode.ColorUtilsCompanion(NestedScrollNodeKt.FlutterError()) : null;
    }

    public final long ColorUtilsCompanion(long p0, int p1) {
        NestedScrollConnection nestedScrollConnectionIsEnabledMessage = IsEnabledMessage();
        if (nestedScrollConnectionIsEnabledMessage != null) {
            return nestedScrollConnectionIsEnabledMessage.ColorUtils(p0, p1);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    public final long FlutterError(long p0, long p1, int p2) {
        NestedScrollConnection nestedScrollConnectionIsEnabledMessage = IsEnabledMessage();
        if (nestedScrollConnectionIsEnabledMessage != null) {
            return nestedScrollConnectionIsEnabledMessage.ColorUtilsCompanion(p0, p1, p2);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(long r5, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.IsEnabledMessage
            int r7 = r7 + r2
            r0.IsEnabledMessage = r7
            goto L19
        L14:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L44
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r7 = r4.IsEnabledMessage()
            if (r7 == 0) goto L49
            r0.IsEnabledMessage = r3
            java.lang.Object r7 = r7.ColorUtils(r5, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            androidx.compose.ui.unit.Velocity r7 = (androidx.compose.ui.unit.Velocity) r7
            long r5 = r7.IsEnabledMessage
            goto L4f
        L49:
            androidx.compose.ui.unit.Velocity$Companion r5 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r5 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
        L4f:
            androidx.compose.ui.unit.Velocity r5 = androidx.compose.ui.unit.Velocity.FlutterError(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.IsEnabledMessageCompanion(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(long r8, long r10, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.ColorUtilsCompanion
            int r12 = r12 + r2
            r0.ColorUtilsCompanion = r12
            goto L19
        L14:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            r0.<init>(r7, r12)
        L19:
            r6 = r0
            java.lang.Object r12 = r6.IsEnabledMessageCompanion
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.ColorUtilsCompanion
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r12)
            goto L47
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = r7.IsEnabledMessage()
            if (r1 == 0) goto L4c
            r6.ColorUtilsCompanion = r2
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.ColorUtils(r2, r4, r6)
            if (r12 != r0) goto L47
            return r0
        L47:
            androidx.compose.ui.unit.Velocity r12 = (androidx.compose.ui.unit.Velocity) r12
            long r8 = r12.IsEnabledMessage
            goto L52
        L4c:
            androidx.compose.ui.unit.Velocity$Companion r8 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r8 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
        L52:
            androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.FlutterError(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.FlutterError(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
