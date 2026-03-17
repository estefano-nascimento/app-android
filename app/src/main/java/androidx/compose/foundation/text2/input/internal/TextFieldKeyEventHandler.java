package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.DeadKeyCombiner;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyMapping;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0013\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/KeyEvent;", "p0", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p1", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p2", "Landroidx/compose/ui/focus/FocusManager;", "p3", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "p4", "", "ColorUtilsCompanion", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "", "FlutterError", "(Landroidx/compose/foundation/text2/input/internal/TextLayoutState;)Ljava/lang/Float;", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text/KeyMapping;", "Landroidx/compose/foundation/text/KeyMapping;", "ColorUtils", "Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelectionState;", "IsEnabledMessage", "Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelectionState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class TextFieldKeyEventHandler {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final TextFieldPreparedSelectionState FlutterError = new TextFieldPreparedSelectionState();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final DeadKeyCombiner IsEnabledMessageCompanion = new DeadKeyCombiner();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final KeyMapping ColorUtils = KeyMapping_androidKt.ColorUtilsCompanion();

    /* JADX WARN: Removed duplicated region for block: B:14:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ColorUtilsCompanion(android.view.KeyEvent r7, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r8, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r9, androidx.compose.ui.focus.FocusManager r10, androidx.compose.ui.platform.SoftwareKeyboardController r11) {
        /*
            r6 = this;
            androidx.compose.foundation.text2.input.TextFieldCharSequence r8 = r8.ColorUtils()
            long r10 = r8.getColorUtilsCompanion()
            boolean r8 = androidx.compose.ui.text.TextRange.ColorUtils(r10)
            r10 = 0
            if (r8 != 0) goto L96
            boolean r7 = androidx.compose.foundation.text.KeyEventHelpers_androidKt.ColorUtils(r7)
            if (r7 == 0) goto L96
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r7 = r9.WakelockPlusApiCompanion
            androidx.compose.foundation.text2.input.TextFieldCharSequence r7 = r7.ColorUtils()
            long r7 = r7.getColorUtilsCompanion()
            boolean r7 = androidx.compose.ui.text.TextRange.ColorUtils(r7)
            r8 = 1
            if (r7 != 0) goto L8d
            androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r7 = r9.WakelockPlusApiCompanion
            androidx.compose.foundation.text2.input.TextFieldState r11 = r7.IsEnabledMessageCompanion
            androidx.compose.foundation.text2.input.InputTransformation r7 = r7.ColorUtilsCompanion
            androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior r0 = androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text2.input.TextFieldCharSequence r1 = r11.FlutterError()
            androidx.compose.foundation.text2.input.internal.EditingBuffer r2 = r11.IsEnabledMessage
            androidx.compose.foundation.text2.input.internal.ChangeTracker r2 = r2.getFlutterError()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r2 = r2.IsEnabledMessage
            r2.FlutterError()
            androidx.compose.foundation.text2.input.internal.EditingBuffer r2 = r11.IsEnabledMessage
            int r3 = r2.WakelockPlusApiCompanion
            int r4 = r2.Messages_gKt
            long r3 = androidx.compose.ui.text.TextRangeKt.FlutterError(r3, r4)
            int r3 = androidx.compose.ui.text.TextRange.IsEnabledMessage(r3)
            int r4 = r2.WakelockPlusApiCompanion
            int r5 = r2.Messages_gKt
            long r4 = androidx.compose.ui.text.TextRangeKt.FlutterError(r4, r5)
            int r4 = androidx.compose.ui.text.TextRange.IsEnabledMessage(r4)
            r2.ColorUtilsCompanion(r3, r4)
            androidx.compose.foundation.text2.input.internal.EditingBuffer r2 = r11.IsEnabledMessage
            androidx.compose.foundation.text2.input.internal.ChangeTracker r2 = r2.getFlutterError()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r2 = r2.IsEnabledMessage
            int r2 = r2.ColorUtils
            if (r2 != 0) goto L8a
            long r2 = r1.getColorUtilsCompanion()
            androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r11.IsEnabledMessage
            int r5 = r4.WakelockPlusApiCompanion
            int r4 = r4.Messages_gKt
            long r4 = androidx.compose.ui.text.TextRangeKt.FlutterError(r5, r4)
            boolean r2 = androidx.compose.ui.text.TextRange.ColorUtils(r2, r4)
            if (r2 == 0) goto L8a
            androidx.compose.ui.text.TextRange r2 = r1.getIsEnabledMessageCompanion()
            androidx.compose.foundation.text2.input.internal.EditingBuffer r3 = r11.IsEnabledMessage
            androidx.compose.ui.text.TextRange r3 = r3.IsEnabledMessage()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L8d
        L8a:
            androidx.compose.foundation.text2.input.TextFieldState.IsEnabledMessage(r11, r1, r7, r8, r0)
        L8d:
            r9.FlutterError(r10)
            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r7 = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None
            r9.ColorUtilsCompanion(r7)
            r10 = r8
        L96:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler.ColorUtilsCompanion(android.view.KeyEvent, androidx.compose.foundation.text2.input.internal.TransformedTextFieldState, androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState, androidx.compose.ui.focus.FocusManager, androidx.compose.ui.platform.SoftwareKeyboardController):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.Float FlutterError(androidx.compose.foundation.text2.input.internal.TextLayoutState r3) {
        /*
            androidx.compose.ui.layout.LayoutCoordinates r0 = r3.IsEnabledMessage()
            r1 = 0
            if (r0 == 0) goto L3d
            boolean r2 = r0.Messages_gKt()
            if (r2 != 0) goto Le
            r0 = r1
        Le:
            if (r0 == 0) goto L3d
            androidx.compose.ui.layout.LayoutCoordinates r3 = r3.FlutterError()
            if (r3 == 0) goto L24
            boolean r2 = r3.Messages_gKt()
            if (r2 != 0) goto L1d
            r3 = r1
        L1d:
            if (r3 == 0) goto L24
            androidx.compose.ui.geometry.Rect r3 = androidx.compose.ui.layout.LayoutCoordinates.CC.ColorUtils(r3, r0)
            goto L25
        L24:
            r3 = r1
        L25:
            if (r3 == 0) goto L3d
            float r0 = r3.IsEnabledMessageCompanion
            float r1 = r3.ColorUtils
            float r0 = r0 - r1
            float r1 = r3.IsEnabledMessage
            float r3 = r3.FlutterError
            float r1 = r1 - r3
            long r0 = androidx.compose.ui.geometry.SizeKt.ColorUtils(r0, r1)
            float r3 = androidx.compose.ui.geometry.Size.FlutterError(r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldKeyEventHandler.FlutterError(androidx.compose.foundation.text2.input.internal.TextLayoutState):java.lang.Float");
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyCommand.values().length];
            try {
                iArr[KeyCommand.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyCommand.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KeyCommand.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KeyCommand.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KeyCommand.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KeyCommand.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[KeyCommand.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[KeyCommand.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[KeyCommand.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[KeyCommand.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[KeyCommand.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[KeyCommand.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[KeyCommand.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[KeyCommand.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[KeyCommand.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[KeyCommand.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[KeyCommand.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[KeyCommand.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[KeyCommand.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[KeyCommand.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[KeyCommand.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[KeyCommand.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[KeyCommand.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[KeyCommand.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[KeyCommand.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[KeyCommand.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[KeyCommand.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[KeyCommand.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[KeyCommand.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[KeyCommand.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[KeyCommand.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[KeyCommand.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[KeyCommand.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[KeyCommand.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
