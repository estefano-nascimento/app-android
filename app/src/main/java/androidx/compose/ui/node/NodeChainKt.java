package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/Modifier$Element;", "p0", "p1", "", "FlutterError", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;)I", "Landroidx/compose/ui/node/NodeChainKt$SentinelHead$1;", "ColorUtils", "Landroidx/compose/ui/node/NodeChainKt$SentinelHead$1;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NodeChainKt {
    private static final NodeChainKt$SentinelHead$1 ColorUtils;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.Modifier$Node, androidx.compose.ui.node.NodeChainKt$SentinelHead$1] */
    static {
        ?? r0 = new Modifier.Node() { // from class: androidx.compose.ui.node.NodeChainKt$SentinelHead$1
            public final String toString() {
                return "<Head>";
            }
        };
        r0.IsEnabledMessageCompanion(-1);
        ColorUtils = r0;
    }

    public static final int FlutterError(Modifier.Element element, Modifier.Element element2) {
        if (Intrinsics.areEqual(element, element2)) {
            return 2;
        }
        return (Actual_jvmKt.FlutterError(element, element2) || ((element instanceof ForceUpdateElement) && Actual_jvmKt.FlutterError(((ForceUpdateElement) element).IsEnabledMessageCompanion(), element2))) ? 1 : 0;
    }

    public static final /* synthetic */ MutableVector ColorUtilsCompanion(Modifier modifier, final MutableVector mutableVector) {
        MutableVector mutableVector2 = new MutableVector(new Modifier[RangesKt.coerceAtLeast(mutableVector.ColorUtils, 16)]);
        mutableVector2.FlutterError(modifier);
        Function1<Modifier.Element, Boolean> function1 = null;
        while (mutableVector2.ColorUtils != 0) {
            Modifier modifier2 = (Modifier) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if (modifier2 instanceof CombinedModifier) {
                CombinedModifier combinedModifier = (CombinedModifier) modifier2;
                mutableVector2.FlutterError(combinedModifier.getColorUtilsCompanion());
                mutableVector2.FlutterError(combinedModifier.getIsEnabledMessageCompanion());
            } else if (modifier2 instanceof Modifier.Element) {
                mutableVector.FlutterError(modifier2);
            } else {
                if (function1 == null) {
                    function1 = new Function1<Modifier.Element, Boolean>() { // from class: androidx.compose.ui.node.NodeChainKt$fillVector$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(Modifier.Element element) {
                            mutableVector.FlutterError(element);
                            return Boolean.TRUE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                }
                modifier2.IsEnabledMessageCompanion(function1);
            }
        }
        return mutableVector;
    }

    public static final /* synthetic */ void FlutterError(ModifierNodeElement modifierNodeElement, Modifier.Node node) {
        Intrinsics.checkNotNull(node, "");
        modifierNodeElement.ColorUtilsCompanion(node);
    }
}
