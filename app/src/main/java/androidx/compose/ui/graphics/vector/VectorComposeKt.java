package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a¦\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Group", "", "name", "", "rotation", "", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/graphics/vector/VectorComposable;", "(Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Path", "pathData", "pathFillType", "Landroidx/compose/ui/graphics/PathFillType;", "fill", "Landroidx/compose/ui/graphics/Brush;", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "strokeLineCap", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeLineJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "Path-9cdaXJ4", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFLandroidx/compose/runtime/Composer;III)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorComposeKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(java.lang.String r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r27, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.VectorComposeKt.ColorUtils(java.lang.String, float, float, float, float, float, float, float, java.util.List, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void FlutterError(final List<? extends PathNode> list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, Composer composer, final int i4, final int i5, final int i6) {
        Composer composerFlutterError = composer.FlutterError(-1478270750);
        final int iColorUtils = (i6 & 2) != 0 ? VectorKt.ColorUtils() : i;
        final String str2 = (i6 & 4) != 0 ? "" : str;
        Brush brush3 = (i6 & 8) != 0 ? null : brush;
        float f8 = (i6 & 16) != 0 ? 1.0f : f;
        Brush brush4 = (i6 & 32) != 0 ? null : brush2;
        float f9 = (i6 & 64) != 0 ? 1.0f : f2;
        float f10 = (i6 & 128) != 0 ? 0.0f : f3;
        int iColorUtilsCompanion = (i6 & 256) != 0 ? VectorKt.ColorUtilsCompanion() : i2;
        int iIsEnabledMessage = (i6 & 512) != 0 ? VectorKt.IsEnabledMessage() : i3;
        float f11 = (i6 & 1024) != 0 ? 4.0f : f4;
        float f12 = (i6 & 2048) != 0 ? 0.0f : f5;
        float f13 = (i6 & 4096) != 0 ? 1.0f : f6;
        float f14 = (i6 & 8192) != 0 ? 0.0f : f7;
        final VectorComposeKt$Path$1 vectorComposeKt$Path$1 = new Function0<PathComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final PathComponent invoke() {
                return new PathComponent();
            }
        };
        composerFlutterError.IsEnabledMessage(1886828752);
        if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof VectorApplier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composerFlutterError.ICustomTabsService();
        if (composerFlutterError.getICustomTabsCallbackStub()) {
            composerFlutterError.IsEnabledMessage((Function0) new Function0<PathComponent>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path-9cdaXJ4$$inlined$ComposeNode$1
                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.graphics.vector.PathComponent, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final PathComponent invoke() {
                    return vectorComposeKt$Path$1.invoke();
                }

                {
                    super(0);
                }
            });
        } else {
            composerFlutterError.IEngagementSignalsCallback();
        }
        Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
        Updater.ColorUtilsCompanion(composerColorUtils, str2, new Function2<PathComponent, String, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1
            public final void ColorUtils(PathComponent pathComponent, String str3) {
                pathComponent.WakelockPlusApi = str3;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, String str3) {
                ColorUtils(pathComponent, str3);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, list, new Function2<PathComponent, List<? extends PathNode>, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2
            public final void ColorUtils(PathComponent pathComponent, List<? extends PathNode> list2) {
                pathComponent.WakelockPlusApiCompanion = list2;
                pathComponent.ColorUtilsCompanion = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, List<? extends PathNode> list2) {
                ColorUtils(pathComponent, list2);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, PathFillType.IsEnabledMessageCompanion(iColorUtils), new Function2<PathComponent, PathFillType, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3
            public final void IsEnabledMessageCompanion(PathComponent pathComponent, int i7) {
                pathComponent.ColorUtilsCompanion(i7);
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, PathFillType pathFillType) {
                IsEnabledMessageCompanion(pathComponent, pathFillType.ColorUtils);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, brush3, new Function2<PathComponent, Brush, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4
            public final void ColorUtils(PathComponent pathComponent, Brush brush5) {
                pathComponent.IsEnabledMessage = brush5;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Brush brush5) {
                ColorUtils(pathComponent, brush5);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f8), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5
            public final void ColorUtils(PathComponent pathComponent, float f15) {
                pathComponent.IsEnabledMessageCompanion = f15;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                ColorUtils(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, brush4, new Function2<PathComponent, Brush, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6
            public final void IsEnabledMessage(PathComponent pathComponent, Brush brush5) {
                pathComponent.WakelockPlusApiCompanioncodec2 = brush5;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Brush brush5) {
                IsEnabledMessage(pathComponent, brush5);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f9), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7
            public final void ColorUtilsCompanion(PathComponent pathComponent, float f15) {
                pathComponent.WakelockPlusApiCompanionExternalSyntheticLambda0 = f15;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                ColorUtilsCompanion(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f10), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8
            public final void IsEnabledMessageCompanion(PathComponent pathComponent, float f15) {
                pathComponent.ICustomTabsCallback = f15;
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                IsEnabledMessageCompanion(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, StrokeJoin.IsEnabledMessage(iIsEnabledMessage), new Function2<PathComponent, StrokeJoin, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9
            public final void IsEnabledMessage(PathComponent pathComponent, int i7) {
                pathComponent.WakelockPlusApiCodec = i7;
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, StrokeJoin strokeJoin) {
                IsEnabledMessage(pathComponent, strokeJoin.ColorUtils);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, StrokeCap.ColorUtils(iColorUtilsCompanion), new Function2<PathComponent, StrokeCap, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10
            public final void ColorUtils(PathComponent pathComponent, int i7) {
                pathComponent.ArtificialStackFrames = i7;
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, StrokeCap strokeCap) {
                ColorUtils(pathComponent, strokeCap.IsEnabledMessage);
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f11), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11
            public final void ColorUtils(PathComponent pathComponent, float f15) {
                pathComponent._BOUNDARY = f15;
                pathComponent.ColorUtils = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                ColorUtils(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f12), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12
            public final void ColorUtilsCompanion(PathComponent pathComponent, float f15) {
                pathComponent.ICustomTabsCallback_Parcel = f15;
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                ColorUtilsCompanion(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f13), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13
            public final void IsEnabledMessage(PathComponent pathComponent, float f15) {
                pathComponent.ICustomTabsCallbackDefault = f15;
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                IsEnabledMessage(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        Updater.ColorUtilsCompanion(composerColorUtils, Float.valueOf(f14), new Function2<PathComponent, Float, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14
            public final void IsEnabledMessageCompanion(PathComponent pathComponent, float f15) {
                pathComponent._CREATION = f15;
                pathComponent.FlutterError = true;
                Function1<VNode, Unit> function1ColorUtilsCompanion = pathComponent.ColorUtilsCompanion();
                if (function1ColorUtilsCompanion != null) {
                    function1ColorUtilsCompanion.invoke(pathComponent);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PathComponent pathComponent, Float f15) {
                IsEnabledMessageCompanion(pathComponent, f15.floatValue());
                return Unit.INSTANCE;
            }
        });
        composerFlutterError.ToggleMessageCompanion();
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            final Brush brush5 = brush3;
            final float f15 = f8;
            final Brush brush6 = brush4;
            final float f16 = f9;
            final float f17 = f10;
            final int i7 = iColorUtilsCompanion;
            final int i8 = iIsEnabledMessage;
            final float f18 = f11;
            final float f19 = f12;
            final float f20 = f13;
            final float f21 = f14;
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    VectorComposeKt.FlutterError(list, iColorUtils, str2, brush5, f15, brush6, f16, f17, i7, i8, f18, f19, f20, f21, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i4 | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i5), i6);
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
