package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public class NestedScrollingChildHelper {
    public ViewParent ColorUtils;
    public boolean ColorUtilsCompanion;
    private int[] FlutterError;
    public ViewParent IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    public NestedScrollingChildHelper(View view) {
        this.IsEnabledMessageCompanion = view;
    }

    public final boolean IsEnabledMessage(int i, int i2) {
        if (ColorUtilsCompanion(i2)) {
            return true;
        }
        if (!this.ColorUtilsCompanion) {
            return false;
        }
        View view = this.IsEnabledMessageCompanion;
        for (ViewParent parent = this.IsEnabledMessageCompanion.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.FlutterError(parent, view, this.IsEnabledMessageCompanion, i, i2)) {
                if (i2 == 0) {
                    this.ColorUtils = parent;
                } else if (i2 == 1) {
                    this.IsEnabledMessage = parent;
                }
                ViewParentCompat.IsEnabledMessage(parent, view, this.IsEnabledMessageCompanion, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public final boolean IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParent;
        int i6;
        int i7;
        int[] iArr3;
        if (this.ColorUtilsCompanion) {
            if (i5 != 0) {
                viewParent = i5 != 1 ? null : this.IsEnabledMessage;
            } else {
                viewParent = this.ColorUtils;
            }
            if (viewParent == null) {
                return false;
            }
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    this.IsEnabledMessageCompanion.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (this.FlutterError == null) {
                        this.FlutterError = new int[2];
                    }
                    int[] iArr4 = this.FlutterError;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                ViewParentCompat.IsEnabledMessageCompanion(viewParent, this.IsEnabledMessageCompanion, i, i2, i3, i4, i5, iArr3);
                if (iArr != null) {
                    this.IsEnabledMessageCompanion.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
        }
        return false;
    }

    public final boolean ColorUtils(float f, float f2, boolean z) {
        ViewParent viewParent;
        if (!this.ColorUtilsCompanion || (viewParent = this.ColorUtils) == null) {
            return false;
        }
        return ViewParentCompat.FlutterError(viewParent, this.IsEnabledMessageCompanion, f, f2, z);
    }

    public final boolean IsEnabledMessage(float f, float f2) {
        ViewParent viewParent;
        if (!this.ColorUtilsCompanion || (viewParent = this.ColorUtils) == null) {
            return false;
        }
        return ViewParentCompat.ColorUtils(viewParent, this.IsEnabledMessageCompanion, f, f2);
    }

    public final boolean IsEnabledMessage(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParent;
        int i4;
        int i5;
        if (!this.ColorUtilsCompanion) {
            return false;
        }
        if (i3 != 0) {
            viewParent = i3 != 1 ? null : this.IsEnabledMessage;
        } else {
            viewParent = this.ColorUtils;
        }
        ViewParent viewParent2 = viewParent;
        if (viewParent2 == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.IsEnabledMessageCompanion.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.FlutterError == null) {
                this.FlutterError = new int[2];
            }
            iArr = this.FlutterError;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.IsEnabledMessage(viewParent2, this.IsEnabledMessageCompanion, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.IsEnabledMessageCompanion.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public final boolean ColorUtilsCompanion(int i) {
        ViewParent viewParent;
        if (i != 0) {
            viewParent = i != 1 ? null : this.IsEnabledMessage;
        } else {
            viewParent = this.ColorUtils;
        }
        return viewParent != null;
    }

    public final void ColorUtilsCompanion() {
        ViewParent viewParent = this.ColorUtils;
        if (viewParent != null) {
            ViewParentCompat.ColorUtilsCompanion(viewParent, this.IsEnabledMessageCompanion, 0);
            this.ColorUtils = null;
        }
    }

    public final void FlutterError(int i) {
        ViewParent viewParent;
        if (i != 0) {
            viewParent = i != 1 ? null : this.IsEnabledMessage;
        } else {
            viewParent = this.ColorUtils;
        }
        if (viewParent != null) {
            ViewParentCompat.ColorUtilsCompanion(viewParent, this.IsEnabledMessageCompanion, i);
            if (i == 0) {
                this.ColorUtils = null;
            } else if (i == 1) {
                this.IsEnabledMessage = null;
            }
        }
    }
}
