package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEvent;", "", "", "p0", "", "Landroidx/compose/ui/input/pointer/PointerInputEventData;", "p1", "Landroid/view/MotionEvent;", "p2", "<init>", "(JLjava/util/List;Landroid/view/MotionEvent;)V", "IsEnabledMessageCompanion", "Landroid/view/MotionEvent;", "IsEnabledMessage", "()Landroid/view/MotionEvent;", "ColorUtilsCompanion", "Ljava/util/List;", "FlutterError", "()Ljava/util/List;", "ColorUtils", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerInputEvent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<PointerInputEventData> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MotionEvent ColorUtilsCompanion;

    public PointerInputEvent(long j, List<PointerInputEventData> list, MotionEvent motionEvent) {
        this.FlutterError = j;
        this.ColorUtils = list;
        this.ColorUtilsCompanion = motionEvent;
    }

    public final List<PointerInputEventData> FlutterError() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final MotionEvent getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
