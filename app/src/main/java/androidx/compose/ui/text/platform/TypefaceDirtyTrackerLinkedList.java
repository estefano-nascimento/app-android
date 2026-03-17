package androidx.compose.ui.text.platform;

import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e"}, d2 = {"Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "", "Landroidx/compose/runtime/State;", "p0", "p1", "<init>", "(Landroidx/compose/runtime/State;Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;)V", "ColorUtilsCompanion", "Ljava/lang/Object;", "IsEnabledMessage", "", "()Z", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "Landroidx/compose/runtime/State;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TypefaceDirtyTrackerLinkedList {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final State<Object> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TypefaceDirtyTrackerLinkedList ColorUtilsCompanion;

    public TypefaceDirtyTrackerLinkedList(State<? extends Object> state, TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList) {
        this.ColorUtils = state;
        this.ColorUtilsCompanion = typefaceDirtyTrackerLinkedList;
        this.IsEnabledMessage = state.IsEnabledMessage();
    }

    public final boolean ColorUtilsCompanion() {
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList;
        return this.ColorUtils.IsEnabledMessage() != this.IsEnabledMessage || ((typefaceDirtyTrackerLinkedList = this.ColorUtilsCompanion) != null && typefaceDirtyTrackerLinkedList.ColorUtilsCompanion());
    }
}
