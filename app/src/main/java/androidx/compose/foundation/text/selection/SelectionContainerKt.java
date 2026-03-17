package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\t\u001aJ\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"DisableSelection", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionContainer", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selection", "Landroidx/compose/foundation/text/selection/Selection;", "onSelectionChange", "Lkotlin/Function1;", "children", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/Selection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionContainerKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ColorUtils(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(-1075498320);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
            Selection selection = (Selection) mutableState.getIsEnabledMessage();
            composerFlutterError.IsEnabledMessage(-1349159852);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(mutableState);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function1) new Function1<Selection, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Selection selection2) {
                        FlutterError(selection2);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(Selection selection2) {
                        mutableState.IsEnabledMessage(selection2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            ColorUtilsCompanion(modifier, selection, (Function1) objICustomTabsCallback_Parcel2, function2, composerFlutterError, (i3 & 14) | ((i3 << 6) & 7168), 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SelectionContainerKt.ColorUtils(modifier, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    public static final void IsEnabledMessage(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(336063542);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(SelectionRegistrarKt.ColorUtilsCompanion(), null, true), function2, composerFlutterError, (i2 << 3) & 112);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$DisableSelection$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SelectionContainerKt.IsEnabledMessage(function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final void ColorUtilsCompanion(final Modifier modifier, final Selection selection, final Function1<? super Selection, Unit> function1, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(2078139907);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(selection) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i3 & 5851) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            SelectionRegistrarImpl.Companion companion = SelectionRegistrarImpl.INSTANCE;
            SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) RememberSaveableKt.ColorUtilsCompanion(new Object[0], SelectionRegistrarImpl.Companion.FlutterError(), null, new Function0<SelectionRegistrarImpl>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$registrarImpl$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final SelectionRegistrarImpl invoke() {
                    return new SelectionRegistrarImpl();
                }
            }, composerFlutterError, 4);
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new SelectionManager(selectionRegistrarImpl);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final SelectionManager selectionManager = (SelectionManager) objICustomTabsCallback_Parcel;
            selectionManager.ArtificialStackFrames = (HapticFeedback) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.Messages_gKt());
            selectionManager.IsEnabledMessageCompanion = (ClipboardManager) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.ColorUtils());
            selectionManager.ICustomTabsCallback = (TextToolbar) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApiCompanioncodec2());
            selectionManager.WakelockPlusApiCompanionExternalSyntheticLambda1 = function1;
            selectionManager.FlutterError.IsEnabledMessage(selection);
            if (selection != null) {
                selectionManager.FlutterError();
            }
            composerFlutterError.IsEnabledMessage(605522716);
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(SelectionRegistrarKt.ColorUtilsCompanion(), selectionRegistrarImpl, true), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 935424596, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtils(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer2, int i5) {
                    Selection isEnabledMessage;
                    if ((i5 & 11) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    Modifier modifier2 = modifier;
                    final SelectionManager selectionManager2 = selectionManager;
                    Modifier.Companion companionColorUtils = Modifier.INSTANCE;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$1
                        public final void ColorUtils() {
                            selectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda0();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            ColorUtils();
                            return Unit.INSTANCE;
                        }

                        {
                            super(0);
                        }
                    };
                    if (selectionManager2.ToggleMessage()) {
                        companionColorUtils = SuspendingPointerInputFilterKt.ColorUtils(companionColorUtils, Unit.INSTANCE, new SelectionManager$onClearSelectionRequested$1(selectionManager2, function0, null));
                    }
                    Modifier modifierFlutterError = modifier2.FlutterError(KeyInputModifierKt.FlutterError(SelectionGesturesKt.IsEnabledMessageCompanion(FocusableKt.IsEnabledMessageCompanion(FocusChangedModifierKt.ColorUtils(FocusRequesterModifierKt.IsEnabledMessageCompanion(OnGloballyPositionedModifierKt.FlutterError(companionColorUtils, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$2
                        public final void FlutterError(LayoutCoordinates layoutCoordinates) {
                            SelectionManager selectionManager3 = selectionManager2;
                            selectionManager3.IsEnabledMessage = layoutCoordinates;
                            if (!selectionManager3.ToggleMessage() || selectionManager3.FlutterError.getIsEnabledMessage() == null) {
                                return;
                            }
                            Offset offsetColorUtilsCompanion = layoutCoordinates != null ? Offset.ColorUtilsCompanion(LayoutCoordinatesKt.ToggleMessage(layoutCoordinates)) : null;
                            if (Intrinsics.areEqual(selectionManager3.WakelockPlusApiCompanionExternalSyntheticLambda0, offsetColorUtilsCompanion)) {
                                return;
                            }
                            selectionManager3.WakelockPlusApiCompanionExternalSyntheticLambda0 = offsetColorUtilsCompanion;
                            selectionManager3.FlutterError();
                            selectionManager3.IsEnabledMessageCompanion();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                            FlutterError(layoutCoordinates);
                            return Unit.INSTANCE;
                        }

                        {
                            super(1);
                        }
                    }), selectionManager2.ToggleMessageCompanion), new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$3
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(FocusState focusState) {
                            ColorUtils(focusState);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtils(FocusState focusState) {
                            if (!focusState.IsEnabledMessage() && selectionManager2.ToggleMessage()) {
                                selectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda0();
                            }
                            selectionManager2.IsEnabledMessage(focusState.IsEnabledMessage());
                        }

                        {
                            super(1);
                        }
                    }), true, null), new Function1<Boolean, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$4
                        public final void ColorUtils(boolean z) {
                            selectionManager2.ColorUtils(z);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Boolean bool) {
                            ColorUtils(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        {
                            super(1);
                        }
                    }), new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$5
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                            return ColorUtilsCompanion(keyEvent.ColorUtils);
                        }

                        public final Boolean ColorUtilsCompanion(android.view.KeyEvent keyEvent) {
                            boolean z;
                            if (SelectionManager_androidKt.ColorUtils(keyEvent)) {
                                selectionManager2.IsEnabledMessage();
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        {
                            super(1);
                        }
                    }).FlutterError((selectionManager2.WakelockPlusApiCompanion() == null || !selectionManager2.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() || (isEnabledMessage = selectionManager2.FlutterError.getIsEnabledMessage()) == null || Intrinsics.areEqual(isEnabledMessage.getFlutterError(), isEnabledMessage.getColorUtilsCompanion())) ? Modifier.INSTANCE : SelectionManager_androidKt.ColorUtils(Modifier.INSTANCE, selectionManager2)));
                    final Function2<Composer, Integer, Unit> function22 = function2;
                    final SelectionManager selectionManager3 = selectionManager;
                    SimpleLayoutKt.ColorUtilsCompanion(modifierFlutterError, ComposableLambdaKt.ColorUtilsCompanion(composer2, 1375295262, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            IsEnabledMessageCompanion(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessageCompanion(Composer composer3, int i6) {
                            Selection isEnabledMessage2;
                            Selection isEnabledMessage3;
                            Function0<Offset> function02;
                            ResolvedTextDirection flutterError;
                            if ((i6 & 11) == 2 && composer3.ICustomTabsServiceDefault()) {
                                composer3.ICustomTabsCallbackStub();
                                return;
                            }
                            function22.invoke(composer3, 0);
                            if (!selectionManager3.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() || !selectionManager3.ToggleMessage() || (isEnabledMessage2 = selectionManager3.FlutterError.getIsEnabledMessage()) == null || Intrinsics.areEqual(isEnabledMessage2.getFlutterError(), isEnabledMessage2.getColorUtilsCompanion()) || (isEnabledMessage3 = selectionManager3.FlutterError.getIsEnabledMessage()) == null) {
                                return;
                            }
                            final SelectionManager selectionManager4 = selectionManager3;
                            List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE});
                            int size = listListOf.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                final boolean zBooleanValue = ((Boolean) listListOf.get(i7)).booleanValue();
                                composer3.IsEnabledMessage(1157296644);
                                boolean zIsEnabledMessageCompanion = composer3.IsEnabledMessageCompanion(Boolean.valueOf(zBooleanValue));
                                TextDragObserver textDragObserverICustomTabsCallback_Parcel = composer3.ICustomTabsCallback_Parcel();
                                if (zIsEnabledMessageCompanion || textDragObserverICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                                    textDragObserverICustomTabsCallback_Parcel = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1
                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void ColorUtilsCompanion() {
                                            LayoutCoordinates layoutCoordinatesColorUtilsCompanion;
                                            Offset offsetWakelockPlusApi = zBooleanValue ? selectionManager4.WakelockPlusApi() : selectionManager4.ToggleMessageCompanion();
                                            if (offsetWakelockPlusApi != null) {
                                                long j = offsetWakelockPlusApi.ColorUtils;
                                                Selection isEnabledMessage4 = selectionManager4.FlutterError.getIsEnabledMessage();
                                                if (isEnabledMessage4 == null) {
                                                    return;
                                                }
                                                Selectable selectable = selectionManager4._BOUNDARY.IsEnabledMessage.get(Long.valueOf((zBooleanValue ? isEnabledMessage4.getFlutterError() : isEnabledMessage4.getColorUtilsCompanion()).getIsEnabledMessage()));
                                                if (selectable == null || (layoutCoordinatesColorUtilsCompanion = selectable.ColorUtilsCompanion()) == null) {
                                                    return;
                                                }
                                                long jColorUtils = selectable.ColorUtils(isEnabledMessage4, zBooleanValue);
                                                if (OffsetKt.ColorUtilsCompanion(jColorUtils)) {
                                                    return;
                                                }
                                                long jIsEnabledMessage = SelectionHandlesKt.IsEnabledMessage(jColorUtils);
                                                SelectionManager selectionManager5 = selectionManager4;
                                                selectionManager5.ColorUtils(Offset.ColorUtilsCompanion(selectionManager5.WakelockPlusApiCodec().IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, jIsEnabledMessage)));
                                                selectionManager4.IsEnabledMessageCompanion(zBooleanValue ? Handle.SelectionStart : Handle.SelectionEnd);
                                                SelectionManager selectionManager6 = selectionManager4;
                                                selectionManager6.ICustomTabsCallbackDefault = false;
                                                selectionManager6.IsEnabledMessageCompanion();
                                            }
                                        }

                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void ColorUtils(long p0) {
                                            if (selectionManager4.WakelockPlusApiCompanion() == null) {
                                                return;
                                            }
                                            Selection isEnabledMessage4 = selectionManager4.FlutterError.getIsEnabledMessage();
                                            Intrinsics.checkNotNull(isEnabledMessage4);
                                            Selectable selectable = selectionManager4._BOUNDARY.IsEnabledMessage.get(Long.valueOf((zBooleanValue ? isEnabledMessage4.getFlutterError() : isEnabledMessage4.getColorUtilsCompanion()).getIsEnabledMessage()));
                                            if (selectable == null) {
                                                throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds".toString());
                                            }
                                            Selectable selectable2 = selectable;
                                            LayoutCoordinates layoutCoordinatesColorUtilsCompanion = selectable2.ColorUtilsCompanion();
                                            if (layoutCoordinatesColorUtilsCompanion == null) {
                                                throw new IllegalStateException("Current selectable should have layout coordinates.".toString());
                                            }
                                            long jColorUtils = selectable2.ColorUtils(isEnabledMessage4, zBooleanValue);
                                            if (OffsetKt.ColorUtilsCompanion(jColorUtils)) {
                                                return;
                                            }
                                            long jIsEnabledMessage = SelectionHandlesKt.IsEnabledMessage(jColorUtils);
                                            SelectionManager selectionManager5 = selectionManager4;
                                            selectionManager5.IsEnabledMessage(selectionManager5.WakelockPlusApiCodec().IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, jIsEnabledMessage));
                                            SelectionManager selectionManager6 = selectionManager4;
                                            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                                            selectionManager6.IsEnabledMessageCompanion(Offset.Companion.IsEnabledMessageCompanion());
                                        }

                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void FlutterError(long p0) {
                                            if (selectionManager4.WakelockPlusApiCompanion() == null) {
                                                return;
                                            }
                                            SelectionManager selectionManager5 = selectionManager4;
                                            selectionManager5.IsEnabledMessageCompanion(Offset.ColorUtils(selectionManager5.Messages_gKt(), p0));
                                            long jColorUtils = Offset.ColorUtils(selectionManager4.ColorUtils(), selectionManager4.Messages_gKt());
                                            SelectionManager selectionManager6 = selectionManager4;
                                            Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(jColorUtils);
                                            long jColorUtils2 = selectionManager4.ColorUtils();
                                            boolean z = zBooleanValue;
                                            SelectionAdjustment.Companion companion2 = SelectionAdjustment.INSTANCE;
                                            if (selectionManager6.IsEnabledMessage(offsetColorUtilsCompanion.ColorUtils, jColorUtils2, z, SelectionAdjustment.Companion.FlutterError())) {
                                                selectionManager4.IsEnabledMessage(jColorUtils);
                                                SelectionManager selectionManager7 = selectionManager4;
                                                Offset.Companion companion3 = Offset.ColorUtilsCompanion;
                                                selectionManager7.IsEnabledMessageCompanion(Offset.Companion.IsEnabledMessageCompanion());
                                            }
                                        }

                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void IsEnabledMessage() {
                                            SelectionManager selectionManager5 = selectionManager4;
                                            selectionManager5.ICustomTabsCallbackDefault = true;
                                            selectionManager5.IsEnabledMessageCompanion();
                                            selectionManager4.IsEnabledMessageCompanion((Handle) null);
                                            selectionManager4.ColorUtils((Offset) null);
                                        }

                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void IsEnabledMessageCompanion() {
                                            SelectionManager selectionManager5 = selectionManager4;
                                            selectionManager5.ICustomTabsCallbackDefault = true;
                                            selectionManager5.IsEnabledMessageCompanion();
                                            selectionManager4.IsEnabledMessageCompanion((Handle) null);
                                            selectionManager4.ColorUtils((Offset) null);
                                        }

                                        @Override // androidx.compose.foundation.text.TextDragObserver
                                        public final void FlutterError() {
                                            SelectionManager selectionManager5 = selectionManager4;
                                            selectionManager5.ICustomTabsCallbackDefault = true;
                                            selectionManager5.IsEnabledMessageCompanion();
                                            selectionManager4.IsEnabledMessageCompanion((Handle) null);
                                            selectionManager4.ColorUtils((Offset) null);
                                        }
                                    };
                                    composer3.FlutterError(textDragObserverICustomTabsCallback_Parcel);
                                }
                                composer3.Messages_gKt();
                                TextDragObserver textDragObserver = (TextDragObserver) textDragObserverICustomTabsCallback_Parcel;
                                composer3.IsEnabledMessage(1157296644);
                                boolean zIsEnabledMessageCompanion2 = composer3.IsEnabledMessageCompanion(Boolean.valueOf(zBooleanValue));
                                Object objICustomTabsCallback_Parcel2 = composer3.ICustomTabsCallback_Parcel();
                                if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                                    if (zBooleanValue) {
                                        function02 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$1
                                            public final long IsEnabledMessage() {
                                                Offset offsetWakelockPlusApi = selectionManager4.WakelockPlusApi();
                                                if (offsetWakelockPlusApi == null) {
                                                    Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                                                    return Offset.Companion.ColorUtilsCompanion();
                                                }
                                                return offsetWakelockPlusApi.ColorUtils;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final /* synthetic */ Offset invoke() {
                                                return Offset.ColorUtilsCompanion(IsEnabledMessage());
                                            }

                                            {
                                                super(0);
                                            }
                                        };
                                    } else {
                                        function02 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$2
                                            public final long ColorUtils() {
                                                Offset offsetToggleMessageCompanion = selectionManager4.ToggleMessageCompanion();
                                                if (offsetToggleMessageCompanion == null) {
                                                    Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                                                    return Offset.Companion.ColorUtilsCompanion();
                                                }
                                                return offsetToggleMessageCompanion.ColorUtils;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final /* synthetic */ Offset invoke() {
                                                return Offset.ColorUtilsCompanion(ColorUtils());
                                            }

                                            {
                                                super(0);
                                            }
                                        };
                                    }
                                    objICustomTabsCallback_Parcel2 = function02;
                                    composer3.FlutterError(objICustomTabsCallback_Parcel2);
                                }
                                composer3.Messages_gKt();
                                Function0 function03 = (Function0) objICustomTabsCallback_Parcel2;
                                if (zBooleanValue) {
                                    flutterError = isEnabledMessage3.getFlutterError().getFlutterError();
                                } else {
                                    flutterError = isEnabledMessage3.getColorUtilsCompanion().getFlutterError();
                                }
                                AndroidSelectionHandles_androidKt.FlutterError(new SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0(function03), zBooleanValue, flutterError, isEnabledMessage3.getIsEnabledMessageCompanion(), SuspendingPointerInputFilterKt.ColorUtils(Modifier.INSTANCE, textDragObserver, new SelectionContainerKt$SelectionContainer$3$1$1$1$1$1(textDragObserver, null)), composer3, 0);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }
                    }), composer2, 48, 0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 48);
            composerFlutterError.Messages_gKt();
            EffectsKt.IsEnabledMessageCompanion(selectionManager, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final SelectionManager selectionManager2 = selectionManager;
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$4$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            selectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda0();
                            selectionManager2.IsEnabledMessage(false);
                        }
                    };
                }

                {
                    super(1);
                }
            }, composerFlutterError);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$5
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    SelectionContainerKt.ColorUtilsCompanion(modifier2, selection, function1, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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
