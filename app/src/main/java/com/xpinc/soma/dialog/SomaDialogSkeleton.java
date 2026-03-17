package com.xpinc.soma.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.dialog.databinding.DialogSomaSkeletonBinding;
import com.xpinc.soma.drawableutils.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010#\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R*\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR*\u0010)\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR*\u0010,\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR*\u0010/\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR*\u00102\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR*\u00105\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001b\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR*\u00108\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001b\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR*\u0010;\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001b\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR*\u0010>\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001b\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR*\u0010A\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001b\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR*\u0010D\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010\u001b\u001a\u0004\bE\u0010\u001d\"\u0004\bF\u0010\u001fR*\u0010G\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u001b\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR*\u0010J\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u001b\u001a\u0004\bK\u0010\u001d\"\u0004\bL\u0010\u001fR*\u0010M\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u001b\u001a\u0004\bN\u0010\u001d\"\u0004\bO\u0010\u001fR*\u0010P\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010\u001b\u001a\u0004\bQ\u0010\u001d\"\u0004\bR\u0010\u001fR*\u0010T\u001a\u00020S2\u0006\u0010\u000f\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y"}, d2 = {"Lcom/xpinc/soma/dialog/SomaDialogSkeleton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/dialog/databinding/DialogSomaSkeletonBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/dialog/databinding/DialogSomaSkeletonBinding;", "FlutterError", "value", "componentColorSkeleton", "I", "getComponentColorSkeleton", "()I", "setComponentColorSkeleton", "(I)V", "backgroundComponentSkeleton", "getBackgroundComponentSkeleton", "setBackgroundComponentSkeleton", "", "infoIconSizeSkeleton", CoreConstants.Wrapper.Type.FLUTTER, "getInfoIconSizeSkeleton", "()F", "setInfoIconSizeSkeleton", "(F)V", "infoIconBorderSizeSkeleton", "getInfoIconBorderSizeSkeleton", "setInfoIconBorderSizeSkeleton", "infoIconBorderColorSkeleton", "getInfoIconBorderColorSkeleton", "setInfoIconBorderColorSkeleton", "infoIconMarginStartSkeleton", "getInfoIconMarginStartSkeleton", "setInfoIconMarginStartSkeleton", "infoIconMarginEndSkeleton", "getInfoIconMarginEndSkeleton", "setInfoIconMarginEndSkeleton", "infoIconMarginTopSkeleton", "getInfoIconMarginTopSkeleton", "setInfoIconMarginTopSkeleton", "titleMarginStartSkeleton", "getTitleMarginStartSkeleton", "setTitleMarginStartSkeleton", "titleMarginEndSkeleton", "getTitleMarginEndSkeleton", "setTitleMarginEndSkeleton", "titleHeightSkeleton", "getTitleHeightSkeleton", "setTitleHeightSkeleton", "messageMarginTopSkeleton", "getMessageMarginTopSkeleton", "setMessageMarginTopSkeleton", "messageMarginStartSkeleton", "getMessageMarginStartSkeleton", "setMessageMarginStartSkeleton", "messageMarginEndSkeleton", "getMessageMarginEndSkeleton", "setMessageMarginEndSkeleton", "messageHeightSkeleton", "getMessageHeightSkeleton", "setMessageHeightSkeleton", "containerMarginTopSkeleton", "getContainerMarginTopSkeleton", "setContainerMarginTopSkeleton", "containerMarginBottomSkeleton", "getContainerMarginBottomSkeleton", "setContainerMarginBottomSkeleton", "containerMarginStartSkeleton", "getContainerMarginStartSkeleton", "setContainerMarginStartSkeleton", "containerMarginEndSkeleton", "getContainerMarginEndSkeleton", "setContainerMarginEndSkeleton", "containerHeightSkeleton", "getContainerHeightSkeleton", "setContainerHeightSkeleton", "", "showTimer", "Z", "getShowTimer", "()Z", "setShowTimer", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDialogSkeleton extends LinearLayout {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DialogSomaSkeletonBinding FlutterError;
    private int backgroundComponentSkeleton;
    private int componentColorSkeleton;
    private float containerHeightSkeleton;
    private float containerMarginBottomSkeleton;
    private float containerMarginEndSkeleton;
    private float containerMarginStartSkeleton;
    private float containerMarginTopSkeleton;
    private int infoIconBorderColorSkeleton;
    private float infoIconBorderSizeSkeleton;
    private float infoIconMarginEndSkeleton;
    private float infoIconMarginStartSkeleton;
    private float infoIconMarginTopSkeleton;
    private float infoIconSizeSkeleton;
    private float messageHeightSkeleton;
    private float messageMarginEndSkeleton;
    private float messageMarginStartSkeleton;
    private float messageMarginTopSkeleton;
    private boolean showTimer;
    private float titleHeightSkeleton;
    private float titleMarginEndSkeleton;
    private float titleMarginStartSkeleton;

    public /* synthetic */ SomaDialogSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaDialogSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        DialogSomaSkeletonBinding dialogSomaSkeletonBindingColorUtilsCompanion = DialogSomaSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(dialogSomaSkeletonBindingColorUtilsCompanion, "");
        this.FlutterError = dialogSomaSkeletonBindingColorUtilsCompanion;
        this.showTimer = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi181, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setComponentColorSkeleton(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 0));
        setBackgroundComponentSkeleton(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi29, 0));
        setInfoIconSizeSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItem, 0.0f));
        setInfoIconBorderSizeSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBase1, 0.0f));
        setInfoIconBorderColorSkeleton(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatOnActiveChangeListener, 0));
        setInfoIconMarginStartSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItem1, 0.0f));
        setInfoIconMarginEndSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, 0.0f));
        setTitleMarginStartSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatToken, 0.0f));
        setTitleMarginEndSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatToken1, 0.0f));
        setTitleHeightSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.ParcelableVolumeInfo, 0.0f));
        setMessageMarginTopSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatResultReceiverWrapper1, 0.0f));
        setMessageHeightSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItemApi21Impl, 0.0f));
        setContainerMarginTopSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 0.0f));
        setContainerMarginBottomSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi22, 0.0f));
        setContainerMarginStartSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, 0.0f));
        setContainerMarginEndSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi28, 0.0f));
        setContainerHeightSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBase, 0.0f));
        setMessageMarginStartSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatResultReceiverWrapper, 0.0f));
        setMessageMarginEndSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 0.0f));
        setInfoIconMarginTopSkeleton(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatRegistrationCallback, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setComponentColorSkeleton(int i) {
        View view;
        View view2;
        View view3;
        ImageView imageView;
        this.componentColorSkeleton = i;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding != null && (imageView = dialogSomaSkeletonBinding.FlutterError) != null) {
            imageView.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) this.infoIconSizeSkeleton, this.componentColorSkeleton, (int) this.infoIconBorderSizeSkeleton, this.infoIconBorderColorSkeleton));
        }
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding2 = this.FlutterError;
        if (dialogSomaSkeletonBinding2 != null && (view3 = dialogSomaSkeletonBinding2.IsEnabledMessageCompanion) != null) {
            view3.setBackgroundColor(i);
        }
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding3 = this.FlutterError;
        if (dialogSomaSkeletonBinding3 != null && (view2 = dialogSomaSkeletonBinding3.ToggleMessageCompanion) != null) {
            view2.setBackgroundColor(i);
        }
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding4 = this.FlutterError;
        if (dialogSomaSkeletonBinding4 == null || (view = dialogSomaSkeletonBinding4.ColorUtils) == null) {
            return;
        }
        view.setBackgroundColor(i);
    }

    public final void setBackgroundComponentSkeleton(int i) {
        LinearLayout linearLayout;
        this.backgroundComponentSkeleton = i;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding == null || (linearLayout = dialogSomaSkeletonBinding.IsEnabledMessage) == null) {
            return;
        }
        linearLayout.setBackgroundColor(i);
    }

    public final void setInfoIconSizeSkeleton(float f) {
        ImageView imageView;
        this.infoIconSizeSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) this.infoIconSizeSkeleton, this.componentColorSkeleton, (int) this.infoIconBorderSizeSkeleton, this.infoIconBorderColorSkeleton));
    }

    public final void setInfoIconBorderSizeSkeleton(float f) {
        ImageView imageView;
        this.infoIconBorderSizeSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) this.infoIconSizeSkeleton, this.componentColorSkeleton, (int) this.infoIconBorderSizeSkeleton, this.infoIconBorderColorSkeleton));
    }

    public final void setInfoIconBorderColorSkeleton(int i) {
        ImageView imageView;
        this.infoIconBorderColorSkeleton = i;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) this.infoIconSizeSkeleton, this.componentColorSkeleton, (int) this.infoIconBorderSizeSkeleton, this.infoIconBorderColorSkeleton));
    }

    public final void setInfoIconMarginStartSkeleton(float f) {
        ImageView imageView;
        this.infoIconMarginStartSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setInfoIconMarginEndSkeleton(float f) {
        ImageView imageView;
        this.infoIconMarginEndSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setInfoIconMarginTopSkeleton(float f) {
        ImageView imageView;
        this.infoIconMarginTopSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (imageView = dialogSomaSkeletonBinding.FlutterError) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setTitleMarginStartSkeleton(float f) {
        View view;
        this.titleMarginStartSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ToggleMessageCompanion) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setTitleMarginEndSkeleton(float f) {
        View view;
        this.titleMarginEndSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ToggleMessageCompanion) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setTitleHeightSkeleton(float f) {
        this.titleHeightSkeleton = f;
        this.FlutterError.ToggleMessageCompanion.getLayoutParams().height = (int) f;
    }

    public final void setMessageMarginTopSkeleton(float f) {
        View view;
        this.messageMarginTopSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.IsEnabledMessageCompanion) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setMessageMarginStartSkeleton(float f) {
        View view;
        this.messageMarginStartSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.IsEnabledMessageCompanion) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setMessageMarginEndSkeleton(float f) {
        View view;
        this.messageMarginEndSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.IsEnabledMessageCompanion) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setMessageHeightSkeleton(float f) {
        this.messageHeightSkeleton = f;
        this.FlutterError.IsEnabledMessageCompanion.getLayoutParams().height = (int) f;
    }

    public final void setContainerMarginTopSkeleton(float f) {
        View view;
        this.containerMarginTopSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ColorUtils) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setContainerMarginBottomSkeleton(float f) {
        View view;
        this.containerMarginBottomSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ColorUtils) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
    }

    public final void setContainerMarginStartSkeleton(float f) {
        View view;
        this.containerMarginStartSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ColorUtils) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setContainerMarginEndSkeleton(float f) {
        View view;
        this.containerMarginEndSkeleton = f;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogSomaSkeletonBinding == null || (view = dialogSomaSkeletonBinding.ColorUtils) == null) ? null : view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setContainerHeightSkeleton(float f) {
        this.containerHeightSkeleton = f;
        this.FlutterError.ColorUtils.getLayoutParams().height = (int) f;
    }

    public final void setShowTimer(boolean z) {
        ShimmerFrameLayout shimmerFrameLayout;
        this.showTimer = z;
        DialogSomaSkeletonBinding dialogSomaSkeletonBinding = this.FlutterError;
        if (dialogSomaSkeletonBinding == null || (shimmerFrameLayout = dialogSomaSkeletonBinding.ColorUtilsCompanion) == null) {
            return;
        }
        shimmerFrameLayout.showShimmer(z);
    }

    public final float getTitleMarginStartSkeleton() {
        return this.titleMarginStartSkeleton;
    }

    public final float getTitleMarginEndSkeleton() {
        return this.titleMarginEndSkeleton;
    }

    public final float getTitleHeightSkeleton() {
        return this.titleHeightSkeleton;
    }

    public final boolean getShowTimer() {
        return this.showTimer;
    }

    public final float getMessageMarginTopSkeleton() {
        return this.messageMarginTopSkeleton;
    }

    public final float getMessageMarginStartSkeleton() {
        return this.messageMarginStartSkeleton;
    }

    public final float getMessageMarginEndSkeleton() {
        return this.messageMarginEndSkeleton;
    }

    public final float getMessageHeightSkeleton() {
        return this.messageHeightSkeleton;
    }

    public final float getInfoIconSizeSkeleton() {
        return this.infoIconSizeSkeleton;
    }

    public final float getInfoIconMarginTopSkeleton() {
        return this.infoIconMarginTopSkeleton;
    }

    public final float getInfoIconMarginStartSkeleton() {
        return this.infoIconMarginStartSkeleton;
    }

    public final float getInfoIconMarginEndSkeleton() {
        return this.infoIconMarginEndSkeleton;
    }

    public final float getInfoIconBorderSizeSkeleton() {
        return this.infoIconBorderSizeSkeleton;
    }

    public final int getInfoIconBorderColorSkeleton() {
        return this.infoIconBorderColorSkeleton;
    }

    public final float getContainerMarginTopSkeleton() {
        return this.containerMarginTopSkeleton;
    }

    public final float getContainerMarginStartSkeleton() {
        return this.containerMarginStartSkeleton;
    }

    public final float getContainerMarginEndSkeleton() {
        return this.containerMarginEndSkeleton;
    }

    public final float getContainerMarginBottomSkeleton() {
        return this.containerMarginBottomSkeleton;
    }

    public final float getContainerHeightSkeleton() {
        return this.containerHeightSkeleton;
    }

    public final int getComponentColorSkeleton() {
        return this.componentColorSkeleton;
    }

    public final int getBackgroundComponentSkeleton() {
        return this.backgroundComponentSkeleton;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialogSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialogSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialogSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
