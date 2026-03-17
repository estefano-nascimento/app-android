package androidx.compose.material3;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nR+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\nR+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\f\u0010\u000f\"\u0004\b\f\u0010\n"}, d2 = {"Landroidx/compose/material3/Listener;", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "Landroidx/compose/runtime/State;", "", "<init>", "()V", "p0", "", "onAccessibilityStateChanged", "(Z)V", "onTouchExplorationStateChanged", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableState;", "FlutterError", "()Z", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class Listener implements AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener, State<Boolean> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    public Listener() {
        Boolean bool = Boolean.FALSE;
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean FlutterError() {
        return ((Boolean) this.FlutterError.IsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean ColorUtilsCompanion() {
        return ((Boolean) this.ColorUtilsCompanion.IsEnabledMessage()).booleanValue();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean p0) {
        IsEnabledMessage(p0);
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean p0) {
        ColorUtilsCompanion(p0);
    }

    final void IsEnabledMessage(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }

    final void ColorUtilsCompanion(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    @Override // androidx.compose.runtime.State
    public final /* synthetic */ Boolean IsEnabledMessage() {
        return Boolean.valueOf(FlutterError() && ColorUtilsCompanion());
    }
}
