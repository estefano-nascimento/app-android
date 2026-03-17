package com.xpinc.soma.feedback;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.xpinc.soma.feedback.databinding.SomaFeedbackBinding;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u001aR\u0016\u0010\u0019\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\"8\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u001b\u0010 R(\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0003\u001a\u0004\u0018\u00010\"8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u0010$\"\u0004\b\u0019\u0010&R\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b'\u0010\u0018"}, d2 = {"Lcom/xpinc/soma/feedback/SomaFeedback;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/feedback/databinding/SomaFeedbackBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/feedback/databinding/SomaFeedbackBinding;", "FlutterError", "Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "value", "viewObject", "Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "getViewObject", "()Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "setViewObject", "(Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;)V", "ColorUtils", "Ljava/lang/Integer;", "IsEnabledMessage", "(Ljava/lang/Integer;)V", "IsEnabledMessageCompanion", "iconColor", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "I", "WakelockPlusApiCompanion", "", "WakelockPlusApi", "Ljava/lang/String;", "ToggleMessageCompanion", "(Ljava/lang/String;)V", "ToggleMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaFeedback extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaFeedbackBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private Integer iconColor;
    private SomaFeedbackVO viewObject;

    public /* synthetic */ SomaFeedback(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaFeedback(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        SomaFeedbackBinding somaFeedbackBindingColorUtils = SomaFeedbackBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaFeedbackBindingColorUtils, "");
        this.FlutterError = somaFeedbackBindingColorUtils;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        IsEnabledMessage(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallbackDefault, 0)));
        int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompat);
        this.ColorUtils = iIsEnabledMessage;
        somaFeedbackBindingColorUtils.IsEnabledMessageCompanion.setTextColor(iIsEnabledMessage);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallbackMessageHandler);
        this.ColorUtilsCompanion = string;
        if (string != null) {
            somaFeedbackBindingColorUtils.IsEnabledMessageCompanion.setText(string);
        }
        int iIsEnabledMessage2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionDefault);
        this.ToggleMessageCompanion = iIsEnabledMessage2;
        somaFeedbackBindingColorUtils.IsEnabledMessage.setTextColor(iIsEnabledMessage2);
        IsEnabledMessage(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSessionStubProxy));
        setIconColor(Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSession)));
        int iIsEnabledMessage3 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.RatingCompatStyle);
        this.IsEnabledMessage = iIsEnabledMessage3;
        Drawable background = somaFeedbackBindingColorUtils.ColorUtils.getBackground();
        if (Build.VERSION.SDK_INT < 29) {
            background.setColorFilter(iIsEnabledMessage3, PorterDuff.Mode.SRC_ATOP);
        } else {
            Api26Bitmap$$ExternalSyntheticApiModelOutline0.ToggleMessage();
            background.setColorFilter(Api26Bitmap$$ExternalSyntheticApiModelOutline0.dq_(iIsEnabledMessage3, BlendMode.SRC_ATOP));
        }
        Integer numValueOf = Integer.valueOf(AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IMediaSession_Parcel));
        this.WakelockPlusApiCompanion = numValueOf;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (numValueOf.intValue() != 0) {
                ViewGroup.LayoutParams layoutParams = somaFeedbackBindingColorUtils.IsEnabledMessageCompanion.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iIntValue;
                ViewGroup.LayoutParams layoutParams2 = somaFeedbackBindingColorUtils.IsEnabledMessage.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iIntValue;
            }
        }
        TextViewCompat.FlutterError(somaFeedbackBindingColorUtils.IsEnabledMessageCompanion, typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallback, 0));
        TextViewCompat.FlutterError(somaFeedbackBindingColorUtils.IsEnabledMessage, typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSessionStub, 0));
        int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallback_Parcel);
        int iColorUtilsCompanion2 = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackStubProxy);
        ViewGroup.LayoutParams layoutParams3 = somaFeedbackBindingColorUtils.ColorUtils.getLayoutParams();
        layoutParams3.width = iColorUtilsCompanion;
        layoutParams3.height = iColorUtilsCompanion2;
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void IsEnabledMessage(Integer num) {
        int iIntValue;
        this.IsEnabledMessageCompanion = num;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            return;
        }
        this.FlutterError.FlutterError.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
    }

    public final void setIconColor(Integer num) {
        int iIntValue;
        this.iconColor = num;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            return;
        }
        ImageView imageView = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, iIntValue);
    }

    private final void IsEnabledMessage(String str) {
        this.WakelockPlusApi = str;
        if (str != null) {
            SomaTextView somaTextView = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            this.FlutterError.IsEnabledMessage.setText(str);
            return;
        }
        SomaTextView somaTextView2 = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    public final void setViewObject(SomaFeedbackVO somaFeedbackVO) {
        this.viewObject = somaFeedbackVO;
        if (somaFeedbackVO != null) {
            String title = somaFeedbackVO.getTitle();
            this.ColorUtilsCompanion = title;
            if (title != null) {
                this.FlutterError.IsEnabledMessageCompanion.setText(title);
            }
            IsEnabledMessage(somaFeedbackVO.getMessage());
            IsEnabledMessage(somaFeedbackVO.getIconRes());
            if (somaFeedbackVO.getIconColor() != null) {
                setIconColor(Integer.valueOf(Color.parseColor(somaFeedbackVO.getIconColor())));
            }
        }
    }

    public final SomaFeedbackVO getViewObject() {
        return this.viewObject;
    }

    public final Integer getIconColor() {
        return this.iconColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaFeedback(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaFeedback(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaFeedback(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
