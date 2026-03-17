package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class ButtonBarLayout extends LinearLayout {
    private int ColorUtilsCompanion;
    private boolean FlutterError;
    private boolean IsEnabledMessage;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ColorUtilsCompanion = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1);
        ViewCompat.IsEnabledMessage(this, context, R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.FlutterError = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            IsEnabledMessageCompanion(this.FlutterError);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r7, int r8) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ButtonBarLayout.onMeasure(int, int):void");
    }

    private void IsEnabledMessageCompanion(boolean z) {
        if (this.IsEnabledMessage != z) {
            if (!z || this.FlutterError) {
                this.IsEnabledMessage = z;
                setOrientation(z ? 1 : 0);
                setGravity(z ? 8388613 : 80);
                View viewFindViewById = findViewById(R.id.ITrustedWebActivityCallback);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    public void setAllowStacking(boolean z) {
        if (this.FlutterError != z) {
            this.FlutterError = z;
            if (!z && this.IsEnabledMessage) {
                IsEnabledMessageCompanion(false);
            }
            requestLayout();
        }
    }
}
