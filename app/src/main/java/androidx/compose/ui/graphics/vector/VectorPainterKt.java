package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.vector.VectorConfig;
import androidx.compose.ui.graphics.vector.VectorProperty;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000\u001a*\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010$\u001a\u0096\u0001\u0010\"\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2@\u0010)\u001a<\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030*¢\u0006\u0002\b,¢\u0006\u0002\b-H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a \u0001\u0010\"\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u0002012@\u0010)\u001a<\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030*¢\u0006\u0002\b,¢\u0006\u0002\b-H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aD\u00104\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u00012\b\u00106\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u00100\u001a\u000201H\u0000ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a\u0014\u00109\u001a\u00020\u0019*\u00020\u00192\u0006\u0010:\u001a\u00020\u0005H\u0000\u001a&\u0010;\u001a\u00020\u0003*\u00020<2\u0017\u0010=\u001a\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00030>¢\u0006\u0002\b?H\u0082\b\u001a&\u0010@\u001a\u00020\u001b*\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010B\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, d2 = {"RootGroupName", "", "RenderVectorGroup", "", "group", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "configs", "", "Landroidx/compose/ui/graphics/vector/VectorConfig;", "(Landroidx/compose/ui/graphics/vector/VectorGroup;Ljava/util/Map;Landroidx/compose/runtime/Composer;II)V", "createColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "tintColor", "Landroidx/compose/ui/graphics/Color;", "tintBlendMode", "Landroidx/compose/ui/graphics/BlendMode;", "createColorFilter-xETnrds", "(JI)Landroidx/compose/ui/graphics/ColorFilter;", "createVectorPainterFromImageVector", "Landroidx/compose/ui/graphics/vector/VectorPainter;", "density", "Landroidx/compose/ui/unit/Density;", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "root", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "obtainViewportSize", "Landroidx/compose/ui/geometry/Size;", "defaultSize", "viewportWidth", "", "viewportHeight", "obtainViewportSize-Pq9zytI", "(JFF)J", "rememberVectorPainter", "image", "(Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/VectorPainter;", "defaultWidth", "Landroidx/compose/ui/unit/Dp;", "defaultHeight", "name", "content", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/graphics/vector/VectorComposable;", "rememberVectorPainter-mlNsNFs", "(FFFFLjava/lang/String;JILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/vector/VectorPainter;", "autoMirror", "", "rememberVectorPainter-vIP8VLU", "(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/vector/VectorPainter;", "configureVectorPainter", "viewportSize", "intrinsicColorFilter", "configureVectorPainter-T4PVSW8", "(Landroidx/compose/ui/graphics/vector/VectorPainter;JJLjava/lang/String;Landroidx/compose/ui/graphics/ColorFilter;Z)Landroidx/compose/ui/graphics/vector/VectorPainter;", "createGroupComponent", "currentGroup", "mirror", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "obtainSizePx", "obtainSizePx-VpY3zN4", "(Landroidx/compose/ui/unit/Density;FF)J", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorPainterKt {
    public static final VectorPainter FlutterError(ImageVector imageVector, Composer composer) {
        ColorFilter colorFilterIsEnabledMessageCompanion;
        composer.IsEnabledMessage(1413834416);
        Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        int isEnabledMessageCompanion = imageVector.getIsEnabledMessageCompanion();
        composer.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(Integer.valueOf(isEnabledMessageCompanion));
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(density);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            GroupComponent groupComponent = new GroupComponent();
            ColorUtilsCompanion(groupComponent, imageVector.getMessages_gKt());
            Unit unit = Unit.INSTANCE;
            long jColorUtils = SizeKt.ColorUtils(density.IsEnabledMessageCompanion(imageVector.getColorUtilsCompanion()), density.IsEnabledMessageCompanion(imageVector.getColorUtils()));
            float wakelockPlusApiCompanion = imageVector.getWakelockPlusApiCompanion();
            float toggleMessageCompanion = imageVector.getToggleMessageCompanion();
            if (Float.isNaN(wakelockPlusApiCompanion)) {
                wakelockPlusApiCompanion = Size.IsEnabledMessage(jColorUtils);
            }
            if (Float.isNaN(toggleMessageCompanion)) {
                toggleMessageCompanion = Size.FlutterError(jColorUtils);
            }
            long jColorUtils2 = SizeKt.ColorUtils(wakelockPlusApiCompanion, toggleMessageCompanion);
            VectorPainter vectorPainter = new VectorPainter(groupComponent);
            String isEnabledMessage = imageVector.getIsEnabledMessage();
            long wakelockPlusApi = imageVector.getWakelockPlusApi();
            int toggleMessage = imageVector.getToggleMessage();
            Color.Companion companion = Color.INSTANCE;
            if (wakelockPlusApi != Color.Companion.FlutterError()) {
                ColorFilter.Companion companion2 = ColorFilter.INSTANCE;
                colorFilterIsEnabledMessageCompanion = ColorFilter.Companion.IsEnabledMessageCompanion(wakelockPlusApi, toggleMessage);
            } else {
                colorFilterIsEnabledMessageCompanion = null;
            }
            boolean flutterError = imageVector.getFlutterError();
            vectorPainter.IsEnabledMessage(jColorUtils);
            vectorPainter.ColorUtilsCompanion(flutterError);
            vectorPainter.Messages_gKt.ColorUtils(colorFilterIsEnabledMessageCompanion);
            vectorPainter.Messages_gKt.FlutterError(jColorUtils2);
            vectorPainter.Messages_gKt.WakelockPlusApi = isEnabledMessage;
            composer.FlutterError(vectorPainter);
            objICustomTabsCallback_Parcel = vectorPainter;
        }
        composer.Messages_gKt();
        VectorPainter vectorPainter2 = (VectorPainter) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return vectorPainter2;
    }

    private static GroupComponent ColorUtilsCompanion(GroupComponent groupComponent, VectorGroup vectorGroup) {
        int size = vectorGroup.ColorUtils.size();
        for (int i = 0; i < size; i++) {
            VectorNode vectorNode = vectorGroup.ColorUtils.get(i);
            if (vectorNode instanceof VectorPath) {
                PathComponent pathComponent = new PathComponent();
                VectorPath vectorPath = (VectorPath) vectorNode;
                pathComponent.WakelockPlusApiCompanion = vectorPath.ColorUtils();
                pathComponent.ColorUtilsCompanion = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
                pathComponent.ColorUtilsCompanion(vectorPath.getColorUtilsCompanion());
                pathComponent.WakelockPlusApi = vectorPath.getFlutterError();
                Function1<VNode, Unit> function1ColorUtilsCompanion2 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion2 != null) {
                    function1ColorUtilsCompanion2.invoke(pathComponent);
                }
                pathComponent.IsEnabledMessage = vectorPath.getIsEnabledMessage();
                Function1<VNode, Unit> function1ColorUtilsCompanion3 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion3 != null) {
                    function1ColorUtilsCompanion3.invoke(pathComponent);
                }
                pathComponent.IsEnabledMessageCompanion = vectorPath.getColorUtils();
                Function1<VNode, Unit> function1ColorUtilsCompanion4 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion4 != null) {
                    function1ColorUtilsCompanion4.invoke(pathComponent);
                }
                pathComponent.WakelockPlusApiCompanioncodec2 = vectorPath.getWakelockPlusApi();
                Function1<VNode, Unit> function1ColorUtilsCompanion5 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion5 != null) {
                    function1ColorUtilsCompanion5.invoke(pathComponent);
                }
                pathComponent.WakelockPlusApiCompanionExternalSyntheticLambda0 = vectorPath.getToggleMessage();
                Function1<VNode, Unit> function1ColorUtilsCompanion6 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion6 != null) {
                    function1ColorUtilsCompanion6.invoke(pathComponent);
                }
                pathComponent.ICustomTabsCallback = vectorPath.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion7 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion7 != null) {
                    function1ColorUtilsCompanion7.invoke(pathComponent);
                }
                pathComponent.ArtificialStackFrames = vectorPath.getToggleMessageCompanion();
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion8 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion8 != null) {
                    function1ColorUtilsCompanion8.invoke(pathComponent);
                }
                pathComponent.WakelockPlusApiCodec = vectorPath.getMessages_gKt();
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion9 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion9 != null) {
                    function1ColorUtilsCompanion9.invoke(pathComponent);
                }
                pathComponent._BOUNDARY = vectorPath.getWakelockPlusApiCompanion();
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion10 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion10 != null) {
                    function1ColorUtilsCompanion10.invoke(pathComponent);
                }
                pathComponent.ICustomTabsCallback_Parcel = vectorPath.getArtificialStackFrames();
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion11 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion11 != null) {
                    function1ColorUtilsCompanion11.invoke(pathComponent);
                }
                pathComponent.ICustomTabsCallbackDefault = vectorPath.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion12 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion12 != null) {
                    function1ColorUtilsCompanion12.invoke(pathComponent);
                }
                pathComponent._CREATION = vectorPath.getWakelockPlusApiCodec();
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion13 = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion13 != null) {
                    function1ColorUtilsCompanion13.invoke(pathComponent);
                }
                groupComponent.ColorUtilsCompanion(i, pathComponent);
            } else if (vectorNode instanceof VectorGroup) {
                GroupComponent groupComponent2 = new GroupComponent();
                VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                groupComponent2.WakelockPlusApi = vectorGroup2.getFlutterError();
                Function1<VNode, Unit> function1ColorUtilsCompanion14 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion14 != null) {
                    function1ColorUtilsCompanion14.invoke(groupComponent2);
                }
                groupComponent2.WakelockPlusApiCompanioncodec2 = vectorGroup2.getToggleMessageCompanion();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion15 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion15 != null) {
                    function1ColorUtilsCompanion15.invoke(groupComponent2);
                }
                groupComponent2.WakelockPlusApiCodec = vectorGroup2.getToggleMessage();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion16 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion16 != null) {
                    function1ColorUtilsCompanion16.invoke(groupComponent2);
                }
                groupComponent2.WakelockPlusApiCompanionExternalSyntheticLambda0 = vectorGroup2.getMessages_gKt();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion17 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion17 != null) {
                    function1ColorUtilsCompanion17.invoke(groupComponent2);
                }
                groupComponent2.CoroutineDebuggingKt = vectorGroup2.getWakelockPlusApi();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion18 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion18 != null) {
                    function1ColorUtilsCompanion18.invoke(groupComponent2);
                }
                groupComponent2.ICustomTabsCallback = vectorGroup2.getWakelockPlusApiCompanion();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion19 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion19 != null) {
                    function1ColorUtilsCompanion19.invoke(groupComponent2);
                }
                groupComponent2.WakelockPlusApiCompanion = vectorGroup2.getIsEnabledMessageCompanion();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion20 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion20 != null) {
                    function1ColorUtilsCompanion20.invoke(groupComponent2);
                }
                groupComponent2.WakelockPlusApiCompanionExternalSyntheticLambda1 = vectorGroup2.getIsEnabledMessage();
                groupComponent2.Messages_gKt = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion21 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion21 != null) {
                    function1ColorUtilsCompanion21.invoke(groupComponent2);
                }
                groupComponent2.IsEnabledMessageCompanion = vectorGroup2.IsEnabledMessage();
                groupComponent2.ToggleMessageCompanion = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion22 = groupComponent2.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion22 != null) {
                    function1ColorUtilsCompanion22.invoke(groupComponent2);
                }
                ColorUtilsCompanion(groupComponent2, vectorGroup2);
                groupComponent.ColorUtilsCompanion(i, groupComponent2);
            }
        }
        return groupComponent;
    }

    public static final void ColorUtilsCompanion(final VectorGroup vectorGroup, Map<String, ? extends VectorConfig> map, Composer composer, final int i, final int i2) {
        int i3;
        final Map<String, ? extends VectorConfig> map2;
        final Map<String, ? extends VectorConfig> map3;
        Composer composerFlutterError = composer.FlutterError(-446179233);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(vectorGroup) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 16;
        }
        if (i4 != 2 || (i3 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Map<String, ? extends VectorConfig> mapEmptyMap = i4 != 0 ? MapsKt.emptyMap() : map;
            for (final VectorNode vectorNode : vectorGroup) {
                if (vectorNode instanceof VectorPath) {
                    composerFlutterError.IsEnabledMessage(-326282007);
                    VectorPath vectorPath = (VectorPath) vectorNode;
                    VectorConfig vectorConfig = mapEmptyMap.get(vectorPath.getFlutterError());
                    if (vectorConfig == null) {
                        vectorConfig = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1
                            @Override // androidx.compose.ui.graphics.vector.VectorConfig
                            public final /* synthetic */ Object IsEnabledMessageCompanion(Object obj) {
                                return VectorConfig.CC.FlutterError(obj);
                            }
                        };
                    }
                    VectorConfig vectorConfig2 = vectorConfig;
                    VectorProperty.PathData pathData = VectorProperty.PathData.INSTANCE;
                    List list = (List) vectorConfig2.IsEnabledMessageCompanion(vectorPath.ColorUtils());
                    int colorUtilsCompanion = vectorPath.getColorUtilsCompanion();
                    String flutterError = vectorPath.getFlutterError();
                    VectorProperty.Fill fill = VectorProperty.Fill.INSTANCE;
                    Brush brush = (Brush) vectorConfig2.IsEnabledMessageCompanion(vectorPath.getIsEnabledMessage());
                    VectorProperty.FillAlpha fillAlpha = VectorProperty.FillAlpha.INSTANCE;
                    float fFloatValue = ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getColorUtils()))).floatValue();
                    VectorProperty.Stroke stroke = VectorProperty.Stroke.INSTANCE;
                    Brush brush2 = (Brush) vectorConfig2.IsEnabledMessageCompanion(vectorPath.getWakelockPlusApi());
                    VectorProperty.StrokeAlpha strokeAlpha = VectorProperty.StrokeAlpha.INSTANCE;
                    float fFloatValue2 = ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getToggleMessage()))).floatValue();
                    VectorProperty.StrokeLineWidth strokeLineWidth = VectorProperty.StrokeLineWidth.INSTANCE;
                    float fFloatValue3 = ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getWakelockPlusApiCompanionExternalSyntheticLambda1()))).floatValue();
                    int toggleMessageCompanion = vectorPath.getToggleMessageCompanion();
                    int messages_gKt = vectorPath.getMessages_gKt();
                    float wakelockPlusApiCompanion = vectorPath.getWakelockPlusApiCompanion();
                    VectorProperty.TrimPathStart trimPathStart = VectorProperty.TrimPathStart.INSTANCE;
                    Map<String, ? extends VectorConfig> map4 = mapEmptyMap;
                    float fFloatValue4 = ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getArtificialStackFrames()))).floatValue();
                    map3 = map4;
                    VectorProperty.TrimPathEnd trimPathEnd = VectorProperty.TrimPathEnd.INSTANCE;
                    float fFloatValue5 = ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getWakelockPlusApiCompanionExternalSyntheticLambda0()))).floatValue();
                    VectorProperty.TrimPathOffset trimPathOffset = VectorProperty.TrimPathOffset.INSTANCE;
                    VectorComposeKt.FlutterError(list, colorUtilsCompanion, flutterError, brush, fFloatValue, brush2, fFloatValue2, fFloatValue3, toggleMessageCompanion, messages_gKt, wakelockPlusApiCompanion, fFloatValue4, fFloatValue5, ((Number) vectorConfig2.IsEnabledMessageCompanion(Float.valueOf(vectorPath.getWakelockPlusApiCodec()))).floatValue(), composerFlutterError, 8, 0, 0);
                    composerFlutterError.Messages_gKt();
                } else {
                    map3 = mapEmptyMap;
                    if (vectorNode instanceof VectorGroup) {
                        composerFlutterError.IsEnabledMessage(-326280149);
                        VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                        VectorConfig vectorConfig3 = map3.get(vectorGroup2.getFlutterError());
                        if (vectorConfig3 == null) {
                            vectorConfig3 = new VectorConfig() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2
                                @Override // androidx.compose.ui.graphics.vector.VectorConfig
                                public final /* synthetic */ Object IsEnabledMessageCompanion(Object obj) {
                                    return VectorConfig.CC.FlutterError(obj);
                                }
                            };
                        }
                        String flutterError2 = vectorGroup2.getFlutterError();
                        VectorProperty.Rotation rotation = VectorProperty.Rotation.INSTANCE;
                        float fFloatValue6 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getToggleMessageCompanion()))).floatValue();
                        VectorProperty.ScaleX scaleX = VectorProperty.ScaleX.INSTANCE;
                        float fFloatValue7 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getToggleMessage()))).floatValue();
                        VectorProperty.ScaleY scaleY = VectorProperty.ScaleY.INSTANCE;
                        float fFloatValue8 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getMessages_gKt()))).floatValue();
                        VectorProperty.TranslateX translateX = VectorProperty.TranslateX.INSTANCE;
                        float fFloatValue9 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getWakelockPlusApi()))).floatValue();
                        VectorProperty.TranslateY translateY = VectorProperty.TranslateY.INSTANCE;
                        float fFloatValue10 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getWakelockPlusApiCompanion()))).floatValue();
                        VectorProperty.PivotX pivotX = VectorProperty.PivotX.INSTANCE;
                        float fFloatValue11 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getIsEnabledMessageCompanion()))).floatValue();
                        VectorProperty.PivotY pivotY = VectorProperty.PivotY.INSTANCE;
                        float fFloatValue12 = ((Number) vectorConfig3.IsEnabledMessageCompanion(Float.valueOf(vectorGroup2.getIsEnabledMessage()))).floatValue();
                        VectorProperty.PathData pathData2 = VectorProperty.PathData.INSTANCE;
                        VectorComposeKt.ColorUtils(flutterError2, fFloatValue6, fFloatValue11, fFloatValue12, fFloatValue7, fFloatValue8, fFloatValue9, fFloatValue10, (List) vectorConfig3.IsEnabledMessageCompanion(vectorGroup2.IsEnabledMessage()), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1450046638, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                ColorUtils(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtils(Composer composer2, int i5) {
                                if ((i5 & 11) == 2 && composer2.ICustomTabsServiceDefault()) {
                                    composer2.ICustomTabsCallbackStub();
                                } else {
                                    VectorPainterKt.ColorUtilsCompanion((VectorGroup) vectorNode, map3, composer2, 64, 0);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }), composerFlutterError, 939524096, 0);
                        composerFlutterError.Messages_gKt();
                    } else {
                        composerFlutterError.IsEnabledMessage(-326278679);
                        composerFlutterError.Messages_gKt();
                    }
                }
                mapEmptyMap = map3;
            }
            map2 = mapEmptyMap;
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            map2 = map;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    VectorPainterKt.ColorUtilsCompanion(vectorGroup, map2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
