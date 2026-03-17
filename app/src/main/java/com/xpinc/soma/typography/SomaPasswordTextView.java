package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 J2\u00020\u0001:\u0002KJB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\u0018R$\u0010$\u001a\u0004\u0018\u00010#8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010!R\u0016\u0010\"\u001a\u00020/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010+R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010+R*\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b7\u0010-\"\u0004\b8\u0010!R*\u00109\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u001cR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010AR*\u0010B\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bB\u0010D\"\u0004\bE\u0010FR\"\u0010G\u001a\u00020#8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010%\u001a\u0004\bH\u0010'\"\u0004\bI\u0010)"}, d2 = {"Lcom/xpinc/soma/typography/SomaPasswordTextView;", "Lcom/xpinc/soma/typography/SomaTextView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onMeasure", "(II)V", "", "p4", "onLayout", "(ZIIII)V", "ColorUtilsCompanion", "(II)I", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "FlutterError", "()V", "", ContentDisposition.Parameters.Size, "setTextSize", "(F)V", "unit", "(IF)V", TtmlNode.ATTR_TTS_COLOR, "setTextColor", "(I)V", "IsEnabledMessageCompanion", "", "prefix", "Ljava/lang/String;", "getPrefix", "()Ljava/lang/String;", "setPrefix", "(Ljava/lang/String;)V", "defaultDotsLength", "I", "getDefaultDotsLength", "()I", "setDefaultDotsLength", "Landroid/text/TextPaint;", "Landroid/text/TextPaint;", "Landroid/graphics/Paint;", "IsEnabledMessage", "Landroid/graphics/Paint;", "ColorUtils", "value", "totalLength", "getTotalLength", "setTotalLength", "dotRadiusMultiplier", CoreConstants.Wrapper.Type.FLUTTER, "getDotRadiusMultiplier", "()F", "setDotRadiusMultiplier", "", "Lcom/xpinc/soma/typography/SomaPasswordTextView$ViewHolder;", "ToggleMessage", "Ljava/util/List;", "isHide", "Z", "()Z", "setHide", "(Z)V", "currentText", "getCurrentText", "setCurrentText", "Companion", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaPasswordTextView extends SomaTextView {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Paint ColorUtils;
    private TextPaint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final List<ViewHolder> ColorUtilsCompanion;
    private String currentText;
    private int defaultDotsLength;
    private float dotRadiusMultiplier;
    private boolean isHide;
    private String prefix;
    private int totalLength;

    public /* synthetic */ SomaPasswordTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? android.R.attr.textViewStyle : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaPasswordTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.defaultDotsLength = 4;
        this.IsEnabledMessageCompanion = new TextPaint();
        this.ColorUtils = new Paint();
        CharSequence text = getText();
        this.totalLength = text != null ? text.length() : 0;
        this.dotRadiusMultiplier = 0.5f;
        this.ColorUtilsCompanion = new ArrayList();
        this.currentText = getText().toString();
        IsEnabledMessageCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtils.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImpl, ContextCompat.getColor(context, R.color.FlutterError)));
        setDotRadiusMultiplier(typedArrayObtainStyledAttributes.getFloat(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0.5f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat1);
        this.prefix = string != null ? string : "";
        typedArrayObtainStyledAttributes.recycle();
        String str = this.prefix;
        String str2 = this.currentText;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        setText(sb.toString());
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001c\u001a\u00020\u00078\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010\u001e\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\r8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010%"}, d2 = {"Lcom/xpinc/soma/typography/SomaPasswordTextView$ViewHolder;", "", "Landroid/graphics/PointF;", "p0", "p1", "", "p2", "", "p3", "Landroid/graphics/Paint;", "p4", "Landroid/text/TextPaint;", "p5", "", "p6", "<init>", "(Landroid/graphics/PointF;Landroid/graphics/PointF;Ljava/lang/String;FLandroid/graphics/Paint;Landroid/text/TextPaint;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Landroid/graphics/PointF;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessage", "Landroid/graphics/Paint;", "WakelockPlusApiCompanion", "Landroid/text/TextPaint;", "ToggleMessageCompanion", "Z", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ViewHolder {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        float ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final String FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final PointF IsEnabledMessageCompanion;
        final PointF IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        boolean WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        final Paint ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        TextPaint ToggleMessageCompanion;

        public ViewHolder(PointF pointF, PointF pointF2, String str, float f, Paint paint, TextPaint textPaint, boolean z) {
            Intrinsics.checkNotNullParameter(pointF, "");
            Intrinsics.checkNotNullParameter(pointF2, "");
            Intrinsics.checkNotNullParameter(paint, "");
            Intrinsics.checkNotNullParameter(textPaint, "");
            this.IsEnabledMessageCompanion = pointF;
            this.IsEnabledMessage = pointF2;
            this.FlutterError = str;
            this.ColorUtilsCompanion = f;
            this.ColorUtils = paint;
            this.ToggleMessageCompanion = textPaint;
            this.WakelockPlusApi = z;
        }

        public final String toString() {
            PointF pointF = this.IsEnabledMessageCompanion;
            PointF pointF2 = this.IsEnabledMessage;
            String str = this.FlutterError;
            float f = this.ColorUtilsCompanion;
            Paint paint = this.ColorUtils;
            TextPaint textPaint = this.ToggleMessageCompanion;
            boolean z = this.WakelockPlusApi;
            StringBuilder sb = new StringBuilder("ViewHolder(IsEnabledMessageCompanion=");
            sb.append(pointF);
            sb.append(", IsEnabledMessage=");
            sb.append(pointF2);
            sb.append(", FlutterError=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(f);
            sb.append(", ColorUtils=");
            sb.append(paint);
            sb.append(", ToggleMessageCompanion=");
            sb.append(textPaint);
            sb.append(", WakelockPlusApi=");
            sb.append(z);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int iHashCode2 = this.IsEnabledMessage.hashCode();
            String str = this.FlutterError;
            return (((((((((((iHashCode * 31) + iHashCode2) * 31) + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + this.ColorUtils.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApi);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ViewHolder)) {
                return false;
            }
            ViewHolder viewHolder = (ViewHolder) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, viewHolder.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, viewHolder.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, viewHolder.FlutterError) && Float.compare(this.ColorUtilsCompanion, viewHolder.ColorUtilsCompanion) == 0 && Intrinsics.areEqual(this.ColorUtils, viewHolder.ColorUtils) && Intrinsics.areEqual(this.ToggleMessageCompanion, viewHolder.ToggleMessageCompanion) && this.WakelockPlusApi == viewHolder.WakelockPlusApi;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/typography/SomaPasswordTextView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setTotalLength(int i) {
        this.totalLength = i;
        FlutterError();
        invalidate();
    }

    public final void setHide(boolean z) {
        this.isHide = z;
        if (!z) {
            String str = this.prefix;
            String str2 = this.currentText;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            setText(sb.toString());
        }
        invalidate();
        setVisibility(8);
        setVisibility(0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        if (this.isHide) {
            float textSize = getTextSize();
            setMeasuredDimension(ColorUtilsCompanion(getTotalPaddingLeft() + getTotalPaddingRight() + getCompoundDrawablePadding() + Math.max(getSuggestedMinimumWidth(), (int) (textSize * this.currentText.length())), p0), ColorUtilsCompanion(((int) this.IsEnabledMessageCompanion.getTextSize()) + ((int) (((double) getTextSize()) * 0.4d)), p1));
            this.FlutterError = (getMeasuredWidth() - getTotalPaddingRight()) - getTotalPaddingLeft();
            this.IsEnabledMessage = getMeasuredHeight();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        FlutterError();
    }

    private static int ColorUtilsCompanion(int p0, int p1) {
        int mode = View.MeasureSpec.getMode(p1);
        int size = View.MeasureSpec.getSize(p1);
        return mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(p0, size) : p0;
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.isHide) {
            super.onDraw(p0);
            return;
        }
        int i = 0;
        for (Object obj : this.ColorUtilsCompanion) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ViewHolder viewHolder = (ViewHolder) obj;
            if (!viewHolder.WakelockPlusApi) {
                String str = viewHolder.FlutterError;
                if (str != null && p0 != null) {
                    p0.drawText(str, i == 0 ? 0.0f : viewHolder.IsEnabledMessage.x, viewHolder.IsEnabledMessage.y, viewHolder.ToggleMessageCompanion);
                }
            } else if (p0 != null) {
                p0.drawCircle(viewHolder.IsEnabledMessageCompanion.x, viewHolder.IsEnabledMessageCompanion.y, viewHolder.ColorUtilsCompanion * this.dotRadiusMultiplier, viewHolder.ColorUtils);
            }
            i++;
        }
    }

    private final void FlutterError() {
        float textSize = getTextSize();
        float f = this.IsEnabledMessage / 2;
        float fAscent = (this.IsEnabledMessageCompanion.ascent() - this.IsEnabledMessageCompanion.descent()) / 3.0f;
        float fMin = Math.min(this.FlutterError / this.totalLength, textSize);
        this.ColorUtilsCompanion.clear();
        String str = this.prefix;
        int i = 0;
        Iterator<Integer> it = RangesKt.until(0, (str != null ? str.length() : 0) + this.defaultDotsLength).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float f2 = iNextInt == 0 ? 0.0f : iNextInt * 0.9f * fMin;
            String strValueOf = getText().toString().length() > iNextInt ? String.valueOf(getText().toString().charAt(iNextInt)) : null;
            Rect rect = new Rect();
            getPaint().getTextBounds(strValueOf, i, 1, rect);
            float fWidth = rect.width() / 2;
            List<ViewHolder> list = this.ColorUtilsCompanion;
            PointF pointF = new PointF(f2, f);
            PointF pointF2 = new PointF(f2 - fWidth, f - fAscent);
            float textSize2 = getTextSize();
            float f3 = this.dotRadiusMultiplier;
            Paint paint = this.ColorUtils;
            TextPaint textPaint = this.IsEnabledMessageCompanion;
            String str2 = this.prefix;
            list.add(new ViewHolder(pointF, pointF2, strValueOf, textSize2 * f3, paint, textPaint, iNextInt >= (str2 != null ? str2.length() : 0)));
            i = 0;
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(float size) {
        super.setTextSize(size);
        IsEnabledMessageCompanion();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int unit, float size) {
        super.setTextSize(unit, size);
        IsEnabledMessageCompanion();
    }

    @Override // android.widget.TextView
    public final void setTextColor(int color) {
        super.setTextColor(color);
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion.set(getPaint());
        this.IsEnabledMessageCompanion.setTextSize(getPaint().getTextSize());
        this.IsEnabledMessageCompanion.setColor(getCurrentTextColor());
    }

    public final void setPrefix(String str) {
        this.prefix = str;
    }

    public final void setDotRadiusMultiplier(float f) {
        this.dotRadiusMultiplier = f;
    }

    public final void setDefaultDotsLength(int i) {
        this.defaultDotsLength = i;
    }

    public final void setCurrentText(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.currentText = str;
    }

    /* JADX INFO: renamed from: isHide, reason: from getter */
    public final boolean getIsHide() {
        return this.isHide;
    }

    public final int getTotalLength() {
        return this.totalLength;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final float getDotRadiusMultiplier() {
        return this.dotRadiusMultiplier;
    }

    public final int getDefaultDotsLength() {
        return this.defaultDotsLength;
    }

    public final String getCurrentText() {
        return this.currentText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPasswordTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPasswordTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaPasswordTextView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
