package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {
    int ColorUtils;
    int IsEnabledMessage;
    View IsEnabledMessageCompanion;

    public Placeholder(Context context) {
        super(context);
        this.IsEnabledMessage = -1;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = 4;
        ColorUtils(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessage = -1;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = 4;
        ColorUtils(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.IsEnabledMessage = -1;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = 4;
        ColorUtils(attributeSet);
    }

    private void ColorUtils(AttributeSet attributeSet) {
        super.setVisibility(this.ColorUtils);
        this.IsEnabledMessage = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.MediaDescriptionCompatApi23Impl);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MediaMetadataCompatBuilder) {
                    this.IsEnabledMessage = typedArrayObtainStyledAttributes.getResourceId(index, this.IsEnabledMessage);
                } else if (index == R.styleable.RatingCompat) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getInt(index, this.ColorUtils);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds(Global.QUESTION, 0, 1, rect);
            canvas.drawText(Global.QUESTION, ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.IsEnabledMessage == i) {
            return;
        }
        View view = this.IsEnabledMessageCompanion;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.IsEnabledMessageCompanion.getLayoutParams()).IEngagementSignalsCallbackStubProxy = false;
            this.IsEnabledMessageCompanion = null;
        }
        this.IsEnabledMessage = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.ColorUtils = i;
    }
}
