package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class MotionHelper extends ConstraintHelper implements Animatable, MotionLayout.TransitionListener {
    boolean ColorUtils;
    protected View[] ColorUtilsCompanion;
    boolean FlutterError;
    private float IsEnabledMessageCompanion;

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public final void ColorUtils(float f) {
    }

    public void setProgress(View view, float f) {
    }

    public MotionHelper(Context context) {
        super(context);
        this.FlutterError = false;
        this.ColorUtils = false;
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.FlutterError = false;
        this.ColorUtils = false;
        ColorUtilsCompanion(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.FlutterError = false;
        this.ColorUtils = false;
        ColorUtilsCompanion(attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(AttributeSet attributeSet) {
        super.ColorUtilsCompanion(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ActivityComposeUtilsKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11invokeinlinedonDispose1) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getBoolean(index, this.FlutterError);
                } else if (index == R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResultkey1) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getBoolean(index, this.ColorUtils);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f) {
        this.IsEnabledMessageCompanion = f;
        int i = 0;
        if (this.ToggleMessage > 0) {
            this.ColorUtilsCompanion = ColorUtilsCompanion((ConstraintLayout) getParent());
            while (i < this.ToggleMessage) {
                setProgress(this.ColorUtilsCompanion[i], f);
                i++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt = viewGroup.getChildAt(i);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f);
            }
            i++;
        }
    }
}
