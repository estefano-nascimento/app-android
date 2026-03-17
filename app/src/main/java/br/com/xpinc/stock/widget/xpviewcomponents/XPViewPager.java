package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\"\u0010\u000e\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "p0", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "isTouchEnabled", "Z", "()Z", "setTouchEnabled", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPViewPager extends ViewPager {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private boolean isTouchEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.isTouchEnabled = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r5 != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r5 != false) goto L10;
     */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            boolean r1 = r4.isTouchEnabled
            r2 = 0
            if (r1 == 0) goto L25
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager.ToggleMessageCompanion
            int r1 = r1 + 81
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager.ToggleMessage = r3
            int r1 = r1 % r0
            boolean r5 = super.onTouchEvent(r5)
            if (r1 == 0) goto L21
            r1 = 1
            int r1 = r1 / r2
            if (r5 == 0) goto L25
            goto L23
        L21:
            if (r5 == 0) goto L25
        L23:
            r2 = 1
            goto L2e
        L25:
            int r5 = br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager.ToggleMessage
            int r5 = r5 + 71
            int r1 = r5 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager.ToggleMessageCompanion = r1
            int r5 = r5 % r0
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.isTouchEnabled) {
            int i2 = ToggleMessage + 11;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                super.onInterceptTouchEvent(p0);
                throw null;
            }
            if (super.onInterceptTouchEvent(p0)) {
                int i3 = ToggleMessageCompanion;
                int i4 = i3 + 97;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 65;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        }
        return false;
    }

    public final void setTouchEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isTouchEnabled = z;
        if (i3 == 0) {
            throw null;
        }
    }

    public final boolean isTouchEnabled() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isTouchEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
