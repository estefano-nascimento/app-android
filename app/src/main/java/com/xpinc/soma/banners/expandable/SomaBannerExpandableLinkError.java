package com.xpinc.soma.banners.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableLinkErrorBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkError;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "FlutterError", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "value", "somaBannerExpandableLinkErrorVO", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "getSomaBannerExpandableLinkErrorVO", "()Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "setSomaBannerExpandableLinkErrorVO", "(Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkErrorBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkErrorBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableLinkError extends ConstraintLayout implements SomaBannerExpandable {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBannerExpandableLinkErrorBinding IsEnabledMessageCompanion;
    private SomaBannerExpandableLinkErrorVO somaBannerExpandableLinkErrorVO;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableLinkError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.somaBannerExpandableLinkErrorVO = new SomaBannerExpandableLinkErrorVO(null, null, 3, null);
        SomaBannerExpandableLinkErrorBinding somaBannerExpandableLinkErrorBindingFlutterError = SomaBannerExpandableLinkErrorBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableLinkErrorBindingFlutterError, "");
        this.IsEnabledMessageCompanion = somaBannerExpandableLinkErrorBindingFlutterError;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableLinkErrorBindingFlutterError.ColorUtilsCompanion.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        somaBannerExpandableLinkErrorBindingFlutterError.ColorUtils.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        AppCompatImageView appCompatImageView = somaBannerExpandableLinkErrorBindingFlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessage();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    public final void setSomaBannerExpandableLinkErrorVO(SomaBannerExpandableLinkErrorVO somaBannerExpandableLinkErrorVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableLinkErrorVO, "");
        this.somaBannerExpandableLinkErrorVO = somaBannerExpandableLinkErrorVO;
        IsEnabledMessage();
    }

    private final void IsEnabledMessage() {
        String str;
        SomaBannerExpandableLinkErrorBinding somaBannerExpandableLinkErrorBinding = this.IsEnabledMessageCompanion;
        AppCompatImageView appCompatImageView = somaBannerExpandableLinkErrorBinding.FlutterError;
        Context context = getContext();
        Integer num = this.somaBannerExpandableLinkErrorVO.IsEnabledMessageCompanion;
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(context, num != null ? num.intValue() : R.drawable.ColorUtils));
        SomaTextView somaTextView = somaBannerExpandableLinkErrorBinding.ColorUtils;
        String str2 = this.somaBannerExpandableLinkErrorVO.ColorUtils;
        if (str2 != null) {
            str = str2;
        } else {
            String string = getContext().getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            str = string;
        }
        somaTextView.setText(str);
    }

    public final SomaBannerExpandableLinkErrorVO getSomaBannerExpandableLinkErrorVO() {
        return this.somaBannerExpandableLinkErrorVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
