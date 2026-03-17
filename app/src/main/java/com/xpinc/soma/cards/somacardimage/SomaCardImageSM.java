package com.xpinc.soma.cards.somacardimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardImageSmBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageSmErrorBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageSmSkeletonBinding;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b>\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u001c8\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u001f8\u0006¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010&\u001a\u00020#8\u0006¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010(\u001a\u00020'8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u00101R\u0018\u00103\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010/\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u00106R\u0018\u0010$\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u00108R\u0018\u00109\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00104R\u0018\u0010;\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0018\u0010 \u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010<R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010<R\u0016\u0010\u001d\u001a\u00020>8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010?R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010BR*\u0010F\u001a\u00020D2\u0006\u0010E\u001a\u00020D8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010L\u001a\u0004\u0018\u00010\f2\b\u0010E\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010<\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010Q\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u0015\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010V\u001a\u0004\u0018\u00010\f2\b\u0010E\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010<\u001a\u0004\bW\u0010N\"\u0004\bX\u0010PR.\u0010Y\u001a\u0004\u0018\u00010\f2\b\u0010E\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010<\u001a\u0004\bZ\u0010N\"\u0004\b[\u0010PR*\u0010\\\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0015\u001a\u0004\b]\u0010S\"\u0004\b^\u0010UR.\u0010_\u001a\u0004\u0018\u0001052\b\u0010E\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u00106\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR.\u0010d\u001a\u0004\u0018\u0001072\b\u0010E\u001a\u0004\u0018\u0001078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u00108\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010i\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u00101\u001a\u0004\bi\u0010j\"\u0004\bk\u0010\u0013R*\u0010l\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010\u0015\u001a\u0004\bm\u0010S\"\u0004\bn\u0010UR*\u0010o\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0015\u001a\u0004\bp\u0010S\"\u0004\bq\u0010UR.\u0010r\u001a\u0004\u0018\u0001052\b\u0010E\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\br\u00106\u001a\u0004\bs\u0010a\"\u0004\bt\u0010cR.\u0010u\u001a\u0004\u0018\u00010\u00072\b\u0010E\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bu\u00104\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR.\u0010z\u001a\u0004\u0018\u00010\u00072\b\u0010E\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bz\u00104\u001a\u0004\b{\u0010w\"\u0004\b|\u0010yR,\u0010}\u001a\u00020>2\u0006\u0010E\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0004\b}\u0010?\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/cards/somacardimage/SomaCardImageSM;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/content/res/TypedArray;", "", "FlutterError", "(Ljava/lang/String;Landroid/content/res/TypedArray;)V", "", "ColorUtilsCompanion", "(Z)V", "ICustomTabsCallbackDefault", "I", "IsEnabledMessage", "_CREATION", "IsEnabledMessageCompanion", "Landroid/view/ContextThemeWrapper;", "ICustomTabsServiceDefault", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmBinding;", "_BOUNDARY", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmSkeletonBinding;", "ICustomTabsCallback", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmSkeletonBinding;", "ColorUtils", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmErrorBinding;", "WakelockPlusApiCodec", "Lcom/xpinc/soma/cards/databinding/SomaCardImageSmErrorBinding;", "ToggleMessage", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "WakelockPlusApi", "Z", "Messages_gKt", "WakelockPlusApiCompanion", "Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/lang/String;", "CoroutineDebuggingKt", "Landroid/widget/ImageView$ScaleType;", "Landroid/widget/ImageView$ScaleType;", "Landroid/util/AttributeSet;", "ICustomTabsCallbackStub", "Landroid/content/res/TypedArray;", "ICustomTabsCallbackStubProxy", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "getTitleResource", "()I", "setTitleResource", "(I)V", "subtitle", "getSubtitle", "setSubtitle", "content", "getContent", "setContent", "imageResource", "getImageResource", "setImageResource", "imageDrawable", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "imageBitmap", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "isVideo", "()Z", "setVideo", "titleMaxLines", "getTitleMaxLines", "setTitleMaxLines", "contentMaxLines", "getContentMaxLines", "setContentMaxLines", "icon", "getIcon", "setIcon", "iconResource", "getIconResource", "()Ljava/lang/Integer;", "setIconResource", "(Ljava/lang/Integer;)V", "iconColor", "getIconColor", "setIconColor", "scaleType", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageSM extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private String CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String ICustomTabsCallback;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable ArtificialStackFrames;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final SomaCardImageSmSkeletonBinding ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private TypedArray ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final ContextThemeWrapper FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Integer WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Drawable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private ImageView.ScaleType _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Bitmap WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final SomaCardImageSmErrorBinding ToggleMessage;
    private Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private AttributeSet _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final SomaCardImageSmBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private String content;
    private int contentMaxLines;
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
    private int titleResource;

    public /* synthetic */ SomaCardImageSM(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardImageSM(Context context, AttributeSet attributeSet, int i, int i2) {
        ImageView.ScaleType scaleType;
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.FlutterError = contextThemeWrapper;
        ContextThemeWrapper contextThemeWrapper2 = contextThemeWrapper;
        SomaCardImageSM somaCardImageSM = this;
        SomaCardImageSmBinding somaCardImageSmBindingColorUtils = SomaCardImageSmBinding.ColorUtils(LayoutInflater.from(contextThemeWrapper2), somaCardImageSM);
        Intrinsics.checkNotNullExpressionValue(somaCardImageSmBindingColorUtils, "");
        this.ColorUtilsCompanion = somaCardImageSmBindingColorUtils;
        SomaCardImageSmSkeletonBinding somaCardImageSmSkeletonBindingFlutterError = SomaCardImageSmSkeletonBinding.FlutterError(LayoutInflater.from(contextThemeWrapper2), somaCardImageSM);
        Intrinsics.checkNotNullExpressionValue(somaCardImageSmSkeletonBindingFlutterError, "");
        this.ColorUtils = somaCardImageSmSkeletonBindingFlutterError;
        SomaCardImageSmErrorBinding somaCardImageSmErrorBindingColorUtilsCompanion = SomaCardImageSmErrorBinding.ColorUtilsCompanion(LayoutInflater.from(contextThemeWrapper2), somaCardImageSM);
        Intrinsics.checkNotNullExpressionValue(somaCardImageSmErrorBindingColorUtilsCompanion, "");
        this.ToggleMessage = somaCardImageSmErrorBindingColorUtilsCompanion;
        CardView cardView = somaCardImageSmBindingColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        this.currentView = cardView;
        this.ToggleMessageCompanion = 2;
        this.WakelockPlusApi = 2;
        this._BOUNDARY = ImageView.ScaleType.CENTER_CROP;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        this.title = this.CoroutineDebuggingKt;
        this.subtitle = this.ICustomTabsCallbackDefault;
        this.content = this.ICustomTabsCallback;
        Integer num = this.WakelockPlusApiCompanion;
        this.imageResource = num != null ? num.intValue() : 0;
        this.imageDrawable = this.WakelockPlusApiCompanioncodec2;
        this.imageBitmap = this.WakelockPlusApiCodec;
        this.isVideo = this.Messages_gKt;
        this.titleMaxLines = this.WakelockPlusApi;
        this.contentMaxLines = this.ToggleMessageCompanion;
        this.icon = this.ArtificialStackFrames;
        this.iconResource = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.iconColor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.scaleType = this._BOUNDARY;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver));
        this.CoroutineDebuggingKt = this.title;
        FlutterError(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatState), typedArrayObtainStyledAttributes);
        setContent(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat));
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi22Impl, 0));
        setVideo(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompatBuilder, false));
        setBackground(null);
        setTitleMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatMediaKeyAction, 0));
        setContentMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo1, 0));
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
        this.ICustomTabsServiceDefault = typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.somacardimage.SomaCardImageSM$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardImageSM.IsEnabledMessage(view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
        this._CREATION = attributeSet;
        TypedArray typedArrayObtainStyledAttributes2 = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "");
        this.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes2;
    }

    public final void setTitle(String str) {
        this.title = str;
        this.CoroutineDebuggingKt = str;
        this.ColorUtilsCompanion.Messages_gKt.setText(str);
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        setTitle(getContext().getString(i));
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        this.ICustomTabsCallbackDefault = str;
        this.ColorUtilsCompanion.ToggleMessage.setText(str);
    }

    public final void setContent(String str) {
        this.content = str;
        this.ICustomTabsCallback = str;
        this.ColorUtilsCompanion.IsEnabledMessage.setText(str);
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        this.WakelockPlusApiCompanion = Integer.valueOf(i);
        this.ColorUtilsCompanion.ColorUtils.setImageResource(this.imageResource);
        ColorUtilsCompanion(this.imageResource != 0);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        this.WakelockPlusApiCompanioncodec2 = drawable;
        this.ColorUtilsCompanion.ColorUtils.setImageDrawable(this.imageDrawable);
        ColorUtilsCompanion(this.imageDrawable != null);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        this.WakelockPlusApiCodec = bitmap;
        this.ColorUtilsCompanion.ColorUtils.setImageBitmap(bitmap);
        ColorUtilsCompanion(this.imageBitmap != null);
    }

    public final void setVideo(boolean z) {
        this.isVideo = z;
        this.Messages_gKt = z;
        this.ColorUtilsCompanion.WakelockPlusApiCompanion.setVisibility(this.isVideo ? 0 : 8);
    }

    public final void setTitleMaxLines(int i) {
        this.titleMaxLines = i;
        this.WakelockPlusApi = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.ColorUtilsCompanion.Messages_gKt.setMaxLines(numValueOf.intValue());
        }
    }

    public final void setContentMaxLines(int i) {
        this.contentMaxLines = i;
        this.ToggleMessageCompanion = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.ColorUtilsCompanion.IsEnabledMessage.setMaxLines(numValueOf.intValue());
        }
    }

    public final void setIcon(Drawable drawable) {
        this.icon = this.icon;
        this.ArtificialStackFrames = drawable;
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setImageDrawable(drawable);
    }

    public final void setIconResource(Integer num) {
        int iIntValue;
        this.iconResource = num;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = num;
        if (num == null || (iIntValue = num.intValue()) == -1) {
            return;
        }
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
    }

    public final void setIconColor(Integer num) {
        this.iconColor = num;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = num;
        Drawable drawable = this.ColorUtilsCompanion.ColorUtilsCompanion.getDrawable();
        if (drawable == null || num == null) {
            return;
        }
        DrawableCompat.ColorUtils(drawable, num.intValue());
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "");
        this.scaleType = scaleType;
        this._BOUNDARY = scaleType;
        this.ColorUtilsCompanion.ColorUtils.setScaleType(this.scaleType);
    }

    private final void FlutterError(String p0, TypedArray p1) {
        Integer num;
        setIconResource(p1 != null ? Integer.valueOf(p1.getResourceId(R.styleable.PlaybackStateCompatActions, -1)) : null);
        String str = p0;
        if ((str == null || str.length() == 0) && ((num = this.iconResource) == null || num.intValue() != -1)) {
            this.ColorUtilsCompanion.ToggleMessageCompanion.setVisibility(0);
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ColorUtilsCompanion;
            setIconColor(Integer.valueOf(this.ICustomTabsServiceDefault));
            Intrinsics.checkNotNull(appCompatImageView);
            AppCompatImageView appCompatImageView2 = appCompatImageView;
            Integer num2 = this.iconColor;
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, num2 != null ? num2.intValue() : -1);
            Intrinsics.checkNotNull(appCompatImageView);
            return;
        }
        setSubtitle(p0);
        this.ICustomTabsCallbackDefault = this.subtitle;
        this.ColorUtilsCompanion.ToggleMessageCompanion.setVisibility(8);
    }

    private final void ColorUtilsCompanion(boolean p0) {
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ColorUtils;
        if (p0) {
            Intrinsics.checkNotNull(appCompatImageView);
            ViewExtentionKt.FlutterError(appCompatImageView);
        } else {
            Intrinsics.checkNotNull(appCompatImageView);
            ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView);
        }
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
                setCurrentView(this.ColorUtils.ColorUtils);
                addView(this.ColorUtils.ColorUtils);
                return;
            case 2:
                removeAllViews();
                setCurrentView(this.ColorUtilsCompanion.FlutterError);
                addView(this.ColorUtilsCompanion.FlutterError);
                setTitle(this.CoroutineDebuggingKt);
                setSubtitle(this.ICustomTabsCallbackDefault);
                setContent(this.ICustomTabsCallback);
                setVideo(this.Messages_gKt);
                FlutterError(this.ICustomTabsCallbackDefault, this.ICustomTabsCallbackStubProxy);
                setTitleMaxLines(this.WakelockPlusApi);
                setContentMaxLines(this.ToggleMessageCompanion);
                setScaleType(this._BOUNDARY);
                Integer num = this.WakelockPlusApiCompanion;
                if (num != null) {
                    setImageResource(num.intValue());
                }
                Bitmap bitmap = this.WakelockPlusApiCodec;
                if (bitmap != null) {
                    setImageBitmap(bitmap);
                }
                Drawable drawable = this.WakelockPlusApiCompanioncodec2;
                if (drawable != null) {
                    setImageDrawable(drawable);
                }
                Drawable drawable2 = this.ArtificialStackFrames;
                if (drawable2 != null) {
                    setIcon(drawable2);
                }
                Integer num2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (num2 != null) {
                    setIconResource(Integer.valueOf(num2.intValue()));
                }
                Integer num3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (num3 != null) {
                    setIconColor(Integer.valueOf(num3.intValue()));
                    return;
                }
                return;
            case 3:
                removeAllViews();
                setCurrentView(this.ToggleMessage.IsEnabledMessageCompanion);
                addView(this.ToggleMessage.IsEnabledMessageCompanion);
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

    public final int getContentMaxLines() {
        return this.contentMaxLines;
    }

    public final String getContent() {
        return this.content;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageSM(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageSM(Context context, AttributeSet attributeSet) {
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
    public SomaCardImageSM(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
