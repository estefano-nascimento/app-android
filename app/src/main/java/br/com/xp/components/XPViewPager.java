package br.com.xp.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\"\u0010\u000e\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/components/XPViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "p0", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "isTouchEnabled", "Z", "()Z", "setTouchEnabled", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPViewPager extends ViewPager {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private boolean isTouchEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.isTouchEnabled = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.isTouchEnabled) {
            return false;
        }
        int i4 = WakelockPlusApi + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        boolean zOnTouchEvent = super.onTouchEvent(p0);
        if (i5 != 0) {
            int i6 = 3 / 0;
            if (!zOnTouchEvent) {
                return false;
            }
        } else if (!zOnTouchEvent) {
            return false;
        }
        int i7 = ToggleMessage + 55;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.isTouchEnabled || !super.onInterceptTouchEvent(p0)) {
            return false;
        }
        int i3 = ToggleMessage + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    public final void setTouchEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 97;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.isTouchEnabled = z;
        int i5 = i2 + 55;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isTouchEnabled() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 5;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.isTouchEnabled;
        int i4 = i2 + 3;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }
}
