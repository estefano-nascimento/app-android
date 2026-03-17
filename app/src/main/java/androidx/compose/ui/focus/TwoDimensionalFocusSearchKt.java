package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeKind;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a2\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\r\u001a\u00020\f*\u00020\t2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a2\u0010\u0007\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00042\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0012\u001a:\u0010\u0013\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a:\u0010\u0015\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a4\u0010\u000f\u001a\u0004\u0018\u00010\u0006*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00042\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "p0", "p1", "p2", "Landroidx/compose/ui/focus/FocusDirection;", "p3", "", "ColorUtils", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;I)Z", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/focus/FocusTargetNode;", "", "IsEnabledMessage", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/runtime/collection/MutableVector;)V", "ColorUtilsCompanion", "(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/geometry/Rect;I)Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Function1;", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "FlutterError", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TwoDimensionalFocusSearchKt {
    public static final Boolean ColorUtilsCompanion(FocusTargetNode focusTargetNode, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                return Boolean.valueOf(ColorUtils(focusTargetNode, i, function1));
            }
            if (i2 == 4) {
                return focusTargetNode.IsEnabledMessageCompanion().getIsEnabledMessageCompanion() ? function1.invoke(focusTargetNode) : Boolean.FALSE;
            }
            throw new NoWhenBranchMatchedException();
        }
        FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
        if (focusTargetNodeIsEnabledMessageCompanion == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[focusTargetNodeIsEnabledMessageCompanion.WakelockPlusApiCompanion().ordinal()];
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                return Boolean.valueOf(FlutterError(focusTargetNode, focusTargetNodeIsEnabledMessageCompanion, i, function1));
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
        }
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(focusTargetNodeIsEnabledMessageCompanion, i, function1);
        if (!Intrinsics.areEqual(boolColorUtilsCompanion, Boolean.FALSE)) {
            return boolColorUtilsCompanion;
        }
        if (focusTargetNodeIsEnabledMessageCompanion.WakelockPlusApiCompanion() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
        }
        FocusTargetNode focusTargetNodeColorUtils = FocusTraversalKt.ColorUtils(focusTargetNodeIsEnabledMessageCompanion);
        if (focusTargetNodeColorUtils != null) {
            return Boolean.valueOf(FlutterError(focusTargetNode, focusTargetNodeColorUtils, i, function1));
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
    }

    private static final boolean FlutterError(final FocusTargetNode focusTargetNode, final FocusTargetNode focusTargetNode2, final int i, final Function1<? super FocusTargetNode, Boolean> function1) {
        if (IsEnabledMessageCompanion(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.IsEnabledMessage(focusTargetNode, i, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope) {
                Boolean boolValueOf = Boolean.valueOf(TwoDimensionalFocusSearchKt.IsEnabledMessageCompanion(focusTargetNode, focusTargetNode2, i, function1));
                if (boolValueOf.booleanValue() || !beyondBoundsScope.getColorUtils()) {
                    return boolValueOf;
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final FocusTargetNode ColorUtilsCompanion(MutableVector<FocusTargetNode> mutableVector, Rect rect, int i) {
        Rect rect2;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.FlutterError())) {
            FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
            if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApiCompanion())) {
                FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
                if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.Messages_gKt())) {
                    FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
                    if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessageCompanion())) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    float f = -((rect.IsEnabledMessage - rect.FlutterError) + 1.0f);
                    rect2 = new Rect(rect.ColorUtils + 0.0f, rect.FlutterError + f, rect.IsEnabledMessageCompanion + 0.0f, rect.IsEnabledMessage + f);
                } else {
                    float f2 = (rect.IsEnabledMessage - rect.FlutterError) + 1.0f;
                    rect2 = new Rect(rect.ColorUtils + 0.0f, rect.FlutterError + f2, rect.IsEnabledMessageCompanion + 0.0f, rect.IsEnabledMessage + f2);
                }
            } else {
                float f3 = -((rect.IsEnabledMessageCompanion - rect.ColorUtils) + 1.0f);
                rect2 = new Rect(rect.ColorUtils + f3, rect.FlutterError + 0.0f, rect.IsEnabledMessageCompanion + f3, rect.IsEnabledMessage + 0.0f);
            }
        } else {
            float f4 = (rect.IsEnabledMessageCompanion - rect.ColorUtils) + 1.0f;
            rect2 = new Rect(rect.ColorUtils + f4, rect.FlutterError + 0.0f, rect.IsEnabledMessageCompanion + f4, rect.IsEnabledMessage + 0.0f);
        }
        int i2 = mutableVector.ColorUtils;
        FocusTargetNode focusTargetNode = null;
        if (i2 > 0) {
            FocusTargetNode[] focusTargetNodeArr = mutableVector.IsEnabledMessage;
            int i3 = 0;
            do {
                FocusTargetNode focusTargetNode2 = focusTargetNodeArr[i3];
                if (FocusTraversalKt.FlutterError(focusTargetNode2)) {
                    Rect rectIsEnabledMessage = FocusTraversalKt.IsEnabledMessage(focusTargetNode2);
                    if (FlutterError(rectIsEnabledMessage, i, rect) && (!FlutterError(rect2, i, rect) || ColorUtils(rect, rectIsEnabledMessage, rect2, i) || (!ColorUtils(rect, rect2, rectIsEnabledMessage, i) && ColorUtilsCompanion(i, rect, rectIsEnabledMessage) < ColorUtilsCompanion(i, rect, rect2)))) {
                        focusTargetNode = focusTargetNode2;
                        rect2 = rectIsEnabledMessage;
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        return focusTargetNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean FlutterError(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.geometry.Rect r3) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.FlutterError(androidx.compose.ui.geometry.Rect, int, androidx.compose.ui.geometry.Rect):boolean");
    }

    private static final float IsEnabledMessage(Rect rect, int i, Rect rect2) {
        float flutterError;
        float isEnabledMessage;
        float flutterError2;
        float isEnabledMessage2;
        float f;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.FlutterError())) {
            FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
            if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApiCompanion())) {
                flutterError = rect.getColorUtils();
                isEnabledMessage = rect2.getIsEnabledMessageCompanion();
            } else {
                FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.Messages_gKt())) {
                    flutterError2 = rect2.getFlutterError();
                    isEnabledMessage2 = rect.getIsEnabledMessage();
                } else {
                    FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
                    if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessageCompanion())) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    flutterError = rect.getFlutterError();
                    isEnabledMessage = rect2.getIsEnabledMessage();
                }
            }
            f = flutterError - isEnabledMessage;
            return Math.max(0.0f, f);
        }
        flutterError2 = rect2.getColorUtils();
        isEnabledMessage2 = rect.getIsEnabledMessageCompanion();
        f = flutterError2 - isEnabledMessage2;
        return Math.max(0.0f, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final float ColorUtils(androidx.compose.ui.geometry.Rect r2, int r3, androidx.compose.ui.geometry.Rect r4) {
        /*
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r3, r0)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != 0) goto L54
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApiCompanion()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r3, r0)
            if (r0 == 0) goto L1b
            goto L54
        L1b:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.Messages_gKt()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r3, r0)
            if (r0 != 0) goto L40
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.IsEnabledMessageCompanion()
            boolean r3 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r3, r0)
            if (r3 == 0) goto L34
            goto L40
        L34:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L40:
            float r3 = r4.getColorUtils()
            float r0 = r4.IsEnabledMessageCompanion
            float r4 = r4.ColorUtils
            float r0 = r0 - r4
            float r0 = r0 / r1
            float r3 = r3 + r0
            float r4 = r2.getColorUtils()
            float r0 = r2.IsEnabledMessageCompanion
            float r2 = r2.ColorUtils
            goto L67
        L54:
            float r3 = r4.getFlutterError()
            float r0 = r4.IsEnabledMessage
            float r4 = r4.FlutterError
            float r0 = r0 - r4
            float r0 = r0 / r1
            float r3 = r3 + r0
            float r4 = r2.getFlutterError()
            float r0 = r2.IsEnabledMessage
            float r2 = r2.FlutterError
        L67:
            float r0 = r0 - r2
            float r0 = r0 / r1
            float r4 = r4 + r0
            float r3 = r3 - r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.ColorUtils(androidx.compose.ui.geometry.Rect, int, androidx.compose.ui.geometry.Rect):float");
    }

    private static final long ColorUtilsCompanion(int i, Rect rect, Rect rect2) {
        long jAbs = (long) Math.abs(IsEnabledMessage(rect2, i, rect));
        long jAbs2 = (long) Math.abs(ColorUtils(rect2, i, rect));
        return (13 * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtilsCompanion(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.geometry.Rect r3) {
        /*
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r2, r0)
            if (r0 != 0) goto L57
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApiCompanion()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r2, r0)
            if (r0 == 0) goto L19
            goto L57
        L19:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.Messages_gKt()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r2, r0)
            if (r0 != 0) goto L3e
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.IsEnabledMessageCompanion()
            boolean r2 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r2, r0)
            if (r2 == 0) goto L32
            goto L3e
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 2-D focus search"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L3e:
            float r2 = r1.getIsEnabledMessageCompanion()
            float r0 = r3.getColorUtils()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L72
            float r1 = r1.getColorUtils()
            float r2 = r3.getIsEnabledMessageCompanion()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L72
            goto L70
        L57:
            float r2 = r1.getIsEnabledMessage()
            float r0 = r3.getFlutterError()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L72
            float r1 = r1.getFlutterError()
            float r2 = r3.getIsEnabledMessage()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L70
            goto L72
        L70:
            r1 = 1
            goto L73
        L72:
            r1 = 0
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.ColorUtilsCompanion(androidx.compose.ui.geometry.Rect, int, androidx.compose.ui.geometry.Rect):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtils(androidx.compose.ui.geometry.Rect r4, androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6, int r7) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.ColorUtils(androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean ColorUtils(androidx.compose.ui.focus.FocusTargetNode r6, int r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r8) {
        /*
            r0 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r0 = new androidx.compose.ui.focus.FocusTargetNode[r0]
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r1.<init>(r0)
            r0 = r6
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            IsEnabledMessage(r0, r1)
            int r0 = r1.ColorUtils
            r2 = 1
            r3 = 0
            if (r0 > r2) goto L2e
            int r6 = r1.ColorUtils
            if (r6 != 0) goto L1b
            r6 = 0
            goto L1f
        L1b:
            T[] r6 = r1.IsEnabledMessage
            r6 = r6[r3]
        L1f:
            androidx.compose.ui.focus.FocusTargetNode r6 = (androidx.compose.ui.focus.FocusTargetNode) r6
            if (r6 == 0) goto L2d
            java.lang.Object r6 = r8.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r3 = r6.booleanValue()
        L2d:
            return r3
        L2e:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.IsEnabledMessage()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r7, r0)
            if (r0 == 0) goto L40
            androidx.compose.ui.focus.FocusDirection$Companion r7 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r7 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApiCompanion()
        L40:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApiCompanion()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r7, r0)
            if (r0 != 0) goto L98
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.IsEnabledMessageCompanion()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r7, r0)
            if (r0 == 0) goto L59
            goto L98
        L59:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r7, r0)
            if (r0 != 0) goto L7e
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.Messages_gKt()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r7, r0)
            if (r0 == 0) goto L72
            goto L7e
        L72:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This function should only be used for 2-D focus search"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L7e:
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.focus.FocusTraversalKt.IsEnabledMessage(r6)
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r2 = r6.getIsEnabledMessageCompanion()
            float r4 = r6.getIsEnabledMessage()
            float r5 = r6.getIsEnabledMessageCompanion()
            float r6 = r6.getIsEnabledMessage()
            r0.<init>(r2, r4, r5, r6)
            goto Lb1
        L98:
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.focus.FocusTraversalKt.IsEnabledMessage(r6)
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r2 = r6.getColorUtils()
            float r4 = r6.getFlutterError()
            float r5 = r6.getColorUtils()
            float r6 = r6.getFlutterError()
            r0.<init>(r2, r4, r5, r6)
        Lb1:
            androidx.compose.ui.focus.FocusTargetNode r6 = ColorUtilsCompanion(r1, r0, r7)
            if (r6 == 0) goto Lc1
            java.lang.Object r6 = r8.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r3 = r6.booleanValue()
        Lc1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.ColorUtils(androidx.compose.ui.focus.FocusTargetNode, int, kotlin.jvm.functions.Function1):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusTargetNode focusTargetNodeColorUtilsCompanion;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        FocusTargetNode focusTargetNode3 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode3.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = focusTargetNode3.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, focusTargetNode3.getWakelockPlusApiCompanion());
        } else {
            mutableVector2.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector2.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                mutableVector.FlutterError((FocusTargetNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
        while (mutableVector.ColorUtils != 0 && (focusTargetNodeColorUtilsCompanion = ColorUtilsCompanion((MutableVector<FocusTargetNode>) mutableVector, FocusTraversalKt.IsEnabledMessage(focusTargetNode2), i)) != null) {
            if (focusTargetNodeColorUtilsCompanion.IsEnabledMessageCompanion().getIsEnabledMessageCompanion()) {
                return function1.invoke(focusTargetNodeColorUtilsCompanion).booleanValue();
            }
            if (FlutterError(focusTargetNodeColorUtilsCompanion, focusTargetNode2, i, function1)) {
                return true;
            }
            int iIsEnabledMessage = mutableVector.IsEnabledMessage(focusTargetNodeColorUtilsCompanion);
            if (iIsEnabledMessage >= 0) {
                mutableVector.IsEnabledMessage(iIsEnabledMessage);
            }
        }
        return false;
    }

    private static final void IsEnabledMessage(DelegatableNode delegatableNode, MutableVector<FocusTargetNode> mutableVector) {
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!delegatableNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, delegatableNode.getWakelockPlusApiCompanion());
        } else {
            mutableVector2.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector2.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode = (FocusTargetNode) nodeColorUtilsCompanion;
                                if (focusTargetNode.getToggleMessage()) {
                                    if (focusTargetNode.IsEnabledMessageCompanion().getIsEnabledMessageCompanion()) {
                                        mutableVector.FlutterError(focusTargetNode);
                                    } else {
                                        IsEnabledMessage(focusTargetNode, mutableVector);
                                    }
                                }
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
