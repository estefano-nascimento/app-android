package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.FloatingActionButtonDefaults;
import androidx.compose.material.FloatingActionButtonElevation;
import androidx.compose.material.FloatingActionButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\fH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"FloatingButton", "", "settings", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "graphic", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/ImageBitmap;", "offset", "Landroidx/compose/ui/geometry/Offset;", "onClick", "Lkotlin/Function0;", "onDragFinished", "Lkotlin/Function1;", "FloatingButton-Su4bsnU", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Landroidx/compose/runtime/State;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonKt {
    /* JADX INFO: renamed from: FloatingButton-Su4bsnU, reason: not valid java name */
    public static final void m525FloatingButtonSu4bsnU(final FloatingButtonSettings floatingButtonSettings, final State<? extends ImageBitmap> state, long j, final Function0<Unit> function0, final Function1<? super Offset, Unit> function1, Composer composer, final int i, final int i2) {
        long jColorUtilsCompanion;
        Intrinsics.checkNotNullParameter(floatingButtonSettings, "");
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Composer composerFlutterError = composer.FlutterError(-1368059556);
        if ((i2 & 4) != 0) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            jColorUtilsCompanion = Offset.Companion.ColorUtilsCompanion();
        } else {
            jColorUtilsCompanion = j;
        }
        MutableState mutableStateIsEnabledMessageCompanion$default = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(Dp.FlutterError(((Configuration) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError())).screenHeightDp)), null, 2, null);
        MutableState mutableStateIsEnabledMessageCompanion$default2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(Dp.FlutterError(((Configuration) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError())).screenWidthDp)), null, 2, null);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = Dp.IsEnabledMessageCompanion(Dp.FlutterError(floatingButtonSettings.getHeight()));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        float f = ((Dp) objICustomTabsCallback_Parcel).FlutterError;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = Dp.IsEnabledMessageCompanion(Dp.FlutterError(floatingButtonSettings.getWidth()));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        float f2 = ((Dp) objICustomTabsCallback_Parcel2).FlutterError;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = Dp.IsEnabledMessageCompanion(Dp.FlutterError(4.0f));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composerFlutterError.Messages_gKt();
        float f3 = ((Dp) objICustomTabsCallback_Parcel3).FlutterError;
        composerFlutterError.IsEnabledMessage(1952321679);
        Density density = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel4 = Float.valueOf(density.IsEnabledMessageCompanion(((Dp) mutableStateIsEnabledMessageCompanion$default2.getIsEnabledMessage()).FlutterError));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
        }
        composerFlutterError.Messages_gKt();
        float fFloatValue = ((Number) objICustomTabsCallback_Parcel4).floatValue();
        composerFlutterError.Messages_gKt();
        composerFlutterError.IsEnabledMessage(1952321764);
        Density density2 = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel5 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel5 = Float.valueOf(density2.IsEnabledMessageCompanion(f2));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel5);
        }
        composerFlutterError.Messages_gKt();
        float fFloatValue2 = ((Number) objICustomTabsCallback_Parcel5).floatValue();
        composerFlutterError.Messages_gKt();
        composerFlutterError.IsEnabledMessage(1952321845);
        Density density3 = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel6 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel6 = Float.valueOf(density3.IsEnabledMessageCompanion(f3));
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel6);
        }
        composerFlutterError.Messages_gKt();
        float fFloatValue3 = ((Number) objICustomTabsCallback_Parcel6).floatValue();
        composerFlutterError.Messages_gKt();
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel7 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel7 == Composer.Companion.ColorUtils) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            objICustomTabsCallback_Parcel7 = Offset.ColorUtilsCompanion(Offset.FlutterError(jColorUtilsCompanion, Offset.Companion.ColorUtilsCompanion()) ? OffsetKt.ColorUtils((fFloatValue - fFloatValue2) - fFloatValue3, 0.0f) : jColorUtilsCompanion);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel7);
        }
        composerFlutterError.Messages_gKt();
        long j2 = ((Offset) objICustomTabsCallback_Parcel7).ColorUtils;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel8 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel8 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel8 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(j2), null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel8);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel8;
        Modifier modifierWakelockPlusApiCompanion = SizeKt.WakelockPlusApiCompanion(SizeKt.IsEnabledMessageCompanion(Modifier.INSTANCE, ((Dp) mutableStateIsEnabledMessageCompanion$default.getIsEnabledMessage()).FlutterError), ((Dp) mutableStateIsEnabledMessageCompanion$default2.getIsEnabledMessage()).FlutterError);
        Color.Companion companion3 = Color.INSTANCE;
        Modifier modifierIsEnabledMessageCompanion = TestTagKt.IsEnabledMessageCompanion(BackgroundKt.IsEnabledMessage(modifierWakelockPlusApiCompanion, Color.Companion.IsEnabledMessage(), RectangleShapeKt.ColorUtilsCompanion()), FloatingButtonTestTags.FLOATING_BUTTON_AREA);
        composerFlutterError.IsEnabledMessage(733328855);
        Alignment.Companion companion4 = Alignment.INSTANCE;
        MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
        composerFlutterError.IsEnabledMessage(-1323940314);
        Density density4 = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        LayoutDirection layoutDirection = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApiCompanionExternalSyntheticLambda1());
        ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
        Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3IsEnabledMessage = LayoutKt.IsEnabledMessage(modifierIsEnabledMessageCompanion);
        final long j3 = jColorUtilsCompanion;
        if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composerFlutterError.ICustomTabsServiceStubProxy();
        if (composerFlutterError.getICustomTabsCallbackStub()) {
            composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
        } else {
            composerFlutterError.IEngagementSignalsCallback();
        }
        composerFlutterError.FlutterError();
        Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
        ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
        ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, density4, ComposeUiNode.Companion.IsEnabledMessage());
        ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, layoutDirection, ComposeUiNode.Companion.ColorUtils());
        ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, viewConfiguration, ComposeUiNode.Companion.Messages_gKt());
        composerFlutterError.IsEnabledMessage();
        function3IsEnabledMessage.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
        composerFlutterError.IsEnabledMessage(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        Modifier modifierFlutterError = SizeKt.FlutterError(PaddingKt.IsEnabledMessage(SizeKt.WakelockPlusApiCompanion(SizeKt.IsEnabledMessageCompanion(Modifier.INSTANCE, f), f2), f3), (Alignment) null, 3);
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(mutableState);
        Object objICustomTabsCallback_Parcel9 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel9 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel9 = (Function1) new Function1<Density, IntOffset>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ IntOffset invoke(Density density5) {
                    return IntOffset.IsEnabledMessage(m526invokeBjo55l4(density5));
                }

                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                public final long m526invokeBjo55l4(Density density5) {
                    Intrinsics.checkNotNullParameter(density5, "");
                    return IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(mutableState.getIsEnabledMessage().ColorUtils)), MathKt.roundToInt(Offset.Messages_gKt(mutableState.getIsEnabledMessage().ColorUtils)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel9);
        }
        composerFlutterError.Messages_gKt();
        Modifier modifierColorUtils = androidx.compose.foundation.layout.OffsetKt.ColorUtils(modifierFlutterError, (Function1) objICustomTabsCallback_Parcel9);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessageCompanion2 = false;
        Object[] objArr = {function1, mutableState, mutableStateIsEnabledMessageCompanion$default2, Dp.IsEnabledMessageCompanion(f2), mutableStateIsEnabledMessageCompanion$default, Dp.IsEnabledMessageCompanion(f)};
        composerFlutterError.IsEnabledMessage(-568225417);
        for (int i3 = 0; i3 < 6; i3++) {
            zIsEnabledMessageCompanion2 |= composerFlutterError.IsEnabledMessageCompanion(objArr[i3]);
        }
        FloatingButtonKt$FloatingButton$1$2$1 floatingButtonKt$FloatingButton$1$2$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion2 || floatingButtonKt$FloatingButton$1$2$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            floatingButtonKt$FloatingButton$1$2$1ICustomTabsCallback_Parcel = new FloatingButtonKt$FloatingButton$1$2$1(function1, mutableState, mutableStateIsEnabledMessageCompanion$default2, f2, mutableStateIsEnabledMessageCompanion$default, f, null);
            composerFlutterError.FlutterError(floatingButtonKt$FloatingButton$1$2$1ICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        Modifier modifierIsEnabledMessageCompanion2 = TestTagKt.IsEnabledMessageCompanion(SuspendingPointerInputFilterKt.ColorUtils(modifierColorUtils, unit, (Function2) floatingButtonKt$FloatingButton$1$2$1ICustomTabsCallback_Parcel), FloatingButtonTestTags.FLOATING_BUTTON);
        FloatingActionButtonDefaults floatingActionButtonDefaults = FloatingActionButtonDefaults.FlutterError;
        float fFlutterError = Dp.FlutterError(0.0f);
        float fFlutterError2 = Dp.FlutterError(0.0f);
        int i4 = FloatingActionButtonDefaults.ColorUtilsCompanion;
        FloatingActionButtonElevation floatingActionButtonElevationIsEnabledMessage = FloatingActionButtonDefaults.IsEnabledMessage(fFlutterError, fFlutterError2, 0.0f, 0.0f, composerFlutterError, 12);
        RoundedCornerShape roundedCornerShapeColorUtilsCompanion = RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(floatingButtonSettings.getCornerRadius()));
        Color.Companion companion10 = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(function0);
        Object objICustomTabsCallback_Parcel10 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel10 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel10 = (Function0) new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$3$1
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function0.invoke();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel10);
        }
        composerFlutterError.Messages_gKt();
        FloatingActionButtonKt.IsEnabledMessageCompanion((Function0) objICustomTabsCallback_Parcel10, modifierIsEnabledMessageCompanion2, null, roundedCornerShapeColorUtilsCompanion, jIsEnabledMessage, 0L, floatingActionButtonElevationIsEnabledMessage, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1818417068, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$4
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i5) {
                if ((i5 & 11) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    ImageBitmap isEnabledMessage = state.getIsEnabledMessage();
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    Color.Companion companion12 = Color.INSTANCE;
                    ImageKt.FlutterError(isEnabledMessage, "Floating Button", TestTagKt.IsEnabledMessageCompanion(SizeKt.FlutterError(BackgroundKt.IsEnabledMessage(companion11, Color.Companion.IsEnabledMessage(), RectangleShapeKt.ColorUtilsCompanion()), (Alignment) null, 3), FloatingButtonTestTags.FLOATING_BUTTON_GRAPHIC), composer2);
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composerFlutterError, 12607488, 36);
        composerFlutterError.Messages_gKt();
        composerFlutterError.ToggleMessageCompanion();
        composerFlutterError.Messages_gKt();
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$2
                public final void invoke(Composer composer2, int i5) {
                    FloatingButtonKt.m525FloatingButtonSu4bsnU(floatingButtonSettings, state, j3, function0, function1, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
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
