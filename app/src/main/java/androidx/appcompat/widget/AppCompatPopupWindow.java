package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.core.widget.PopupWindowCompat;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatPopupWindow extends PopupWindow {
    private static final boolean ColorUtils = false;
    private boolean IsEnabledMessageCompanion;

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FlutterError(context, attributeSet, i, 0);
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        FlutterError(context, attributeSet, i, i2);
    }

    private void FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(context, attributeSet, R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, i, i2);
        if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(R.styleable.MediaSessionCompatQueueItem1)) {
            ColorUtilsCompanion(tintTypedArrayColorUtils.ColorUtilsCompanion.getBoolean(R.styleable.MediaSessionCompatQueueItem1, false));
        }
        setBackgroundDrawable(tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.MediaSessionCompatQueueItem));
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (ColorUtils && this.IsEnabledMessageCompanion) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (ColorUtils && this.IsEnabledMessageCompanion) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (ColorUtils && this.IsEnabledMessageCompanion) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    private void ColorUtilsCompanion(boolean z) {
        if (ColorUtils) {
            this.IsEnabledMessageCompanion = z;
        } else {
            PopupWindowCompat.IsEnabledMessage(this, z);
        }
    }
}
