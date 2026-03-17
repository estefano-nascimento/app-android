package com.xpinc.soma.progress;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.slider.RangeSlider;
import com.google.common.net.HttpHeaders;
import com.xpinc.soma.progress.SomaSliderLabelBehavior;
import com.xpinc.soma.progress.databinding.SomaSliderBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ~2\u00020\u0001:\u0002~\u007fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001bR*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068G@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010$\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R*\u0010'\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R*\u0010*\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R*\u0010-\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R*\u00100\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00106\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R.\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u001d\u001a\u0004\u0018\u0001098\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010@\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u001f\u001a\u0004\bA\u0010!\"\u0004\bB\u0010#R*\u0010C\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001f\u001a\u0004\bD\u0010!\"\u0004\bE\u0010#R*\u0010F\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001f\u001a\u0004\bG\u0010!\"\u0004\bH\u0010#R*\u0010I\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001f\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010#R*\u0010L\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001f\u001a\u0004\bM\u0010!\"\u0004\bN\u0010#R*\u0010O\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001f\u001a\u0004\bP\u0010!\"\u0004\bQ\u0010#R*\u0010R\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u001f\u001a\u0004\bS\u0010!\"\u0004\bT\u0010#R*\u0010U\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001f\u001a\u0004\bV\u0010!\"\u0004\bW\u0010#R*\u0010X\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010\u001f\u001a\u0004\bY\u0010!\"\u0004\bZ\u0010#R*\u0010[\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u00101\u001a\u0004\b\\\u00103\"\u0004\b]\u00105R.\u0010_\u001a\u0004\u0018\u00010^2\b\u0010\u001d\u001a\u0004\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR.\u0010e\u001a\u0004\u0018\u00010^2\b\u0010\u001d\u001a\u0004\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010`\u001a\u0004\bf\u0010b\"\u0004\bg\u0010dR*\u0010h\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010\u001f\u001a\u0004\bi\u0010!\"\u0004\bj\u0010#R*\u0010k\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010\u001f\u001a\u0004\bl\u0010!\"\u0004\bm\u0010#R*\u0010n\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010\u001f\u001a\u0004\bo\u0010!\"\u0004\bp\u0010#R*\u0010q\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010\u001f\u001a\u0004\br\u0010!\"\u0004\bs\u0010#R*\u0010t\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010\u001f\u001a\u0004\bu\u0010!\"\u0004\bv\u0010#R.\u0010x\u001a\u0004\u0018\u00010w2\b\u0010\u001d\u001a\u0004\u0018\u00010w8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}"}, d2 = {"Lcom/xpinc/soma/progress/SomaSlider;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/google/android/material/slider/RangeSlider$OnSliderTouchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnSliderTouchListener", "(Lcom/google/android/material/slider/RangeSlider$OnSliderTouchListener;)V", "Lcom/google/android/material/slider/RangeSlider$OnChangeListener;", "setOnChangeSliderListener", "(Lcom/google/android/material/slider/RangeSlider$OnChangeListener;)V", "Landroid/content/res/ColorStateList;", "IsEnabledMessage", "(II)Landroid/content/res/ColorStateList;", "Lcom/xpinc/soma/progress/databinding/SomaSliderBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/progress/databinding/SomaSliderBinding;", "Lkotlin/Pair;", "", "()Lkotlin/Pair;", "FlutterError", "value", "progress", "I", "getProgress", "()I", "setProgress", "(I)V", "thumbEnabledColor", "getThumbEnabledColor", "setThumbEnabledColor", "thumbDisabledColor", "getThumbDisabledColor", "setThumbDisabledColor", "thumbEnabledBorderColor", "getThumbEnabledBorderColor", "setThumbEnabledBorderColor", "thumbDisabledBorderColor", "getThumbDisabledBorderColor", "setThumbDisabledBorderColor", "thumbBorderWidth", CoreConstants.Wrapper.Type.FLUTTER, "getThumbBorderWidth", "()F", "setThumbBorderWidth", "(F)V", "thumbRadius", "getThumbRadius", "setThumbRadius", "Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;", "labelBehavior", "Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;", "getLabelBehavior", "()Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;", "setLabelBehavior", "(Lcom/xpinc/soma/progress/SomaSliderLabelBehavior;)V", "tickActiveEnabledColor", "getTickActiveEnabledColor", "setTickActiveEnabledColor", "tickActiveDisabledColor", "getTickActiveDisabledColor", "setTickActiveDisabledColor", "tickInactiveEnabledColor", "getTickInactiveEnabledColor", "setTickInactiveEnabledColor", "tickInactiveDisabledColor", "getTickInactiveDisabledColor", "setTickInactiveDisabledColor", "trackInactiveEnabledColor", "getTrackInactiveEnabledColor", "setTrackInactiveEnabledColor", "trackInactiveDisabledColor", "getTrackInactiveDisabledColor", "setTrackInactiveDisabledColor", "trackActiveEnabledColor", "getTrackActiveEnabledColor", "setTrackActiveEnabledColor", "trackActiveDisabledColor", "getTrackActiveDisabledColor", "setTrackActiveDisabledColor", "trackHeight", "getTrackHeight", "setTrackHeight", "labelMarginTop", "getLabelMarginTop", "setLabelMarginTop", "", "minLabel", "Ljava/lang/String;", "getMinLabel", "()Ljava/lang/String;", "setMinLabel", "(Ljava/lang/String;)V", "maxLabel", "getMaxLabel", "setMaxLabel", "minLabelStyle", "getMinLabelStyle", "setMinLabelStyle", "maxLabelStyle", "getMaxLabelStyle", "setMaxLabelStyle", "max", "getMax", "setMax", "min", "getMin", "setMin", "step", "getStep", "setStep", "Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "type", "Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "getType", "()Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "setType", "(Lcom/xpinc/soma/progress/SomaSlider$SliderType;)V", "Companion", "SliderType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaSlider extends RelativeLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaSliderBinding IsEnabledMessage;
    private SomaSliderLabelBehavior labelBehavior;
    private float labelMarginTop;
    private int max;
    private String maxLabel;
    private int maxLabelStyle;
    private int min;
    private String minLabel;
    private int minLabelStyle;
    private int progress;
    private int step;
    private float thumbBorderWidth;
    private int thumbDisabledBorderColor;
    private int thumbDisabledColor;
    private int thumbEnabledBorderColor;
    private int thumbEnabledColor;
    private float thumbRadius;
    private int tickActiveDisabledColor;
    private int tickActiveEnabledColor;
    private int tickInactiveDisabledColor;
    private int tickInactiveEnabledColor;
    private int trackActiveDisabledColor;
    private int trackActiveEnabledColor;
    private int trackHeight;
    private int trackInactiveDisabledColor;
    private int trackInactiveEnabledColor;
    private SliderType type;

    public /* synthetic */ SomaSlider(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaSlider(Context context, AttributeSet attributeSet, int i, int i2) {
        SliderType.Single single;
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaSliderBinding somaSliderBindingColorUtils = SomaSliderBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(somaSliderBindingColorUtils, "");
        this.IsEnabledMessage = somaSliderBindingColorUtils;
        this.labelBehavior = SomaSliderLabelBehavior.ColorUtils;
        this.max = 100;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSession, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setMinLabel(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallback));
        setMaxLabel(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSession_Parcel));
        setMinLabelStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0));
        setMaxLabelStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0));
        setProgress(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        somaSliderBindingColorUtils.ColorUtilsCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        somaSliderBindingColorUtils.IsEnabledMessageCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0));
        setMax(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatCallbackMessageHandler, 100));
        setMin(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatMediaControllerImpl, 0));
        setStep(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi181, 0);
        if (i3 == 0) {
            single = new SliderType.Single(this.min);
        } else {
            single = i3 != 1 ? null : new SliderType.Range(this.min, this.max);
        }
        setType(single);
        SomaSliderLabelBehavior.Companion companion = SomaSliderLabelBehavior.INSTANCE;
        setLabelBehavior(SomaSliderLabelBehavior.Companion.IsEnabledMessage(typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaSessionStub, 0)));
        setThumbEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        setThumbDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, 0));
        setTickActiveDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi29, 0));
        setTickActiveEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, 0));
        setTickInactiveDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompat, 0));
        setTickInactiveEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsBase, 0));
        setThumbRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi23, 0.0f));
        setThumbDisabledBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControls, 0));
        setThumbEnabledBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0));
        setThumbBorderWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0.0f));
        setTrackActiveDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0));
        setTrackActiveEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompat1, 0));
        setTrackInactiveDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImpl, 0));
        setTrackInactiveEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, 0));
        setTrackHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0.0f));
        setLabelMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final Pair<Float, Float> IsEnabledMessage() {
        return new Pair<>(this.IsEnabledMessage.IsEnabledMessage.getValues().get(0), this.IsEnabledMessage.IsEnabledMessage.getValues().get(1));
    }

    public final void setProgress(int i) {
        this.progress = i;
        this.IsEnabledMessage.IsEnabledMessage.setValues(CollectionsKt.listOf(Float.valueOf(i)));
    }

    public final int getProgress() {
        List<Float> values = this.IsEnabledMessage.IsEnabledMessage.getValues();
        Intrinsics.checkNotNullExpressionValue(values, "");
        return (int) ((Number) CollectionsKt.first((List) values)).floatValue();
    }

    public final void setThumbEnabledColor(int i) {
        this.thumbEnabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setThumbTintList(IsEnabledMessage(this.thumbEnabledColor, this.thumbDisabledColor));
    }

    public final void setThumbDisabledColor(int i) {
        this.thumbDisabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setThumbTintList(IsEnabledMessage(this.thumbEnabledColor, this.thumbDisabledColor));
    }

    public final void setThumbEnabledBorderColor(int i) {
        this.thumbEnabledBorderColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setThumbStrokeColor(IsEnabledMessage(this.thumbEnabledBorderColor, this.thumbDisabledBorderColor));
    }

    public final void setThumbDisabledBorderColor(int i) {
        this.thumbDisabledBorderColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setThumbStrokeColor(IsEnabledMessage(this.thumbEnabledBorderColor, this.thumbDisabledBorderColor));
    }

    public final void setThumbBorderWidth(float f) {
        this.thumbBorderWidth = f;
        this.IsEnabledMessage.IsEnabledMessage.setThumbStrokeWidth(f);
    }

    public final void setThumbRadius(float f) {
        this.thumbRadius = f;
        this.IsEnabledMessage.IsEnabledMessage.setThumbRadius((int) f);
    }

    public final void setLabelBehavior(SomaSliderLabelBehavior somaSliderLabelBehavior) {
        this.labelBehavior = somaSliderLabelBehavior;
        RangeSlider rangeSlider = this.IsEnabledMessage.IsEnabledMessage;
        if (somaSliderLabelBehavior == null) {
            somaSliderLabelBehavior = SomaSliderLabelBehavior.ColorUtils;
        }
        rangeSlider.setLabelBehavior(somaSliderLabelBehavior.IsEnabledMessage);
    }

    public final void setTickActiveEnabledColor(int i) {
        this.tickActiveEnabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTickActiveTintList(IsEnabledMessage(this.tickActiveEnabledColor, this.tickActiveDisabledColor));
    }

    public final void setTickActiveDisabledColor(int i) {
        this.tickActiveDisabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTickActiveTintList(IsEnabledMessage(this.tickActiveEnabledColor, this.tickActiveDisabledColor));
    }

    public final void setTickInactiveEnabledColor(int i) {
        this.tickInactiveEnabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTickInactiveTintList(IsEnabledMessage(this.tickInactiveEnabledColor, this.tickInactiveDisabledColor));
    }

    public final void setTickInactiveDisabledColor(int i) {
        this.tickInactiveDisabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTickInactiveTintList(IsEnabledMessage(this.tickInactiveEnabledColor, this.tickInactiveDisabledColor));
    }

    public final void setTrackInactiveEnabledColor(int i) {
        this.trackInactiveEnabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTrackInactiveTintList(IsEnabledMessage(this.trackInactiveEnabledColor, this.trackInactiveDisabledColor));
    }

    public final void setTrackInactiveDisabledColor(int i) {
        this.trackInactiveDisabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTrackInactiveTintList(IsEnabledMessage(this.trackInactiveEnabledColor, this.trackInactiveDisabledColor));
    }

    public final void setTrackActiveEnabledColor(int i) {
        this.trackActiveEnabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTrackActiveTintList(IsEnabledMessage(this.trackActiveEnabledColor, this.trackActiveDisabledColor));
    }

    public final void setTrackActiveDisabledColor(int i) {
        this.trackActiveDisabledColor = i;
        this.IsEnabledMessage.IsEnabledMessage.setTrackActiveTintList(IsEnabledMessage(this.trackActiveEnabledColor, this.trackActiveDisabledColor));
    }

    public final void setTrackHeight(int i) {
        this.trackHeight = i;
        this.IsEnabledMessage.IsEnabledMessage.setTrackHeight(this.trackHeight);
    }

    public final void setLabelMarginTop(float f) {
        this.labelMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessage.ColorUtilsCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int i = (int) f;
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = i;
        ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessage.IsEnabledMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((RelativeLayout.LayoutParams) layoutParams2).topMargin = i;
    }

    public final void setMinLabel(String str) {
        this.minLabel = str;
        this.IsEnabledMessage.ColorUtilsCompanion.setText(this.minLabel);
    }

    public final void setMaxLabel(String str) {
        this.maxLabel = str;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setText(this.maxLabel);
    }

    public final void setMinLabelStyle(int i) {
        this.minLabelStyle = i;
        this.IsEnabledMessage.ColorUtilsCompanion.setTextAppearance(getContext(), i);
    }

    public final void setMaxLabelStyle(int i) {
        this.maxLabelStyle = i;
        this.IsEnabledMessage.ColorUtilsCompanion.setTextAppearance(getContext(), i);
    }

    public final void setMax(int i) {
        this.max = i;
        this.IsEnabledMessage.IsEnabledMessage.setValueTo(i);
    }

    public final void setMin(int i) {
        this.min = i;
        this.IsEnabledMessage.IsEnabledMessage.setValueFrom(i);
    }

    public final void setStep(int i) {
        this.step = i;
        this.IsEnabledMessage.IsEnabledMessage.setStepSize(this.step);
    }

    public final void setType(SliderType sliderType) {
        List<Float> listEmptyList;
        this.type = sliderType;
        RangeSlider rangeSlider = this.IsEnabledMessage.IsEnabledMessage;
        if (sliderType instanceof SliderType.Single) {
            listEmptyList = CollectionsKt.listOf(Float.valueOf(((SliderType.Single) sliderType).ColorUtilsCompanion));
        } else if (sliderType instanceof SliderType.Range) {
            SliderType.Range range = (SliderType.Range) sliderType;
            listEmptyList = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(range.FlutterError), Float.valueOf(range.ColorUtilsCompanion)});
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        rangeSlider.setValues(listEmptyList);
    }

    public final void setOnSliderTouchListener(RangeSlider.OnSliderTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "");
        this.IsEnabledMessage.IsEnabledMessage.addOnSliderTouchListener(listener);
    }

    public final void setOnChangeSliderListener(RangeSlider.OnChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "");
        this.IsEnabledMessage.IsEnabledMessage.addOnChangeListener(listener);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "", "<init>", "()V", "Single", HttpHeaders.RANGE, "Lcom/xpinc/soma/progress/SomaSlider$SliderType$Range;", "Lcom/xpinc/soma/progress/SomaSlider$SliderType$Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class SliderType {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lcom/xpinc/soma/progress/SomaSlider$SliderType$Single;", "Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Single extends SliderType {

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            final int ColorUtilsCompanion;

            public Single(int i) {
                super(null);
                this.ColorUtilsCompanion = i;
            }

            public final String toString() {
                int i = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Single(ColorUtilsCompanion=");
                sb.append(i);
                sb.append(")");
                return sb.toString();
            }

            /* JADX INFO: renamed from: hashCode, reason: from getter */
            public final int getColorUtilsCompanion() {
                return this.ColorUtilsCompanion;
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                return (p0 instanceof Single) && this.ColorUtilsCompanion == ((Single) p0).ColorUtilsCompanion;
            }
        }

        private SliderType() {
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/progress/SomaSlider$SliderType$Range;", "Lcom/xpinc/soma/progress/SomaSlider$SliderType;", "", "p0", "p1", "<init>", "(II)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Range extends SliderType {
            final int FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            final int ColorUtilsCompanion;

            public Range(int i, int i2) {
                super(null);
                this.FlutterError = i;
                this.ColorUtilsCompanion = i2;
            }

            public final String toString() {
                int i = this.FlutterError;
                int i2 = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Range(FlutterError=");
                sb.append(i);
                sb.append(", ColorUtilsCompanion=");
                sb.append(i2);
                sb.append(")");
                return sb.toString();
            }

            public final int hashCode() {
                return (this.FlutterError * 31) + this.ColorUtilsCompanion;
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Range)) {
                    return false;
                }
                Range range = (Range) p0;
                return this.FlutterError == range.FlutterError && this.ColorUtilsCompanion == range.ColorUtilsCompanion;
            }
        }

        public /* synthetic */ SliderType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static ColorStateList IsEnabledMessage(int p0, int p1) {
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_enabled}}, new int[]{p1, p0, p0});
    }

    public final SliderType getType() {
        return this.type;
    }

    public final int getTrackInactiveEnabledColor() {
        return this.trackInactiveEnabledColor;
    }

    public final int getTrackInactiveDisabledColor() {
        return this.trackInactiveDisabledColor;
    }

    public final int getTrackHeight() {
        return this.trackHeight;
    }

    public final int getTrackActiveEnabledColor() {
        return this.trackActiveEnabledColor;
    }

    public final int getTrackActiveDisabledColor() {
        return this.trackActiveDisabledColor;
    }

    public final int getTickInactiveEnabledColor() {
        return this.tickInactiveEnabledColor;
    }

    public final int getTickInactiveDisabledColor() {
        return this.tickInactiveDisabledColor;
    }

    public final int getTickActiveEnabledColor() {
        return this.tickActiveEnabledColor;
    }

    public final int getTickActiveDisabledColor() {
        return this.tickActiveDisabledColor;
    }

    public final float getThumbRadius() {
        return this.thumbRadius;
    }

    public final int getThumbEnabledColor() {
        return this.thumbEnabledColor;
    }

    public final int getThumbEnabledBorderColor() {
        return this.thumbEnabledBorderColor;
    }

    public final int getThumbDisabledColor() {
        return this.thumbDisabledColor;
    }

    public final int getThumbDisabledBorderColor() {
        return this.thumbDisabledBorderColor;
    }

    public final float getThumbBorderWidth() {
        return this.thumbBorderWidth;
    }

    public final int getStep() {
        return this.step;
    }

    public final int getMinLabelStyle() {
        return this.minLabelStyle;
    }

    public final String getMinLabel() {
        return this.minLabel;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getMaxLabelStyle() {
        return this.maxLabelStyle;
    }

    public final String getMaxLabel() {
        return this.maxLabel;
    }

    public final int getMax() {
        return this.max;
    }

    public final float getLabelMarginTop() {
        return this.labelMarginTop;
    }

    public final SomaSliderLabelBehavior getLabelBehavior() {
        return this.labelBehavior;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSlider(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSlider(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
