package com.xpinc.soma.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\r\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0017\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010-\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010'\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R*\u00105\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R*\u0010?\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010E\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u00108\"\u0004\bG\u0010:R.\u0010H\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010N\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u00106\u001a\u0004\bO\u00108\"\u0004\bP\u0010:R*\u0010Q\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010.\u001a\u0004\bR\u0010/\"\u0004\bS\u00101R.\u0010T\u001a\u0004\u0018\u00010%2\b\u0010\u0017\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010'\u001a\u0004\bU\u0010)\"\u0004\bV\u0010+R*\u0010W\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u00106\u001a\u0004\bX\u00108\"\u0004\bY\u0010:R*\u0010Z\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u00106\u001a\u0004\b[\u00108\"\u0004\b\\\u0010:R*\u0010]\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010@\u001a\u0004\b^\u0010B\"\u0004\b_\u0010DR*\u0010`\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u00106\u001a\u0004\ba\u00108\"\u0004\bb\u0010:R.\u0010d\u001a\u0004\u0018\u00010c2\b\u0010\u0017\u001a\u0004\u0018\u00010c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR.\u0010k\u001a\u0004\u0018\u00010j2\b\u0010\u0017\u001a\u0004\u0018\u00010j8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR*\u0010q\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u00106\u001a\u0004\br\u00108\"\u0004\bs\u0010:R.\u0010t\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010I\u001a\u0004\bu\u0010K\"\u0004\bv\u0010MR*\u0010w\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bw\u00106\u001a\u0004\bx\u00108\"\u0004\by\u0010:R*\u0010z\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010@\u001a\u0004\b{\u0010B\"\u0004\b|\u0010DR*\u0010}\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b}\u0010@\u001a\u0004\b~\u0010B\"\u0004\b\u007f\u0010DR.\u0010\u0080\u0001\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u00106\u001a\u0005\b\u0081\u0001\u00108\"\u0005\b\u0082\u0001\u0010:R.\u0010\u0083\u0001\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010@\u001a\u0005\b\u0084\u0001\u0010B\"\u0005\b\u0085\u0001\u0010DR.\u0010\u0086\u0001\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010@\u001a\u0005\b\u0087\u0001\u0010B\"\u0005\b\u0088\u0001\u0010DR.\u0010\u0089\u0001\u001a\u00020>2\u0006\u0010\u0017\u001a\u00020>8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010@\u001a\u0005\b\u008a\u0001\u0010B\"\u0005\b\u008b\u0001\u0010D"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarSquare;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/avatar/SomaAvatarSquareNormal;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/avatar/SomaAvatarSquareNormal;", "FlutterError", "Lcom/xpinc/soma/avatar/SomaAvatarSquareError;", "ColorUtils", "Lcom/xpinc/soma/avatar/SomaAvatarSquareError;", "Lcom/xpinc/soma/avatar/SomaAvatarSquareSkeleton;", "IsEnabledMessage", "Lcom/xpinc/soma/avatar/SomaAvatarSquareSkeleton;", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "", "somaAvatarSquareErrorText", "Ljava/lang/String;", "getSomaAvatarSquareErrorText", "()Ljava/lang/String;", "setSomaAvatarSquareErrorText", "(Ljava/lang/String;)V", "", "isSingleLine", "Z", "()Z", "setSingleLine", "(Z)V", "scaleType", "getScaleType", "setScaleType", "somaAvatarSquareErrorTextColor", "I", "getSomaAvatarSquareErrorTextColor", "()I", "setSomaAvatarSquareErrorTextColor", "(I)V", "somaAvatarSquareErrorTextStyle", "getSomaAvatarSquareErrorTextStyle", "setSomaAvatarSquareErrorTextStyle", "", "somaAvatarSquareErrorTextMargin", CoreConstants.Wrapper.Type.FLUTTER, "getSomaAvatarSquareErrorTextMargin", "()F", "setSomaAvatarSquareErrorTextMargin", "(F)V", "somaAvatarSquareErrorIcon", "getSomaAvatarSquareErrorIcon", "setSomaAvatarSquareErrorIcon", "somaAvatarSquareErrorIconColor", "Ljava/lang/Integer;", "getSomaAvatarSquareErrorIconColor", "()Ljava/lang/Integer;", "setSomaAvatarSquareErrorIconColor", "(Ljava/lang/Integer;)V", "somaAvatarSquareErrorBackground", "getSomaAvatarSquareErrorBackground", "setSomaAvatarSquareErrorBackground", "somaAvatarSquareErrorShowText", "getSomaAvatarSquareErrorShowText", "setSomaAvatarSquareErrorShowText", "somaAvatarSquareText", "getSomaAvatarSquareText", "setSomaAvatarSquareText", "somaAvatarSquareTextColor", "getSomaAvatarSquareTextColor", "setSomaAvatarSquareTextColor", "somaAvatarSquareTextStyle", "getSomaAvatarSquareTextStyle", "setSomaAvatarSquareTextStyle", "somaAvatarSquareTextMargin", "getSomaAvatarSquareTextMargin", "setSomaAvatarSquareTextMargin", "somaAvatarSquareIcon", "getSomaAvatarSquareIcon", "setSomaAvatarSquareIcon", "Landroid/graphics/drawable/Drawable;", "somaAvatarSquareImageDrawable", "Landroid/graphics/drawable/Drawable;", "getSomaAvatarSquareImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setSomaAvatarSquareImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "somaAvatarSquareImageBitmap", "Landroid/graphics/Bitmap;", "getSomaAvatarSquareImageBitmap", "()Landroid/graphics/Bitmap;", "setSomaAvatarSquareImageBitmap", "(Landroid/graphics/Bitmap;)V", "somaAvatarSquareImage", "getSomaAvatarSquareImage", "setSomaAvatarSquareImage", "somaAvatarSquareIconColor", "getSomaAvatarSquareIconColor", "setSomaAvatarSquareIconColor", "somaAvatarSquareBackground", "getSomaAvatarSquareBackground", "setSomaAvatarSquareBackground", "somaAvatarSquareSkeletonTextHeight", "getSomaAvatarSquareSkeletonTextHeight", "setSomaAvatarSquareSkeletonTextHeight", "somaAvatarSquareSkeletonTextMargin", "getSomaAvatarSquareSkeletonTextMargin", "setSomaAvatarSquareSkeletonTextMargin", "somaAvatarSquareSkeletonBackground", "getSomaAvatarSquareSkeletonBackground", "setSomaAvatarSquareSkeletonBackground", "somaAvatarSquareWidth", "getSomaAvatarSquareWidth", "setSomaAvatarSquareWidth", "somaAvatarSquareHeight", "getSomaAvatarSquareHeight", "setSomaAvatarSquareHeight", "somaAvatarSquareCornerRadius", "getSomaAvatarSquareCornerRadius", "setSomaAvatarSquareCornerRadius"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquare extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaAvatarSquareError IsEnabledMessageCompanion;
    private SomaAvatarSquareSkeleton IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaAvatarSquareNormal FlutterError;
    private StateComponent.State currentState;
    public View currentView;
    private boolean isSingleLine;
    private String scaleType;
    private int somaAvatarSquareBackground;
    private float somaAvatarSquareCornerRadius;
    private int somaAvatarSquareErrorBackground;
    private int somaAvatarSquareErrorIcon;
    private Integer somaAvatarSquareErrorIconColor;
    private boolean somaAvatarSquareErrorShowText;
    private String somaAvatarSquareErrorText;
    private int somaAvatarSquareErrorTextColor;
    private float somaAvatarSquareErrorTextMargin;
    private int somaAvatarSquareErrorTextStyle;
    private float somaAvatarSquareHeight;
    private int somaAvatarSquareIcon;
    private Integer somaAvatarSquareIconColor;
    private int somaAvatarSquareImage;
    private Bitmap somaAvatarSquareImageBitmap;
    private Drawable somaAvatarSquareImageDrawable;
    private int somaAvatarSquareSkeletonBackground;
    private float somaAvatarSquareSkeletonTextHeight;
    private float somaAvatarSquareSkeletonTextMargin;
    private String somaAvatarSquareText;
    private int somaAvatarSquareTextColor;
    private float somaAvatarSquareTextMargin;
    private int somaAvatarSquareTextStyle;
    private float somaAvatarSquareWidth;

    public /* synthetic */ SomaAvatarSquare(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquare(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = new SomaAvatarSquareNormal(context, attributeSet, i, i2);
        this.IsEnabledMessageCompanion = new SomaAvatarSquareError(context, attributeSet, i, i2);
        this.IsEnabledMessage = new SomaAvatarSquareSkeleton(context, attributeSet, i, i2);
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.somaAvatarSquareErrorText = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorText();
        this.isSingleLine = true;
        this.scaleType = this.FlutterError.getScaleType();
        this.somaAvatarSquareErrorTextColor = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorTextColor();
        this.somaAvatarSquareErrorTextStyle = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorTextStyle();
        this.somaAvatarSquareErrorTextMargin = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorTextMargin();
        this.somaAvatarSquareErrorIcon = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorIcon();
        this.somaAvatarSquareErrorIconColor = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorIconColor();
        this.somaAvatarSquareErrorBackground = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorBackground();
        this.somaAvatarSquareErrorShowText = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorShowText();
        this.somaAvatarSquareText = this.FlutterError.getSomaAvatarSquareText();
        this.somaAvatarSquareTextColor = this.FlutterError.getSomaAvatarSquareTextColor();
        this.somaAvatarSquareTextStyle = this.FlutterError.getSomaAvatarSquareTextStyle();
        this.somaAvatarSquareTextMargin = this.FlutterError.getSomaAvatarSquareTextMargin();
        this.somaAvatarSquareIcon = this.FlutterError.getSomaAvatarSquareIcon();
        this.somaAvatarSquareImageDrawable = this.FlutterError.getSomaAvatarSquareImageDrawable();
        this.somaAvatarSquareImageBitmap = this.FlutterError.getSomaAvatarSquareImageBitmap();
        this.somaAvatarSquareImage = this.FlutterError.getSomaAvatarSquareImage();
        this.somaAvatarSquareIconColor = this.FlutterError.getSomaAvatarSquareIconColor();
        this.somaAvatarSquareBackground = this.FlutterError.getSomaAvatarSquareBackground();
        this.somaAvatarSquareSkeletonTextHeight = this.IsEnabledMessage.getSomaAvatarSquareSkeletonTextHeight();
        this.somaAvatarSquareSkeletonTextMargin = this.IsEnabledMessage.getSomaAvatarSquareSkeletonTextMargin();
        this.somaAvatarSquareSkeletonBackground = this.IsEnabledMessage.getSomaAvatarSquareSkeletonBackground();
        this.somaAvatarSquareWidth = this.IsEnabledMessageCompanion.getSomaAvatarSquareErrorWidth();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback_Parcel, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setSomaAvatarSquareWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi21, 0.0f));
        setSomaAvatarSquareHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final View getCurrentView() {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setSomaAvatarSquareErrorText(String str) {
        this.somaAvatarSquareErrorText = str;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorText(str);
    }

    public final void setSingleLine(boolean z) {
        this.isSingleLine = z;
        this.FlutterError.setSingleLine(z);
    }

    public final void setScaleType(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.scaleType = str;
        this.FlutterError.setScaleType(str);
    }

    public final void setSomaAvatarSquareErrorTextColor(int i) {
        this.somaAvatarSquareErrorTextColor = i;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorTextColor(i);
    }

    public final void setSomaAvatarSquareErrorTextStyle(int i) {
        this.somaAvatarSquareErrorTextStyle = i;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorTextStyle(i);
    }

    public final void setSomaAvatarSquareErrorTextMargin(float f) {
        this.somaAvatarSquareErrorTextMargin = f;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorTextMargin(f);
    }

    public final void setSomaAvatarSquareErrorIcon(int i) {
        this.somaAvatarSquareErrorIcon = i;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorIcon(i);
    }

    public final void setSomaAvatarSquareErrorIconColor(Integer num) {
        this.somaAvatarSquareErrorIconColor = num;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorIconColor(num);
    }

    public final void setSomaAvatarSquareErrorBackground(int i) {
        this.somaAvatarSquareErrorBackground = i;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorBackground(i);
    }

    public final void setSomaAvatarSquareErrorShowText(boolean z) {
        this.somaAvatarSquareErrorShowText = z;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorShowText(z);
    }

    public final void setSomaAvatarSquareText(String str) {
        this.somaAvatarSquareText = str;
        this.FlutterError.setSomaAvatarSquareText(str);
    }

    public final void setSomaAvatarSquareTextColor(int i) {
        this.somaAvatarSquareTextColor = i;
        this.FlutterError.setSomaAvatarSquareTextColor(i);
    }

    public final void setSomaAvatarSquareTextStyle(int i) {
        this.somaAvatarSquareTextStyle = i;
        this.FlutterError.setSomaAvatarSquareTextStyle(i);
    }

    public final void setSomaAvatarSquareTextMargin(float f) {
        this.somaAvatarSquareTextMargin = f;
        this.FlutterError.setSomaAvatarSquareTextMargin(f);
    }

    public final void setSomaAvatarSquareIcon(int i) {
        this.somaAvatarSquareIcon = i;
        this.FlutterError.setSomaAvatarSquareIcon(i);
    }

    public final void setSomaAvatarSquareImageDrawable(Drawable drawable) {
        this.somaAvatarSquareImageDrawable = drawable;
        this.FlutterError.setSomaAvatarSquareImageDrawable(drawable);
    }

    public final void setSomaAvatarSquareImageBitmap(Bitmap bitmap) {
        this.somaAvatarSquareImageBitmap = bitmap;
        this.FlutterError.setSomaAvatarSquareImageBitmap(bitmap);
    }

    public final void setSomaAvatarSquareImage(int i) {
        this.somaAvatarSquareImage = i;
        this.FlutterError.setSomaAvatarSquareImage(i);
    }

    public final void setSomaAvatarSquareIconColor(Integer num) {
        this.somaAvatarSquareIconColor = num;
        this.FlutterError.setSomaAvatarSquareIconColor(num);
    }

    public final void setSomaAvatarSquareBackground(int i) {
        this.somaAvatarSquareBackground = i;
        this.FlutterError.setSomaAvatarSquareBackground(i);
    }

    public final void setSomaAvatarSquareSkeletonTextHeight(float f) {
        this.somaAvatarSquareSkeletonTextHeight = f;
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonTextHeight(f);
    }

    public final void setSomaAvatarSquareSkeletonTextMargin(float f) {
        this.somaAvatarSquareSkeletonTextMargin = f;
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonTextMargin(f);
    }

    public final void setSomaAvatarSquareSkeletonBackground(int i) {
        this.somaAvatarSquareSkeletonBackground = i;
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonBackground(i);
    }

    public final void setSomaAvatarSquareWidth(float f) {
        this.somaAvatarSquareWidth = f;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorWidth(f);
        this.FlutterError.setSomaAvatarSquareWidth(f);
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonWidth(f);
    }

    public final void setSomaAvatarSquareHeight(float f) {
        this.somaAvatarSquareHeight = f;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorHeight(f);
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonHeight(f);
    }

    public final void setSomaAvatarSquareCornerRadius(float f) {
        this.somaAvatarSquareCornerRadius = f;
        this.IsEnabledMessageCompanion.setSomaAvatarSquareErrorCornerRadius(f);
        this.FlutterError.setSomaAvatarSquareCornerRadius(f);
        this.IsEnabledMessage.setSomaAvatarSquareSkeletonCornerRadius(f);
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViewsInLayout();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            setCurrentView(this.FlutterError);
        } else if (i == 2) {
            setCurrentView(this.IsEnabledMessageCompanion);
        } else {
            setCurrentView(this.IsEnabledMessage);
        }
        addView(getCurrentView());
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    /* JADX INFO: renamed from: isSingleLine, reason: from getter */
    public final boolean getIsSingleLine() {
        return this.isSingleLine;
    }

    public final float getSomaAvatarSquareWidth() {
        return this.somaAvatarSquareWidth;
    }

    public final int getSomaAvatarSquareTextStyle() {
        return this.somaAvatarSquareTextStyle;
    }

    public final float getSomaAvatarSquareTextMargin() {
        return this.somaAvatarSquareTextMargin;
    }

    public final int getSomaAvatarSquareTextColor() {
        return this.somaAvatarSquareTextColor;
    }

    public final String getSomaAvatarSquareText() {
        return this.somaAvatarSquareText;
    }

    public final float getSomaAvatarSquareSkeletonTextMargin() {
        return this.somaAvatarSquareSkeletonTextMargin;
    }

    public final float getSomaAvatarSquareSkeletonTextHeight() {
        return this.somaAvatarSquareSkeletonTextHeight;
    }

    public final int getSomaAvatarSquareSkeletonBackground() {
        return this.somaAvatarSquareSkeletonBackground;
    }

    public final Drawable getSomaAvatarSquareImageDrawable() {
        return this.somaAvatarSquareImageDrawable;
    }

    public final Bitmap getSomaAvatarSquareImageBitmap() {
        return this.somaAvatarSquareImageBitmap;
    }

    public final int getSomaAvatarSquareImage() {
        return this.somaAvatarSquareImage;
    }

    public final Integer getSomaAvatarSquareIconColor() {
        return this.somaAvatarSquareIconColor;
    }

    public final int getSomaAvatarSquareIcon() {
        return this.somaAvatarSquareIcon;
    }

    public final float getSomaAvatarSquareHeight() {
        return this.somaAvatarSquareHeight;
    }

    public final int getSomaAvatarSquareErrorTextStyle() {
        return this.somaAvatarSquareErrorTextStyle;
    }

    public final float getSomaAvatarSquareErrorTextMargin() {
        return this.somaAvatarSquareErrorTextMargin;
    }

    public final int getSomaAvatarSquareErrorTextColor() {
        return this.somaAvatarSquareErrorTextColor;
    }

    public final String getSomaAvatarSquareErrorText() {
        return this.somaAvatarSquareErrorText;
    }

    public final boolean getSomaAvatarSquareErrorShowText() {
        return this.somaAvatarSquareErrorShowText;
    }

    public final Integer getSomaAvatarSquareErrorIconColor() {
        return this.somaAvatarSquareErrorIconColor;
    }

    public final int getSomaAvatarSquareErrorIcon() {
        return this.somaAvatarSquareErrorIcon;
    }

    public final int getSomaAvatarSquareErrorBackground() {
        return this.somaAvatarSquareErrorBackground;
    }

    public final float getSomaAvatarSquareCornerRadius() {
        return this.somaAvatarSquareCornerRadius;
    }

    public final int getSomaAvatarSquareBackground() {
        return this.somaAvatarSquareBackground;
    }

    public final String getScaleType() {
        return this.scaleType;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquare(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquare(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarSquare(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
