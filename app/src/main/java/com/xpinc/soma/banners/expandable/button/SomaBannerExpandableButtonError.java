package com.xpinc.soma.banners.expandable.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableButtonErrorBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonError;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonErrorVO;", "value", "somaBannerExpandableButtonErrorVO", "Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonErrorVO;", "getSomaBannerExpandableButtonErrorVO", "()Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonErrorVO;", "setSomaBannerExpandableButtonErrorVO", "(Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonErrorVO;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonErrorBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonErrorBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableButtonError extends ConstraintLayout implements SomaBannerExpandable {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBannerExpandableButtonErrorBinding ColorUtils;
    private SomaBannerExpandableButtonErrorVO somaBannerExpandableButtonErrorVO;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableButtonError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.somaBannerExpandableButtonErrorVO = new SomaBannerExpandableButtonErrorVO(null, null, 3, null);
        SomaBannerExpandableButtonErrorBinding somaBannerExpandableButtonErrorBindingFlutterError = SomaBannerExpandableButtonErrorBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableButtonErrorBindingFlutterError, "");
        this.ColorUtils = somaBannerExpandableButtonErrorBindingFlutterError;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableButtonErrorBindingFlutterError.IsEnabledMessageCompanion.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
        somaBannerExpandableButtonErrorBindingFlutterError.ColorUtils.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
        AppCompatImageView appCompatImageView = somaBannerExpandableButtonErrorBindingFlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessage();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    public final void setSomaBannerExpandableButtonErrorVO(SomaBannerExpandableButtonErrorVO somaBannerExpandableButtonErrorVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableButtonErrorVO, "");
        this.somaBannerExpandableButtonErrorVO = somaBannerExpandableButtonErrorVO;
        IsEnabledMessage();
    }

    private final void IsEnabledMessage() {
        String str;
        SomaBannerExpandableButtonErrorBinding somaBannerExpandableButtonErrorBinding = this.ColorUtils;
        AppCompatImageView appCompatImageView = somaBannerExpandableButtonErrorBinding.IsEnabledMessage;
        Context context = getContext();
        Integer num = this.somaBannerExpandableButtonErrorVO.IsEnabledMessage;
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(context, num != null ? num.intValue() : R.drawable.ColorUtils));
        SomaTextView somaTextView = somaBannerExpandableButtonErrorBinding.ColorUtils;
        String str2 = this.somaBannerExpandableButtonErrorVO.ColorUtilsCompanion;
        if (str2 != null) {
            str = str2;
        } else {
            String string = getContext().getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            str = string;
        }
        somaTextView.setText(str);
    }

    public final SomaBannerExpandableButtonErrorVO getSomaBannerExpandableButtonErrorVO() {
        return this.somaBannerExpandableButtonErrorVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
