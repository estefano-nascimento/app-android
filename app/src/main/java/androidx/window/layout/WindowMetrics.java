package androidx.window.layout;

import android.graphics.Rect;
import androidx.core.view.WindowInsetsCompat;
import androidx.window.core.Bounds;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0000\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/window/layout/WindowMetrics;", "", "Landroid/graphics/Rect;", "bounds", "Landroidx/core/view/WindowInsetsCompat;", "insets", "<init>", "(Landroid/graphics/Rect;Landroidx/core/view/WindowInsetsCompat;)V", "Landroidx/window/core/Bounds;", "_bounds", "_windowInsetsCompat", "(Landroidx/window/core/Bounds;Landroidx/core/view/WindowInsetsCompat;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "getWindowInsets", "()Landroidx/core/view/WindowInsetsCompat;", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/window/core/Bounds;", "Landroidx/core/view/WindowInsetsCompat;", "getBounds", "()Landroid/graphics/Rect;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowMetrics {
    private final Bounds _bounds;
    private final WindowInsetsCompat _windowInsetsCompat;

    public WindowMetrics(Bounds bounds, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(bounds, "");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "");
        this._bounds = bounds;
        this._windowInsetsCompat = windowInsetsCompat;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WindowMetrics(Rect rect, WindowInsetsCompat windowInsetsCompat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            windowInsetsCompat = new WindowInsetsCompat.Builder().IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(windowInsetsCompat, "");
        }
        this(rect, windowInsetsCompat);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowMetrics(Rect rect, WindowInsetsCompat windowInsetsCompat) {
        this(new Bounds(rect), windowInsetsCompat);
        Intrinsics.checkNotNullParameter(rect, "");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "");
    }

    public final Rect getBounds() {
        return this._bounds.toRect();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics( bounds=");
        sb.append(this._bounds);
        sb.append(", windowInsetsCompat=");
        sb.append(this._windowInsetsCompat);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        WindowMetrics windowMetrics = (WindowMetrics) other;
        return Intrinsics.areEqual(this._bounds, windowMetrics._bounds) && Intrinsics.areEqual(this._windowInsetsCompat, windowMetrics._windowInsetsCompat);
    }

    public final int hashCode() {
        return (this._bounds.hashCode() * 31) + this._windowInsetsCompat.hashCode();
    }

    /* JADX INFO: renamed from: getWindowInsets, reason: from getter */
    public final WindowInsetsCompat get_windowInsetsCompat() {
        return this._windowInsetsCompat;
    }
}
