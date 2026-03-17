package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0013\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "Landroidx/compose/ui/Modifier;", "p1", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p2", "ColorUtils", "(JLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidCursorHandle_androidKt {
    private static final float ColorUtils;
    private static final float IsEnabledMessageCompanion;

    public static final void ColorUtils(final long j, final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-5185995);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.IsEnabledMessage(2068318109);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(j);
            OffsetProvider offsetProviderICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || offsetProviderICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                offsetProviderICustomTabsCallback_Parcel = new OffsetProvider() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$1$1
                    @Override // androidx.compose.foundation.text.selection.OffsetProvider
                    public final long FlutterError() {
                        return j;
                    }
                };
                composerFlutterError.FlutterError(offsetProviderICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            AndroidSelectionHandles_androidKt.ColorUtils((OffsetProvider) offsetProviderICustomTabsCallback_Parcel, HandleReferencePoint.TopMiddle, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1458480226, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtilsCompanion(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer2, int i3) {
                    if ((i3 & 11) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    if (function2 == null) {
                        composer2.IsEnabledMessage(1275643845);
                        AndroidCursorHandle_androidKt.IsEnabledMessageCompanion(modifier, composer2, 0);
                        composer2.Messages_gKt();
                    } else {
                        composer2.IsEnabledMessage(1275643915);
                        function2.invoke(composer2, 0);
                        composer2.Messages_gKt();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 432);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    AndroidCursorHandle_androidKt.ColorUtils(j, modifier, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final void IsEnabledMessageCompanion(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(694251107);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            SpacerKt.IsEnabledMessageCompanion(SizeKt.IsEnabledMessage(modifier, IsEnabledMessageCompanion, ColorUtils).FlutterError(new ComposedModifier(InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer2, Integer num) {
                    return ColorUtilsCompanion(modifier2, composer2, num.intValue());
                }

                public final Modifier ColorUtilsCompanion(Modifier modifier2, Composer composer2, int i3) {
                    composer2.IsEnabledMessage(-2126899193);
                    final long isEnabledMessageCompanion = ((TextSelectionColors) composer2.IsEnabledMessage((CompositionLocal) TextSelectionColorsKt.ColorUtils())).getIsEnabledMessageCompanion();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composer2.IsEnabledMessage(2068318685);
                    boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(isEnabledMessageCompanion);
                    Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel = (Function1) new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                                final float fIsEnabledMessage = Size.IsEnabledMessage(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) / 2.0f;
                                final ImageBitmap imageBitmapColorUtilsCompanion = AndroidSelectionHandles_androidKt.ColorUtilsCompanion(cacheDrawScope, fIsEnabledMessage);
                                ColorFilter.Companion companion2 = ColorFilter.INSTANCE;
                                final ColorFilter colorFilterIsEnabledMessage = ColorFilter.Companion.IsEnabledMessage(isEnabledMessageCompanion);
                                DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                                        ColorUtilsCompanion(contentDrawScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void ColorUtilsCompanion(ContentDrawScope contentDrawScope) {
                                        contentDrawScope.FlutterError();
                                        ContentDrawScope contentDrawScope2 = contentDrawScope;
                                        float f = fIsEnabledMessage;
                                        ImageBitmap imageBitmap = imageBitmapColorUtilsCompanion;
                                        ColorFilter colorFilter = colorFilterIsEnabledMessage;
                                        DrawContext flutterError = contentDrawScope2.getFlutterError();
                                        long jColorUtils = flutterError.ColorUtils();
                                        flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                                        DrawTransform colorUtils = flutterError.getColorUtils();
                                        colorUtils.IsEnabledMessage(f, 0.0f);
                                        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
                                        colorUtils.IsEnabledMessage(45.0f, Offset.Companion.IsEnabledMessageCompanion());
                                        DrawScope.CC.FlutterError(contentDrawScope2, imageBitmap, colorFilter);
                                        flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                                        flutterError.FlutterError(jColorUtils);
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
                    Modifier modifierFlutterError = modifier2.FlutterError(DrawModifierKt.IsEnabledMessage(companion, (Function1) objICustomTabsCallback_Parcel));
                    composer2.Messages_gKt();
                    return modifierFlutterError;
                }
            })), composerFlutterError);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.AndroidCursorHandle_androidKt$DefaultCursorHandle$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    AndroidCursorHandle_androidKt.IsEnabledMessageCompanion(modifier, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    static {
        float fFlutterError = Dp.FlutterError(25.0f);
        ColorUtils = fFlutterError;
        IsEnabledMessageCompanion = Dp.FlutterError(Dp.FlutterError(fFlutterError * 2.0f) / 2.4142137f);
    }
}
