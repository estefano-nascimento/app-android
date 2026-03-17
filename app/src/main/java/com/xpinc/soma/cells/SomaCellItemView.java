package com.xpinc.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This component will be removed soon", replaceWith = @ReplaceWith(expression = "Please use SomaCell instead", imports = {}))
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0017\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u0002:\u0002\u0086\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0011J#\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010!2\b\u0010\u0006\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010!2\b\u0010\u0006\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J!\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010!2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010(J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010)R\u0011\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0011\u0010#\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b+\u0010*R\u0011\u0010+\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0016\u0010\u001f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010,R\"\u0010.\u001a\u00020-8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u0002048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010*\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0011R.\u0010?\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010E\u001a\u0004\u0018\u00010\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010K\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010*\u001a\u0004\bL\u0010=\"\u0004\bM\u0010\u0011R.\u0010N\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010@\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR.\u0010Q\u001a\u0004\u0018\u00010\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010F\u001a\u0004\bR\u0010H\"\u0004\bS\u0010JR*\u0010T\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010*\u001a\u0004\bU\u0010=\"\u0004\bV\u0010\u0011R.\u0010W\u001a\u0004\u0018\u00010%2\b\u0010\u000e\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010@\u001a\u0004\bX\u0010B\"\u0004\bY\u0010DR.\u0010Z\u001a\u0004\u0018\u00010\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010F\u001a\u0004\b[\u0010H\"\u0004\b\\\u0010JR*\u0010]\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010*\u001a\u0004\b^\u0010=\"\u0004\b_\u0010\u0011R*\u0010`\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010,\u001a\u0004\ba\u0010b\"\u0004\bc\u0010\u001aR.\u0010d\u001a\u0004\u0018\u00010\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010F\u001a\u0004\be\u0010H\"\u0004\bf\u0010JR*\u0010g\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010*\u001a\u0004\bh\u0010=\"\u0004\bi\u0010\u0011R*\u0010j\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010,\u001a\u0004\bk\u0010b\"\u0004\bl\u0010\u001aR.\u0010n\u001a\u0004\u0018\u00010m2\b\u0010\u000e\u001a\u0004\u0018\u00010m8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\b\u0010\u0010rR.\u0010s\u001a\u0004\u0018\u00010m2\b\u0010\u000e\u001a\u0004\u0018\u00010m8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010o\u001a\u0004\bt\u0010q\"\u0004\bu\u0010rR.\u0010v\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\b\u0012\u0010zR*\u0010{\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b{\u0010*\u001a\u0004\b|\u0010=\"\u0004\b}\u0010\u0011R+\u0010~\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0013\n\u0004\b~\u0010*\u001a\u0004\b\u007f\u0010=\"\u0005\b\u0080\u0001\u0010\u0011R1\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0005\b\u0081\u0001\u0010w\u001a\u0005\b\u0082\u0001\u0010y\"\u0004\b\u001b\u0010zR2\u0010\u0083\u0001\u001a\u0004\u0018\u00010m2\b\u0010\u000e\u001a\u0004\u0018\u00010m8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010o\u001a\u0005\b\u0084\u0001\u0010q\"\u0005\b\u0085\u0001\u0010r"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "p4", "p5", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IIII)V", "value", "", "setSingleText", "(I)V", "setTitle", "setTitleColor", "setDescriptionColor", "setDividerColor", "setChevronColor", "", "enabled", "setEnabled", "(Z)V", "setDescription", "FlutterError", "Lcom/xpinc/soma/typography/SomaTextView;", "", "ColorUtilsCompanion", "(Lcom/xpinc/soma/typography/SomaTextView;Ljava/lang/CharSequence;)V", "Landroid/widget/ImageView;", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "IsEnabledMessageCompanion", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V", "(Landroid/widget/ImageView;I)V", "()V", "I", "ColorUtils", "Z", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "iconTint", "getIconTint", "()I", "setIconTint", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "imageResource", "getImageResource", "setImageResource", "iconBitmap", "getIconBitmap", "setIconBitmap", "iconDrawable", "getIconDrawable", "setIconDrawable", "iconResource", "getIconResource", "setIconResource", "avatarBitmap", "getAvatarBitmap", "setAvatarBitmap", "avatarDrawable", "getAvatarDrawable", "setAvatarDrawable", "avatarResource", "getAvatarResource", "setAvatarResource", "hasAction", "getHasAction", "()Z", "setHasAction", "chevronIcon", "getChevronIcon", "setChevronIcon", "chevronIconResource", "getChevronIconResource", "setChevronIconResource", "hasDivider", "getHasDivider", "setHasDivider", "", "singleText", "Ljava/lang/String;", "getSingleText", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "singleDescription", "getSingleDescription", "setSingleDescription", "title", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", "titleMaxLines", "getTitleMaxLines", "setTitleMaxLines", "descriptionMaxLines", "getDescriptionMaxLines", "setDescriptionMaxLines", "description", "getDescription", "badge", "getBadge", "setBadge", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SomaCellItemView extends ConstraintLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;
    private Bitmap avatarBitmap;
    private Drawable avatarDrawable;
    private int avatarResource;
    private String badge;
    private Drawable chevronIcon;
    private int chevronIconResource;
    private StateComponent.State currentState;
    private View currentView;
    private CharSequence description;
    private int descriptionMaxLines;
    private boolean hasAction;
    private boolean hasDivider;
    private Bitmap iconBitmap;
    private Drawable iconDrawable;
    private int iconResource;
    private int iconTint;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private String singleDescription;
    private String singleText;
    private CharSequence title;
    private int titleMaxLines;

    public /* synthetic */ SomaCellItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i5 & 2) != 0 ? null : attributeSet, (i5 & 4) != 0 ? R.attr.ColorUtils : i, (i5 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2, (i5 & 16) != 0 ? R.layout.ColorUtils : i3, (i5 & 32) != 0 ? R.layout.IsEnabledMessage : i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCellItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3, int i4) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtils = i4;
        this.ColorUtilsCompanion = true;
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(context, i2)).inflate(i3, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        this.currentView = viewInflate;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompat, i, i2);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21));
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImpl));
        setBadge(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi29);
        if (string != null) {
            setSingleText(string);
        }
        setHasAction(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatMediaControllerImplApi21, false));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0));
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        if (numValueOf != null) {
            setIconTint(numValueOf.intValue());
        }
        setHasDivider(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatPlaybackInfo, true));
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControls, 0));
        numValueOf2 = numValueOf2.intValue() == 0 ? null : numValueOf2;
        if (numValueOf2 != null) {
            setIconResource(numValueOf2.intValue());
        }
        Integer numValueOf3 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        numValueOf3 = numValueOf3.intValue() == 0 ? null : numValueOf3;
        if (numValueOf3 != null) {
            setAvatarResource(numValueOf3.intValue());
        }
        Integer numValueOf4 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        numValueOf4 = numValueOf4.intValue() == 0 ? null : numValueOf4;
        if (numValueOf4 != null) {
            setImageResource(numValueOf4.intValue());
        }
        Integer numValueOf5 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        numValueOf5 = numValueOf5.intValue() == 0 ? null : numValueOf5;
        if (numValueOf5 != null) {
            setChevronIconResource(numValueOf5.intValue());
        }
        Integer numValueOf6 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsApi29, 0));
        numValueOf6 = numValueOf6.intValue() == 0 ? null : numValueOf6;
        if (numValueOf6 != null) {
            setBackgroundResource(numValueOf6.intValue());
        }
        Integer numValueOf7 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsBase, 0));
        numValueOf7 = numValueOf7.intValue() == 0 ? null : numValueOf7;
        if (numValueOf7 != null) {
            setTitleColor(numValueOf7.intValue());
        }
        Integer numValueOf8 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsApi23, 0));
        numValueOf8 = numValueOf8.intValue() == 0 ? null : numValueOf8;
        if (numValueOf8 != null) {
            setChevronColor(numValueOf8.intValue());
        }
        Integer numValueOf9 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompat, 0));
        numValueOf9 = numValueOf9.intValue() == 0 ? null : numValueOf9;
        if (numValueOf9 != null) {
            setDescriptionColor(numValueOf9.intValue());
        }
        Integer numValueOf10 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsApi24, 0));
        Integer num = numValueOf10.intValue() != 0 ? numValueOf10 : null;
        if (num != null) {
            setDividerColor(num.intValue());
        }
        this.hasDivider = true;
        this.titleMaxLines = 1;
        this.descriptionMaxLines = 2;
    }

    public final void setIconTint(int i) {
        this.iconTint = i;
        if (i != 0) {
            IsEnabledMessage();
        }
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        FlutterError(R.dimen.ColorUtilsCompanion);
        this.ColorUtilsCompanion = false;
        IsEnabledMessageCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.imageBitmap);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        FlutterError(R.dimen.ColorUtilsCompanion);
        this.ColorUtilsCompanion = false;
        IsEnabledMessage((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.imageDrawable);
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        FlutterError(R.dimen.ColorUtilsCompanion);
        this.ColorUtilsCompanion = false;
        ColorUtilsCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.imageResource);
    }

    public final void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
        FlutterError(R.dimen.IsEnabledMessage);
        this.ColorUtilsCompanion = true;
        IsEnabledMessageCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.iconBitmap);
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
        FlutterError(R.dimen.IsEnabledMessage);
        this.ColorUtilsCompanion = true;
        IsEnabledMessage((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.iconDrawable);
    }

    public final void setIconResource(int i) {
        this.iconResource = i;
        FlutterError(R.dimen.IsEnabledMessage);
        this.ColorUtilsCompanion = true;
        ColorUtilsCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.iconResource);
    }

    public final void setAvatarBitmap(Bitmap bitmap) {
        this.avatarBitmap = bitmap;
        FlutterError(R.dimen.ColorUtils);
        this.ColorUtilsCompanion = false;
        IsEnabledMessageCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.avatarBitmap);
    }

    public final void setAvatarDrawable(Drawable drawable) {
        this.avatarDrawable = drawable;
        FlutterError(R.dimen.ColorUtils);
        this.ColorUtilsCompanion = false;
        IsEnabledMessage((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.avatarDrawable);
    }

    public final void setAvatarResource(int i) {
        this.avatarResource = i;
        FlutterError(R.dimen.ColorUtils);
        this.ColorUtilsCompanion = false;
        ColorUtilsCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel), this.avatarResource);
    }

    public final void setHasAction(boolean z) {
        this.hasAction = z;
        ((ImageView) getCurrentView().findViewById(R.id.IPostMessageServiceStubProxy)).setVisibility(z ? 0 : 8);
    }

    public final void setChevronIcon(Drawable drawable) {
        this.chevronIcon = drawable;
        IsEnabledMessage((ImageView) getCurrentView().findViewById(R.id.IPostMessageServiceStubProxy), drawable);
    }

    public final void setChevronIconResource(int i) {
        this.chevronIconResource = i;
        ColorUtilsCompanion((ImageView) getCurrentView().findViewById(R.id.IPostMessageServiceStubProxy), i);
    }

    public final void setHasDivider(boolean z) {
        this.hasDivider = z;
        View viewFindViewById = getCurrentView().findViewById(R.id.ColorUtils);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public final void setSingleText(String str) {
        this.singleText = str;
        setTitle(str);
        View viewFindViewById = getCurrentView().findViewById(R.id.ITrustedWebActivityService);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        ViewExtentionKt.IsEnabledMessageCompanion(viewFindViewById);
    }

    public final void setSingleDescription(String str) {
        this.singleDescription = str;
        setDescription(str);
        View viewFindViewById = getCurrentView().findViewById(R.id.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        ViewExtentionKt.IsEnabledMessageCompanion(viewFindViewById);
    }

    @Deprecated(message = "Use only title")
    public final void setSingleText(int value) {
        setSingleText(getContext().getString(value));
    }

    public final void setTitle(CharSequence charSequence) {
        this.title = charSequence;
        ColorUtilsCompanion((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityServiceDefault), this.title);
    }

    public final void setTitle(int value) {
        setTitle(getContext().getString(value));
    }

    public final void setTitleMaxLines(int i) {
        this.titleMaxLines = i;
        ((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityServiceDefault)).setMaxLines(this.titleMaxLines);
    }

    public final void setDescriptionMaxLines(int i) {
        this.descriptionMaxLines = i;
        ((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityService)).setMaxLines(this.descriptionMaxLines);
    }

    public final void setTitleColor(int value) {
        SomaTextView somaTextView = (SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityServiceDefault);
        if (somaTextView != null) {
            somaTextView.setTextColor(ContextCompat.getColor(getContext(), value));
        }
    }

    public final void setDescriptionColor(int value) {
        SomaTextView somaTextView = (SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityService);
        if (somaTextView != null) {
            somaTextView.setTextColor(ContextCompat.getColor(getContext(), value));
        }
    }

    public final void setDividerColor(int value) {
        View viewFindViewById = getCurrentView().findViewById(R.id.ColorUtils);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(ContextCompat.getColor(getContext(), value));
        }
    }

    public final void setChevronColor(int value) {
        ImageView imageView = (ImageView) getCurrentView().findViewById(R.id.IPostMessageServiceStubProxy);
        if (imageView != null) {
            imageView.setColorFilter(ContextCompat.getColor(getContext(), value), PorterDuff.Mode.SRC_IN);
        }
    }

    public final void setDescription(CharSequence charSequence) {
        this.description = charSequence;
        ColorUtilsCompanion((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityService), this.description);
    }

    public final void setBadge(String str) {
        this.badge = str;
        ColorUtilsCompanion((SomaTextView) getCurrentView().findViewById(R.id.IPostMessageService), this.badge);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        ((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityService)).setEnabled(isEnabled());
        ((SomaTextView) getCurrentView().findViewById(R.id.ITrustedWebActivityServiceDefault)).setEnabled(isEnabled());
        ((ImageView) getCurrentView().findViewById(R.id.IPostMessageServiceStubProxy)).setEnabled(isEnabled());
    }

    public final void setDescription(int value) {
        setDescription(getContext().getString(value));
    }

    private final void FlutterError(int p0) {
        ImageView imageView = (ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.IPostMessageServiceStubProxy = (int) getResources().getDimension(p0);
        layoutParams2.IPostMessageService_Parcel = (int) getResources().getDimension(p0);
        imageView.setLayoutParams(layoutParams2);
    }

    private static void ColorUtilsCompanion(SomaTextView p0, CharSequence p1) {
        if (p0 != null) {
            p0.setText(p1);
            if (p1 == null || StringsKt.isBlank(p1)) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
            } else {
                ViewExtentionKt.FlutterError(p0);
            }
        }
    }

    private final void IsEnabledMessage(ImageView p0, Drawable p1) {
        if (p0 != null) {
            p0.setImageDrawable(p1);
            IsEnabledMessage();
            if (p1 == null) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
            } else {
                ViewExtentionKt.FlutterError(p0);
            }
        }
    }

    private final void IsEnabledMessageCompanion(ImageView p0, Bitmap p1) {
        if (p0 != null) {
            p0.setImageBitmap(p1);
            IsEnabledMessage();
            if (p1 == null) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
            } else {
                ViewExtentionKt.FlutterError(p0);
            }
        }
    }

    private final void ColorUtilsCompanion(ImageView p0, int p1) {
        if (p0 != null) {
            p0.setImageResource(p1);
            IsEnabledMessage();
            if (p1 == 0) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
            } else {
                ViewExtentionKt.FlutterError(p0);
            }
        }
    }

    private final void IsEnabledMessage() {
        if (this.ColorUtilsCompanion) {
            ImageView imageView = (ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel);
            if (imageView != null) {
                imageView.setColorFilter(this.iconTint);
                return;
            }
            return;
        }
        ((ImageView) getCurrentView().findViewById(R.id.IPostMessageService_Parcel)).setColorFilter((ColorFilter) null);
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        if (state == StateComponent.State.WakelockPlusApi) {
            if (this.ColorUtils > 0) {
                removeAllViews();
                setCurrentView(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)).inflate(this.ColorUtils, this));
                return;
            }
            return;
        }
        removeAllViews();
        setCurrentView(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)).inflate(this.IsEnabledMessage, this));
        setIconTint(this.iconTint);
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        }
        Drawable drawable = this.imageDrawable;
        if (drawable != null) {
            setImageDrawable(drawable);
        }
        Integer numValueOf = Integer.valueOf(this.imageResource);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setImageResource(numValueOf.intValue());
        }
        Bitmap bitmap2 = this.iconBitmap;
        if (bitmap2 != null) {
            setIconBitmap(bitmap2);
        }
        Drawable drawable2 = this.iconDrawable;
        if (drawable2 != null) {
            setIconDrawable(drawable2);
        }
        Integer numValueOf2 = Integer.valueOf(this.iconResource);
        if (numValueOf2.intValue() == 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            setIconResource(numValueOf2.intValue());
        }
        Bitmap bitmap3 = this.avatarBitmap;
        if (bitmap3 != null) {
            setAvatarBitmap(bitmap3);
        }
        Drawable drawable3 = this.avatarDrawable;
        if (drawable3 != null) {
            setAvatarDrawable(drawable3);
        }
        Integer numValueOf3 = Integer.valueOf(this.avatarResource);
        if (numValueOf3.intValue() == 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            setAvatarResource(numValueOf3.intValue());
        }
        Drawable drawable4 = this.chevronIcon;
        if (drawable4 != null) {
            setChevronIcon(drawable4);
        }
        Integer numValueOf4 = Integer.valueOf(this.chevronIconResource);
        Integer num = numValueOf4.intValue() != 0 ? numValueOf4 : null;
        if (num != null) {
            setChevronIconResource(num.intValue());
        }
        setHasAction(this.hasAction);
        setHasDivider(this.hasDivider);
        setTitle(this.title);
        setDescription(this.description);
    }

    public void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getSingleText() {
        return this.singleText;
    }

    public final String getSingleDescription() {
        return this.singleDescription;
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

    public final int getIconTint() {
        return this.iconTint;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public final boolean getHasDivider() {
        return this.hasDivider;
    }

    public final boolean getHasAction() {
        return this.hasAction;
    }

    public final int getDescriptionMaxLines() {
        return this.descriptionMaxLines;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final int getChevronIconResource() {
        return this.chevronIconResource;
    }

    public final Drawable getChevronIcon() {
        return this.chevronIcon;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final int getAvatarResource() {
        return this.avatarResource;
    }

    public final Drawable getAvatarDrawable() {
        return this.avatarDrawable;
    }

    public final Bitmap getAvatarBitmap() {
        return this.avatarBitmap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 0, 0, 56, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 0, 0, 60, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellItemView(Context context) {
        this(context, null, 0, 0, 0, 0, 62, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
