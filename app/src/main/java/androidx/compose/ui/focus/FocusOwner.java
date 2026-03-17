package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u0013J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0010\u0010\u0015J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0016H&¢\u0006\u0004\b\f\u0010\u0017J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00188'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0006\u001a\u00020\u001b8&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0010\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u001d8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u001eø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusOwner;", "Landroidx/compose/ui/focus/FocusManager;", "", "p0", "p1", "", "FlutterError", "(ZZ)V", "Landroidx/compose/ui/input/key/KeyEvent;", "ColorUtilsCompanion", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z", "Landroidx/compose/ui/geometry/Rect;", "()Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "()V", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "Landroidx/compose/ui/focus/FocusTargetNode;", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/FocusTransactionManager;", "IsEnabledMessage", "()Landroidx/compose/ui/focus/FocusTransactionManager;", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface FocusOwner extends FocusManager {
    void ColorUtils();

    void ColorUtils(FocusPropertiesModifierNode p0);

    void ColorUtils(LayoutDirection layoutDirection);

    void ColorUtilsCompanion();

    boolean ColorUtilsCompanion(KeyEvent p0);

    /* JADX INFO: renamed from: FlutterError */
    Modifier getColorUtils();

    void FlutterError(boolean p0, boolean p1);

    boolean FlutterError(KeyEvent p0);

    /* JADX INFO: renamed from: IsEnabledMessage */
    FocusTransactionManager getIsEnabledMessage();

    Rect IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(FocusEventModifierNode p0);

    void IsEnabledMessageCompanion(FocusTargetNode p0);

    boolean IsEnabledMessageCompanion(RotaryScrollEvent p0);
}
