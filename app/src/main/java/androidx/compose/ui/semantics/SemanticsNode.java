package androidx.compose.ui.semantics;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0014\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00102\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0014\u0010\u0017J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u001dJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u001eJ!\u0010\u0019\u001a\u00020\r*\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001fR\u0011\u0010\u0019\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010\u001b\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\"R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010!\u001a\u00020%8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0016\u0010\u000e\u001a\u00020\u00048\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010&\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001b\u0010,\u001a\u0004\b\u000e\u0010-R\u0014\u0010*\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u001a\u00100\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u00101R\u0013\u0010#\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b#\u00102R\u0014\u00105\u001a\u0002038Gø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u00104R\u001a\u00108\u001a\u00020\b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b.\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "", "Landroidx/compose/ui/Modifier$Node;", "p0", "", "p1", "Landroidx/compose/ui/node/LayoutNode;", "p2", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "p3", "<init>", "(Landroidx/compose/ui/Modifier$Node;ZLandroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/semantics/SemanticsConfiguration;)V", "", "", "FlutterError", "(Ljava/util/List;)V", "Landroidx/compose/ui/semantics/Role;", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/node/NodeCoordinator;", "()Landroidx/compose/ui/node/NodeCoordinator;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Ljava/util/List;", "IsEnabledMessage", "(ZZ)Ljava/util/List;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)V", "(Z)Ljava/util/List;", "(Landroidx/compose/ui/node/LayoutNode;Ljava/util/List;)V", "Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "()Landroidx/compose/ui/geometry/Rect;", "WakelockPlusApi", "Landroidx/compose/ui/semantics/SemanticsNode;", "", "ToggleMessage", "I", "()I", "Z", "Messages_gKt", "()Z", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/Modifier$Node;", "ToggleMessageCompanion", "()Landroidx/compose/ui/Modifier$Node;", "()Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/geometry/Offset;", "()J", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final boolean Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final SemanticsConfiguration WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final LayoutNode WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final Modifier.Node ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SemanticsNode ColorUtilsCompanion;

    public SemanticsNode(Modifier.Node node, boolean z, LayoutNode layoutNode, SemanticsConfiguration semanticsConfiguration) {
        this.ToggleMessageCompanion = node;
        this.Messages_gKt = z;
        this.WakelockPlusApiCompanion = layoutNode;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = semanticsConfiguration;
        this.ColorUtils = layoutNode.ICustomTabsService_Parcel;
    }

    public final Rect ColorUtils() {
        Rect rectColorUtils;
        NodeCoordinator nodeCoordinatorColorUtilsCompanion = ColorUtilsCompanion();
        if (nodeCoordinatorColorUtilsCompanion != null) {
            if (!nodeCoordinatorColorUtilsCompanion.ICustomTabsCallbackDefault().getToggleMessage()) {
                nodeCoordinatorColorUtilsCompanion = null;
            }
            if (nodeCoordinatorColorUtilsCompanion != null && (rectColorUtils = LayoutCoordinatesKt.ColorUtils(nodeCoordinatorColorUtilsCompanion)) != null) {
                return rectColorUtils;
            }
        }
        Rect.Companion companion = Rect.INSTANCE;
        return Rect.Companion.ColorUtilsCompanion();
    }

    public final long ToggleMessage() {
        NodeCoordinator nodeCoordinatorColorUtilsCompanion = ColorUtilsCompanion();
        if (nodeCoordinatorColorUtilsCompanion != null) {
            if (!nodeCoordinatorColorUtilsCompanion.ICustomTabsCallbackDefault().getToggleMessage()) {
                nodeCoordinatorColorUtilsCompanion = null;
            }
            if (nodeCoordinatorColorUtilsCompanion != null) {
                return LayoutCoordinatesKt.ColorUtilsCompanion(nodeCoordinatorColorUtilsCompanion);
            }
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    public final Rect IsEnabledMessageCompanion() {
        Rect rectFlutterError;
        NodeCoordinator nodeCoordinatorColorUtilsCompanion = ColorUtilsCompanion();
        if (nodeCoordinatorColorUtilsCompanion != null) {
            if (!nodeCoordinatorColorUtilsCompanion.ICustomTabsCallbackDefault().getToggleMessage()) {
                nodeCoordinatorColorUtilsCompanion = null;
            }
            if (nodeCoordinatorColorUtilsCompanion != null && (rectFlutterError = LayoutCoordinatesKt.FlutterError(nodeCoordinatorColorUtilsCompanion)) != null) {
                return rectFlutterError;
            }
        }
        Rect.Companion companion = Rect.INSTANCE;
        return Rect.Companion.ColorUtilsCompanion();
    }

    private List<SemanticsNode> ColorUtilsCompanion(boolean p0) {
        if (this.FlutterError) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, arrayList);
        if (p0) {
            FlutterError(arrayList);
        }
        return arrayList;
    }

    private final void IsEnabledMessageCompanion(LayoutNode layoutNode, List<SemanticsNode> list) {
        MutableVector<LayoutNode> mutableVectorICustomTabsCallbackDefault = layoutNode.ICustomTabsCallbackDefault();
        int i = mutableVectorICustomTabsCallbackDefault.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallbackDefault.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if (layoutNode2.IEngagementSignalsCallback != null) {
                    NodeChain iCustomTabsCallback_Parcel = layoutNode2.getICustomTabsCallback_Parcel();
                    if ((iCustomTabsCallback_Parcel.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0) {
                        list.add(SemanticsNodeKt.ColorUtils(layoutNode2, this.Messages_gKt));
                    } else {
                        IsEnabledMessageCompanion(layoutNode2, list);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final SemanticsNode WakelockPlusApi() {
        SemanticsNode semanticsNode = this.ColorUtilsCompanion;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        LayoutNode layoutNodeIsEnabledMessageCompanion = this.Messages_gKt ? SemanticsNodeKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2 = layoutNode.WakelockPlusApiCompanioncodec2();
                boolean z = false;
                if (semanticsConfigurationWakelockPlusApiCompanioncodec2 != null && semanticsConfigurationWakelockPlusApiCompanioncodec2.ColorUtils) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) : null;
        if (layoutNodeIsEnabledMessageCompanion == null) {
            layoutNodeIsEnabledMessageCompanion = SemanticsNodeKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(LayoutNode layoutNode) {
                    return Boolean.valueOf((layoutNode.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0);
                }
            });
        }
        if (layoutNodeIsEnabledMessageCompanion == null) {
            return null;
        }
        return SemanticsNodeKt.ColorUtils(layoutNodeIsEnabledMessageCompanion, this.Messages_gKt);
    }

    public final NodeCoordinator ColorUtilsCompanion() {
        if (this.FlutterError) {
            SemanticsNode semanticsNodeWakelockPlusApi = WakelockPlusApi();
            if (semanticsNodeWakelockPlusApi != null) {
                return semanticsNodeWakelockPlusApi.ColorUtilsCompanion();
            }
            return null;
        }
        DelegatableNode delegatableNodeColorUtils = SemanticsNodeKt.ColorUtils(this.WakelockPlusApiCompanion);
        if (delegatableNodeColorUtils == null) {
            delegatableNodeColorUtils = this.ToggleMessageCompanion;
        }
        return DelegatableNodeKt.ColorUtils(delegatableNodeColorUtils, NodeKind.IsEnabledMessageCompanion(8));
    }

    private final void FlutterError(List<SemanticsNode> p0) {
        final Role roleIsEnabledMessageCompanion = SemanticsNodeKt.IsEnabledMessageCompanion(this);
        if (roleIsEnabledMessageCompanion != null && this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils && (!p0.isEmpty())) {
            p0.add(ColorUtilsCompanion(roleIsEnabledMessageCompanion, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    ColorUtils(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, roleIsEnabledMessageCompanion.ColorUtilsCompanion);
                }

                {
                    super(1);
                }
            }));
        }
        SemanticsConfiguration semanticsConfiguration = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (semanticsConfiguration.FlutterError.containsKey(SemanticsProperties.ColorUtils) && (!p0.isEmpty()) && this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            SemanticsConfiguration semanticsConfiguration2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfiguration2, SemanticsProperties.ColorUtils);
            final String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
            if (str != null) {
                p0.add(0, ColorUtilsCompanion(null, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessage(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, str);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }));
            }
        }
    }

    private final SemanticsNode ColorUtilsCompanion(Role p0, Function1<? super SemanticsPropertyReceiver, Unit> p1) {
        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        semanticsConfiguration.ColorUtils = false;
        semanticsConfiguration.ColorUtilsCompanion = false;
        p1.invoke(semanticsConfiguration);
        SemanticsNode semanticsNode = new SemanticsNode(new SemanticsNode$fakeSemanticsNode$fakeNode$1(p1), false, new LayoutNode(true, p0 != null ? SemanticsNodeKt.ColorUtils(this) : SemanticsNodeKt.ColorUtilsCompanion(this)), semanticsConfiguration);
        semanticsNode.FlutterError = true;
        semanticsNode.ColorUtilsCompanion = this;
        return semanticsNode;
    }

    private final List<SemanticsNode> IsEnabledMessageCompanion(List<SemanticsNode> p0) {
        List<SemanticsNode> listColorUtilsCompanion = ColorUtilsCompanion(false);
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = listColorUtilsCompanion.get(i);
            if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                p0.add(semanticsNode);
            } else if (!semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion) {
                semanticsNode.IsEnabledMessageCompanion(p0);
            }
        }
        return p0;
    }

    public final List<SemanticsNode> IsEnabledMessage(boolean p0, boolean p1) {
        if (!p0 && this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion) {
            return CollectionsKt.emptyList();
        }
        if (!this.Messages_gKt || !this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            return ColorUtilsCompanion(p1);
        }
        return IsEnabledMessageCompanion(new ArrayList());
    }

    public final void FlutterError(SemanticsConfiguration p0) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion) {
            return;
        }
        List<SemanticsNode> listColorUtilsCompanion = ColorUtilsCompanion(false);
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = listColorUtilsCompanion.get(i);
            if (!semanticsNode.Messages_gKt || !semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                for (Map.Entry<SemanticsPropertyKey<?>, Object> entry : semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.entrySet()) {
                    SemanticsPropertyKey<?> key = entry.getKey();
                    Object value = entry.getValue();
                    Object obj = p0.FlutterError.get(key);
                    Intrinsics.checkNotNull(key, "");
                    Object objInvoke = key.IsEnabledMessageCompanion.invoke(obj, value);
                    if (objInvoke != null) {
                        p0.FlutterError.put(key, objInvoke);
                    }
                }
                semanticsNode.FlutterError(p0);
            }
        }
    }

    public final boolean Messages_gKt() {
        return !this.FlutterError && IsEnabledMessage(false, true).isEmpty() && SemanticsNodeKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2 = layoutNode.WakelockPlusApiCompanioncodec2();
                boolean z = false;
                if (semanticsConfigurationWakelockPlusApiCompanioncodec2 != null && semanticsConfigurationWakelockPlusApiCompanioncodec2.ColorUtils) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) == null;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final SemanticsConfiguration getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final Modifier.Node getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final LayoutNode getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
