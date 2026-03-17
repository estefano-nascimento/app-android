package com.xpinc.soma.banners.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableLinkNormalBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import com.xpinc.soma.typography.LinkText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "FlutterError", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "value", "somaBannerExpandableLinkVO", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "getSomaBannerExpandableLinkVO", "()Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "setSomaBannerExpandableLinkVO", "(Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkNormalBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkNormalBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableLinkNormal extends ConstraintLayout implements SomaBannerExpandable {
    private final SomaBannerExpandableLinkNormalBinding ColorUtils;
    private SomaBannerExpandableLinkVO somaBannerExpandableLinkVO;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableLinkNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.somaBannerExpandableLinkVO = new SomaBannerExpandableLinkVO(null, null, null, null, null, null, null, 127, null);
        SomaBannerExpandableLinkNormalBinding somaBannerExpandableLinkNormalBindingColorUtils = SomaBannerExpandableLinkNormalBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableLinkNormalBindingColorUtils, "");
        this.ColorUtils = somaBannerExpandableLinkNormalBindingColorUtils;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableLinkNormalBindingColorUtils.WakelockPlusApiCompanion.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        somaBannerExpandableLinkNormalBindingColorUtils.ToggleMessage.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        somaBannerExpandableLinkNormalBindingColorUtils.ColorUtilsCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        somaBannerExpandableLinkNormalBindingColorUtils.ColorUtilsCompanion.setMaxLines(typedArrayObtainStyledAttributes.getInteger(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 2));
        somaBannerExpandableLinkNormalBindingColorUtils.ColorUtils.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        somaBannerExpandableLinkNormalBindingColorUtils.ColorUtils.setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    public final void setSomaBannerExpandableLinkVO(SomaBannerExpandableLinkVO somaBannerExpandableLinkVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableLinkVO, "");
        this.somaBannerExpandableLinkVO = somaBannerExpandableLinkVO;
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        SomaBannerExpandableLinkNormalBinding somaBannerExpandableLinkNormalBinding = this.ColorUtils;
        somaBannerExpandableLinkNormalBinding.ToggleMessage.setText(this.somaBannerExpandableLinkVO.IsEnabledMessageCompanion);
        somaBannerExpandableLinkNormalBinding.ColorUtilsCompanion.setText(this.somaBannerExpandableLinkVO.ColorUtilsCompanion);
        somaBannerExpandableLinkNormalBinding.ColorUtils.setText(this.somaBannerExpandableLinkVO.ToggleMessage);
        LinkText linkText = somaBannerExpandableLinkNormalBinding.ColorUtils;
        Integer num = this.somaBannerExpandableLinkVO.Messages_gKt;
        linkText.setIconResource(num != null ? num.intValue() : 0);
        Integer num2 = this.somaBannerExpandableLinkVO.ColorUtils;
        if (num2 != null) {
            somaBannerExpandableLinkNormalBinding.FlutterError.setImageResource(num2.intValue());
        }
        Bitmap bitmap = this.somaBannerExpandableLinkVO.FlutterError;
        if (bitmap != null) {
            somaBannerExpandableLinkNormalBinding.FlutterError.setImageBitmap(bitmap);
        }
        Drawable drawable = this.somaBannerExpandableLinkVO.IsEnabledMessage;
        if (drawable != null) {
            somaBannerExpandableLinkNormalBinding.FlutterError.setImageDrawable(drawable);
        }
    }

    public final SomaBannerExpandableLinkVO getSomaBannerExpandableLinkVO() {
        return this.somaBannerExpandableLinkVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
