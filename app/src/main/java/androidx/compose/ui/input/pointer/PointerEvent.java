package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tR\u001d\u0010\u000e\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00168\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u001f\u0010\u0011\u001a\u00020\u00178\u0007@AX\u0087\fø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u0013\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEvent;", "", "", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "p0", "<init>", "(Ljava/util/List;)V", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "p1", "(Ljava/util/List;Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "Landroidx/compose/ui/input/pointer/PointerButtons;", "IsEnabledMessageCompanion", "I", "()I", "FlutterError", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;", "ColorUtilsCompanion", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "()Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "Landroidx/compose/ui/input/pointer/PointerEventType;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerEvent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    final InternalPointerEvent ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ColorUtils;
    private final List<PointerInputChange> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PointerEvent(java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r4, androidx.compose.ui.input.pointer.InternalPointerEvent r5) {
        /*
            r3 = this;
            r3.<init>()
            r3.IsEnabledMessage = r4
            r3.ColorUtilsCompanion = r5
            r0 = 0
            if (r5 == 0) goto L11
            androidx.compose.ui.input.pointer.PointerInputEvent r1 = r5.ColorUtils
            android.view.MotionEvent r1 = r1.getColorUtilsCompanion()
            goto L12
        L11:
            r1 = r0
        L12:
            r2 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.getButtonState()
            goto L1b
        L1a:
            r1 = r2
        L1b:
            int r1 = androidx.compose.ui.input.pointer.PointerButtons.IsEnabledMessageCompanion(r1)
            r3.FlutterError = r1
            if (r5 == 0) goto L2a
            androidx.compose.ui.input.pointer.PointerInputEvent r1 = r5.ColorUtils
            android.view.MotionEvent r1 = r1.getColorUtilsCompanion()
            goto L2b
        L2a:
            r1 = r0
        L2b:
            if (r1 == 0) goto L32
            int r1 = r1.getMetaState()
            goto L33
        L32:
            r1 = r2
        L33:
            int r1 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.FlutterError(r1)
            r3.IsEnabledMessageCompanion = r1
            if (r5 == 0) goto L41
            androidx.compose.ui.input.pointer.PointerInputEvent r5 = r5.ColorUtils
            android.view.MotionEvent r0 = r5.getColorUtilsCompanion()
        L41:
            if (r0 == 0) goto L83
            int r4 = r0.getActionMasked()
            if (r4 == 0) goto L7c
            r5 = 1
            if (r4 == r5) goto L75
            r5 = 2
            if (r4 == r5) goto L6e
            switch(r4) {
                case 5: goto L7c;
                case 6: goto L75;
                case 7: goto L6e;
                case 8: goto L67;
                case 9: goto L60;
                case 10: goto L59;
                default: goto L52;
            }
        L52:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.Messages_gKt()
            goto Lb2
        L59:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.IsEnabledMessage()
            goto Lb2
        L60:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ColorUtilsCompanion()
            goto Lb2
        L67:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ToggleMessage()
            goto Lb2
        L6e:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.FlutterError()
            goto Lb2
        L75:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.FlutterError()
            goto Lb2
        L7c:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ColorUtils()
            goto Lb2
        L83:
            int r5 = r4.size()
        L87:
            if (r2 >= r5) goto Lac
            java.lang.Object r0 = r4.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r0 = (androidx.compose.ui.input.pointer.PointerInputChange) r0
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.IsEnabledMessage(r0)
            if (r1 == 0) goto L9c
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.FlutterError()
            goto Lb2
        L9c:
            boolean r0 = androidx.compose.ui.input.pointer.PointerEventKt.FlutterError(r0)
            if (r0 == 0) goto La9
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.ColorUtils()
            goto Lb2
        La9:
            int r2 = r2 + 1
            goto L87
        Lac:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.INSTANCE
            int r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion.FlutterError()
        Lb2:
            r3.ColorUtils = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerEvent.<init>(java.util.List, androidx.compose.ui.input.pointer.InternalPointerEvent):void");
    }

    public PointerEvent(List<PointerInputChange> list) {
        this(list, null);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final InternalPointerEvent getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final List<PointerInputChange> ColorUtils() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
