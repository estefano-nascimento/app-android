package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionControllerKt {
    public static final /* synthetic */ Modifier ColorUtils(final SelectionRegistrar selectionRegistrar, final long j, final Function0 function0) {
        TextDragObserver textDragObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1
            public long ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            public long ColorUtils;

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void ColorUtilsCompanion() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void IsEnabledMessage() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                this.ColorUtils = Offset.Companion.IsEnabledMessageCompanion();
                Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                this.ColorUtilsCompanion = Offset.Companion.IsEnabledMessageCompanion();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void ColorUtils(long p0) {
                LayoutCoordinates layoutCoordinatesInvoke = function0.invoke();
                if (layoutCoordinatesInvoke != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    if (!layoutCoordinatesInvoke.Messages_gKt()) {
                        return;
                    }
                    SelectionAdjustment.Companion companion = SelectionAdjustment.INSTANCE;
                    selectionRegistrar2.FlutterError(layoutCoordinatesInvoke, p0, SelectionAdjustment.Companion.IsEnabledMessageCompanion(), true);
                    this.ColorUtils = p0;
                }
                if (SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar, j)) {
                    Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                    this.ColorUtilsCompanion = Offset.Companion.IsEnabledMessageCompanion();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void FlutterError(long p0) {
                LayoutCoordinates layoutCoordinatesInvoke = function0.invoke();
                if (layoutCoordinatesInvoke != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    long j2 = j;
                    if (layoutCoordinatesInvoke.Messages_gKt() && SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar2, j2)) {
                        long jColorUtils = Offset.ColorUtils(this.ColorUtilsCompanion, p0);
                        this.ColorUtilsCompanion = jColorUtils;
                        long jColorUtils2 = Offset.ColorUtils(this.ColorUtils, jColorUtils);
                        long j3 = this.ColorUtils;
                        SelectionAdjustment.Companion companion = SelectionAdjustment.INSTANCE;
                        if (selectionRegistrar2.FlutterError(layoutCoordinatesInvoke, jColorUtils2, j3, SelectionAdjustment.Companion.FlutterError(), true)) {
                            this.ColorUtils = jColorUtils2;
                            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                            this.ColorUtilsCompanion = Offset.Companion.IsEnabledMessageCompanion();
                        }
                    }
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void IsEnabledMessageCompanion() {
                if (SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar, j)) {
                    selectionRegistrar.IsEnabledMessage();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void FlutterError() {
                if (SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar, j)) {
                    selectionRegistrar.IsEnabledMessage();
                }
            }
        };
        return SelectionGesturesKt.IsEnabledMessage(Modifier.INSTANCE, new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            public long FlutterError;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                this.FlutterError = Offset.Companion.IsEnabledMessageCompanion();
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean IsEnabledMessageCompanion(long p0) {
                LayoutCoordinates layoutCoordinatesInvoke = function0.invoke();
                if (layoutCoordinatesInvoke == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j2 = j;
                if (!layoutCoordinatesInvoke.Messages_gKt() || !SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar2, j2)) {
                    return false;
                }
                long j3 = this.FlutterError;
                SelectionAdjustment.Companion companion = SelectionAdjustment.INSTANCE;
                if (!selectionRegistrar2.FlutterError(layoutCoordinatesInvoke, p0, j3, SelectionAdjustment.Companion.ColorUtilsCompanion(), false)) {
                    return true;
                }
                this.FlutterError = p0;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean IsEnabledMessageCompanion(long p0, SelectionAdjustment p1) {
                LayoutCoordinates layoutCoordinatesInvoke = function0.invoke();
                if (layoutCoordinatesInvoke == null) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j2 = j;
                if (!layoutCoordinatesInvoke.Messages_gKt()) {
                    return false;
                }
                selectionRegistrar2.FlutterError(layoutCoordinatesInvoke, p0, p1, false);
                this.FlutterError = p0;
                return SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar2, j2);
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean ColorUtilsCompanion(long p0, SelectionAdjustment p1) {
                LayoutCoordinates layoutCoordinatesInvoke = function0.invoke();
                if (layoutCoordinatesInvoke == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j2 = j;
                if (!layoutCoordinatesInvoke.Messages_gKt() || !SelectionRegistrarKt.IsEnabledMessageCompanion(selectionRegistrar2, j2)) {
                    return false;
                }
                if (!selectionRegistrar2.FlutterError(layoutCoordinatesInvoke, p0, this.FlutterError, p1, false)) {
                    return true;
                }
                this.FlutterError = p0;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final void ColorUtils() {
                selectionRegistrar.IsEnabledMessage();
            }
        }, textDragObserver);
    }
}
