package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes6.dex */
public class MockView extends View {
    protected String ColorUtils;
    private int ColorUtilsCompanion;
    private boolean FlutterError;
    private boolean IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private int Messages_gKt;
    private Paint ToggleMessage;
    private Paint ToggleMessageCompanion;
    private Rect WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private Paint WakelockPlusApiCompanion;

    public MockView(Context context) {
        super(context);
        this.ToggleMessage = new Paint();
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new Paint();
        this.IsEnabledMessage = true;
        this.FlutterError = true;
        this.ColorUtils = null;
        this.WakelockPlusApi = new Rect();
        this.IsEnabledMessageCompanion = Color.argb(255, 0, 0, 0);
        this.WakelockPlusApiCodec = Color.argb(255, 200, 200, 200);
        this.Messages_gKt = Color.argb(255, 50, 50, 50);
        this.ColorUtilsCompanion = 4;
        IsEnabledMessageCompanion(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ToggleMessage = new Paint();
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new Paint();
        this.IsEnabledMessage = true;
        this.FlutterError = true;
        this.ColorUtils = null;
        this.WakelockPlusApi = new Rect();
        this.IsEnabledMessageCompanion = Color.argb(255, 0, 0, 0);
        this.WakelockPlusApiCodec = Color.argb(255, 200, 200, 200);
        this.Messages_gKt = Color.argb(255, 50, 50, 50);
        this.ColorUtilsCompanion = 4;
        IsEnabledMessageCompanion(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ToggleMessage = new Paint();
        this.WakelockPlusApiCompanion = new Paint();
        this.ToggleMessageCompanion = new Paint();
        this.IsEnabledMessage = true;
        this.FlutterError = true;
        this.ColorUtils = null;
        this.WakelockPlusApi = new Rect();
        this.IsEnabledMessageCompanion = Color.argb(255, 0, 0, 0);
        this.WakelockPlusApiCodec = Color.argb(255, 200, 200, 200);
        this.Messages_gKt = Color.argb(255, 50, 50, 50);
        this.ColorUtilsCompanion = 4;
        IsEnabledMessageCompanion(context, attributeSet);
    }

    private void IsEnabledMessageCompanion(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ViewTreeFullyDrawnReporterOwner);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.SystemBarStyleCompanionlight1) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R.styleable.ViewTreeOnBackPressedDispatcherOwner) {
                    this.IsEnabledMessage = typedArrayObtainStyledAttributes.getBoolean(index, this.IsEnabledMessage);
                } else if (index == R.styleable.ViewTreeFullyDrawnReporterOwnerfindViewTreeFullyDrawnReporterOwner1) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(index, this.IsEnabledMessageCompanion);
                } else if (index == R.styleable.ViewTreeFullyDrawnReporterOwnerfindViewTreeFullyDrawnReporterOwner2) {
                    this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(index, this.Messages_gKt);
                } else if (index == R.styleable.ViewTreeOnBackPressedDispatcherOwnerfindViewTreeOnBackPressedDispatcherOwner2) {
                    this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getColor(index, this.WakelockPlusApiCodec);
                } else if (index == R.styleable.ActivityResultLauncherHolder) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getBoolean(index, this.FlutterError);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.ColorUtils == null) {
            try {
                this.ColorUtils = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.ToggleMessage.setColor(this.IsEnabledMessageCompanion);
        this.ToggleMessage.setAntiAlias(true);
        this.WakelockPlusApiCompanion.setColor(this.WakelockPlusApiCodec);
        this.WakelockPlusApiCompanion.setAntiAlias(true);
        this.ToggleMessageCompanion.setColor(this.Messages_gKt);
        this.ColorUtilsCompanion = Math.round(this.ColorUtilsCompanion * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.IsEnabledMessage) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.ToggleMessage);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.ToggleMessage);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.ToggleMessage);
            canvas.drawLine(f, 0.0f, f, f2, this.ToggleMessage);
            canvas.drawLine(f, f2, 0.0f, f2, this.ToggleMessage);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.ToggleMessage);
        }
        String str = this.ColorUtils;
        if (str == null || !this.FlutterError) {
            return;
        }
        this.WakelockPlusApiCompanion.getTextBounds(str, 0, str.length(), this.WakelockPlusApi);
        float fWidth = (width - this.WakelockPlusApi.width()) / 2.0f;
        float fHeight = ((height - this.WakelockPlusApi.height()) / 2.0f) + this.WakelockPlusApi.height();
        this.WakelockPlusApi.offset((int) fWidth, (int) fHeight);
        Rect rect = this.WakelockPlusApi;
        rect.set(rect.left - this.ColorUtilsCompanion, this.WakelockPlusApi.top - this.ColorUtilsCompanion, this.WakelockPlusApi.right + this.ColorUtilsCompanion, this.WakelockPlusApi.bottom + this.ColorUtilsCompanion);
        canvas.drawRect(this.WakelockPlusApi, this.ToggleMessageCompanion);
        canvas.drawText(this.ColorUtils, fWidth, fHeight, this.WakelockPlusApiCompanion);
    }
}
