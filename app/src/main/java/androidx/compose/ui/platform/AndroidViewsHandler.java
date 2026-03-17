package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!R3\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#0\"j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#`$8\u0007¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R6\u0010&\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000f0\"j\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000f`$8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b)\u0010'"}, d2 = {"Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "p0", "", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "p1", "ColorUtils", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroid/graphics/Canvas;)V", "Landroid/view/View;", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "", "p2", "p3", "p4", "onLayout", "(ZIIII)V", "onMeasure", "(II)V", "requestLayout", "()V", "shouldDelayChildPressedState", "()Z", "Ljava/util/HashMap;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "IsEnabledMessage", "()Ljava/util/HashMap;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidViewsHandler extends ViewGroup {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HashMap<AndroidViewHolder, LayoutNode> FlutterError;
    private final HashMap<LayoutNode, AndroidViewHolder> IsEnabledMessage;

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas p0) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent p0) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View p0, View p1) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AndroidViewsHandler(Context context) {
        super(context);
        setClipChildren(false);
        this.FlutterError = new HashMap<>();
        this.IsEnabledMessage = new HashMap<>();
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        int i;
        if (View.MeasureSpec.getMode(p0) != 1073741824) {
            throw new IllegalArgumentException("widthMeasureSpec should be EXACTLY".toString());
        }
        if (View.MeasureSpec.getMode(p1) != 1073741824) {
            throw new IllegalArgumentException("heightMeasureSpec should be EXACTLY".toString());
        }
        setMeasuredDimension(View.MeasureSpec.getSize(p0), View.MeasureSpec.getSize(p1));
        for (AndroidViewHolder androidViewHolder : this.FlutterError.keySet()) {
            int i2 = androidViewHolder.ToggleMessage;
            if (i2 != Integer.MIN_VALUE && (i = androidViewHolder.ToggleMessageCompanion) != Integer.MIN_VALUE) {
                androidViewHolder.measure(i2, i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        for (AndroidViewHolder androidViewHolder : this.FlutterError.keySet()) {
            androidViewHolder.layout(androidViewHolder.getLeft(), androidViewHolder.getTop(), androidViewHolder.getRight(), androidViewHolder.getBottom());
        }
    }

    public static void ColorUtils(AndroidViewHolder p0, Canvas p1) {
        p0.draw(p1);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutNode layoutNode = this.FlutterError.get(childAt);
            if (childAt.isLayoutRequested() && layoutNode != null) {
                LayoutNode.IsEnabledMessage(layoutNode, false, false, 3);
            }
        }
    }

    public final HashMap<LayoutNode, AndroidViewHolder> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    public final HashMap<AndroidViewHolder, LayoutNode> IsEnabledMessage() {
        return this.FlutterError;
    }
}
