package com.adobe.marketing.mobile.services.ui.message.views;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnPlacedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.GestureTracker;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAlignmentMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageArrangementMapper;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageOffsetMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\r\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "", "visibility", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "inAppMessageSettings", "Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "gestureTracker", "Lkotlin/Function1;", "Landroid/webkit/WebView;", "", "onCreated", "Lkotlin/Function0;", "onDisposed", "MessageFrame", "(Landroidx/compose/animation/core/MutableTransitionState;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Density;", "density", "", "contentViewWidthPx", "Landroidx/compose/ui/unit/Dp;", "getMessageFrameWidthInDp", "(Landroidx/compose/ui/unit/Density;ILcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;)F", "Landroid/content/Context;", "Landroid/app/Activity;", "findActivity", "(Landroid/content/Context;)Landroid/app/Activity;"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MessageFrameKt {
    public static final void MessageFrame(final MutableTransitionState<Boolean> mutableTransitionState, final InAppMessageSettings inAppMessageSettings, final GestureTracker gestureTracker, final Function1<? super WebView, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mutableTransitionState, "");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(gestureTracker, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Composer composerFlutterError = composer.FlutterError(1004155363);
        Activity activityFindActivity = findActivity((Context) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion()));
        if (activityFindActivity == null) {
            function0.invoke();
            Log.debug(ServiceConstants.LOG_TAG, "MessageFrame", "Unable to get the current activity. Dismissing the message.", new Object[0]);
            ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$currentActivity$1$1
                    public final void invoke(Composer composer2, int i3) {
                        MessageFrameKt.MessageFrame(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
                return;
            }
            return;
        }
        final Density density = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        final View viewFindViewById = activityFindActivity.findViewById(R.id.content);
        float fA_ = density.a_(viewFindViewById.getHeight());
        float fA_2 = density.a_(viewFindViewById.getWidth());
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(Dp.FlutterError(Dp.FlutterError(inAppMessageSettings.getHeight() * fA_) / 100.0f)), null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(getMessageFrameWidthInDp(density, viewFindViewById.getWidth(), inAppMessageSettings)), null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState2 = (MutableState) objICustomTabsCallback_Parcel2;
        final float fM530getHorizontalOffsetsI9pFWI$core_phoneRelease = MessageOffsetMapper.INSTANCE.m530getHorizontalOffsetsI9pFWI$core_phoneRelease(inAppMessageSettings.getHorizontalAlignment(), inAppMessageSettings.getHorizontalInset(), fA_2);
        final float fM531getVerticalOffsetsI9pFWI$core_phoneRelease = MessageOffsetMapper.INSTANCE.m531getVerticalOffsetsI9pFWI$core_phoneRelease(inAppMessageSettings.getVerticalAlignment(), inAppMessageSettings.getVerticalInset(), fA_);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = Boolean.valueOf(!inAppMessageSettings.getGestureMap().isEmpty());
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composerFlutterError.Messages_gKt();
        final boolean zBooleanValue = ((Boolean) objICustomTabsCallback_Parcel3).booleanValue();
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            i2 = 2;
            objICustomTabsCallback_Parcel4 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Float.valueOf(0.0f), null, 2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
        } else {
            i2 = 2;
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState3 = (MutableState) objICustomTabsCallback_Parcel4;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel5 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel5 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Float.valueOf(0.0f), null, i2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel5);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState4 = (MutableState) objICustomTabsCallback_Parcel5;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel6 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel6 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Float.valueOf(0.0f), null, i2, null);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel6);
        }
        composerFlutterError.Messages_gKt();
        final MutableState mutableState5 = (MutableState) objICustomTabsCallback_Parcel6;
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel7 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel7 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel7 = Boolean.FALSE;
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel7);
        }
        composerFlutterError.Messages_gKt();
        final boolean zBooleanValue2 = ((Boolean) objICustomTabsCallback_Parcel7).booleanValue();
        AnimatedVisibilityKt.FlutterError(mutableTransitionState, null, MessageAnimationMapper.INSTANCE.getEnterTransitionFor(inAppMessageSettings.getDisplayAnimation()), gestureTracker.getCurrentExitTransition(), null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -813844469, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                invoke(animatedVisibilityScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i3) {
                Intrinsics.checkNotNullParameter(animatedVisibilityScope, "");
                Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(SizeKt.IsEnabledMessageCompanion);
                final InAppMessageSettings inAppMessageSettings2 = inAppMessageSettings;
                final MutableState<Dp> mutableState6 = mutableState;
                final Density density2 = density;
                final MutableState<Dp> mutableState7 = mutableState2;
                final View view = viewFindViewById;
                Modifier modifierColorUtils = OffsetKt.ColorUtils(OnPlacedModifierKt.IsEnabledMessageCompanion(modifierFlutterError, new Function1<LayoutCoordinates, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        invoke2(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LayoutCoordinates layoutCoordinates) {
                        Intrinsics.checkNotNullParameter(layoutCoordinates, "");
                        if (!inAppMessageSettings2.getFitToContent()) {
                            mutableState6.IsEnabledMessage(Dp.IsEnabledMessageCompanion(Dp.FlutterError(Dp.FlutterError(density2.a_(view.getHeight()) * inAppMessageSettings2.getHeight()) / 100.0f)));
                        }
                        mutableState7.IsEnabledMessage(Dp.IsEnabledMessageCompanion(MessageFrameKt.getMessageFrameWidthInDp(density2, view.getWidth(), inAppMessageSettings2)));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }), fM530getHorizontalOffsetsI9pFWI$core_phoneRelease, fM531getVerticalOffsetsI9pFWI$core_phoneRelease);
                Color.Companion companion = Color.INSTANCE;
                Modifier modifierIsEnabledMessageCompanion = TestTagKt.IsEnabledMessageCompanion(BackgroundKt.IsEnabledMessage(modifierColorUtils, Color.Companion.IsEnabledMessage(), RectangleShapeKt.ColorUtilsCompanion()), MessageTestTags.MESSAGE_FRAME);
                Arrangement.Horizontal horizontalArrangement$core_phoneRelease = MessageArrangementMapper.INSTANCE.getHorizontalArrangement$core_phoneRelease(inAppMessageSettings.getHorizontalAlignment());
                Alignment.Vertical verticalAlignment$core_phoneRelease = MessageAlignmentMapper.INSTANCE.getVerticalAlignment$core_phoneRelease(inAppMessageSettings.getVerticalAlignment());
                final InAppMessageSettings inAppMessageSettings3 = inAppMessageSettings;
                final MutableState<Float> mutableState8 = mutableState3;
                boolean z = zBooleanValue;
                final MutableState<Float> mutableState9 = mutableState4;
                final Function0<Unit> function02 = function0;
                final int i4 = i;
                boolean z2 = zBooleanValue2;
                GestureTracker gestureTracker2 = gestureTracker;
                MutableState<Float> mutableState10 = mutableState5;
                final MutableState<Dp> mutableState11 = mutableState;
                final MutableState<Dp> mutableState12 = mutableState2;
                final Function1<WebView, Unit> function12 = function1;
                composer2.IsEnabledMessage(693286680);
                MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalArrangement$core_phoneRelease, verticalAlignment$core_phoneRelease, composer2);
                composer2.IsEnabledMessage(-1323940314);
                Density density3 = (Density) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
                LayoutDirection layoutDirection = (LayoutDirection) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
                ViewConfiguration viewConfiguration = (ViewConfiguration) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApiCompanionExternalSyntheticLambda1());
                ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3IsEnabledMessage = LayoutKt.IsEnabledMessage(modifierIsEnabledMessageCompanion);
                if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composer2.ICustomTabsServiceStubProxy();
                if (composer2.getICustomTabsCallbackStub()) {
                    composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                } else {
                    composer2.IEngagementSignalsCallback();
                }
                composer2.FlutterError();
                Composer composerColorUtils = Updater.ColorUtils(composer2);
                ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, density3, ComposeUiNode.Companion.IsEnabledMessage());
                ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, layoutDirection, ComposeUiNode.Companion.ColorUtils());
                ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils, viewConfiguration, ComposeUiNode.Companion.Messages_gKt());
                composer2.IsEnabledMessage();
                function3IsEnabledMessage.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                composer2.IsEnabledMessage(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Color.Companion companion7 = Color.INSTANCE;
                long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
                float fFlutterError = Dp.FlutterError(0.0f);
                Modifier modifierIsEnabledMessage = ClipKt.IsEnabledMessage(Modifier.INSTANCE, RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(inAppMessageSettings3.getCornerRadius())));
                if (z2) {
                    modifierIsEnabledMessage = AlphaKt.ColorUtils(modifierIsEnabledMessage, 0.99f);
                }
                composer2.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(mutableState8);
                Object objICustomTabsCallback_Parcel8 = composer2.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel8 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel8 = (Function1) new Function1<Float, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Float f) {
                            invoke(f.floatValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(float f) {
                            MutableState<Float> mutableState13 = mutableState8;
                            mutableState13.IsEnabledMessage(Float.valueOf(mutableState13.getIsEnabledMessage().floatValue() + f));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    composer2.FlutterError(objICustomTabsCallback_Parcel8);
                }
                composer2.Messages_gKt();
                Modifier modifierIsEnabledMessageCompanion2 = DraggableKt.IsEnabledMessageCompanion(modifierIsEnabledMessage, DraggableKt.ColorUtils((Function1) objICustomTabsCallback_Parcel8, composer2), Orientation.Horizontal, z, null, false, null, new MessageFrameKt$MessageFrame$1$2$3(gestureTracker2, mutableState8, mutableState9, mutableState10, null), false, 184);
                composer2.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion2 = composer2.IsEnabledMessageCompanion(mutableState9);
                Object objICustomTabsCallback_Parcel9 = composer2.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel9 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel9 = (Function1) new Function1<Float, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$4$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Float f) {
                            invoke(f.floatValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(float f) {
                            MutableState<Float> mutableState13 = mutableState9;
                            mutableState13.IsEnabledMessage(Float.valueOf(mutableState13.getIsEnabledMessage().floatValue() + f));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    composer2.FlutterError(objICustomTabsCallback_Parcel9);
                }
                composer2.Messages_gKt();
                CardKt.IsEnabledMessageCompanion(DraggableKt.IsEnabledMessageCompanion(modifierIsEnabledMessageCompanion2, DraggableKt.ColorUtils((Function1) objICustomTabsCallback_Parcel9, composer2), Orientation.Vertical, z, null, false, null, new MessageFrameKt$MessageFrame$1$2$5(gestureTracker2, mutableState8, mutableState9, mutableState10, null), false, 184), null, jIsEnabledMessage, 0L, fFlutterError, ComposableLambdaKt.ColorUtilsCompanion(composer2, -582408732, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$6
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i5) {
                        if ((i5 & 11) != 2 || !composer3.ICustomTabsServiceDefault()) {
                            Modifier modifierWakelockPlusApiCompanion = SizeKt.WakelockPlusApiCompanion(SizeKt.IsEnabledMessageCompanion(Modifier.INSTANCE, mutableState11.getIsEnabledMessage().FlutterError), mutableState12.getIsEnabledMessage().FlutterError);
                            InAppMessageSettings inAppMessageSettings4 = inAppMessageSettings3;
                            final InAppMessageSettings inAppMessageSettings5 = inAppMessageSettings3;
                            final MutableState<Dp> mutableState13 = mutableState11;
                            MessageContentKt.MessageContent(modifierWakelockPlusApiCompanion, inAppMessageSettings4, new Function1<String, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$6.1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(String str) {
                                    Unit unit;
                                    Integer intOrNull;
                                    if (inAppMessageSettings5.getFitToContent()) {
                                        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                                            unit = null;
                                        } else {
                                            mutableState13.IsEnabledMessage(Dp.IsEnabledMessageCompanion(Dp.FlutterError(intOrNull.intValue())));
                                            unit = Unit.INSTANCE;
                                        }
                                        if (unit == null) {
                                            StringBuilder sb = new StringBuilder("Invalid height value received: ");
                                            sb.append(str);
                                            Log.warning(ServiceConstants.LOG_TAG, "MessageFrame", sb.toString(), new Object[0]);
                                        }
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            }, function12, composer3, (i4 & 7168) | 64);
                            return;
                        }
                        composer3.ICustomTabsCallbackStub();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                }), composer2, 1769856, 26);
                Unit unit = Unit.INSTANCE;
                composer2.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion3 = composer2.IsEnabledMessageCompanion(function02);
                Object objICustomTabsCallback_Parcel10 = composer2.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel10 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel10 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$7$1
                        @Override // kotlin.jvm.functions.Function1
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            Intrinsics.checkNotNullParameter(disposableEffectScope, "");
                            final Function0<Unit> function03 = function02;
                            return new DisposableEffectResult() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$7$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void dispose() {
                                    function03.invoke();
                                }
                            };
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    composer2.FlutterError(objICustomTabsCallback_Parcel10);
                }
                composer2.Messages_gKt();
                EffectsKt.IsEnabledMessageCompanion(unit, (Function1) objICustomTabsCallback_Parcel10, composer2);
                composer2.Messages_gKt();
                composer2.ToggleMessageCompanion();
                composer2.Messages_gKt();
                composer2.Messages_gKt();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }
        }), composerFlutterError, MutableTransitionState.FlutterError | 196608 | (i & 14), 18);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda12.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt.MessageFrame.2
                public final void invoke(Composer composer2, int i3) {
                    MessageFrameKt.MessageFrame(mutableTransitionState, inAppMessageSettings, gestureTracker, function1, function0, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    private static final Activity findActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getMessageFrameWidthInDp(Density density, int i, InAppMessageSettings inAppMessageSettings) {
        return density.a_(Math.min((i * inAppMessageSettings.getWidth()) / 100, inAppMessageSettings.getMaxWidth()));
    }
}
