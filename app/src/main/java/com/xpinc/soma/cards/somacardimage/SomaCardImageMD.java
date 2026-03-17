package com.xpinc.soma.cards.somacardimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardImageMdBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageMdErrorBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageMdSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u0002:\u0002\u0084\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0011\u0010\u000f\u001a\u00020\u00168\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0012R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0016\u00103\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00108R\u0016\u0010\u0011\u001a\u00020;8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u0010<R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010=R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?R*\u0010B\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010H\u001a\u0004\u0018\u00010\f2\b\u0010A\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u00108\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010M\u001a\u0004\u0018\u00010\f2\b\u0010A\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00108\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR.\u0010P\u001a\u0004\u0018\u00010\f2\b\u0010A\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u00108\u001a\u0004\bQ\u0010J\"\u0004\bR\u0010LR*\u0010S\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010\u0012\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR*\u0010X\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010\u0012\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR.\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010A\u001a\u0004\u0018\u00010[8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR.\u0010c\u001a\u0004\u0018\u00010b2\b\u0010A\u001a\u0004\u0018\u00010b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010i\u001a\u0002052\u0006\u0010A\u001a\u0002058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u00106\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010m\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010\u0012\u001a\u0004\bn\u0010U\"\u0004\bo\u0010WR*\u0010p\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010\u0012\u001a\u0004\bq\u0010U\"\u0004\br\u0010WR.\u0010s\u001a\u0004\u0018\u00010[2\b\u0010A\u001a\u0004\u0018\u00010[8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010]\u001a\u0004\bt\u0010_\"\u0004\bu\u0010aR.\u0010v\u001a\u0004\u0018\u00010\u00072\b\u0010A\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R.\u0010|\u001a\u0004\u0018\u00010\u00072\b\u0010A\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010w\u001a\u0004\b}\u0010y\"\u0004\b~\u0010{R.\u0010\u007f\u001a\u00020;2\u0006\u0010A\u001a\u00020;8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0004\b\u007f\u0010<\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/cards/somacardimage/SomaCardImageMD;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/content/res/TypedArray;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroid/content/res/TypedArray;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "I", "ColorUtils", "WakelockPlusApiCodec", "FlutterError", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdBinding;", "ToggleMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdSkeletonBinding;", "bindingSkeleton", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdSkeletonBinding;", "getBindingSkeleton", "()Lcom/xpinc/soma/cards/databinding/SomaCardImageMdSkeletonBinding;", "setBindingSkeleton", "(Lcom/xpinc/soma/cards/databinding/SomaCardImageMdSkeletonBinding;)V", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdErrorBinding;", "bindingError", "Lcom/xpinc/soma/cards/databinding/SomaCardImageMdErrorBinding;", "getBindingError", "()Lcom/xpinc/soma/cards/databinding/SomaCardImageMdErrorBinding;", "setBindingError", "(Lcom/xpinc/soma/cards/databinding/SomaCardImageMdErrorBinding;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Landroid/view/ContextThemeWrapper;", "WakelockPlusApiCompanioncodec2", "Landroid/view/ContextThemeWrapper;", "IsEnabledMessage", "ColorUtilsCompanion", "ToggleMessageCompanion", "Messages_gKt", "", "Z", "WakelockPlusApiCompanion", "Ljava/lang/String;", "WakelockPlusApi", "ArtificialStackFrames", "Landroid/widget/ImageView$ScaleType;", "Landroid/widget/ImageView$ScaleType;", "Landroid/util/AttributeSet;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/content/res/TypedArray;", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "content", "getContent", "setContent", "contentResource", "getContentResource", "()I", "setContentResource", "(I)V", "imageResource", "getImageResource", "setImageResource", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "isVideo", "()Z", "setVideo", "(Z)V", "titleMaxLines", "getTitleMaxLines", "setTitleMaxLines", "contentMaxLines", "getContentMaxLines", "setContentMaxLines", "icon", "getIcon", "setIcon", "iconResource", "Ljava/lang/Integer;", "getIconResource", "()Ljava/lang/Integer;", "setIconResource", "(Ljava/lang/Integer;)V", "iconColor", "getIconColor", "setIconColor", "scaleType", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageMD extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ImageView.ScaleType WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SomaCardImageMdBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private AttributeSet WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private TypedArray WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final ContextThemeWrapper IsEnabledMessage;
    private SomaCardImageMdErrorBinding bindingError;
    private SomaCardImageMdSkeletonBinding bindingSkeleton;
    private String content;
    private int contentMaxLines;
    private int contentResource;
    private StateComponent.State currentState;
    private View currentView;
    private Drawable icon;
    private Integer iconColor;
    private Integer iconResource;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private boolean isVideo;
    private ImageView.ScaleType scaleType;
    private String subtitle;
    private String title;
    private int titleMaxLines;

    public /* synthetic */ SomaCardImageMD(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardImageMD(Context context, AttributeSet attributeSet, int i, int i2) {
        ImageView.ScaleType scaleType;
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.FlutterError = i2;
        SomaCardImageMD somaCardImageMD = this;
        SomaCardImageMdBinding somaCardImageMdBindingIsEnabledMessageCompanion = SomaCardImageMdBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(context, R.style.IsEnabledMessageCompanion)), somaCardImageMD);
        Intrinsics.checkNotNullExpressionValue(somaCardImageMdBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = somaCardImageMdBindingIsEnabledMessageCompanion;
        SomaCardImageMdSkeletonBinding somaCardImageMdSkeletonBindingIsEnabledMessage = SomaCardImageMdSkeletonBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(context, R.style.IsEnabledMessageCompanion)), somaCardImageMD);
        Intrinsics.checkNotNullExpressionValue(somaCardImageMdSkeletonBindingIsEnabledMessage, "");
        this.bindingSkeleton = somaCardImageMdSkeletonBindingIsEnabledMessage;
        SomaCardImageMdErrorBinding somaCardImageMdErrorBindingIsEnabledMessageCompanion = SomaCardImageMdErrorBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(context, R.style.IsEnabledMessageCompanion)), somaCardImageMD);
        Intrinsics.checkNotNullExpressionValue(somaCardImageMdErrorBindingIsEnabledMessageCompanion, "");
        this.bindingError = somaCardImageMdErrorBindingIsEnabledMessageCompanion;
        CardView cardView = somaCardImageMdBindingIsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        this.currentView = cardView;
        this.IsEnabledMessage = new ContextThemeWrapper(context, i2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ImageView.ScaleType.CENTER_CROP;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.titleMaxLines = 2;
        this.contentMaxLines = 2;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver));
        this.ArtificialStackFrames = this.title;
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatState), typedArrayObtainStyledAttributes);
        setContent(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat));
        this.ToggleMessage = this.content;
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi22Impl, 0));
        this.ToggleMessageCompanion = this.imageResource;
        setVideo(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompatBuilder, false));
        this.WakelockPlusApiCompanion = this.isVideo;
        setBackground(null);
        this.Messages_gKt = typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatMediaKeyAction, 0);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo1, 0);
        switch (typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatCustomActionBuilder, -1)) {
            case 0:
                scaleType = ImageView.ScaleType.MATRIX;
                break;
            case 1:
                scaleType = ImageView.ScaleType.FIT_XY;
                break;
            case 2:
                scaleType = ImageView.ScaleType.FIT_START;
                break;
            case 3:
                scaleType = ImageView.ScaleType.FIT_CENTER;
                break;
            case 4:
                scaleType = ImageView.ScaleType.FIT_END;
                break;
            case 5:
                scaleType = ImageView.ScaleType.CENTER;
                break;
            case 6:
                scaleType = ImageView.ScaleType.CENTER_CROP;
                break;
            case 7:
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
                break;
            default:
                scaleType = ImageView.ScaleType.CENTER_CROP;
                break;
        }
        setScaleType(scaleType);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.scaleType;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.somacardimage.SomaCardImageMD$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardImageMD.IsEnabledMessage(view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
        this.WakelockPlusApiCodec = attributeSet;
        TypedArray typedArrayObtainStyledAttributes2 = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "");
        this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes2;
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.ToggleMessageCompanion;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setContent(String str) {
        this.content = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setContentResource(int i) {
        this.contentResource = i;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(this.imageResource);
        }
        boolean z = this.imageResource != 0;
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView2 != null) {
            if (z) {
                ViewExtentionKt.FlutterError(appCompatImageView2);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
            }
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(this.imageDrawable);
        }
        boolean z = this.imageDrawable != null;
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView2 != null) {
            if (z) {
                ViewExtentionKt.FlutterError(appCompatImageView2);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
            }
        }
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageBitmap(this.imageBitmap);
        }
        boolean z = this.imageBitmap != null;
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView2 != null) {
            if (z) {
                ViewExtentionKt.FlutterError(appCompatImageView2);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
            }
        }
    }

    public final void setVideo(boolean z) {
        this.isVideo = z;
        FrameLayout frameLayout = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
        if (frameLayout != null) {
            frameLayout.setVisibility(this.isVideo ? 0 : 8);
        }
    }

    public final void setTitleMaxLines(int i) {
        this.titleMaxLines = i;
        this.Messages_gKt = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            SomaTextView somaTextView = this.IsEnabledMessageCompanion.ToggleMessage;
            if (somaTextView != null) {
                somaTextView.setMaxLines(iIntValue);
            }
        }
    }

    public final void setContentMaxLines(int i) {
        this.contentMaxLines = i;
        this.ColorUtilsCompanion = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            SomaTextView somaTextView = this.IsEnabledMessageCompanion.ColorUtils;
            if (somaTextView != null) {
                somaTextView.setMaxLines(iIntValue);
            }
        }
    }

    public final void setIcon(Drawable drawable) {
        this.icon = this.icon;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (appCompatImageView != null) {
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public final void setIconResource(Integer num) {
        int iIntValue;
        this.iconResource = num;
        if (num == null || (iIntValue = num.intValue()) == -1) {
            return;
        }
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (appCompatImageView != null) {
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
        }
    }

    public final void setIconColor(Integer num) {
        Drawable drawable;
        this.iconColor = num;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (appCompatImageView == null || (drawable = appCompatImageView.getDrawable()) == null || num == null) {
            return;
        }
        DrawableCompat.ColorUtils(drawable, num.intValue());
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "");
        this.scaleType = scaleType;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setScaleType(this.scaleType);
        }
    }

    private final void IsEnabledMessageCompanion(String p0, TypedArray p1) {
        Integer num;
        setIconResource(p1 != null ? Integer.valueOf(p1.getResourceId(R.styleable.PlaybackStateCompatActions, -1)) : null);
        String str = p0;
        if ((str == null || str.length() == 0) && ((num = this.iconResource) == null || num.intValue() != -1)) {
            this.IsEnabledMessageCompanion.WakelockPlusApi.setVisibility(0);
            AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
            setIconColor(Integer.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
            Intrinsics.checkNotNull(appCompatImageView);
            AppCompatImageView appCompatImageView2 = appCompatImageView;
            Integer num2 = this.iconColor;
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, num2 != null ? num2.intValue() : -1);
            Intrinsics.checkNotNull(appCompatImageView);
            return;
        }
        setSubtitle(p0);
        this.WakelockPlusApi = this.subtitle;
        this.IsEnabledMessageCompanion.WakelockPlusApi.setVisibility(8);
    }

    public static /* synthetic */ void IsEnabledMessage(View view) {
        Callback.onClick_enter(view);
        try {
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                removeAllViews();
                setCurrentView(this.bindingSkeleton.IsEnabledMessage);
                return;
            case 2:
                removeAllViews();
                setCurrentView(this.IsEnabledMessageCompanion.FlutterError);
                setTitle(this.ArtificialStackFrames);
                setSubtitle(this.WakelockPlusApi);
                setContent(this.ToggleMessage);
                setImageResource(this.ToggleMessageCompanion);
                setVideo(this.WakelockPlusApiCompanion);
                IsEnabledMessageCompanion(this.WakelockPlusApi, this.WakelockPlusApiCompanioncodec2);
                setTitleMaxLines(this.Messages_gKt);
                setContentMaxLines(this.ColorUtilsCompanion);
                setScaleType(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                return;
            case 3:
                removeAllViews();
                setCurrentView(this.bindingError.IsEnabledMessage);
                return;
            case 4:
            case 5:
            case 6:
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setBindingSkeleton(SomaCardImageMdSkeletonBinding somaCardImageMdSkeletonBinding) {
        Intrinsics.checkNotNullParameter(somaCardImageMdSkeletonBinding, "");
        this.bindingSkeleton = somaCardImageMdSkeletonBinding;
    }

    public final void setBindingError(SomaCardImageMdErrorBinding somaCardImageMdErrorBinding) {
        Intrinsics.checkNotNullParameter(somaCardImageMdErrorBinding, "");
        this.bindingError = somaCardImageMdErrorBinding;
    }

    /* JADX INFO: renamed from: isVideo, reason: from getter */
    public final boolean getIsVideo() {
        return this.isVideo;
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    public final int getImageResource() {
        return this.imageResource;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final Integer getIconResource() {
        return this.iconResource;
    }

    public final Integer getIconColor() {
        return this.iconColor;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final int getContentResource() {
        return this.contentResource;
    }

    public final int getContentMaxLines() {
        return this.contentMaxLines;
    }

    public final String getContent() {
        return this.content;
    }

    public final SomaCardImageMdSkeletonBinding getBindingSkeleton() {
        return this.bindingSkeleton;
    }

    public final SomaCardImageMdErrorBinding getBindingError() {
        return this.bindingError;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageMD(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageMD(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageMD(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
