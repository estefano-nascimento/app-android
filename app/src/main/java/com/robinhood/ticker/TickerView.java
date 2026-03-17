package com.robinhood.ticker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public class TickerView extends View {
    private static final Interpolator IsEnabledMessage = new AccelerateDecelerateInterpolator();
    private int ArtificialStackFrames;
    private boolean ColorUtils;
    private long ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    private long FlutterError;
    private final Rect ICustomTabsCallback;
    protected final Paint IsEnabledMessageCompanion;
    private final TickerColumnManager Messages_gKt;
    private final ValueAnimator ToggleMessage;
    private Interpolator ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final TickerDrawMetrics WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private float _BOUNDARY;

    public TickerView(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.IsEnabledMessageCompanion = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.WakelockPlusApiCodec = tickerDrawMetrics;
        this.Messages_gKt = new TickerColumnManager(tickerDrawMetrics);
        this.ToggleMessage = ValueAnimator.ofFloat(1.0f);
        this.ICustomTabsCallback = new Rect();
        ColorUtilsCompanion(context, null, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextPaint textPaint = new TextPaint(1);
        this.IsEnabledMessageCompanion = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.WakelockPlusApiCodec = tickerDrawMetrics;
        this.Messages_gKt = new TickerColumnManager(tickerDrawMetrics);
        this.ToggleMessage = ValueAnimator.ofFloat(1.0f);
        this.ICustomTabsCallback = new Rect();
        ColorUtilsCompanion(context, attributeSet, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextPaint textPaint = new TextPaint(1);
        this.IsEnabledMessageCompanion = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.WakelockPlusApiCodec = tickerDrawMetrics;
        this.Messages_gKt = new TickerColumnManager(tickerDrawMetrics);
        this.ToggleMessage = ValueAnimator.ofFloat(1.0f);
        this.ICustomTabsCallback = new Rect();
        ColorUtilsCompanion(context, attributeSet, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            r5 = this;
            android.content.res.Resources r0 = r6.getResources()
            com.robinhood.ticker.TickerView$StyledAttributes r1 = new com.robinhood.ticker.TickerView$StyledAttributes
            r1.<init>(r0)
            int[] r0 = com.robinhood.ticker.R.styleable.FlutterError
            r2 = 0
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r0, r8, r2)
            int r8 = com.robinhood.ticker.R.styleable.ToggleMessageCompanion
            r0 = -1
            int r8 = r7.getResourceId(r8, r0)
            if (r8 == r0) goto L25
            int[] r0 = com.robinhood.ticker.R.styleable.FlutterError
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r8, r0)
            r1.IsEnabledMessageCompanion(r6)
            r6.recycle()
        L25:
            r1.IsEnabledMessageCompanion(r7)
            android.view.animation.Interpolator r6 = com.robinhood.ticker.TickerView.IsEnabledMessage
            r5.ToggleMessageCompanion = r6
            int r6 = com.robinhood.ticker.R.styleable.WakelockPlusApiCodec
            r8 = 350(0x15e, float:4.9E-43)
            int r6 = r7.getInt(r6, r8)
            long r3 = (long) r6
            r5.FlutterError = r3
            int r6 = com.robinhood.ticker.R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1
            boolean r6 = r7.getBoolean(r6, r2)
            r5.ColorUtils = r6
            int r6 = r1.ColorUtils
            r5.WakelockPlusApi = r6
            int r6 = r1.IsEnabledMessage
            if (r6 == 0) goto L54
            android.graphics.Paint r6 = r5.IsEnabledMessageCompanion
            float r8 = r1.FlutterError
            float r0 = r1.IsEnabledMessageCompanion
            float r3 = r1.ColorUtilsCompanion
            int r4 = r1.IsEnabledMessage
            r6.setShadowLayer(r8, r0, r3, r4)
        L54:
            int r6 = r1.Messages_gKt
            if (r6 == 0) goto L65
            int r6 = r1.Messages_gKt
            r5.CoroutineDebuggingKt = r6
            android.graphics.Paint r6 = r5.IsEnabledMessageCompanion
            android.graphics.Typeface r6 = r6.getTypeface()
            r5.setTypeface(r6)
        L65:
            int r6 = r1.ToggleMessage
            r5.setTextColor(r6)
            float r6 = r1.WakelockPlusApiCompanion
            r5.setTextSize(r6)
            int r6 = com.robinhood.ticker.R.styleable.WakelockPlusApiCompanioncodec2
            int r6 = r7.getInt(r6, r2)
            r8 = 1
            if (r6 == r8) goto L8e
            r8 = 2
            if (r6 == r8) goto L82
            boolean r6 = r5.isInEditMode()
            if (r6 == 0) goto L99
            goto L8e
        L82:
            java.lang.String r6 = com.robinhood.ticker.TickerUtils.IsEnabledMessageCompanion()
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r5.setCharacterLists(r6)
            goto L99
        L8e:
            java.lang.String r6 = com.robinhood.ticker.TickerUtils.IsEnabledMessage()
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r5.setCharacterLists(r6)
        L99:
            com.robinhood.ticker.TickerColumnManager r6 = r5.Messages_gKt
            com.robinhood.ticker.TickerCharacterList[] r6 = r6.ColorUtils
            if (r6 == 0) goto La5
            java.lang.String r6 = r1.ToggleMessageCompanion
            r5.setText(r6, r2)
            goto La9
        La5:
            java.lang.String r6 = r1.ToggleMessageCompanion
            r5.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
        La9:
            r7.recycle()
            android.animation.ValueAnimator r6 = r5.ToggleMessage
            com.robinhood.ticker.TickerView$1 r7 = new com.robinhood.ticker.TickerView$1
            r7.<init>()
            r6.addUpdateListener(r7)
            android.animation.ValueAnimator r6 = r5.ToggleMessage
            com.robinhood.ticker.TickerView$2 r7 = new com.robinhood.ticker.TickerView$2
            r7.<init>()
            r6.addListener(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.robinhood.ticker.TickerView.ColorUtilsCompanion(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX INFO: loaded from: classes10.dex */
    class StyledAttributes {
        float ColorUtilsCompanion;
        float FlutterError;
        int IsEnabledMessage;
        float IsEnabledMessageCompanion;
        int Messages_gKt;
        String ToggleMessageCompanion;
        float WakelockPlusApiCompanion;
        int ToggleMessage = -16777216;
        int ColorUtils = 8388611;

        StyledAttributes(Resources resources) {
            this.WakelockPlusApiCompanion = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
        }

        final void IsEnabledMessageCompanion(TypedArray typedArray) {
            this.ColorUtils = typedArray.getInt(R.styleable.ColorUtilsCompanion, this.ColorUtils);
            this.IsEnabledMessage = typedArray.getColor(R.styleable.ColorUtils, this.IsEnabledMessage);
            this.IsEnabledMessageCompanion = typedArray.getFloat(R.styleable.IsEnabledMessage, this.IsEnabledMessageCompanion);
            this.ColorUtilsCompanion = typedArray.getFloat(R.styleable.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
            this.FlutterError = typedArray.getFloat(R.styleable.WakelockPlusApi, this.FlutterError);
            this.ToggleMessageCompanion = typedArray.getString(R.styleable.Messages_gKt);
            this.ToggleMessage = typedArray.getColor(R.styleable.ToggleMessage, this.ToggleMessage);
            this.WakelockPlusApiCompanion = typedArray.getDimension(R.styleable.WakelockPlusApiCompanion, this.WakelockPlusApiCompanion);
            this.Messages_gKt = typedArray.getInt(R.styleable.ArtificialStackFrames, this.Messages_gKt);
        }
    }

    public void setText(String str) {
        setText(str, !TextUtils.isEmpty(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    public void setText(String str, boolean z) {
        if (TextUtils.equals(str, this.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        char[] charArray = str == null ? new char[0] : str.toCharArray();
        TickerColumnManager tickerColumnManager = this.Messages_gKt;
        if (tickerColumnManager.ColorUtils == null) {
            throw new IllegalStateException("Need to call #setCharacterLists first.");
        }
        int i = 0;
        while (i < tickerColumnManager.IsEnabledMessageCompanion.size()) {
            TickerColumn tickerColumn = tickerColumnManager.IsEnabledMessageCompanion.get(i);
            tickerColumn.IsEnabledMessageCompanion();
            if (tickerColumn.WakelockPlusApiCompanion > 0.0f) {
                i++;
            } else {
                tickerColumnManager.IsEnabledMessageCompanion.remove(i);
            }
        }
        int size = tickerColumnManager.IsEnabledMessageCompanion.size();
        char[] cArr = new char[size];
        for (int i2 = 0; i2 < size; i2++) {
            cArr[i2] = tickerColumnManager.IsEnabledMessageCompanion.get(i2).FlutterError;
        }
        int[] iArrFlutterError = LevenshteinUtils.FlutterError(cArr, charArray, tickerColumnManager.ColorUtilsCompanion);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < iArrFlutterError.length; i5++) {
            int i6 = iArrFlutterError[i5];
            if (i6 == 0) {
                tickerColumnManager.IsEnabledMessageCompanion.get(i3).ColorUtils(charArray[i4]);
                i3++;
                i4++;
            } else if (i6 == 1) {
                tickerColumnManager.IsEnabledMessageCompanion.add(i3, new TickerColumn(tickerColumnManager.ColorUtils, tickerColumnManager.IsEnabledMessage));
                tickerColumnManager.IsEnabledMessageCompanion.get(i3).ColorUtils(charArray[i4]);
                i3++;
                i4++;
            } else if (i6 == 2) {
                tickerColumnManager.IsEnabledMessageCompanion.get(i3).ColorUtils((char) 0);
                i3++;
            } else {
                StringBuilder sb = new StringBuilder("Unknown action: ");
                sb.append(iArrFlutterError[i5]);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        setContentDescription(str);
        if (z) {
            if (this.ToggleMessage.isRunning()) {
                this.ToggleMessage.cancel();
            }
            this.ToggleMessage.setStartDelay(this.ColorUtilsCompanion);
            this.ToggleMessage.setDuration(this.FlutterError);
            this.ToggleMessage.setInterpolator(this.ToggleMessageCompanion);
            this.ToggleMessage.start();
            return;
        }
        this.Messages_gKt.FlutterError(1.0f);
        this.Messages_gKt.ColorUtils();
        ColorUtilsCompanion();
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.WakelockPlusApiCompanioncodec2 != i) {
            this.WakelockPlusApiCompanioncodec2 = i;
            this.IsEnabledMessageCompanion.setColor(i);
            invalidate();
        }
    }

    public void setTextSize(float f) {
        if (this._BOUNDARY != f) {
            this._BOUNDARY = f;
            this.IsEnabledMessageCompanion.setTextSize(f);
            this.WakelockPlusApiCodec.ColorUtils();
            ColorUtilsCompanion();
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        int i = this.CoroutineDebuggingKt;
        if (i == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.IsEnabledMessageCompanion.setTypeface(typeface);
        this.WakelockPlusApiCodec.ColorUtils();
        ColorUtilsCompanion();
        invalidate();
    }

    public void setGravity(int i) {
        if (this.WakelockPlusApi != i) {
            this.WakelockPlusApi = i;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtilsCompanion() {
        boolean z = this.ArtificialStackFrames != IsEnabledMessage();
        boolean z2 = this.WakelockPlusApiCompanion != (((int) this.WakelockPlusApiCodec.IsEnabledMessage) + getPaddingTop()) + getPaddingBottom();
        if (z || z2) {
            requestLayout();
        }
    }

    private int IsEnabledMessage() {
        return ((int) (this.ColorUtils ? this.Messages_gKt.ColorUtilsCompanion() : this.Messages_gKt.IsEnabledMessageCompanion())) + getPaddingLeft() + getPaddingRight();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.ArtificialStackFrames = IsEnabledMessage();
        this.WakelockPlusApiCompanion = ((int) this.WakelockPlusApiCodec.IsEnabledMessage) + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(resolveSize(this.ArtificialStackFrames, i), resolveSize(this.WakelockPlusApiCompanion, i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.ICustomTabsCallback.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        float fColorUtilsCompanion = this.Messages_gKt.ColorUtilsCompanion();
        float f = this.WakelockPlusApiCodec.IsEnabledMessage;
        int i = this.WakelockPlusApi;
        Rect rect = this.ICustomTabsCallback;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f2 = (i & 16) == 16 ? rect.top + ((iHeight - f) / 2.0f) : 0.0f;
        float f3 = (i & 1) == 1 ? rect.left + ((iWidth - fColorUtilsCompanion) / 2.0f) : 0.0f;
        if ((i & 48) == 48) {
            f2 = 0.0f;
        }
        if ((i & 80) == 80) {
            f2 = rect.top + (iHeight - f);
        }
        if ((i & 8388611) == 8388611) {
            f3 = 0.0f;
        }
        if ((i & 8388613) == 8388613) {
            f3 = rect.left + (iWidth - fColorUtilsCompanion);
        }
        canvas.translate(f3, f2);
        canvas.clipRect(0.0f, 0.0f, fColorUtilsCompanion, f);
        canvas.translate(0.0f, this.WakelockPlusApiCodec.IsEnabledMessageCompanion);
        TickerColumnManager tickerColumnManager = this.Messages_gKt;
        Paint paint = this.IsEnabledMessageCompanion;
        int size = tickerColumnManager.IsEnabledMessageCompanion.size();
        for (int i2 = 0; i2 < size; i2++) {
            TickerColumn tickerColumn = tickerColumnManager.IsEnabledMessageCompanion.get(i2);
            if (TickerColumn.IsEnabledMessageCompanion(canvas, paint, tickerColumn.ToggleMessage, tickerColumn.ColorUtilsCompanion, tickerColumn.IsEnabledMessageCompanion)) {
                int i3 = tickerColumn.ColorUtilsCompanion;
                if (i3 >= 0) {
                    tickerColumn.FlutterError = tickerColumn.ToggleMessage[i3];
                }
                tickerColumn.ColorUtils = tickerColumn.IsEnabledMessageCompanion;
            }
            TickerColumn.IsEnabledMessageCompanion(canvas, paint, tickerColumn.ToggleMessage, tickerColumn.ColorUtilsCompanion + 1, tickerColumn.IsEnabledMessageCompanion - tickerColumn.IsEnabledMessage);
            TickerColumn.IsEnabledMessageCompanion(canvas, paint, tickerColumn.ToggleMessage, tickerColumn.ColorUtilsCompanion - 1, tickerColumn.IsEnabledMessageCompanion + tickerColumn.IsEnabledMessage);
            tickerColumn.IsEnabledMessageCompanion();
            canvas.translate(tickerColumn.WakelockPlusApiCompanion, 0.0f);
        }
        canvas.restore();
    }

    public void setCharacterLists(String... strArr) {
        TickerColumnManager tickerColumnManager = this.Messages_gKt;
        tickerColumnManager.ColorUtils = new TickerCharacterList[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            tickerColumnManager.ColorUtils[i] = new TickerCharacterList(strArr[i]);
        }
        tickerColumnManager.ColorUtilsCompanion = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            tickerColumnManager.ColorUtilsCompanion.addAll(tickerColumnManager.ColorUtils[i2].IsEnabledMessageCompanion.keySet());
        }
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (str != null) {
            setText(str, false);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.ToggleMessageCompanion = interpolator;
    }

    public void setAnimationDuration(long j) {
        this.FlutterError = j;
    }

    public void setAnimationDelay(long j) {
        this.ColorUtilsCompanion = j;
    }

    public void setAnimateMeasurementChange(boolean z) {
        this.ColorUtils = z;
    }
}
