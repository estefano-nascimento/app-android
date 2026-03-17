package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.databinding.SomaCardImageBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b'\u0018\u0000 \u0091\u00012\u00020\u00012\u00020\u0002:\u0002\u0091\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010\u0014\u001a\u00020,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u00101\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0015R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00103\u001a\u0002068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010\u0015R\u0018\u0010;\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u0010:R\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010:R\u0018\u00100\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010>R\u0018\u0010<\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010?\u001a\u00020A8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010BR*\u0010D\u001a\u00020C2\u0006\u0010&\u001a\u00020C8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010J\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010:\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010O\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0015\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR.\u0010T\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010:\u001a\u0004\bU\u0010L\"\u0004\bV\u0010NR*\u0010W\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010\u0015\u001a\u0004\bX\u0010Q\"\u0004\bY\u0010SR.\u0010Z\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010L\"\u0004\b\\\u0010NR*\u0010]\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\u0015\u001a\u0004\b^\u0010Q\"\u0004\b_\u0010SR*\u0010`\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010\u0015\u001a\u0004\ba\u0010Q\"\u0004\bb\u0010SR.\u0010d\u001a\u0004\u0018\u00010c2\b\u0010&\u001a\u0004\u0018\u00010c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR.\u0010k\u001a\u0004\u0018\u00010j2\b\u0010&\u001a\u0004\u0018\u00010j8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR*\u0010q\u001a\u0002062\u0006\u0010&\u001a\u0002068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u00108\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR*\u0010v\u001a\u0002022\u0006\u0010&\u001a\u0002028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u00104\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR*\u0010z\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010\u0015\u001a\u0004\b{\u0010Q\"\u0004\b|\u0010SR*\u0010}\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b}\u0010\u0015\u001a\u0004\b~\u0010Q\"\u0004\b\u007f\u0010SR2\u0010\u0080\u0001\u001a\u0004\u0018\u00010c2\b\u0010&\u001a\u0004\u0018\u00010c8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010e\u001a\u0005\b\u0081\u0001\u0010g\"\u0005\b\u0082\u0001\u0010iR5\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R5\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u0086\u0001\"\u0006\b\u008b\u0001\u0010\u0088\u0001R0\u0010\u008c\u0001\u001a\u00020A2\u0006\u0010&\u001a\u00020A8\u0007@GX\u0087\u000e¢\u0006\u0017\n\u0005\b\u008c\u0001\u0010B\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardImage;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/content/res/TypedArray;", "", "ColorUtils", "(Ljava/lang/String;Landroid/content/res/TypedArray;)V", "onMeasure", "(II)V", "()V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardImageBinding;", "normalBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardImageBinding;", "getNormalBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardImageBinding;", "setNormalBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardImageBinding;)V", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSkeletonBinding;", "skeletonBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSkeletonBinding;", "getSkeletonBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardImageSkeletonBinding;", "setSkeletonBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardImageSkeletonBinding;)V", "Landroid/view/View;", "value", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "currentView", "Landroid/view/ContextThemeWrapper;", "WakelockPlusApiCodec", "Landroid/view/ContextThemeWrapper;", "FlutterError", "ArtificialStackFrames", "IsEnabledMessage", "", "ToggleMessage", "Z", "WakelockPlusApiCompanion", "", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApi", "Ljava/lang/String;", "Messages_gKt", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/util/AttributeSet;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/content/res/TypedArray;", "Landroid/widget/ImageView$ScaleType;", "Landroid/widget/ImageView$ScaleType;", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "getTitleResource", "()I", "setTitleResource", "(I)V", "subtitle", "getSubtitle", "setSubtitle", "subtitleResource", "getSubtitleResource", "setSubtitleResource", "content", "getContent", "setContent", "contentResource", "getContentResource", "setContentResource", "imageResource", "getImageResource", "setImageResource", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "resizePercent", "getResizePercent", "()F", "setResizePercent", "(F)V", "isVideo", "()Z", "setVideo", "(Z)V", "titleMaxLines", "getTitleMaxLines", "setTitleMaxLines", "contentMaxLines", "getContentMaxLines", "setContentMaxLines", "icon", "getIcon", "setIcon", "iconResource", "Ljava/lang/Integer;", "getIconResource", "()Ljava/lang/Integer;", "setIconResource", "(Ljava/lang/Integer;)V", "iconColor", "getIconColor", "setIconColor", "scaleType", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImage extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AttributeSet ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float ToggleMessage;
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final ContextThemeWrapper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private ImageView.ScaleType WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private TypedArray WakelockPlusApiCompanioncodec2;
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private String ToggleMessageCompanion;
    private String content;
    private int contentMaxLines;
    private int contentResource;
    private StateComponent.State currentState;
    private Drawable icon;
    private Integer iconColor;
    private Integer iconResource;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private boolean isVideo;
    private SomaCardImageBinding normalBinding;
    private float resizePercent;
    private ImageView.ScaleType scaleType;
    public SomaCardImageSkeletonBinding skeletonBinding;
    private String subtitle;
    private int subtitleResource;
    private String title;
    private int titleMaxLines;
    private int titleResource;

    public /* synthetic */ SomaCardImage(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardImage(Context context, AttributeSet attributeSet, int i, int i2) {
        ImageView.ScaleType scaleType;
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
        SomaCardImageBinding somaCardImageBindingFlutterError = SomaCardImageBinding.FlutterError(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(somaCardImageBindingFlutterError, "");
        this.normalBinding = somaCardImageBindingFlutterError;
        this.IsEnabledMessageCompanion = new ContextThemeWrapper(context, i2);
        this.ToggleMessage = 1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = ImageView.ScaleType.CENTER_CROP;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.titleMaxLines = 2;
        this.contentMaxLines = 2;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.title;
        ColorUtils(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatState), typedArrayObtainStyledAttributes);
        setContent(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat));
        this.Messages_gKt = this.content;
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi22Impl, 0));
        this.WakelockPlusApi = this.imageResource;
        setResizePercent(typedArrayObtainStyledAttributes.getFloat(R.styleable.PlaybackStateCompatCustomAction, 1.0f));
        this.ToggleMessage = this.resizePercent;
        setVideo(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompatBuilder, false));
        this.WakelockPlusApiCompanion = this.isVideo;
        setBackground(null);
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatMediaKeyAction, 0);
        this.FlutterError = typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo1, 0);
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
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.scaleType;
        this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardImage$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardImage.FlutterError(view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
        this.ArtificialStackFrames = attributeSet;
        this.WakelockPlusApiCompanioncodec2 = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
    }

    public final SomaCardImageSkeletonBinding getSkeletonBinding() {
        SomaCardImageSkeletonBinding somaCardImageSkeletonBinding = this.skeletonBinding;
        if (somaCardImageSkeletonBinding != null) {
            return somaCardImageSkeletonBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.normalBinding.ToggleMessageCompanion;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        SomaTextView somaTextView = this.normalBinding.ToggleMessageCompanion;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        SomaTextView somaTextView = this.normalBinding.WakelockPlusApiCompanion;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setSubtitleResource(int i) {
        this.subtitleResource = i;
        SomaTextView somaTextView = this.normalBinding.WakelockPlusApiCompanion;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setContent(String str) {
        this.content = str;
        SomaTextView somaTextView = this.normalBinding.ColorUtilsCompanion;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setContentResource(int i) {
        this.contentResource = i;
        SomaTextView somaTextView = this.normalBinding.ColorUtilsCompanion;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        AppCompatImageView appCompatImageView = this.normalBinding.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(this.imageResource);
        }
        boolean z = this.imageResource != 0;
        AppCompatImageView appCompatImageView2 = this.normalBinding.IsEnabledMessageCompanion;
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
        AppCompatImageView appCompatImageView = this.normalBinding.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(this.imageDrawable);
        }
        boolean z = this.imageDrawable != null;
        AppCompatImageView appCompatImageView2 = this.normalBinding.IsEnabledMessageCompanion;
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
        AppCompatImageView appCompatImageView = this.normalBinding.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageBitmap(this.imageBitmap);
        }
        boolean z = this.imageBitmap != null;
        AppCompatImageView appCompatImageView2 = this.normalBinding.IsEnabledMessageCompanion;
        if (appCompatImageView2 != null) {
            if (z) {
                ViewExtentionKt.FlutterError(appCompatImageView2);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
            }
        }
    }

    public final void setResizePercent(float f) {
        this.resizePercent = f;
        ColorUtils();
    }

    public final void setVideo(boolean z) {
        this.isVideo = z;
        FrameLayout frameLayout = this.normalBinding.ToggleMessage;
        if (frameLayout != null) {
            frameLayout.setVisibility(this.isVideo ? 0 : 8);
        }
    }

    public final void setTitleMaxLines(int i) {
        this.titleMaxLines = i;
        this.IsEnabledMessage = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            SomaTextView somaTextView = this.normalBinding.ToggleMessageCompanion;
            if (somaTextView != null) {
                somaTextView.setMaxLines(iIntValue);
            }
        }
    }

    public final void setContentMaxLines(int i) {
        this.contentMaxLines = i;
        this.FlutterError = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            SomaTextView somaTextView = this.normalBinding.ColorUtilsCompanion;
            if (somaTextView != null) {
                somaTextView.setMaxLines(iIntValue);
            }
        }
    }

    public final void setIcon(Drawable drawable) {
        this.icon = this.icon;
        AppCompatImageView appCompatImageView = this.normalBinding.ColorUtils;
        if (appCompatImageView != null) {
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.normalBinding.ColorUtils;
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
        AppCompatImageView appCompatImageView = this.normalBinding.ColorUtils;
        if (appCompatImageView != null) {
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = this.normalBinding.ColorUtils;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
        }
    }

    public final void setIconColor(Integer num) {
        Drawable drawable;
        this.iconColor = num;
        AppCompatImageView appCompatImageView = this.normalBinding.ColorUtils;
        if (appCompatImageView == null || (drawable = appCompatImageView.getDrawable()) == null || num == null) {
            return;
        }
        DrawableCompat.ColorUtils(drawable, num.intValue());
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "");
        this.scaleType = scaleType;
        AppCompatImageView appCompatImageView = this.normalBinding.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setScaleType(this.scaleType);
        }
    }

    private final void ColorUtils(String p0, TypedArray p1) {
        Integer num;
        setIconResource(p1 != null ? Integer.valueOf(p1.getResourceId(R.styleable.PlaybackStateCompatActions, -1)) : null);
        String str = p0;
        if ((str == null || str.length() == 0) && ((num = this.iconResource) == null || num.intValue() != -1)) {
            this.normalBinding.Messages_gKt.setVisibility(0);
            AppCompatImageView appCompatImageView = this.normalBinding.ColorUtils;
            setIconColor(Integer.valueOf(this.WakelockPlusApiCodec));
            Intrinsics.checkNotNull(appCompatImageView);
            AppCompatImageView appCompatImageView2 = appCompatImageView;
            Integer num2 = this.iconColor;
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, num2 != null ? num2.intValue() : -1);
            Intrinsics.checkNotNull(appCompatImageView);
            return;
        }
        setSubtitle(p0);
        this.ToggleMessageCompanion = this.subtitle;
        this.normalBinding.Messages_gKt.setVisibility(8);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        ColorUtils();
    }

    private final void ColorUtils() {
        ViewGroup.LayoutParams layoutParams;
        if (this.resizePercent == 1.0f || (layoutParams = getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = (int) (Resources.getSystem().getDisplayMetrics().widthPixels * this.resizePercent);
    }

    public static /* synthetic */ void FlutterError(View view) {
        Callback.onClick_enter(view);
        try {
        } finally {
            Callback.onClick_exit();
        }
    }

    public final View getCurrentView() {
        CardView cardView = this.normalBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        return cardView;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        if (state == StateComponent.State.WakelockPlusApi) {
            removeAllViews();
            setSkeletonBinding(SomaCardImageSkeletonBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this));
            setCurrentView(getSkeletonBinding().ColorUtilsCompanion);
            return;
        }
        if (this.currentState == StateComponent.State.ColorUtilsCompanion) {
            removeAllViews();
            SomaCardImageBinding somaCardImageBindingFlutterError = SomaCardImageBinding.FlutterError(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this);
            this.normalBinding = somaCardImageBindingFlutterError;
            setCurrentView(somaCardImageBindingFlutterError.FlutterError);
            setTitle(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            setSubtitle(this.ToggleMessageCompanion);
            setContent(this.Messages_gKt);
            setImageResource(this.WakelockPlusApi);
            setResizePercent(this.ToggleMessage);
            setVideo(this.WakelockPlusApiCompanion);
            ColorUtils(this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2);
            setTitleMaxLines(this.IsEnabledMessage);
            setContentMaxLines(this.FlutterError);
            setScaleType(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    public final void setSkeletonBinding(SomaCardImageSkeletonBinding somaCardImageSkeletonBinding) {
        Intrinsics.checkNotNullParameter(somaCardImageSkeletonBinding, "");
        this.skeletonBinding = somaCardImageSkeletonBinding;
    }

    public final void setNormalBinding(SomaCardImageBinding somaCardImageBinding) {
        Intrinsics.checkNotNullParameter(somaCardImageBinding, "");
        this.normalBinding = somaCardImageBinding;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
    }

    /* JADX INFO: renamed from: isVideo, reason: from getter */
    public final boolean getIsVideo() {
        return this.isVideo;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getSubtitleResource() {
        return this.subtitleResource;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    public final float getResizePercent() {
        return this.resizePercent;
    }

    public final SomaCardImageBinding getNormalBinding() {
        return this.normalBinding;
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImage(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImage(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
