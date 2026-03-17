package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/text/selection/OffsetProvider;", "p0", "Landroidx/compose/foundation/text/selection/HandleReferencePoint;", "p1", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p2", "ColorUtils", "(Landroidx/compose/foundation/text/selection/OffsetProvider;Landroidx/compose/foundation/text/selection/HandleReferencePoint;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "p3", "Landroidx/compose/ui/Modifier;", "p4", "FlutterError", "(Landroidx/compose/foundation/text/selection/OffsetProvider;ZLandroidx/compose/ui/text/style/ResolvedTextDirection;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/draw/CacheDrawScope;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "ColorUtilsCompanion", "(Landroidx/compose/ui/draw/CacheDrawScope;F)Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidSelectionHandles_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(final androidx.compose.foundation.text.selection.OffsetProvider r16, final boolean r17, final androidx.compose.ui.text.style.ResolvedTextDirection r18, final boolean r19, final androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.FlutterError(androidx.compose.foundation.text.selection.OffsetProvider, boolean, androidx.compose.ui.text.style.ResolvedTextDirection, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void IsEnabledMessage(final Modifier modifier, final Function0<Boolean> function0, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(2111672474);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            SpacerKt.IsEnabledMessageCompanion(SizeKt.IsEnabledMessage(modifier, SelectionHandlesKt.ColorUtilsCompanion(), SelectionHandlesKt.ColorUtils()).FlutterError(new ComposedModifier(InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer2, Integer num) {
                    return IsEnabledMessageCompanion(modifier2, composer2, num.intValue());
                }

                public final Modifier IsEnabledMessageCompanion(Modifier modifier2, Composer composer2, int i3) {
                    composer2.IsEnabledMessage(-196777734);
                    final long isEnabledMessageCompanion = ((TextSelectionColors) composer2.IsEnabledMessage((CompositionLocal) TextSelectionColorsKt.ColorUtils())).getIsEnabledMessageCompanion();
                    composer2.IsEnabledMessage(-433018279);
                    boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(isEnabledMessageCompanion);
                    boolean zIsEnabledMessage = composer2.IsEnabledMessage((Object) function0);
                    boolean zFlutterError = composer2.FlutterError(z);
                    final Function0<Boolean> function02 = function0;
                    final boolean z2 = z;
                    Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                    if ((zIsEnabledMessageCompanion | zIsEnabledMessage | zFlutterError) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel = (Function1) new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                                final ImageBitmap imageBitmapColorUtilsCompanion = AndroidSelectionHandles_androidKt.ColorUtilsCompanion(cacheDrawScope, Size.IsEnabledMessage(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) / 2.0f);
                                ColorFilter.Companion companion = ColorFilter.INSTANCE;
                                final ColorFilter colorFilterIsEnabledMessage = ColorFilter.Companion.IsEnabledMessage(isEnabledMessageCompanion);
                                final Function0<Boolean> function03 = function02;
                                final boolean z3 = z2;
                                DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                                        IsEnabledMessageCompanion(contentDrawScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
                                        contentDrawScope.FlutterError();
                                        if (function03.invoke().booleanValue()) {
                                            if (z3) {
                                                ContentDrawScope contentDrawScope2 = contentDrawScope;
                                                ImageBitmap imageBitmap = imageBitmapColorUtilsCompanion;
                                                ColorFilter colorFilter = colorFilterIsEnabledMessage;
                                                long jIsEnabledMessage = contentDrawScope2.IsEnabledMessage();
                                                DrawContext flutterError = contentDrawScope2.getFlutterError();
                                                long jColorUtils = flutterError.ColorUtils();
                                                flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                                                flutterError.getColorUtils().ColorUtils(-1.0f, 1.0f, jIsEnabledMessage);
                                                DrawScope.CC.FlutterError(contentDrawScope2, imageBitmap, colorFilter);
                                                flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                                                flutterError.FlutterError(jColorUtils);
                                                return;
                                            }
                                            DrawScope.CC.FlutterError(contentDrawScope, imageBitmapColorUtilsCompanion, colorFilterIsEnabledMessage);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }
                                });
                                cacheDrawScope.FlutterError = drawResult;
                                return drawResult;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer2.FlutterError(objICustomTabsCallback_Parcel);
                    }
                    composer2.Messages_gKt();
                    Modifier modifierIsEnabledMessage = DrawModifierKt.IsEnabledMessage(modifier2, (Function1) objICustomTabsCallback_Parcel);
                    composer2.Messages_gKt();
                    return modifierIsEnabledMessage;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            })), composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    AndroidSelectionHandles_androidKt.IsEnabledMessage(modifier, function0, z, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final ImageBitmap ColorUtilsCompanion(CacheDrawScope cacheDrawScope, float f) {
        int iCeil = ((int) Math.ceil(f)) * 2;
        HandleImageCache handleImageCache = HandleImageCache.INSTANCE;
        ImageBitmap imageBitmapColorUtilsCompanion = HandleImageCache.ColorUtilsCompanion();
        HandleImageCache handleImageCache2 = HandleImageCache.INSTANCE;
        Canvas canvasFlutterError = HandleImageCache.FlutterError();
        HandleImageCache handleImageCache3 = HandleImageCache.INSTANCE;
        CanvasDrawScope canvasDrawScopeColorUtils = HandleImageCache.ColorUtils();
        if (imageBitmapColorUtilsCompanion == null || canvasFlutterError == null || iCeil > imageBitmapColorUtilsCompanion.IsEnabledMessageCompanion() || iCeil > imageBitmapColorUtilsCompanion.IsEnabledMessage()) {
            ImageBitmapConfig.Companion companion = ImageBitmapConfig.INSTANCE;
            imageBitmapColorUtilsCompanion = ImageBitmapKt.ColorUtils(iCeil, iCeil, ImageBitmapConfig.Companion.IsEnabledMessageCompanion());
            HandleImageCache handleImageCache4 = HandleImageCache.INSTANCE;
            HandleImageCache.ColorUtilsCompanion(imageBitmapColorUtilsCompanion);
            canvasFlutterError = CanvasKt.IsEnabledMessage(imageBitmapColorUtilsCompanion);
            HandleImageCache handleImageCache5 = HandleImageCache.INSTANCE;
            HandleImageCache.FlutterError(canvasFlutterError);
        }
        ImageBitmap imageBitmap = imageBitmapColorUtilsCompanion;
        Canvas canvas = canvasFlutterError;
        if (canvasDrawScopeColorUtils == null) {
            canvasDrawScopeColorUtils = new CanvasDrawScope();
            HandleImageCache handleImageCache6 = HandleImageCache.INSTANCE;
            HandleImageCache.IsEnabledMessageCompanion(canvasDrawScopeColorUtils);
        }
        CanvasDrawScope canvasDrawScope = canvasDrawScopeColorUtils;
        LayoutDirection layoutDirectionArtificialStackFrames = cacheDrawScope.IsEnabledMessage.ArtificialStackFrames();
        long jColorUtils = androidx.compose.ui.geometry.SizeKt.ColorUtils(imageBitmap.IsEnabledMessageCompanion(), imageBitmap.IsEnabledMessage());
        CanvasDrawScope.DrawParams isEnabledMessageCompanion = canvasDrawScope.getIsEnabledMessageCompanion();
        Density density = isEnabledMessageCompanion.IsEnabledMessage;
        LayoutDirection layoutDirection = isEnabledMessageCompanion.IsEnabledMessageCompanion;
        Canvas canvas2 = isEnabledMessageCompanion.ColorUtils;
        long j = isEnabledMessageCompanion.ColorUtilsCompanion;
        CanvasDrawScope.DrawParams isEnabledMessageCompanion2 = canvasDrawScope.getIsEnabledMessageCompanion();
        isEnabledMessageCompanion2.IsEnabledMessage = cacheDrawScope;
        isEnabledMessageCompanion2.IsEnabledMessageCompanion = layoutDirectionArtificialStackFrames;
        isEnabledMessageCompanion2.ColorUtils = canvas;
        isEnabledMessageCompanion2.ColorUtilsCompanion = jColorUtils;
        canvas.IsEnabledMessage();
        CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        Color.Companion companion2 = Color.INSTANCE;
        long jIsEnabledMessageCompanion = Color.Companion.IsEnabledMessageCompanion();
        long jToggleMessageCompanion = canvasDrawScope2.ToggleMessageCompanion();
        BlendMode.Companion companion3 = BlendMode.INSTANCE;
        DrawScope.CC.FlutterError(canvasDrawScope2, jIsEnabledMessageCompanion, 0L, jToggleMessageCompanion, 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.IsEnabledMessage(), 58);
        long jIsEnabledMessageCompanion2 = ColorKt.IsEnabledMessageCompanion(4278190080L);
        Offset.Companion companion4 = Offset.ColorUtilsCompanion;
        DrawScope.CC.FlutterError(canvasDrawScope2, jIsEnabledMessageCompanion2, Offset.Companion.IsEnabledMessageCompanion(), androidx.compose.ui.geometry.SizeKt.ColorUtils(f, f), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120);
        DrawScope.CC.FlutterError(canvasDrawScope2, ColorKt.IsEnabledMessageCompanion(4278190080L), f, OffsetKt.ColorUtils(f, f), 0.0f, null, 0, 120);
        canvas.ColorUtilsCompanion();
        CanvasDrawScope.DrawParams isEnabledMessageCompanion3 = canvasDrawScope.getIsEnabledMessageCompanion();
        isEnabledMessageCompanion3.IsEnabledMessage = density;
        isEnabledMessageCompanion3.IsEnabledMessageCompanion = layoutDirection;
        isEnabledMessageCompanion3.ColorUtils = canvas2;
        isEnabledMessageCompanion3.ColorUtilsCompanion = j;
        return imageBitmap;
    }

    public static final void ColorUtils(final OffsetProvider offsetProvider, final HandleReferencePoint handleReferencePoint, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(345017889);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(handleReferencePoint) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.IsEnabledMessage(511388516);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(handleReferencePoint);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(offsetProvider);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new HandlePositionProvider(handleReferencePoint, offsetProvider);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            AndroidPopup_androidKt.FlutterError((HandlePositionProvider) objICustomTabsCallback_Parcel, null, new PopupProperties(false, false, false, null, true, false, 15, null), function2, composerFlutterError, ((i2 << 3) & 7168) | 384, 2);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    AndroidSelectionHandles_androidKt.ColorUtils(offsetProvider, handleReferencePoint, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
