package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "", "Landroid/view/DragEvent;", "p0", "<init>", "(Landroid/view/DragEvent;)V", "FlutterError", "Landroid/view/DragEvent;", "IsEnabledMessage", "()Landroid/view/DragEvent;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DragAndDropEvent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DragEvent ColorUtils;

    public DragAndDropEvent(DragEvent dragEvent) {
        this.ColorUtils = dragEvent;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final DragEvent getColorUtils() {
        return this.ColorUtils;
    }
}
