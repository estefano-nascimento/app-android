package com.xpinc.soma.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.AdkSettings;
import com.xpinc.soma.typography.databinding.SomaBadgeRiskBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000 J2\u00020\u0001:\u0001JB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010#\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010&\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\"\u0010)\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\"\u0010,\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR\"\u0010/\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\"\u00102\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR\"\u00105\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001b\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\"\u00108\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001b\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR\"\u0010;\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001b\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR*\u0010?\u001a\u00020>2\u0006\u0010\u0013\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010E\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\r"}, d2 = {"Lcom/xpinc/soma/typography/SomaBadgeRisk;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(Ljava/lang/Integer;)V", "Lcom/xpinc/soma/typography/databinding/SomaBadgeRiskBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/typography/databinding/SomaBadgeRiskBinding;", "IsEnabledMessageCompanion", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "maxRiskLowValue", "I", "getMaxRiskLowValue", "()I", "setMaxRiskLowValue", "(I)V", "maxRiskMediumValue", "getMaxRiskMediumValue", "setMaxRiskMediumValue", "maxRiskHighValue", "getMaxRiskHighValue", "setMaxRiskHighValue", "highTextColor", "getHighTextColor", "setHighTextColor", "lowTextColor", "getLowTextColor", "setLowTextColor", "mediumTextColor", "getMediumTextColor", "setMediumTextColor", "emptyTextColor", "getEmptyTextColor", "setEmptyTextColor", "highBackgroundColor", "getHighBackgroundColor", "setHighBackgroundColor", "lowBackgroundColor", "getLowBackgroundColor", "setLowBackgroundColor", "mediumBackgroundColor", "getMediumBackgroundColor", "setMediumBackgroundColor", "emptyBackgroundColor", "getEmptyBackgroundColor", "setEmptyBackgroundColor", "", "cornerRadius", CoreConstants.Wrapper.Type.FLUTTER, "getCornerRadius", "()F", "setCornerRadius", "(F)V", "tintColorInt", "Ljava/lang/Integer;", "getTintColorInt", "()Ljava/lang/Integer;", "setTintColorInt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBadgeRisk extends LinearLayout {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBadgeRiskBinding IsEnabledMessageCompanion;
    private float cornerRadius;
    private int emptyBackgroundColor;
    private int emptyTextColor;
    private int highBackgroundColor;
    private int highTextColor;
    private int lowBackgroundColor;
    private int lowTextColor;
    private int maxRiskHighValue;
    private int maxRiskLowValue;
    private int maxRiskMediumValue;
    private int mediumBackgroundColor;
    private int mediumTextColor;
    private String text;
    private Integer tintColorInt;

    public /* synthetic */ SomaBadgeRisk(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBadgeRisk(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaBadgeRiskBinding somaBadgeRiskBindingColorUtils = SomaBadgeRiskBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBadgeRiskBindingColorUtils, "");
        this.IsEnabledMessageCompanion = somaBadgeRiskBindingColorUtils;
        this.text = AdkSettings.PLATFORM_TYPE_MOBILE;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackMessageHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.highTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImpl, 0);
        this.mediumTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0);
        this.lowTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0);
        this.emptyTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0);
        this.highBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0);
        this.mediumBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControls, 0);
        this.lowBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0);
        this.emptyBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0);
        this.maxRiskHighValue = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatCallbackStubCompat, 0);
        this.maxRiskMediumValue = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatTransportControlsApi21, 0);
        this.maxRiskLowValue = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatPlaybackInfo, 0);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession_Parcel, 24.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsBase, 24.0f);
        CardView cardView = somaBadgeRiskBindingColorUtils.ColorUtils;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimension2);
        setMinimumWidth(dimension);
        cardView.setLayoutParams(layoutParams);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21);
        setText(string != null ? string : "");
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        ColorUtilsCompanion(null);
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        ColorUtilsCompanion(null);
    }

    public final void setCornerRadius(float f) {
        this.cornerRadius = f;
        this.IsEnabledMessageCompanion.ColorUtils.setRadius(f);
    }

    public final void setTintColorInt(Integer num) {
        this.tintColorInt = num;
        if (num != null) {
            ColorUtilsCompanion(Integer.valueOf(num.intValue()));
        }
    }

    private final void ColorUtilsCompanion(Integer p0) {
        int i;
        int iIntValue;
        CharSequence text = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText();
        if (text == null || !TextUtils.isDigitsOnly(text)) {
            i = this.emptyTextColor;
            iIntValue = this.emptyBackgroundColor;
        } else {
            CharSequence text2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText();
            int i2 = (text2 == null || text2.length() == 0) ? 0 : Integer.parseInt(text2.toString());
            if (i2 <= this.maxRiskLowValue) {
                i = this.lowTextColor;
                iIntValue = this.lowBackgroundColor;
            } else if (i2 <= this.maxRiskMediumValue) {
                i = this.mediumTextColor;
                iIntValue = this.mediumBackgroundColor;
            } else {
                i = this.highTextColor;
                iIntValue = this.highBackgroundColor;
            }
        }
        SomaBadgeRiskBinding somaBadgeRiskBinding = this.IsEnabledMessageCompanion;
        CardView cardView = somaBadgeRiskBinding.ColorUtils;
        if (p0 != null) {
            iIntValue = p0.intValue();
        }
        cardView.setCardBackgroundColor(iIntValue);
        somaBadgeRiskBinding.IsEnabledMessageCompanion.setTextColor(i);
    }

    public final void setMediumTextColor(int i) {
        this.mediumTextColor = i;
    }

    public final void setMediumBackgroundColor(int i) {
        this.mediumBackgroundColor = i;
    }

    public final void setMaxRiskMediumValue(int i) {
        this.maxRiskMediumValue = i;
    }

    public final void setMaxRiskLowValue(int i) {
        this.maxRiskLowValue = i;
    }

    public final void setMaxRiskHighValue(int i) {
        this.maxRiskHighValue = i;
    }

    public final void setLowTextColor(int i) {
        this.lowTextColor = i;
    }

    public final void setLowBackgroundColor(int i) {
        this.lowBackgroundColor = i;
    }

    public final void setHighTextColor(int i) {
        this.highTextColor = i;
    }

    public final void setHighBackgroundColor(int i) {
        this.highBackgroundColor = i;
    }

    public final void setEmptyTextColor(int i) {
        this.emptyTextColor = i;
    }

    public final void setEmptyBackgroundColor(int i) {
        this.emptyBackgroundColor = i;
    }

    public final Integer getTintColorInt() {
        return this.tintColorInt;
    }

    public final String getText() {
        return this.text;
    }

    public final int getMediumTextColor() {
        return this.mediumTextColor;
    }

    public final int getMediumBackgroundColor() {
        return this.mediumBackgroundColor;
    }

    public final int getMaxRiskMediumValue() {
        return this.maxRiskMediumValue;
    }

    public final int getMaxRiskLowValue() {
        return this.maxRiskLowValue;
    }

    public final int getMaxRiskHighValue() {
        return this.maxRiskHighValue;
    }

    public final int getLowTextColor() {
        return this.lowTextColor;
    }

    public final int getLowBackgroundColor() {
        return this.lowBackgroundColor;
    }

    public final int getHighTextColor() {
        return this.highTextColor;
    }

    public final int getHighBackgroundColor() {
        return this.highBackgroundColor;
    }

    public final int getEmptyTextColor() {
        return this.emptyTextColor;
    }

    public final int getEmptyBackgroundColor() {
        return this.emptyBackgroundColor;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeRisk(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeRisk(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBadgeRisk(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
