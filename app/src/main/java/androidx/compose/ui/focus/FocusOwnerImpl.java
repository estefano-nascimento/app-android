package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableLongSet;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000fJ\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0011\u0010\u001aJ\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u0011\u0010\u001eJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0018J\u001a\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0011\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010 \u001a\u00020\"8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b \u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u001c\u0010\t\u001a\u00020'8\u0017@\u0017X\u0097.¢\u0006\f\n\u0004\b\u0017\u0010(\"\u0004\b\u0017\u0010)R\u001a\u0010\u0017\u001a\u00020*8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\f\u0010-R\u0016\u0010/\u001a\u00020\u001d8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\f\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/FocusOwner;", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Z)V", "p1", "FlutterError", "(ZZ)V", "Landroidx/compose/ui/input/key/KeyEvent;", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z", "Landroidx/compose/ui/geometry/Rect;", "()Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/focus/FocusDirection;", "(I)Z", "ColorUtils", "()V", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "Landroidx/compose/ui/focus/FocusTargetNode;", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "IsEnabledMessage", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "Landroidx/compose/ui/focus/FocusTransactionManager;", "Landroidx/compose/ui/focus/FocusTransactionManager;", "()Landroidx/compose/ui/focus/FocusTransactionManager;", "Landroidx/collection/MutableLongSet;", "Landroidx/collection/MutableLongSet;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/Modifier;", "ToggleMessageCompanion", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusOwnerImpl implements FocusOwner {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public LayoutDirection ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private MutableLongSet FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FocusInvalidationManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    FocusTargetNode Messages_gKt = new FocusTargetNode();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FocusTransactionManager IsEnabledMessage = new FocusTransactionManager();

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Modifier ColorUtils = new ModifierNodeElement<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public final boolean equals(Object p0) {
            return p0 == this;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ Modifier.Node IsEnabledMessage() {
            return this.ColorUtilsCompanion.Messages_gKt;
        }

        public final int hashCode() {
            return this.ColorUtilsCompanion.Messages_gKt.hashCode();
        }
    };

    public FocusOwnerImpl(Function1<? super Function0<Unit>, Unit> function1) {
        this.IsEnabledMessageCompanion = new FocusInvalidationManager(function1);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void ColorUtils() {
        FocusTransactionsKt.FlutterError(this.Messages_gKt, true, true);
    }

    @Override // androidx.compose.ui.focus.FocusManager
    public final void ColorUtilsCompanion(boolean p0) {
        FlutterError(p0, true);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void FlutterError(boolean p0, boolean p1) {
        FocusStateImpl focusStateImpl;
        FocusStateImpl focusStateImpl2;
        FocusTransactionManager isEnabledMessage = getIsEnabledMessage();
        try {
            if (isEnabledMessage.ColorUtils) {
                FocusTransactionManager.IsEnabledMessageCompanion(isEnabledMessage);
            }
            isEnabledMessage.ColorUtils = true;
            if (!p0) {
                FocusTargetNode focusTargetNode = this.Messages_gKt;
                FocusDirection.Companion companion = FocusDirection.INSTANCE;
                int i = WhenMappings.$EnumSwitchMapping$0[FocusTransactionsKt.IsEnabledMessageCompanion(focusTargetNode, FocusDirection.Companion.ColorUtils()).ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
            }
            FocusTargetNode focusTargetNode2 = this.Messages_gKt;
            FocusTransactionManager focusTransactionManagerColorUtilsCompanion = FocusTargetNodeKt.ColorUtilsCompanion(focusTargetNode2);
            if (focusTransactionManagerColorUtilsCompanion == null || (focusStateImpl = focusTransactionManagerColorUtilsCompanion.ColorUtilsCompanion.get(focusTargetNode2)) == null) {
                focusStateImpl = focusTargetNode2.ColorUtils;
            }
            if (FocusTransactionsKt.FlutterError(this.Messages_gKt, p0, p1)) {
                FocusTargetNode focusTargetNode3 = this.Messages_gKt;
                int i2 = WhenMappings.$EnumSwitchMapping$1[focusStateImpl.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    focusStateImpl2 = FocusStateImpl.Active;
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    focusStateImpl2 = FocusStateImpl.Inactive;
                }
                Map<FocusTargetNode, FocusStateImpl> map = FocusTargetNodeKt.IsEnabledMessage(focusTargetNode3).ColorUtilsCompanion;
                if (focusStateImpl2 == null) {
                    throw new IllegalStateException("requires a non-null focus state".toString());
                }
                map.put(focusTargetNode3, focusStateImpl2);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            FocusTransactionManager.FlutterError(isEnabledMessage);
        }
    }

    @Override // androidx.compose.ui.focus.FocusManager
    public final boolean ColorUtilsCompanion(final int p0) {
        final FocusTargetNode focusTargetNodeColorUtils = FocusTraversalKt.ColorUtils(this.Messages_gKt);
        if (focusTargetNodeColorUtils == null) {
            return false;
        }
        LayoutDirection layoutDirection = this.ColorUtilsCompanion;
        LayoutDirection layoutDirection2 = null;
        if (layoutDirection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            layoutDirection = null;
        }
        FocusRequester focusRequesterIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNodeColorUtils, p0, layoutDirection);
        FocusRequester.Companion companion = FocusRequester.INSTANCE;
        if (focusRequesterIsEnabledMessageCompanion != FocusRequester.Companion.IsEnabledMessage()) {
            FocusRequester.Companion companion2 = FocusRequester.INSTANCE;
            return focusRequesterIsEnabledMessageCompanion != FocusRequester.Companion.ColorUtils() && focusRequesterIsEnabledMessageCompanion.IsEnabledMessage();
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FocusTargetNode focusTargetNode = this.Messages_gKt;
        LayoutDirection layoutDirection3 = this.ColorUtilsCompanion;
        if (layoutDirection3 != null) {
            layoutDirection2 = layoutDirection3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        boolean zIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode, p0, layoutDirection2, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$foundNextItem$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode2) {
                Modifier.Node node;
                boolean zIsEnabledMessageCompanion2;
                NodeChain iCustomTabsCallback_Parcel;
                if (Intrinsics.areEqual(focusTargetNode2, focusTargetNodeColorUtils)) {
                    return Boolean.FALSE;
                }
                FocusTargetNode focusTargetNode3 = focusTargetNode2;
                int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
                if (!focusTargetNode3.getWakelockPlusApiCompanion().getToggleMessage()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                Modifier.Node wakelockPlusApiCodec = focusTargetNode3.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
                LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode3);
                loop0: while (true) {
                    node = null;
                    zIsEnabledMessageCompanion2 = true;
                    if (layoutNodeIsEnabledMessage == null) {
                        break;
                    }
                    if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                        while (wakelockPlusApiCodec != null) {
                            if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                                MutableVector mutableVector = null;
                                while (nodeColorUtilsCompanion != null) {
                                    if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                        node = nodeColorUtilsCompanion;
                                        break loop0;
                                    }
                                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                            if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeColorUtilsCompanion != null) {
                                                        if (mutableVector != null) {
                                                            mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                        }
                                                        nodeColorUtilsCompanion = null;
                                                    }
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(isEnabledMessageCompanion);
                                                    }
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                                }
                            }
                            wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec();
                        }
                    }
                    layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                    while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                        layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                    }
                    wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
                }
                if (node == null) {
                    throw new IllegalStateException("Focus search landed at the root.".toString());
                }
                FocusTransactionManager isEnabledMessage = this.getIsEnabledMessage();
                int i2 = p0;
                Ref.BooleanRef booleanRef2 = booleanRef;
                try {
                    if (isEnabledMessage.ColorUtils) {
                        FocusTransactionManager.IsEnabledMessageCompanion(isEnabledMessage);
                    }
                    isEnabledMessage.ColorUtils = true;
                    int i3 = WhenMappings.$EnumSwitchMapping$0[FocusTransactionsKt.FlutterError(focusTargetNode2, i2).ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2 || i3 == 3) {
                            booleanRef2.element = true;
                        } else {
                            if (i3 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            zIsEnabledMessageCompanion2 = FocusTransactionsKt.IsEnabledMessageCompanion(focusTargetNode2);
                        }
                    }
                    FocusTransactionManager.FlutterError(isEnabledMessage);
                    return Boolean.valueOf(zIsEnabledMessageCompanion2);
                } catch (Throwable th) {
                    FocusTransactionManager.FlutterError(isEnabledMessage);
                    throw th;
                }
            }

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CustomDestinationResult.values().length];
                    try {
                        iArr[CustomDestinationResult.Redirected.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CustomDestinationResult.Cancelled.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[CustomDestinationResult.None.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        if (booleanRef.element) {
            return false;
        }
        return zIsEnabledMessageCompanion || IsEnabledMessageCompanion(p0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public final boolean ColorUtilsCompanion(KeyEvent p0) {
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode;
        int size;
        NodeChain iCustomTabsCallback_Parcel;
        ?? ColorUtilsCompanion;
        NodeChain iCustomTabsCallback_Parcel2;
        FocusTargetNode focusTargetNodeColorUtils = FocusTraversalKt.ColorUtils(this.Messages_gKt);
        if (focusTargetNodeColorUtils != null) {
            FocusTargetNode focusTargetNode = focusTargetNodeColorUtils;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(131072);
            if (!focusTargetNode.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec = focusTargetNode.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode);
            loop0: while (true) {
                if (layoutNodeIsEnabledMessage == null) {
                    ColorUtilsCompanion = 0;
                    break;
                }
                if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                    while (wakelockPlusApiCodec != null) {
                        if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            MutableVector mutableVector = null;
                            ColorUtilsCompanion = wakelockPlusApiCodec;
                            while (ColorUtilsCompanion != 0) {
                                if (ColorUtilsCompanion instanceof SoftKeyboardInterceptionModifierNode) {
                                    break loop0;
                                }
                                if ((ColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (ColorUtilsCompanion instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) ColorUtilsCompanion).IsEnabledMessage;
                                    int i = 0;
                                    ColorUtilsCompanion = ColorUtilsCompanion;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ColorUtilsCompanion = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (ColorUtilsCompanion != 0) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(ColorUtilsCompanion);
                                                    }
                                                    ColorUtilsCompanion = 0;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                        ColorUtilsCompanion = ColorUtilsCompanion;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                ColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                        wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec();
                    }
                }
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                    layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                }
                wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel2 = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel2.getToggleMessage();
            }
            softKeyboardInterceptionModifierNode = (SoftKeyboardInterceptionModifierNode) ColorUtilsCompanion;
        } else {
            softKeyboardInterceptionModifierNode = null;
        }
        if (softKeyboardInterceptionModifierNode != null) {
            SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode2 = softKeyboardInterceptionModifierNode;
            int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(131072);
            if (!softKeyboardInterceptionModifierNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec2 = softKeyboardInterceptionModifierNode2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage2 = DelegatableNodeKt.IsEnabledMessage(softKeyboardInterceptionModifierNode2);
            ArrayList arrayList = null;
            while (layoutNodeIsEnabledMessage2 != null) {
                if ((layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion2) != 0) {
                    while (wakelockPlusApiCodec2 != null) {
                        if ((wakelockPlusApiCodec2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec2;
                            MutableVector mutableVector2 = null;
                            while (nodeColorUtilsCompanion != null) {
                                if (nodeColorUtilsCompanion instanceof SoftKeyboardInterceptionModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeColorUtilsCompanion);
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                        if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion != null) {
                                                    if (mutableVector2 != null) {
                                                        mutableVector2.FlutterError(nodeColorUtilsCompanion);
                                                    }
                                                    nodeColorUtilsCompanion = null;
                                                }
                                                if (mutableVector2 != null) {
                                                    mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                                }
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
                            }
                        }
                        wakelockPlusApiCodec2 = wakelockPlusApiCodec2.getWakelockPlusApiCodec();
                    }
                }
                layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                while (layoutNodeIsEnabledMessage2 != null && layoutNodeIsEnabledMessage2.CoroutineDebuggingKt) {
                    layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                }
                wakelockPlusApiCodec2 = (layoutNodeIsEnabledMessage2 == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i3 = size - 1;
                    if (((SoftKeyboardInterceptionModifierNode) arrayList.get(size)).FlutterError(p0)) {
                        return true;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            ?? wakelockPlusApiCompanion = softKeyboardInterceptionModifierNode2.getWakelockPlusApiCompanion();
            MutableVector mutableVector3 = null;
            while (wakelockPlusApiCompanion != 0) {
                if (wakelockPlusApiCompanion instanceof SoftKeyboardInterceptionModifierNode) {
                    if (((SoftKeyboardInterceptionModifierNode) wakelockPlusApiCompanion).FlutterError(p0)) {
                        return true;
                    }
                } else if ((wakelockPlusApiCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (wakelockPlusApiCompanion instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion3 = ((DelegatingNode) wakelockPlusApiCompanion).IsEnabledMessage;
                    int i4 = 0;
                    wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                    while (isEnabledMessageCompanion3 != null) {
                        if ((isEnabledMessageCompanion3.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            i4++;
                            if (i4 == 1) {
                                wakelockPlusApiCompanion = isEnabledMessageCompanion3;
                            } else {
                                if (mutableVector3 == null) {
                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (wakelockPlusApiCompanion != 0) {
                                    if (mutableVector3 != null) {
                                        mutableVector3.FlutterError(wakelockPlusApiCompanion);
                                    }
                                    wakelockPlusApiCompanion = 0;
                                }
                                if (mutableVector3 != null) {
                                    mutableVector3.FlutterError(isEnabledMessageCompanion3);
                                }
                            }
                        }
                        isEnabledMessageCompanion3 = isEnabledMessageCompanion3.getIsEnabledMessageCompanion();
                        wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                    }
                    if (i4 != 1) {
                    }
                }
                wakelockPlusApiCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
            }
            ?? wakelockPlusApiCompanion2 = softKeyboardInterceptionModifierNode2.getWakelockPlusApiCompanion();
            MutableVector mutableVector4 = null;
            while (wakelockPlusApiCompanion2 != 0) {
                if (wakelockPlusApiCompanion2 instanceof SoftKeyboardInterceptionModifierNode) {
                    if (((SoftKeyboardInterceptionModifierNode) wakelockPlusApiCompanion2).ColorUtils(p0)) {
                        return true;
                    }
                } else if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (wakelockPlusApiCompanion2 instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion4 = ((DelegatingNode) wakelockPlusApiCompanion2).IsEnabledMessage;
                    int i5 = 0;
                    wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2;
                    while (isEnabledMessageCompanion4 != null) {
                        if ((isEnabledMessageCompanion4.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            i5++;
                            if (i5 == 1) {
                                wakelockPlusApiCompanion2 = isEnabledMessageCompanion4;
                            } else {
                                if (mutableVector4 == null) {
                                    mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (wakelockPlusApiCompanion2 != 0) {
                                    if (mutableVector4 != null) {
                                        mutableVector4.FlutterError(wakelockPlusApiCompanion2);
                                    }
                                    wakelockPlusApiCompanion2 = 0;
                                }
                                if (mutableVector4 != null) {
                                    mutableVector4.FlutterError(isEnabledMessageCompanion4);
                                }
                            }
                        }
                        isEnabledMessageCompanion4 = isEnabledMessageCompanion4.getIsEnabledMessageCompanion();
                        wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2;
                    }
                    if (i5 != 1) {
                    }
                }
                wakelockPlusApiCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    if (((SoftKeyboardInterceptionModifierNode) arrayList.get(i6)).ColorUtils(p0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public final boolean IsEnabledMessageCompanion(RotaryScrollEvent p0) {
        RotaryInputModifierNode rotaryInputModifierNode;
        int size;
        NodeChain iCustomTabsCallback_Parcel;
        ?? ColorUtilsCompanion;
        NodeChain iCustomTabsCallback_Parcel2;
        FocusTargetNode focusTargetNodeColorUtils = FocusTraversalKt.ColorUtils(this.Messages_gKt);
        if (focusTargetNodeColorUtils != null) {
            FocusTargetNode focusTargetNode = focusTargetNodeColorUtils;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16384);
            if (!focusTargetNode.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec = focusTargetNode.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode);
            loop0: while (true) {
                if (layoutNodeIsEnabledMessage == null) {
                    ColorUtilsCompanion = 0;
                    break;
                }
                if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                    while (wakelockPlusApiCodec != null) {
                        if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            MutableVector mutableVector = null;
                            ColorUtilsCompanion = wakelockPlusApiCodec;
                            while (ColorUtilsCompanion != 0) {
                                if (ColorUtilsCompanion instanceof RotaryInputModifierNode) {
                                    break loop0;
                                }
                                if ((ColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (ColorUtilsCompanion instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) ColorUtilsCompanion).IsEnabledMessage;
                                    int i = 0;
                                    ColorUtilsCompanion = ColorUtilsCompanion;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ColorUtilsCompanion = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (ColorUtilsCompanion != 0) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(ColorUtilsCompanion);
                                                    }
                                                    ColorUtilsCompanion = 0;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                        ColorUtilsCompanion = ColorUtilsCompanion;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                ColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                        wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec();
                    }
                }
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                    layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                }
                wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel2 = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel2.getToggleMessage();
            }
            rotaryInputModifierNode = (RotaryInputModifierNode) ColorUtilsCompanion;
        } else {
            rotaryInputModifierNode = null;
        }
        if (rotaryInputModifierNode != null) {
            RotaryInputModifierNode rotaryInputModifierNode2 = rotaryInputModifierNode;
            int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(16384);
            if (!rotaryInputModifierNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec2 = rotaryInputModifierNode2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage2 = DelegatableNodeKt.IsEnabledMessage(rotaryInputModifierNode2);
            ArrayList arrayList = null;
            while (layoutNodeIsEnabledMessage2 != null) {
                if ((layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion2) != 0) {
                    while (wakelockPlusApiCodec2 != null) {
                        if ((wakelockPlusApiCodec2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec2;
                            MutableVector mutableVector2 = null;
                            while (nodeColorUtilsCompanion != null) {
                                if (nodeColorUtilsCompanion instanceof RotaryInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeColorUtilsCompanion);
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                        if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion != null) {
                                                    if (mutableVector2 != null) {
                                                        mutableVector2.FlutterError(nodeColorUtilsCompanion);
                                                    }
                                                    nodeColorUtilsCompanion = null;
                                                }
                                                if (mutableVector2 != null) {
                                                    mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                                }
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
                            }
                        }
                        wakelockPlusApiCodec2 = wakelockPlusApiCodec2.getWakelockPlusApiCodec();
                    }
                }
                layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                while (layoutNodeIsEnabledMessage2 != null && layoutNodeIsEnabledMessage2.CoroutineDebuggingKt) {
                    layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                }
                wakelockPlusApiCodec2 = (layoutNodeIsEnabledMessage2 == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i3 = size - 1;
                    if (((RotaryInputModifierNode) arrayList.get(size)).ColorUtils(p0)) {
                        return true;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            ?? wakelockPlusApiCompanion = rotaryInputModifierNode2.getWakelockPlusApiCompanion();
            MutableVector mutableVector3 = null;
            while (wakelockPlusApiCompanion != 0) {
                if (wakelockPlusApiCompanion instanceof RotaryInputModifierNode) {
                    if (((RotaryInputModifierNode) wakelockPlusApiCompanion).ColorUtils(p0)) {
                        return true;
                    }
                } else if ((wakelockPlusApiCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (wakelockPlusApiCompanion instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion3 = ((DelegatingNode) wakelockPlusApiCompanion).IsEnabledMessage;
                    int i4 = 0;
                    wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                    while (isEnabledMessageCompanion3 != null) {
                        if ((isEnabledMessageCompanion3.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            i4++;
                            if (i4 == 1) {
                                wakelockPlusApiCompanion = isEnabledMessageCompanion3;
                            } else {
                                if (mutableVector3 == null) {
                                    mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (wakelockPlusApiCompanion != 0) {
                                    if (mutableVector3 != null) {
                                        mutableVector3.FlutterError(wakelockPlusApiCompanion);
                                    }
                                    wakelockPlusApiCompanion = 0;
                                }
                                if (mutableVector3 != null) {
                                    mutableVector3.FlutterError(isEnabledMessageCompanion3);
                                }
                            }
                        }
                        isEnabledMessageCompanion3 = isEnabledMessageCompanion3.getIsEnabledMessageCompanion();
                        wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                    }
                    if (i4 != 1) {
                    }
                }
                wakelockPlusApiCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
            }
            ?? wakelockPlusApiCompanion2 = rotaryInputModifierNode2.getWakelockPlusApiCompanion();
            MutableVector mutableVector4 = null;
            while (wakelockPlusApiCompanion2 != 0) {
                if (wakelockPlusApiCompanion2 instanceof RotaryInputModifierNode) {
                    if (((RotaryInputModifierNode) wakelockPlusApiCompanion2).FlutterError(p0)) {
                        return true;
                    }
                } else if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (wakelockPlusApiCompanion2 instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion4 = ((DelegatingNode) wakelockPlusApiCompanion2).IsEnabledMessage;
                    int i5 = 0;
                    wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2;
                    while (isEnabledMessageCompanion4 != null) {
                        if ((isEnabledMessageCompanion4.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            i5++;
                            if (i5 == 1) {
                                wakelockPlusApiCompanion2 = isEnabledMessageCompanion4;
                            } else {
                                if (mutableVector4 == null) {
                                    mutableVector4 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (wakelockPlusApiCompanion2 != 0) {
                                    if (mutableVector4 != null) {
                                        mutableVector4.FlutterError(wakelockPlusApiCompanion2);
                                    }
                                    wakelockPlusApiCompanion2 = 0;
                                }
                                if (mutableVector4 != null) {
                                    mutableVector4.FlutterError(isEnabledMessageCompanion4);
                                }
                            }
                        }
                        isEnabledMessageCompanion4 = isEnabledMessageCompanion4.getIsEnabledMessageCompanion();
                        wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2;
                    }
                    if (i5 != 1) {
                    }
                }
                wakelockPlusApiCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    if (((RotaryInputModifierNode) arrayList.get(i6)).FlutterError(p0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void IsEnabledMessageCompanion(FocusTargetNode p0) {
        FocusInvalidationManager focusInvalidationManager = this.IsEnabledMessageCompanion;
        focusInvalidationManager.ColorUtils(focusInvalidationManager.IsEnabledMessage, p0);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void IsEnabledMessageCompanion(FocusEventModifierNode p0) {
        FocusInvalidationManager focusInvalidationManager = this.IsEnabledMessageCompanion;
        focusInvalidationManager.ColorUtils(focusInvalidationManager.ColorUtils, p0);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void ColorUtils(FocusPropertiesModifierNode p0) {
        FocusInvalidationManager focusInvalidationManager = this.IsEnabledMessageCompanion;
        focusInvalidationManager.ColorUtils(focusInvalidationManager.FlutterError, p0);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final Rect IsEnabledMessageCompanion() {
        FocusTargetNode focusTargetNodeColorUtils = FocusTraversalKt.ColorUtils(this.Messages_gKt);
        if (focusTargetNodeColorUtils != null) {
            return FocusTraversalKt.IsEnabledMessage(focusTargetNodeColorUtils);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x004b, code lost:
    
        if (androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r4, androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApi()) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessageCompanion(int r4) {
        /*
            r3 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r3.Messages_gKt
            androidx.compose.ui.focus.FocusTransactionManager r1 = androidx.compose.ui.focus.FocusTargetNodeKt.ColorUtilsCompanion(r0)
            if (r1 == 0) goto L12
            java.util.Map<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r1 = r1.ColorUtilsCompanion
            java.lang.Object r1 = r1.get(r0)
            androidx.compose.ui.focus.FocusStateImpl r1 = (androidx.compose.ui.focus.FocusStateImpl) r1
            if (r1 != 0) goto L14
        L12:
            androidx.compose.ui.focus.FocusStateImpl r1 = r0.ColorUtils
        L14:
            boolean r0 = r1.ColorUtilsCompanion()
            r1 = 0
            if (r0 == 0) goto L71
            androidx.compose.ui.focus.FocusTargetNode r0 = r3.Messages_gKt
            androidx.compose.ui.focus.FocusTransactionManager r2 = androidx.compose.ui.focus.FocusTargetNodeKt.ColorUtilsCompanion(r0)
            if (r2 == 0) goto L2d
            java.util.Map<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r2 = r2.ColorUtilsCompanion
            java.lang.Object r2 = r2.get(r0)
            androidx.compose.ui.focus.FocusStateImpl r2 = (androidx.compose.ui.focus.FocusStateImpl) r2
            if (r2 != 0) goto L2f
        L2d:
            androidx.compose.ui.focus.FocusStateImpl r2 = r0.ColorUtils
        L2f:
            boolean r0 = r2.IsEnabledMessage()
            if (r0 != 0) goto L71
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.ColorUtilsCompanion()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r4, r0)
            if (r0 != 0) goto L4d
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.INSTANCE
            int r0 = androidx.compose.ui.focus.FocusDirection.Companion.WakelockPlusApi()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.ColorUtilsCompanion(r4, r0)
            if (r0 == 0) goto L71
        L4d:
            r0 = 1
            r3.FlutterError(r1, r0)
            androidx.compose.ui.focus.FocusTargetNode r0 = r3.Messages_gKt
            androidx.compose.ui.focus.FocusTransactionManager r2 = androidx.compose.ui.focus.FocusTargetNodeKt.ColorUtilsCompanion(r0)
            if (r2 == 0) goto L63
            java.util.Map<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.FocusStateImpl> r2 = r2.ColorUtilsCompanion
            java.lang.Object r2 = r2.get(r0)
            androidx.compose.ui.focus.FocusStateImpl r2 = (androidx.compose.ui.focus.FocusStateImpl) r2
            if (r2 != 0) goto L65
        L63:
            androidx.compose.ui.focus.FocusStateImpl r2 = r0.ColorUtils
        L65:
            boolean r0 = r2.IsEnabledMessage()
            if (r0 != 0) goto L6c
            return r1
        L6c:
            boolean r4 = r3.ColorUtilsCompanion(r4)
            return r4
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.IsEnabledMessageCompanion(int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:383:0x009f, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x00a1, code lost:
    
        r6 = r5.ColorUtils(r4);
        r8 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x00a9, code lost:
    
        if (r5.FlutterError != 0) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x00bc, code lost:
    
        if (((r5.ColorUtilsCompanion[r6 >> 3] >> ((r6 & 7) << 3)) & 255) != 254) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x00c4, code lost:
    
        if (r5.IsEnabledMessage <= 8) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x00c6, code lost:
    
        r0 = java.lang.Long.compare(kotlin.ULong.m2050constructorimpl(kotlin.ULong.m2050constructorimpl(r5.FlutterError) * 32) ^ Long.MIN_VALUE, kotlin.ULong.m2050constructorimpl(kotlin.ULong.m2050constructorimpl(r5.IsEnabledMessage) * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x00e5, code lost:
    
        r6 = androidx.collection.ScatterMapKt.FlutterError(r5.IsEnabledMessage);
        r7 = r5.ColorUtilsCompanion;
        r10 = r5.IsEnabledMessageCompanion;
        r11 = r5.IsEnabledMessage;
        r5.IsEnabledMessage(r6);
        r6 = r5.IsEnabledMessageCompanion;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x00f8, code lost:
    
        if (r14 >= r11) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x010a, code lost:
    
        if (((r7[r14 >> 3] >> ((r14 & 7) << 3)) & 255) >= r8) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x010c, code lost:
    
        r15 = r10[r14];
        r17 = kotlin.UByte$$ExternalSyntheticBackport0.m(r15) * (-862048943);
        r17 = r17 ^ (r17 << 16);
        r8 = r5.ColorUtils(r17 >>> 7);
        r9 = r17 & 127;
        r17 = r10;
        r9 = r9;
        r23 = r7;
        r7 = r5.ColorUtilsCompanion;
        r24 = r8 >> 3;
        r25 = (r8 & 7) << 3;
        r7[r24] = (r7[r24] & (~(255 << r25))) | (r9 << r25);
        r0 = r5.IsEnabledMessage;
        r1 = ((r8 - 7) & r0) + (r0 & 7);
        r0 = r1 >> 3;
        r1 = (r1 & 7) << 3;
        r33 = r2;
        r7[r0] = ((~(255 << r1)) & r7[r0]) | (r9 << r1);
        r6[r8] = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0160, code lost:
    
        r33 = r2;
        r23 = r7;
        r17 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0166, code lost:
    
        r14 = r14 + 1;
        r10 = r17;
        r7 = r23;
        r2 = r33;
        r8 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0175, code lost:
    
        r33 = r2;
        r14 = r5.ColorUtils(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x017d, code lost:
    
        r33 = r2;
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0180, code lost:
    
        r5.FlutterError++;
        r0 = r5.FlutterError;
        r2 = r14 >> 3;
        r1 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0199, code lost:
    
        if (((r5.ColorUtilsCompanion[r2] >> r1) & 255) != 128) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x019b, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x019d, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x019f, code lost:
    
        r5.FlutterError = r0 - r3;
        r0 = r5.ColorUtilsCompanion;
        r0[r2] = (r0[r2] & (~(255 << r1))) | (r12 << r1);
        r1 = r5.IsEnabledMessage;
        r2 = ((r14 - 7) & r1) + (r1 & 7);
        r1 = r2 >> 3;
        r2 = (r2 & 7) << 3;
        r0[r1] = ((~(255 << r2)) & r0[r1]) | (r12 << r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x026e, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0270, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:434:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0586  */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r2v15, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v55, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v58 */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v72 */
    @Override // androidx.compose.ui.focus.FocusOwner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean FlutterError(android.view.KeyEvent r36) {
        /*
            Method dump skipped, instruction units count: 1426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.FlutterError(android.view.KeyEvent):boolean");
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void ColorUtilsCompanion() {
        FocusStateImpl focusStateImpl;
        FocusTargetNode focusTargetNode = this.Messages_gKt;
        FocusTransactionManager focusTransactionManagerColorUtilsCompanion = FocusTargetNodeKt.ColorUtilsCompanion(focusTargetNode);
        if (focusTransactionManagerColorUtilsCompanion == null || (focusStateImpl = focusTransactionManagerColorUtilsCompanion.ColorUtilsCompanion.get(focusTargetNode)) == null) {
            focusStateImpl = focusTargetNode.ColorUtils;
        }
        if (focusStateImpl == FocusStateImpl.Inactive) {
            FocusTargetNode focusTargetNode2 = this.Messages_gKt;
            FocusStateImpl focusStateImpl2 = FocusStateImpl.Active;
            Map<FocusTargetNode, FocusStateImpl> map = FocusTargetNodeKt.IsEnabledMessage(focusTargetNode2).ColorUtilsCompanion;
            if (focusStateImpl2 == null) {
                throw new IllegalStateException("requires a non-null focus state".toString());
            }
            map.put(focusTargetNode2, focusStateImpl2);
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public final void ColorUtils(LayoutDirection layoutDirection) {
        this.ColorUtilsCompanion = layoutDirection;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[CustomDestinationResult.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomDestinationResult.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CustomDestinationResult.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusStateImpl.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Modifier getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final FocusTransactionManager getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
