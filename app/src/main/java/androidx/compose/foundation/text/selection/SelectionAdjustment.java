package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "p0", "Landroidx/compose/foundation/text/selection/Selection;", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Landroidx/compose/foundation/text/selection/Selection;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SelectionAdjustment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    Selection IsEnabledMessage(SelectionLayout p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\b"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionAdjustment$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "ColorUtilsCompanion", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "ColorUtils", "()Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final SelectionAdjustment FlutterError = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            public final Selection IsEnabledMessage(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.IsEnabledMessageCompanion(selectionLayout);
            }
        };

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final SelectionAdjustment ColorUtils = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda1
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            public final Selection IsEnabledMessage(SelectionLayout selectionLayout) {
                return SelectionAdjustmentKt.IsEnabledMessage(SelectionAdjustment.Companion.FlutterError.IsEnabledMessage(selectionLayout), selectionLayout);
            }
        };

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private static final SelectionAdjustment IsEnabledMessage = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda2
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            public final Selection IsEnabledMessage(SelectionLayout selectionLayout) {
                return SelectionAdjustmentKt.IsEnabledMessageCompanion(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1$1
                    @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                    public final long FlutterError(SelectableInfo selectableInfo, int i) {
                        return selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCodec(i);
                    }
                });
            }
        };

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private static final SelectionAdjustment ColorUtilsCompanion = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda3
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            public final Selection IsEnabledMessage(SelectionLayout selectionLayout) {
                return SelectionAdjustmentKt.IsEnabledMessageCompanion(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1$1
                    @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                    public final long FlutterError(SelectableInfo selectableInfo, int i) {
                        return StringHelpersKt.IsEnabledMessageCompanion(selectableInfo.ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils(), i);
                    }
                });
            }
        };

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final SelectionAdjustment IsEnabledMessageCompanion = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda4
            @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
            public final Selection IsEnabledMessage(SelectionLayout selectionLayout) {
                return SelectionAdjustment.Companion.ColorUtilsCompanion(selectionLayout);
            }
        };

        private Companion() {
        }

        public static /* synthetic */ Selection IsEnabledMessageCompanion(SelectionLayout selectionLayout) {
            SelectableInfo selectableInfoWakelockPlusApi = selectionLayout.WakelockPlusApi();
            int colorUtils = selectionLayout.WakelockPlusApi().getColorUtils();
            Selection.AnchorInfo anchorInfo = new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfoWakelockPlusApi.ToggleMessageCompanion, colorUtils), colorUtils, selectableInfoWakelockPlusApi.IsEnabledMessage);
            SelectableInfo selectableInfoIsEnabledMessageCompanion = selectionLayout.IsEnabledMessageCompanion();
            int isEnabledMessageCompanion = selectionLayout.IsEnabledMessageCompanion().getIsEnabledMessageCompanion();
            return new Selection(anchorInfo, new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfoIsEnabledMessageCompanion.ToggleMessageCompanion, isEnabledMessageCompanion), isEnabledMessageCompanion, selectableInfoIsEnabledMessageCompanion.IsEnabledMessage), selectionLayout.ColorUtils() == CrossStatus.CROSSED);
        }

        public static /* synthetic */ Selection ColorUtilsCompanion(SelectionLayout selectionLayout) {
            Selection.AnchorInfo colorUtilsCompanion;
            Selection.AnchorInfo anchorInfoFlutterError;
            Selection.AnchorInfo flutterError;
            Selection.AnchorInfo colorUtilsCompanion2;
            Selection selectionMessages_gKt = selectionLayout.Messages_gKt();
            if (selectionMessages_gKt == null) {
                return IsEnabledMessage.IsEnabledMessage(selectionLayout);
            }
            if (selectionLayout.WakelockPlusApiCompanion()) {
                colorUtilsCompanion = selectionMessages_gKt.getFlutterError();
                anchorInfoFlutterError = SelectionAdjustmentKt.FlutterError(selectionLayout, selectionLayout.WakelockPlusApi(), colorUtilsCompanion);
                colorUtilsCompanion2 = selectionMessages_gKt.getColorUtilsCompanion();
                flutterError = anchorInfoFlutterError;
            } else {
                colorUtilsCompanion = selectionMessages_gKt.getColorUtilsCompanion();
                anchorInfoFlutterError = SelectionAdjustmentKt.FlutterError(selectionLayout, selectionLayout.IsEnabledMessageCompanion(), colorUtilsCompanion);
                flutterError = selectionMessages_gKt.getFlutterError();
                colorUtilsCompanion2 = anchorInfoFlutterError;
            }
            if (Intrinsics.areEqual(anchorInfoFlutterError, colorUtilsCompanion)) {
                return selectionMessages_gKt;
            }
            return SelectionAdjustmentKt.IsEnabledMessage(new Selection(flutterError, colorUtilsCompanion2, selectionLayout.ColorUtils() == CrossStatus.CROSSED || (selectionLayout.ColorUtils() == CrossStatus.COLLAPSED && flutterError.getColorUtilsCompanion() > colorUtilsCompanion2.getColorUtilsCompanion())), selectionLayout);
        }

        public static SelectionAdjustment IsEnabledMessageCompanion() {
            return IsEnabledMessage;
        }

        public static SelectionAdjustment IsEnabledMessage() {
            return ColorUtilsCompanion;
        }

        public static SelectionAdjustment ColorUtilsCompanion() {
            return FlutterError;
        }

        public static SelectionAdjustment FlutterError() {
            return IsEnabledMessageCompanion;
        }

        public static SelectionAdjustment ColorUtils() {
            return ColorUtils;
        }
    }
}
