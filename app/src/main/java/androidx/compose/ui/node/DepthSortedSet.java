package androidx.compose.ui.node;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0010j\b\u0012\u0004\u0012\u00020\u0006`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R'\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\b\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b"}, d2 = {"Landroidx/compose/ui/node/DepthSortedSet;", "", "", "p0", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "", "FlutterError", "(Landroidx/compose/ui/node/LayoutNode;)V", "IsEnabledMessage", "(Landroidx/compose/ui/node/LayoutNode;)Z", "ColorUtilsCompanion", "", "toString", "()Ljava/lang/String;", "Ljava/util/Comparator;", "Lkotlin/ColorUtilsCompanion;", "Ljava/util/Comparator;", "ColorUtils", "Z", "", "", "Lkotlin/Lazy;", "()Ljava/util/Map;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/node/TreeSet;", "Landroidx/compose/ui/node/TreeSet;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DepthSortedSet {
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Comparator<LayoutNode> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Map<LayoutNode, Integer>>() { // from class: androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Map<LayoutNode, Integer> invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final TreeSet<LayoutNode> FlutterError;

    public DepthSortedSet(boolean z) {
        this.ColorUtils = z;
        Comparator<LayoutNode> comparator = new Comparator<LayoutNode>() { // from class: androidx.compose.ui.node.DepthSortedSet$DepthComparator$1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(LayoutNode layoutNode, LayoutNode layoutNode2) {
                LayoutNode layoutNode3 = layoutNode;
                LayoutNode layoutNode4 = layoutNode2;
                int iCompare = Intrinsics.compare(layoutNode3.ArtificialStackFrames, layoutNode4.ArtificialStackFrames);
                return iCompare != 0 ? iCompare : Intrinsics.compare(layoutNode3.hashCode(), layoutNode4.hashCode());
            }
        };
        this.IsEnabledMessage = comparator;
        this.FlutterError = new TreeSet<>(comparator);
    }

    private final Map<LayoutNode, Integer> FlutterError() {
        return (Map) this.IsEnabledMessageCompanion.getValue();
    }

    public final boolean IsEnabledMessage(LayoutNode p0) {
        boolean zContains = this.FlutterError.contains(p0);
        if (!this.ColorUtils || zContains == FlutterError().containsKey(p0)) {
            return zContains;
        }
        throw new IllegalStateException("inconsistency in TreeSet".toString());
    }

    public final String toString() {
        return this.FlutterError.toString();
    }

    public final void FlutterError(LayoutNode p0) {
        if (p0.IEngagementSignalsCallback != null) {
            if (this.ColorUtils) {
                Integer num = FlutterError().get(p0);
                if (num == null) {
                    FlutterError().put(p0, Integer.valueOf(p0.ArtificialStackFrames));
                } else {
                    if (num.intValue() != p0.ArtificialStackFrames) {
                        throw new IllegalStateException("invalid node depth".toString());
                    }
                }
            }
            this.FlutterError.add(p0);
            return;
        }
        throw new IllegalStateException("DepthSortedSet.add called on an unattached node".toString());
    }

    public final boolean ColorUtilsCompanion(LayoutNode p0) {
        if (p0.IEngagementSignalsCallback == null) {
            throw new IllegalStateException("DepthSortedSet.remove called on an unattached node".toString());
        }
        boolean zRemove = this.FlutterError.remove(p0);
        if (this.ColorUtils) {
            if (!Intrinsics.areEqual(FlutterError().remove(p0), zRemove ? Integer.valueOf(p0.ArtificialStackFrames) : null)) {
                throw new IllegalStateException("invalid node depth".toString());
            }
        }
        return zRemove;
    }
}
