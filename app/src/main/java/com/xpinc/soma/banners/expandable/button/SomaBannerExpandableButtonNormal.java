package com.xpinc.soma.banners.expandable.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableButtonNormalBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.TextViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonVO;", "value", "somaBannerExpandableButtonVO", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonVO;", "getSomaBannerExpandableButtonVO", "()Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonVO;", "setSomaBannerExpandableButtonVO", "(Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonVO;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonNormalBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonNormalBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableButtonNormal extends ConstraintLayout implements SomaBannerExpandable {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBannerExpandableButtonNormalBinding ColorUtilsCompanion;
    private SomaBannerExpandableButtonVO somaBannerExpandableButtonVO;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableButtonNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.somaBannerExpandableButtonVO = new SomaBannerExpandableButtonVO(null, null, null, null, null, null, 63, null);
        SomaBannerExpandableButtonNormalBinding somaBannerExpandableButtonNormalBindingColorUtilsCompanion = SomaBannerExpandableButtonNormalBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableButtonNormalBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = somaBannerExpandableButtonNormalBindingColorUtilsCompanion;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableButtonNormalBindingColorUtilsCompanion.Messages_gKt.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
        somaBannerExpandableButtonNormalBindingColorUtilsCompanion.WakelockPlusApi.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
        somaBannerExpandableButtonNormalBindingColorUtilsCompanion.ColorUtilsCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompatStyle, 0));
        somaBannerExpandableButtonNormalBindingColorUtilsCompanion.ColorUtilsCompanion.setMaxLines(typedArrayObtainStyledAttributes.getInteger(R.styleable.IMediaControllerCallbackStub, 2));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessage();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    public final void setSomaBannerExpandableButtonVO(SomaBannerExpandableButtonVO somaBannerExpandableButtonVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableButtonVO, "");
        this.somaBannerExpandableButtonVO = somaBannerExpandableButtonVO;
        IsEnabledMessage();
    }

    private final void IsEnabledMessage() {
        SomaBannerExpandableButtonNormalBinding somaBannerExpandableButtonNormalBinding = this.ColorUtilsCompanion;
        SomaTextView somaTextView = somaBannerExpandableButtonNormalBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView, this.somaBannerExpandableButtonVO.ColorUtils);
        SomaTextView somaTextView2 = somaBannerExpandableButtonNormalBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView2, this.somaBannerExpandableButtonVO.ColorUtilsCompanion);
        SomaButton somaButton = somaBannerExpandableButtonNormalBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaButton, this.somaBannerExpandableButtonVO.ToggleMessage);
        Integer num = this.somaBannerExpandableButtonVO.IsEnabledMessageCompanion;
        if (num != null) {
            somaBannerExpandableButtonNormalBinding.FlutterError.setImageResource(num.intValue());
        }
        Bitmap bitmap = this.somaBannerExpandableButtonVO.IsEnabledMessage;
        if (bitmap != null) {
            somaBannerExpandableButtonNormalBinding.FlutterError.setImageBitmap(bitmap);
        }
        Drawable drawable = this.somaBannerExpandableButtonVO.FlutterError;
        if (drawable != null) {
            somaBannerExpandableButtonNormalBinding.FlutterError.setImageDrawable(drawable);
        }
    }

    public final SomaBannerExpandableButtonVO getSomaBannerExpandableButtonVO() {
        return this.somaBannerExpandableButtonVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
