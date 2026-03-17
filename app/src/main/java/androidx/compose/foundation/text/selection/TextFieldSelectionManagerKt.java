package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "p1", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "p2", "", "ColorUtils", "(ZLandroidx/compose/ui/text/style/ResolvedTextDirection;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;J)J", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Z)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionManagerKt {
    public static final void ColorUtils(final boolean z, final ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1344558920);
        composerFlutterError.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(Boolean.valueOf(z));
        boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(textFieldSelectionManager);
        TextDragObserver textDragObserverICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || textDragObserverICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            textDragObserverICustomTabsCallback_Parcel = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void ColorUtils(long p0) {
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void FlutterError() {
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void ColorUtilsCompanion() {
                    TextLayoutResultProxy isEnabledMessage;
                    textFieldSelectionManager.ColorUtilsCompanion(z ? Handle.SelectionStart : Handle.SelectionEnd);
                    long jIsEnabledMessage = SelectionHandlesKt.IsEnabledMessage(textFieldSelectionManager.IsEnabledMessage(z));
                    TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
                    if (textFieldState == null || (isEnabledMessage = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage()) == null) {
                        return;
                    }
                    long jColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(jIsEnabledMessage);
                    textFieldSelectionManager.ArtificialStackFrames = jColorUtilsCompanion;
                    textFieldSelectionManager.IsEnabledMessage(Offset.ColorUtilsCompanion(jColorUtilsCompanion));
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    Offset.Companion companion = Offset.ColorUtilsCompanion;
                    textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.Companion.IsEnabledMessageCompanion();
                    textFieldSelectionManager.ICustomTabsCallback = -1;
                    TextFieldState textFieldState2 = textFieldSelectionManager.ToggleMessageCompanion;
                    if (textFieldState2 != null) {
                        textFieldState2.ColorUtilsCompanion(true);
                    }
                    TextFieldSelectionManager.ColorUtils(textFieldSelectionManager, false);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void IsEnabledMessage() {
                    textFieldSelectionManager.ColorUtilsCompanion((Handle) null);
                    textFieldSelectionManager.IsEnabledMessage((Offset) null);
                    TextFieldSelectionManager.ColorUtils(textFieldSelectionManager, true);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void FlutterError(long p0) {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.ColorUtils(textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1, p0);
                    TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager;
                    textFieldSelectionManager3.IsEnabledMessage(Offset.ColorUtilsCompanion(Offset.ColorUtils(textFieldSelectionManager3.ArtificialStackFrames, textFieldSelectionManager.WakelockPlusApiCompanionExternalSyntheticLambda1)));
                    TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager;
                    TextFieldValue textFieldValueToggleMessage = textFieldSelectionManager4.ToggleMessage();
                    Offset offsetColorUtilsCompanion = textFieldSelectionManager.ColorUtilsCompanion();
                    Intrinsics.checkNotNull(offsetColorUtilsCompanion);
                    long j = offsetColorUtilsCompanion.ColorUtils;
                    boolean z2 = z;
                    SelectionAdjustment.Companion companion = SelectionAdjustment.INSTANCE;
                    TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager4, textFieldValueToggleMessage, j, false, z2, SelectionAdjustment.Companion.FlutterError(), true);
                    TextFieldSelectionManager.ColorUtils(textFieldSelectionManager, false);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void IsEnabledMessageCompanion() {
                    textFieldSelectionManager.ColorUtilsCompanion((Handle) null);
                    textFieldSelectionManager.IsEnabledMessage((Offset) null);
                    TextFieldSelectionManager.ColorUtils(textFieldSelectionManager, true);
                }
            };
            composerFlutterError.FlutterError(textDragObserverICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        TextDragObserver textDragObserver = (TextDragObserver) textDragObserverICustomTabsCallback_Parcel;
        int i2 = i << 3;
        AndroidSelectionHandles_androidKt.FlutterError(new OffsetProvider() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1
            @Override // androidx.compose.foundation.text.selection.OffsetProvider
            public final long FlutterError() {
                return textFieldSelectionManager.IsEnabledMessage(z);
            }
        }, z, resolvedTextDirection, TextRange.WakelockPlusApi(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage()), SuspendingPointerInputFilterKt.ColorUtils(Modifier.INSTANCE, textDragObserver, new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2(textDragObserver, null)), composerFlutterError, (i2 & 112) | (i2 & 896));
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TextFieldSelectionManagerKt.ColorUtils(z, resolvedTextDirection, textFieldSelectionManager, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final long ColorUtilsCompanion(TextFieldSelectionManager textFieldSelectionManager, long j) {
        int iMessages_gKt;
        TextLayoutResultProxy isEnabledMessage;
        TextDelegate textDelegate;
        AnnotatedString wakelockPlusApiCompanionExternalSyntheticLambda1;
        TextDelegate textDelegate2;
        Offset offsetColorUtilsCompanion = textFieldSelectionManager.ColorUtilsCompanion();
        if (offsetColorUtilsCompanion == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        long j2 = offsetColorUtilsCompanion.ColorUtils;
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        AnnotatedString wakelockPlusApiCompanionExternalSyntheticLambda12 = (textFieldState == null || (textDelegate2 = textFieldState.ICustomTabsServiceDefault) == null) ? null : textDelegate2.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        if (wakelockPlusApiCompanionExternalSyntheticLambda12 == null || wakelockPlusApiCompanionExternalSyntheticLambda12.length() == 0) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        Handle handleColorUtils = textFieldSelectionManager.ColorUtils();
        int i = handleColorUtils == null ? -1 : WhenMappings.$EnumSwitchMapping$0[handleColorUtils.ordinal()];
        if (i == -1) {
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        if (i == 1 || i == 2) {
            iMessages_gKt = TextRange.Messages_gKt(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iMessages_gKt = TextRange.IsEnabledMessage(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage());
        }
        TextFieldState textFieldState2 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState2 == null || (isEnabledMessage = textFieldState2.WakelockPlusApiCompanion.getIsEnabledMessage()) == null) {
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState3 == null || (textDelegate = textFieldState3.ICustomTabsServiceDefault) == null || (wakelockPlusApiCompanionExternalSyntheticLambda1 = textDelegate.getWakelockPlusApiCompanionExternalSyntheticLambda1()) == null) {
            Offset.Companion companion5 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        int iCoerceIn = RangesKt.coerceIn(textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(iMessages_gKt), 0, wakelockPlusApiCompanionExternalSyntheticLambda1.length());
        float fToggleMessage = Offset.ToggleMessage(isEnabledMessage.IsEnabledMessage(j2));
        TextLayoutResult colorUtilsCompanion = isEnabledMessage.getColorUtilsCompanion();
        int iWakelockPlusApiCompanion = colorUtilsCompanion.FlutterError.WakelockPlusApiCompanion(iCoerceIn);
        float fWakelockPlusApi = colorUtilsCompanion.FlutterError.WakelockPlusApi(iWakelockPlusApiCompanion);
        float fToggleMessage2 = colorUtilsCompanion.FlutterError.ToggleMessage(iWakelockPlusApiCompanion);
        float fCoerceIn = RangesKt.coerceIn(fToggleMessage, Math.min(fWakelockPlusApi, fToggleMessage2), Math.max(fWakelockPlusApi, fToggleMessage2));
        if (Math.abs(fToggleMessage - fCoerceIn) > IntSize.ColorUtilsCompanion(j) / 2) {
            Offset.Companion companion6 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = colorUtilsCompanion.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanion);
        return OffsetKt.ColorUtils(fCoerceIn, ((colorUtilsCompanion.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion) - fWakelockPlusApiCompanionExternalSyntheticLambda0) / 2.0f) + fWakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public static final boolean IsEnabledMessage(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        Rect rectColorUtilsCompanion;
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState != null) {
            LayoutCoordinates layoutCoordinates = textFieldState.IsEnabledMessage;
            if (layoutCoordinates == null || !layoutCoordinates.Messages_gKt()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null && (rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinates)) != null) {
                return SelectionManagerKt.ColorUtils(rectColorUtilsCompanion, textFieldSelectionManager.IsEnabledMessage(z));
            }
        }
        return false;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
