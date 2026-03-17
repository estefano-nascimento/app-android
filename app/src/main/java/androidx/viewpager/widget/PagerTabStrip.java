package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.google.android.flexbox.FlexItem;

/* JADX INFO: loaded from: classes6.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private int ArtificialStackFrames;
    private int CoroutineDebuggingKt;
    private int ICustomTabsCallback;
    private final Paint ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStubProxy;
    private final Rect ICustomTabsCallback_Parcel;
    private boolean Messages_gKt;
    private boolean ToggleMessage;
    private int ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private float WakelockPlusApiCodec;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private int _CREATION;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.ICustomTabsCallbackDefault = paint;
        this.ICustomTabsCallback_Parcel = new Rect();
        this._BOUNDARY = 255;
        this.WakelockPlusApi = false;
        this.ToggleMessage = false;
        int i = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanioncodec2 = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) ((3.0f * f) + 0.5f);
        this.ArtificialStackFrames = (int) ((6.0f * f) + 0.5f);
        this.CoroutineDebuggingKt = (int) (64.0f * f);
        this.ICustomTabsCallback = (int) ((16.0f * f) + 0.5f);
        this.ToggleMessageCompanion = (int) ((1.0f * f) + 0.5f);
        this._CREATION = (int) ((f * 32.0f) + 0.5f);
        this.ICustomTabsCallbackStubProxy = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(ColorUtilsCompanion());
        setWillNotDraw(false);
        this.FlutterError.setFocusable(true);
        this.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    PagerTabStrip.this.ColorUtilsCompanion.setCurrentItem(PagerTabStrip.this.ColorUtilsCompanion.IsEnabledMessage - 1);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        this.ColorUtils.setFocusable(true);
        this.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    PagerTabStrip.this.ColorUtilsCompanion.setCurrentItem(PagerTabStrip.this.ColorUtilsCompanion.IsEnabledMessage + 1);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        if (getBackground() == null) {
            this.WakelockPlusApi = true;
        }
    }

    public void setTabIndicatorColor(int i) {
        this.WakelockPlusApiCompanioncodec2 = i;
        this.ICustomTabsCallbackDefault.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), i));
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.ArtificialStackFrames;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.CoroutineDebuggingKt;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.ToggleMessage) {
            return;
        }
        this.WakelockPlusApi = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.ToggleMessage) {
            return;
        }
        this.WakelockPlusApi = (i & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.ToggleMessage) {
            return;
        }
        this.WakelockPlusApi = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.WakelockPlusApi = z;
        this.ToggleMessage = true;
        invalidate();
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    final int IsEnabledMessageCompanion() {
        return Math.max(super.IsEnabledMessageCompanion(), this._CREATION);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.Messages_gKt) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = x2;
            this.WakelockPlusApiCodec = y;
            this.Messages_gKt = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x2 - this.WakelockPlusApiCompanionExternalSyntheticLambda1) > this.ICustomTabsCallbackStubProxy || Math.abs(y - this.WakelockPlusApiCodec) > this.ICustomTabsCallbackStubProxy)) {
                this.Messages_gKt = true;
            }
        } else if (x2 < this.IsEnabledMessageCompanion.getLeft() - this.ICustomTabsCallback) {
            this.ColorUtilsCompanion.setCurrentItem(this.ColorUtilsCompanion.IsEnabledMessage - 1);
        } else if (x2 > this.IsEnabledMessageCompanion.getRight() + this.ICustomTabsCallback) {
            this.ColorUtilsCompanion.setCurrentItem(this.ColorUtilsCompanion.IsEnabledMessage + 1);
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.IsEnabledMessageCompanion.getLeft();
        int i = this.ICustomTabsCallback;
        int right = this.IsEnabledMessageCompanion.getRight();
        int i2 = this.ICustomTabsCallback;
        int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ICustomTabsCallbackDefault.setColor((this._BOUNDARY << 24) | (this.WakelockPlusApiCompanioncodec2 & FlexItem.MAX_SIZE));
        float f = height;
        canvas.drawRect(left - i, height - i3, right + i2, f, this.ICustomTabsCallbackDefault);
        if (this.WakelockPlusApi) {
            this.ICustomTabsCallbackDefault.setColor((this.WakelockPlusApiCompanioncodec2 & FlexItem.MAX_SIZE) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.ToggleMessageCompanion, getWidth() - getPaddingRight(), f, this.ICustomTabsCallbackDefault);
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    final void FlutterError(int i, float f, boolean z) {
        Rect rect = this.ICustomTabsCallback_Parcel;
        int height = getHeight();
        int left = this.IsEnabledMessageCompanion.getLeft();
        int i2 = this.ICustomTabsCallback;
        int right = this.IsEnabledMessageCompanion.getRight();
        int i3 = this.ICustomTabsCallback;
        int i4 = height - this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        rect.set(left - i2, i4, right + i3, height);
        super.FlutterError(i, f, z);
        this._BOUNDARY = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.IsEnabledMessageCompanion.getLeft() - this.ICustomTabsCallback, i4, this.IsEnabledMessageCompanion.getRight() + this.ICustomTabsCallback, height);
        invalidate(rect);
    }
}
