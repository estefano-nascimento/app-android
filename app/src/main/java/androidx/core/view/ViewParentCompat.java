package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewParentCompat {
    private ViewParentCompat() {
    }

    public static boolean FlutterError(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof NestedScrollingParent2) {
            return ((NestedScrollingParent2) viewParent).onStartNestedScroll(view, view2, i, i2);
        }
        if (i2 != 0) {
            return false;
        }
        try {
            return Api21Impl.ColorUtils(viewParent, view, view2, i);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    public static void IsEnabledMessage(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedScrollAccepted(view, view2, i, i2);
        } else if (i2 == 0) {
            try {
                Api21Impl.IsEnabledMessageCompanion(viewParent, view, view2, i);
            } catch (AbstractMethodError unused) {
            }
        }
    }

    public static void ColorUtilsCompanion(ViewParent viewParent, View view, int i) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onStopNestedScroll(view, i);
        } else if (i == 0) {
            try {
                Api21Impl.IsEnabledMessage(viewParent, view);
            } catch (AbstractMethodError unused) {
            }
        }
    }

    public static void IsEnabledMessageCompanion(ViewParent viewParent, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (viewParent instanceof NestedScrollingParent3) {
            ((NestedScrollingParent3) viewParent).onNestedScroll(view, i, i2, i3, i4, i5, iArr);
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedScroll(view, i, i2, i3, i4, i5);
        } else if (i5 == 0) {
            try {
                Api21Impl.IsEnabledMessageCompanion(viewParent, view, i, i2, i3, i4);
            } catch (AbstractMethodError unused) {
            }
        }
    }

    public static void IsEnabledMessage(ViewParent viewParent, View view, int i, int i2, int[] iArr, int i3) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedPreScroll(view, i, i2, iArr, i3);
        } else if (i3 == 0) {
            try {
                Api21Impl.ColorUtilsCompanion(viewParent, view, i, i2, iArr);
            } catch (AbstractMethodError unused) {
            }
        }
    }

    public static boolean FlutterError(ViewParent viewParent, View view, float f, float f2, boolean z) {
        try {
            return Api21Impl.ColorUtils(viewParent, view, f, f2, z);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    public static boolean ColorUtils(ViewParent viewParent, View view, float f, float f2) {
        try {
            return Api21Impl.ColorUtils(viewParent, view, f, f2);
        } catch (AbstractMethodError unused) {
            return false;
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean ColorUtils(ViewParent viewParent, View view, View view2, int i) {
            return viewParent.onStartNestedScroll(view, view2, i);
        }

        static void IsEnabledMessageCompanion(ViewParent viewParent, View view, View view2, int i) {
            viewParent.onNestedScrollAccepted(view, view2, i);
        }

        static void IsEnabledMessage(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }

        static void IsEnabledMessageCompanion(ViewParent viewParent, View view, int i, int i2, int i3, int i4) {
            viewParent.onNestedScroll(view, i, i2, i3, i4);
        }

        static void ColorUtilsCompanion(ViewParent viewParent, View view, int i, int i2, int[] iArr) {
            viewParent.onNestedPreScroll(view, i, i2, iArr);
        }

        static boolean ColorUtils(ViewParent viewParent, View view, float f, float f2, boolean z) {
            return viewParent.onNestedFling(view, f, f2, z);
        }

        static boolean ColorUtils(ViewParent viewParent, View view, float f, float f2) {
            return viewParent.onNestedPreFling(view, f, f2);
        }
    }
}
