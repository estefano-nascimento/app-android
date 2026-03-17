package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "p0", "", "Landroidx/compose/ui/layout/Measurable;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;)Ljava/util/List;", "Landroidx/compose/ui/node/LayoutNode;", "", "IsEnabledMessage", "(Landroidx/compose/ui/node/LayoutNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MeasureScopeWithLayoutNodeKt {
    public static final List<List<Measurable>> ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope) {
        Collection collectionWakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(intrinsicMeasureScope, "");
        LayoutNode iEngagementSignalsCallback = ((MeasureScopeWithLayoutNode) intrinsicMeasureScope).getIEngagementSignalsCallback();
        boolean zIsEnabledMessage = IsEnabledMessage(iEngagementSignalsCallback);
        MutableVector<LayoutNode> mutableVector = iEngagementSignalsCallback.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        ArrayList arrayList = new ArrayList(mutableVectorList.size());
        int size = mutableVectorList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = arrayList;
            LayoutNode layoutNode = (LayoutNode) mutableVectorList.get(i);
            if (zIsEnabledMessage) {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                collectionWakelockPlusApiCompanionExternalSyntheticLambda1 = lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                collectionWakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
            arrayList2.add(collectionWakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        return arrayList;
    }

    private static final boolean IsEnabledMessage(LayoutNode layoutNode) {
        int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        if (layoutNode2 != null) {
            return IsEnabledMessage(layoutNode2);
        }
        throw new IllegalArgumentException("no parent for idle node".toString());
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutNode.LayoutState.values().length];
            try {
                iArr[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.LayoutState.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
