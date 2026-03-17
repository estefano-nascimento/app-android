package androidx.compose.ui.platform;

import android.graphics.Region;
import android.view.View;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.dynatrace.android.agent.Global;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\b\u001a#\u0010\r\u001a\u0004\u0018\u00010\u000b*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0002\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\r\u001a\u0004\u0018\u00010\u000f*\u00020\u000f2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u0010H\u0002¢\u0006\u0004\b\r\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0003*\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\b\u001a\u001b\u0010\r\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0003*\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0004\u0010\u001e\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010 *\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010!\u001a\u0018\u0010#\u001a\u0004\u0018\u00010\u0017*\u00020\"H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\"\u0014\u0010\u0004\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&\"\u001c\u0010'\u001a\u00020\u00038G@GX\u0086\f¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0004\u0010)\"\u001a\u0010\r\u001a\u0004\u0018\u00010\u0017*\u00020\u00068CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0019\"\u0018\u0010\u0015\u001a\u00020\u0003*\u00020\u00068CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/semantics/AccessibilityAction;", "", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/AccessibilityAction;Ljava/lang/Object;)Z", "Landroidx/compose/ui/semantics/SemanticsNode;", "WakelockPlusApiCompanion", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "WakelockPlusApi", "", "Landroidx/compose/ui/platform/ScrollObservationScope;", "", "IsEnabledMessage", "(Ljava/util/List;I)Landroidx/compose/ui/platform/ScrollObservationScope;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "FlutterError", "(Landroidx/compose/ui/semantics/SemanticsOwner;)Ljava/util/Map;", "", "ArtificialStackFrames", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/LayoutNode;)Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsConfiguration;)Z", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/View;", "(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;", "Landroidx/compose/ui/semantics/Role;", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "Z", "()Z", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidComposeViewAccessibilityDelegateCompat_androidKt {
    private static boolean ColorUtils;
    private static final Rect FlutterError = new Rect(0.0f, 0.0f, 10.0f, 10.0f);

    public static final LayoutNode IsEnabledMessage(LayoutNode layoutNode, Function1<? super LayoutNode, Boolean> function1) {
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        while (layoutNode2 != null) {
            if (function1.invoke(layoutNode2).booleanValue()) {
                return layoutNode2;
            }
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
        }
        return null;
    }

    public static final boolean WakelockPlusApiCompanionExternalSyntheticLambda1(SemanticsNode semanticsNode) {
        if (!semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils) {
            Set<SemanticsPropertyKey<?>> setKeySet = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0().FlutterError.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (((SemanticsPropertyKey) it.next()).FlutterError) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean ColorUtilsCompanion(SemanticsNode semanticsNode, SemanticsConfiguration semanticsConfiguration) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        for (Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry : semanticsConfiguration) {
            if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                semanticsNode.FlutterError(semanticsConfigurationFlutterError);
            } else {
                semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (!semanticsConfigurationFlutterError.FlutterError.containsKey(entry.getKey())) {
                return true;
            }
        }
        return false;
    }

    public static final String Messages_gKt(SemanticsNode semanticsNode) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ColorUtils);
        if (list != null) {
            return (String) CollectionsKt.firstOrNull(list);
        }
        return null;
    }

    public static final String ArtificialStackFrames(SemanticsNode semanticsNode) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ICustomTabsService_Parcel);
        if (list != null) {
            return ListUtilsKt.IsEnabledMessageCompanion(list, Global.NEWLINE, null, null, 0, null, null, 62);
        }
        return null;
    }

    public static final boolean ColorUtilsCompanion(AccessibilityAction<?> accessibilityAction, Object obj) {
        if (accessibilityAction == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
        if (!Intrinsics.areEqual(accessibilityAction.getIsEnabledMessageCompanion(), accessibilityAction2.getIsEnabledMessageCompanion())) {
            return false;
        }
        if (accessibilityAction.ColorUtils() != null || accessibilityAction2.ColorUtils() == null) {
            return accessibilityAction.ColorUtils() == null || accessibilityAction2.ColorUtils() != null;
        }
        return false;
    }

    public static final Map<Integer, SemanticsNodeWithAdjustedBounds> FlutterError(SemanticsOwner semanticsOwner) {
        SemanticsNode semanticsNodeIsEnabledMessage = semanticsOwner.IsEnabledMessage();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (semanticsNodeIsEnabledMessage.getWakelockPlusApiCompanion().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage && semanticsNodeIsEnabledMessage.getWakelockPlusApiCompanion().IEngagementSignalsCallback != null) {
            Rect rectColorUtils = semanticsNodeIsEnabledMessage.ColorUtils();
            FlutterError(new Region(MathKt.roundToInt(rectColorUtils.getColorUtils()), MathKt.roundToInt(rectColorUtils.getFlutterError()), MathKt.roundToInt(rectColorUtils.getIsEnabledMessageCompanion()), MathKt.roundToInt(rectColorUtils.getIsEnabledMessage())), semanticsNodeIsEnabledMessage, linkedHashMap, semanticsNodeIsEnabledMessage, new Region());
        }
        return linkedHashMap;
    }

    private static final void FlutterError(Region region, SemanticsNode semanticsNode, Map<Integer, SemanticsNodeWithAdjustedBounds> map, SemanticsNode semanticsNode2, Region region2) {
        Modifier.Node node;
        LayoutNode layoutNode;
        boolean z = !semanticsNode2.getWakelockPlusApiCompanion().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage || semanticsNode2.getWakelockPlusApiCompanion().IEngagementSignalsCallback == null;
        if (!region.isEmpty() || semanticsNode2.getColorUtils() == semanticsNode.getColorUtils()) {
            if (!z || semanticsNode2.FlutterError) {
                if (semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    DelegatableNode delegatableNodeColorUtils = SemanticsNodeKt.ColorUtils(semanticsNode2.WakelockPlusApiCompanion);
                    if (delegatableNodeColorUtils == null) {
                        delegatableNodeColorUtils = semanticsNode2.ToggleMessageCompanion;
                    }
                    node = delegatableNodeColorUtils;
                } else {
                    node = semanticsNode2.ToggleMessageCompanion;
                }
                Rect rectColorUtils = SemanticsModifierNodeKt.ColorUtils(node.getWakelockPlusApiCompanion(), SemanticsModifierNodeKt.FlutterError(semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0));
                int iRoundToInt = MathKt.roundToInt(rectColorUtils.getColorUtils());
                int iRoundToInt2 = MathKt.roundToInt(rectColorUtils.getFlutterError());
                int iRoundToInt3 = MathKt.roundToInt(rectColorUtils.getIsEnabledMessageCompanion());
                int iRoundToInt4 = MathKt.roundToInt(rectColorUtils.getIsEnabledMessage());
                region2.set(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
                int colorUtils = semanticsNode2.getColorUtils() == semanticsNode.getColorUtils() ? -1 : semanticsNode2.getColorUtils();
                if (region2.op(region, Region.Op.INTERSECT)) {
                    map.put(Integer.valueOf(colorUtils), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                    List<SemanticsNode> listIsEnabledMessage = semanticsNode2.IsEnabledMessage(false, true);
                    for (int size = listIsEnabledMessage.size() - 1; size >= 0; size--) {
                        FlutterError(region, semanticsNode, map, listIsEnabledMessage.get(size), region2);
                    }
                    if (WakelockPlusApiCompanionExternalSyntheticLambda1(semanticsNode2)) {
                        region.op(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4, Region.Op.DIFFERENCE);
                        return;
                    }
                    return;
                }
                if (semanticsNode2.FlutterError) {
                    SemanticsNode semanticsNodeWakelockPlusApi = semanticsNode2.WakelockPlusApi();
                    Rect rectColorUtils2 = (semanticsNodeWakelockPlusApi == null || (layoutNode = semanticsNodeWakelockPlusApi.WakelockPlusApiCompanion) == null || !layoutNode.WakelockPlusApiCompanion()) ? FlutterError : semanticsNodeWakelockPlusApi.ColorUtils();
                    map.put(Integer.valueOf(colorUtils), new SemanticsNodeWithAdjustedBounds(semanticsNode2, new android.graphics.Rect(MathKt.roundToInt(rectColorUtils2.getColorUtils()), MathKt.roundToInt(rectColorUtils2.getFlutterError()), MathKt.roundToInt(rectColorUtils2.getIsEnabledMessageCompanion()), MathKt.roundToInt(rectColorUtils2.getIsEnabledMessage()))));
                } else if (colorUtils == -1) {
                    map.put(Integer.valueOf(colorUtils), new SemanticsNodeWithAdjustedBounds(semanticsNode2, region2.getBounds()));
                }
            }
        }
    }

    public static final ScrollObservationScope IsEnabledMessage(List<ScrollObservationScope> list, int i) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2).getMessages_gKt() == i) {
                return list.get(i2);
            }
        }
        return null;
    }

    public static final String IsEnabledMessageCompanion(int i) {
        Role.Companion companion = Role.INSTANCE;
        if (Role.IsEnabledMessage(i, Role.Companion.IsEnabledMessageCompanion())) {
            return "android.widget.Button";
        }
        Role.Companion companion2 = Role.INSTANCE;
        if (Role.IsEnabledMessage(i, Role.Companion.IsEnabledMessage())) {
            return "android.widget.CheckBox";
        }
        Role.Companion companion3 = Role.INSTANCE;
        if (Role.IsEnabledMessage(i, Role.Companion.FlutterError())) {
            return "android.widget.RadioButton";
        }
        Role.Companion companion4 = Role.INSTANCE;
        if (Role.IsEnabledMessage(i, Role.Companion.ColorUtilsCompanion())) {
            return "android.widget.ImageView";
        }
        Role.Companion companion5 = Role.INSTANCE;
        if (Role.IsEnabledMessage(i, Role.Companion.ColorUtils())) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static final View IsEnabledMessage(AndroidViewsHandler androidViewsHandler, int i) {
        Object next;
        Iterator<T> it = androidViewsHandler.ColorUtilsCompanion().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LayoutNode) ((Map.Entry) next).getKey()).ICustomTabsService_Parcel == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        return entry != null ? (AndroidViewHolder) entry.getValue() : null;
    }

    public static final boolean IsEnabledMessage(LayoutNode layoutNode, LayoutNode layoutNode2) {
        LayoutNode layoutNode3 = layoutNode2.ToggleMessageCompanion;
        while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
            layoutNode3 = layoutNode3.ToggleMessageCompanion;
        }
        if (layoutNode3 == null) {
            return false;
        }
        return Intrinsics.areEqual(layoutNode3, layoutNode) || IsEnabledMessage(layoutNode, layoutNode3);
    }

    public static final boolean WakelockPlusApi(SemanticsNode semanticsNode) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        boolean zContainsKey = wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsActions.ICustomTabsCallback_Parcel());
        Boolean bool = Boolean.TRUE;
        if (zContainsKey) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            if (!Intrinsics.areEqual(SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda02, SemanticsProperties.ToggleMessage()), bool)) {
                return true;
            }
        }
        LayoutNode layoutNodeIsEnabledMessage = IsEnabledMessage(semanticsNode.getWakelockPlusApiCompanion(), new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1
            /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean invoke(androidx.compose.ui.node.LayoutNode r3) {
                /*
                    r2 = this;
                    androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.WakelockPlusApiCompanioncodec2()
                    if (r3 == 0) goto L19
                    boolean r0 = r3.ColorUtils
                    r1 = 1
                    if (r0 != r1) goto L19
                    androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                    androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsActions.ICustomTabsCallback_Parcel()
                    java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r3.FlutterError
                    boolean r3 = r3.containsKey(r0)
                    if (r3 != 0) goto L1a
                L19:
                    r1 = 0
                L1a:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.invoke(androidx.compose.ui.node.LayoutNode):java.lang.Boolean");
            }
        });
        if (layoutNodeIsEnabledMessage != null) {
            SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2 = layoutNodeIsEnabledMessage.WakelockPlusApiCompanioncodec2();
            if (semanticsConfigurationWakelockPlusApiCompanioncodec2 == null) {
                return true;
            }
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            if (!Intrinsics.areEqual(SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationWakelockPlusApiCompanioncodec2, SemanticsProperties.ToggleMessage()), bool)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean WakelockPlusApiCompanion(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        return SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError, SemanticsProperties.FlutterError()) == null;
    }

    public static final boolean WakelockPlusApiCompanioncodec2(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        if (semanticsNode.Messages_gKt && semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            semanticsNode.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = semanticsNode.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        return semanticsConfigurationFlutterError.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0029 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean WakelockPlusApiCompanionExternalSyntheticLambda0(androidx.compose.ui.semantics.SemanticsNode r3) {
        /*
            androidx.compose.ui.node.NodeCoordinator r0 = r3.ColorUtilsCompanion()
            if (r0 == 0) goto L17
        L6:
            androidx.compose.ui.node.OwnedLayer r1 = r0.Messages_gKt
            if (r1 == 0) goto L12
            float r1 = r0.WakelockPlusApiCompanion
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L12
            goto L2b
        L12:
            androidx.compose.ui.node.NodeCoordinator r0 = r0.WakelockPlusApiCodec
            if (r0 == 0) goto L17
            goto L6
        L17:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getWakelockPlusApiCompanionExternalSyntheticLambda0()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsProperties.WakelockPlusApiCompanioncodec2()
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r3.FlutterError
            boolean r3 = r3.containsKey(r0)
            if (r3 != 0) goto L2b
            r3 = 1
            goto L2c
        L2b:
            r3 = 0
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanionExternalSyntheticLambda0(androidx.compose.ui.semantics.SemanticsNode):boolean");
    }

    public static final boolean ColorUtilsCompanion() {
        return ColorUtils;
    }
}
