package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R7\u0010\u0014\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R'\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0019\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/draganddrop/DragAndDropSourceNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "p0", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Lkotlin/coroutines/Continuation;", "", "p1", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/IntSize;", "ColorUtilsCompanion", "(J)V", "FlutterError", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DragAndDropSourceNode extends DelegatingNode implements LayoutAwareModifierNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Function1<? super DrawScope, Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Function2<? super DragAndDropSourceScope, ? super Continuation<? super Unit>, ? extends Object> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private long ColorUtilsCompanion;

    public DragAndDropSourceNode(Function1<? super DrawScope, Unit> function1, Function2<? super DragAndDropSourceScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.ColorUtils = function1;
        this.IsEnabledMessageCompanion = function2;
        IntSize.Companion companion = IntSize.INSTANCE;
        this.ColorUtilsCompanion = IntSize.Companion.IsEnabledMessage();
        ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new AnonymousClass1((DragAndDropModifierNode) ColorUtils(DragAndDropNodeKt.ColorUtils()), null)));
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DragAndDropSource.kt", FlutterError = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {113}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DragAndDropModifierNode ColorUtils;
        int ColorUtilsCompanion;
        private /* synthetic */ Object IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtilsCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.IsEnabledMessageCompanion;
                Function2<? super DragAndDropSourceScope, ? super Continuation<? super Unit>, ? extends Object> function2 = DragAndDropSourceNode.this.IsEnabledMessageCompanion;
                C00111 c00111 = new C00111(pointerInputScope, this.ColorUtils, DragAndDropSourceNode.this);
                this.ColorUtilsCompanion = 1;
                if (function2.invoke(c00111, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J?\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00032'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\bH\u0096A¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f*\u00020\u0015H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0011\u001a\u00020\f*\u00020\rH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u0015*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u000e\u001a\u00020\u0015*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0014J\u0017\u0010\u001e\u001a\u00020\u0019*\u00020\u001aH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\n\u001a\u00020\u0010*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u001fJ\u0017\u0010 \u001a\u00020\u0010*\u00020\u0015H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u001d\u001a\u00020\u00158\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010!R\u0014\u0010\u000e\u001a\u00020\u00158\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010!R\u001e\u0010\u0016\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\"8V@WX\u0096\u000f¢\u0006\u0006\"\u0004\b\u000e\u0010#R\u0017\u0010\n\u001a\u00020$8\u0017X\u0096\u0005ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b \u0010%R\u0014\u0010 \u001a\u00020&8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/draganddrop/DragAndDropSourceNode$1$1;", "Landroidx/compose/foundation/draganddrop/DragAndDropSourceScope;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "p0", "FlutterError", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/Dp;", "", "ColorUtils", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "a_", "(J)I", "b_", "(J)F", "", "ColorUtilsCompanion", "(F)F", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "c_", "(J)J", "IsEnabledMessageCompanion", "d_", "(F)J", "IsEnabledMessage", "()F", "", "(Z)V", "Landroidx/compose/ui/unit/IntSize;", "()J", "Landroidx/compose/ui/platform/ViewConfiguration;", "()Landroidx/compose/ui/platform/ViewConfiguration;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C00111 implements DragAndDropSourceScope, PointerInputScope {
            final /* synthetic */ DragAndDropSourceNode ColorUtilsCompanion;
            private final /* synthetic */ PointerInputScope IsEnabledMessage;
            final /* synthetic */ DragAndDropModifierNode IsEnabledMessageCompanion;

            C00111(PointerInputScope pointerInputScope, DragAndDropModifierNode dragAndDropModifierNode, DragAndDropSourceNode dragAndDropSourceNode) {
                this.IsEnabledMessageCompanion = dragAndDropModifierNode;
                this.ColorUtilsCompanion = dragAndDropSourceNode;
                this.IsEnabledMessage = pointerInputScope;
            }

            @Override // androidx.compose.ui.unit.Density
            public final long IsEnabledMessage(float f) {
                return this.IsEnabledMessage.IsEnabledMessage(f);
            }

            @Override // androidx.compose.ui.unit.FontScaling
            public final long FlutterError(float f) {
                return this.IsEnabledMessage.FlutterError(f);
            }

            @Override // androidx.compose.ui.unit.Density
            public final long d_(long j) {
                return this.IsEnabledMessage.d_(j);
            }

            @Override // androidx.compose.ui.unit.Density
            public final float IsEnabledMessageCompanion(float f) {
                return this.IsEnabledMessage.IsEnabledMessageCompanion(f);
            }

            @Override // androidx.compose.ui.unit.Density
            public final float ColorUtils(long j) {
                return this.IsEnabledMessage.ColorUtils(j);
            }

            @Override // androidx.compose.ui.unit.Density
            public final long c_(long j) {
                return this.IsEnabledMessage.c_(j);
            }

            @Override // androidx.compose.ui.unit.Density
            public final float a_(int i) {
                return this.IsEnabledMessage.a_(i);
            }

            @Override // androidx.compose.ui.unit.Density
            public final float ColorUtilsCompanion(float f) {
                return this.IsEnabledMessage.ColorUtilsCompanion(f);
            }

            @Override // androidx.compose.ui.unit.FontScaling
            public final float b_(long j) {
                return this.IsEnabledMessage.b_(j);
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final void ColorUtils(boolean z) {
                this.IsEnabledMessage.ColorUtils(z);
            }

            @Override // androidx.compose.ui.unit.Density
            public final int ColorUtils(float f) {
                return this.IsEnabledMessage.ColorUtils(f);
            }

            @Override // androidx.compose.ui.unit.Density
            public final int a_(long j) {
                return this.IsEnabledMessage.a_(j);
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final ViewConfiguration IsEnabledMessageCompanion() {
                return this.IsEnabledMessage.IsEnabledMessageCompanion();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: IsEnabledMessage */
            public final long getIsEnabledMessageCompanion() {
                return this.IsEnabledMessage.getIsEnabledMessageCompanion();
            }

            @Override // androidx.compose.ui.unit.FontScaling
            /* JADX INFO: renamed from: ColorUtilsCompanion */
            public final float getIsEnabledMessage() {
                return this.IsEnabledMessage.getIsEnabledMessage();
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: ColorUtils */
            public final float getColorUtilsCompanion() {
                return this.IsEnabledMessage.getColorUtilsCompanion();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final <R> Object FlutterError(Function2<? super AwaitPointerEventScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
                return this.IsEnabledMessage.FlutterError(function2, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DragAndDropSourceNode.this.new AnonymousClass1(this.ColorUtils, continuation);
            anonymousClass1.IsEnabledMessageCompanion = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DragAndDropModifierNode dragAndDropModifierNode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtils = dragAndDropModifierNode;
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void ColorUtilsCompanion(long p0) {
        this.ColorUtilsCompanion = p0;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final /* synthetic */ void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        LayoutAwareModifierNode.CC.ColorUtilsCompanion();
    }
}
