package androidx.compose.material3.internal;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.view.C0311ViewTreeLifecycleOwner;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\u0000\u001a\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0002\u0010\b\u001a+\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0013\b\b\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007H\u0083\b¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0015\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007X\u008a\u0084\u0002"}, d2 = {"ExposedDropdownMenuPopup", "", "onDismissRequest", "Lkotlin/Function0;", "popupPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SimpleStack", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "material3_release", "currentContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExposedDropdownMenuPopup_androidKt {
    public static final void ColorUtilsCompanion(Function0<Unit> function0, final PopupPositionProvider popupPositionProvider, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Function0<Unit> function02;
        int i3;
        final Function0<Unit> function03;
        boolean z;
        LayoutDirection layoutDirection;
        int i4;
        Object obj;
        Composer composerFlutterError = composer.FlutterError(-727958629);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            function02 = function0;
        } else if ((i & 6) == 0) {
            function02 = function0;
            i3 = (composerFlutterError.IsEnabledMessage((Object) function02) ? 4 : 2) | i;
        } else {
            function02 = function0;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(popupPositionProvider) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        int i6 = i3;
        if ((i6 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            function03 = i5 != 0 ? null : function02;
            View view = (View) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage());
            Density density = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
            LayoutDirection layoutDirection2 = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
            Object systemService = ((Context) composerFlutterError.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion())).getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            CompositionContext compositionContextColorUtils = ComposablesKt.ColorUtils(composerFlutterError);
            final State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function2, composerFlutterError, (i6 >> 6) & 14);
            UUID uuid = (UUID) RememberSaveableKt.ColorUtilsCompanion(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerFlutterError, 6);
            composerFlutterError.IsEnabledMessage(-246571105);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(accessibilityManager);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                z = true;
                layoutDirection = layoutDirection2;
                i4 = i6;
                final PopupLayout popupLayout = new PopupLayout(function03, view, popupPositionProvider, accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled(), density, uuid);
                popupLayout.setContent(compositionContextColorUtils, ComposableLambdaKt.FlutterError(-493861435, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        IsEnabledMessageCompanion(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(Composer composer2, int i7) {
                        if ((i7 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                            composer2.ICustomTabsCallbackStub();
                            return;
                        }
                        Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.1
                            public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtils(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }
                        }));
                        composer2.IsEnabledMessage(-2041182010);
                        boolean zIsEnabledMessage = composer2.IsEnabledMessage(popupLayout);
                        final PopupLayout popupLayout2 = popupLayout;
                        Object objICustomTabsCallback_Parcel2 = composer2.ICustomTabsCallback_Parcel();
                        if (zIsEnabledMessage || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel2 = (Function1) new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(IntSize intSize) {
                                    ColorUtils(intSize.ColorUtils);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(long j) {
                                    popupLayout2.m6setPopupContentSizefhxjrPA(IntSize.IsEnabledMessage(j));
                                    popupLayout2.FlutterError();
                                }

                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel2);
                        }
                        composer2.Messages_gKt();
                        Modifier modifierColorUtils = AlphaKt.ColorUtils(OnRemeasuredModifierKt.IsEnabledMessageCompanion(modifierFlutterError, (Function1) objICustomTabsCallback_Parcel2), popupLayout.IsEnabledMessageCompanion() ? 1.0f : 0.0f);
                        final State<Function2<Composer, Integer, Unit>> state = stateIsEnabledMessageCompanion;
                        ComposableLambda composableLambdaColorUtilsCompanion = ComposableLambdaKt.ColorUtilsCompanion(composer2, 1824588059, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.3
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                IsEnabledMessageCompanion(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(Composer composer3, int i8) {
                                if ((i8 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                                    composer3.ICustomTabsCallbackStub();
                                } else {
                                    ExposedDropdownMenuPopup_androidKt.ColorUtils(state).invoke(composer3, 0);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        });
                        composer2.IsEnabledMessage(437877758);
                        ExposedDropdownMenuPopup_androidKt$SimpleStack$1 exposedDropdownMenuPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                                int iMax;
                                int size = list.size();
                                int i8 = 0;
                                if (size == 0) {
                                    return measureScope.IsEnabledMessage(0, 0, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.1
                                        public final void ColorUtils(Placeable.PlacementScope placementScope) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                            ColorUtils(placementScope);
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                                if (size == 1) {
                                    final Placeable placeableColorUtilsCompanion = list.get(0).ColorUtilsCompanion(j);
                                    return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                            IsEnabledMessage(placementScope);
                                            return Unit.INSTANCE;
                                        }

                                        public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, 0);
                                        }

                                        {
                                            super(1);
                                        }
                                    });
                                }
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    arrayList.add(list.get(i9).ColorUtilsCompanion(j));
                                }
                                final ArrayList arrayList2 = arrayList;
                                int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                if (lastIndex >= 0) {
                                    int iMax2 = 0;
                                    iMax = 0;
                                    while (true) {
                                        Placeable placeable = (Placeable) arrayList2.get(i8);
                                        iMax2 = Math.max(iMax2, placeable.Messages_gKt);
                                        iMax = Math.max(iMax, placeable.IsEnabledMessage);
                                        if (i8 == lastIndex) {
                                            break;
                                        }
                                        i8++;
                                    }
                                    i8 = iMax2;
                                } else {
                                    iMax = 0;
                                }
                                return measureScope.IsEnabledMessage(i8, iMax, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$SimpleStack$1.3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        ColorUtilsCompanion(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                                        int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                                        if (lastIndex2 < 0) {
                                            return;
                                        }
                                        int i10 = 0;
                                        while (true) {
                                            Placeable.PlacementScope.IsEnabledMessage(placementScope, arrayList2.get(i10), 0, 0);
                                            if (i10 == lastIndex2) {
                                                return;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }
                                });
                            }

                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                                return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i8);
                            }

                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                                return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i8);
                            }

                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                                return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i8);
                            }

                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                                return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i8);
                            }
                        };
                        composer2.IsEnabledMessage(-1323940314);
                        int iFlutterError = ComposablesKt.FlutterError(composer2);
                        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                        ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
                        Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierColorUtils);
                        if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                            ComposablesKt.IsEnabledMessageCompanion();
                        }
                        composer2.ICustomTabsServiceStubProxy();
                        if (composer2.getICustomTabsCallbackStub()) {
                            composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                        } else {
                            composer2.IEngagementSignalsCallback();
                        }
                        Composer composerColorUtils = Updater.ColorUtils(composer2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils, exposedDropdownMenuPopup_androidKt$SimpleStack$1, ComposeUiNode.Companion.ColorUtilsCompanion());
                        ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                        ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                        }
                        function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                        composer2.IsEnabledMessage(2058660585);
                        composableLambdaColorUtilsCompanion.invoke(composer2, 6);
                        composer2.Messages_gKt();
                        composer2.ToggleMessageCompanion();
                        composer2.Messages_gKt();
                        composer2.Messages_gKt();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                }));
                composerFlutterError.FlutterError(popupLayout);
                obj = popupLayout;
            } else {
                z = true;
                layoutDirection = layoutDirection2;
                i4 = i6;
                obj = objICustomTabsCallback_Parcel;
            }
            final PopupLayout popupLayout2 = (PopupLayout) obj;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-246570114);
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(popupLayout2);
            int i7 = i4 & 14;
            boolean z2 = i7 == 4 ? z : false;
            final LayoutDirection layoutDirection3 = layoutDirection;
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(layoutDirection3);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage | z2 | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        PopupLayout popupLayout3 = popupLayout2;
                        popupLayout3.WakelockPlusApiCodec.addView(popupLayout3, popupLayout3.WakelockPlusApiCompanion);
                        popupLayout2.ColorUtils(function03, layoutDirection3);
                        final PopupLayout popupLayout4 = popupLayout2;
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                PopupLayout popupLayout5 = popupLayout4;
                                Composition composition = popupLayout5.IsEnabledMessage;
                                if (composition != null) {
                                    composition.FlutterError();
                                }
                                popupLayout5.IsEnabledMessage = null;
                                popupLayout5.requestLayout();
                                PopupLayout popupLayout6 = popupLayout4;
                                PopupLayout popupLayout7 = popupLayout6;
                                C0311ViewTreeLifecycleOwner.set(popupLayout7, null);
                                popupLayout6.FlutterError.getViewTreeObserver().removeOnGlobalLayoutListener(popupLayout6);
                                popupLayout6.WakelockPlusApiCodec.removeViewImmediate(popupLayout7);
                            }
                        };
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.IsEnabledMessageCompanion(popupLayout2, (Function1) objICustomTabsCallback_Parcel2, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-246569778);
            boolean zIsEnabledMessage2 = composerFlutterError.IsEnabledMessage(popupLayout2);
            if (i7 != 4) {
                z = false;
            }
            boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(layoutDirection3);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage2 | z | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$2$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        popupLayout2.ColorUtils(function03, layoutDirection3);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            EffectsKt.ColorUtils((Function0) objICustomTabsCallback_Parcel3, composerFlutterError);
            Modifier.Companion companion = Modifier.INSTANCE;
            composerFlutterError.IsEnabledMessage(-246569371);
            boolean zIsEnabledMessage3 = composerFlutterError.IsEnabledMessage(popupLayout2);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessage3 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        ColorUtils(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesP_ = layoutCoordinates.p_();
                        Intrinsics.checkNotNull(layoutCoordinatesP_);
                        long jToggleMessageCompanion = layoutCoordinatesP_.ToggleMessageCompanion();
                        long jToggleMessage = LayoutCoordinatesKt.ToggleMessage(layoutCoordinatesP_);
                        popupLayout2.setParentBounds(IntRectKt.IsEnabledMessageCompanion(IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(jToggleMessage)), MathKt.roundToInt(Offset.Messages_gKt(jToggleMessage))), jToggleMessageCompanion));
                        popupLayout2.FlutterError();
                    }

                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierFlutterError = OnGloballyPositionedModifierKt.FlutterError(companion, (Function1) objICustomTabsCallback_Parcel4);
            composerFlutterError.IsEnabledMessage(-246568902);
            boolean zIsEnabledMessage4 = composerFlutterError.IsEnabledMessage(popupLayout2);
            boolean zIsEnabledMessageCompanion4 = composerFlutterError.IsEnabledMessageCompanion(layoutDirection3);
            MeasurePolicy measurePolicyICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage4 | zIsEnabledMessageCompanion4) || measurePolicyICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                measurePolicyICustomTabsCallback_Parcel = new MeasurePolicy() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                        popupLayout2.setParentLayoutDirection(layoutDirection3);
                        return measureScope.IsEnabledMessage(0, 0, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1.1
                            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                ColorUtils(placementScope);
                                return Unit.INSTANCE;
                            }
                        });
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerFlutterError.FlutterError(measurePolicyICustomTabsCallback_Parcel);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            function03 = function02;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ExposedDropdownMenuPopup_androidKt.ColorUtilsCompanion(function03, popupPositionProvider, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    public static final /* synthetic */ Function2 ColorUtils(State state) {
        return (Function2) state.getIsEnabledMessage();
    }
}
