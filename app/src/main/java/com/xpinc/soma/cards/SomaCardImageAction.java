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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.databinding.SomaCardImageActionBinding;
import com.xpinc.soma.cards.databinding.SomaCardImageActionSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020#8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0012R*\u0010/\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0018\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00104\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u00101\"\u0004\b6\u00103R*\u00107\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0018\u001a\u0004\b8\u00101\"\u0004\b9\u00103R.\u0010;\u001a\u0004\u0018\u00010:2\b\u0010$\u001a\u0004\u0018\u00010:8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R.\u0010B\u001a\u0004\u0018\u00010A2\b\u0010$\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010H\u001a\u0004\u0018\u00010\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010+\u001a\u0004\bI\u0010-\"\u0004\bJ\u0010\u0012R*\u0010K\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0018\u001a\u0004\bL\u00101\"\u0004\bM\u00103R*\u0010O\u001a\u00020N2\u0006\u0010$\u001a\u00020N8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010V\u001a\u00020U2\u0006\u0010$\u001a\u00020U8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\\\u0010+R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b]\u0010\u0018R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0018\u0010]\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u0016\u0010\u001a\u001a\u00020N8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010PR\u0016\u0010\u001d\u001a\u00020U8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010WR*\u0010_\u001a\u00020^2\u0006\u0010$\u001a\u00020^8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010d"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardImageAction;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onMeasure", "(II)V", "ColorUtils", "()V", "", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "WakelockPlusApi", "I", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "FlutterError", "Lcom/xpinc/soma/cards/databinding/SomaCardImageActionBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardImageActionBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardImageActionSkeletonBinding;", "ToggleMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardImageActionSkeletonBinding;", "Landroid/view/View;", "value", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "currentView", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "titleResource", "getTitleResource", "()I", "setTitleResource", "(I)V", "titleTextStyle", "getTitleTextStyle", "setTitleTextStyle", "imageResource", "getImageResource", "setImageResource", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "buttonText", "getButtonText", "setButtonText", "buttonResource", "getButtonResource", "setButtonResource", "", "resizeImagePercent", CoreConstants.Wrapper.Type.FLUTTER, "getResizeImagePercent", "()F", "setResizeImagePercent", "(F)V", "", "buttonTextIsAllCaps", "Z", "getButtonTextIsAllCaps", "()Z", "setButtonTextIsAllCaps", "(Z)V", "IsEnabledMessageCompanion", "Messages_gKt", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageAction extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String Messages_gKt;
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SomaCardImageActionSkeletonBinding ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SomaCardImageActionBinding IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int FlutterError;
    private int buttonResource;
    private String buttonText;
    private boolean buttonTextIsAllCaps;
    private StateComponent.State currentState;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private float resizeImagePercent;
    private String title;
    private int titleResource;
    private int titleTextStyle;

    public /* synthetic */ SomaCardImageAction(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardImageAction(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
        SomaCardImageActionBinding somaCardImageActionBindingIsEnabledMessage = SomaCardImageActionBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(context, i2)));
        Intrinsics.checkNotNullExpressionValue(somaCardImageActionBindingIsEnabledMessage, "");
        this.IsEnabledMessage = somaCardImageActionBindingIsEnabledMessage;
        this.titleTextStyle = R.style.ArtificialStackFrames;
        this.buttonTextIsAllCaps = true;
        this.WakelockPlusApiCompanion = 0.34f;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatToken, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat1));
        this.IsEnabledMessageCompanion = this.title;
        setTitleTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi21Impl, 0));
        this.WakelockPlusApi = this.titleTextStyle;
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatToken1, 0));
        this.ToggleMessage = this.imageResource;
        setButtonText(typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo));
        this.Messages_gKt = this.buttonText;
        setResizeImagePercent(typedArrayObtainStyledAttributes.getFloat(R.styleable.MediaSessionCompatResultReceiverWrapper1, 0.34f));
        this.WakelockPlusApiCompanion = this.resizeImagePercent;
        setButtonTextIsAllCaps(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatResultReceiverWrapper, true));
        this.ToggleMessageCompanion = this.buttonTextIsAllCaps;
        setBackground(null);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardImageAction$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardImageAction.FlutterError(view);
            }
        });
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.IsEnabledMessage.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        SomaTextView somaTextView = this.IsEnabledMessage.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setTitleTextStyle(int i) {
        this.titleTextStyle = i;
        TextViewCompat.FlutterError(this.IsEnabledMessage.ToggleMessage, i);
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageBitmap(bitmap);
        }
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
        ColorUtils(str);
    }

    public final void setButtonResource(int i) {
        this.buttonResource = i;
        SomaButton somaButton = this.IsEnabledMessage.ColorUtils;
        if (somaButton != null) {
            somaButton.setText(i);
        }
    }

    public final void setResizeImagePercent(float f) {
        this.resizeImagePercent = f;
        ColorUtils();
    }

    public final void setButtonTextIsAllCaps(boolean z) {
        this.buttonTextIsAllCaps = z;
        SomaButton somaButton = this.IsEnabledMessage.ColorUtils;
        if (somaButton != null) {
            somaButton.setAllCaps(z);
        }
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        ColorUtils();
    }

    private final void ColorUtils() {
        ViewGroup.LayoutParams layoutParams;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (appCompatImageView == null || (layoutParams = appCompatImageView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = (int) (Resources.getSystem().getDisplayMetrics().heightPixels * this.resizeImagePercent);
    }

    private final void ColorUtils(String p0) {
        SomaButton somaButton = this.IsEnabledMessage.ColorUtils;
        if (somaButton != null) {
            String str = p0;
            if (str == null || str.length() == 0) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaButton);
            } else {
                somaButton.setText(str);
                ViewExtentionKt.FlutterError(somaButton);
            }
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        setClickable(onClickListener != null);
        SomaButton somaButton = this.IsEnabledMessage.ColorUtils;
        if (somaButton != null) {
            somaButton.setOnClickListener(onClickListener);
        }
    }

    public static /* synthetic */ void FlutterError(View view) {
        Callback.onClick_enter(view);
        try {
        } finally {
            Callback.onClick_exit();
        }
    }

    public final View getCurrentView() {
        CardView cardView = this.IsEnabledMessage.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        return cardView;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            removeAllViews();
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
            if (appCompatImageView != null) {
                ViewExtentionKt.FlutterError(appCompatImageView);
            }
            SomaTextView somaTextView = this.IsEnabledMessage.ToggleMessage;
            if (somaTextView != null) {
                ViewExtentionKt.FlutterError(somaTextView);
            }
            ColorUtils(this.buttonText);
            ConstraintLayout constraintLayout = this.IsEnabledMessage.ColorUtilsCompanion;
            if (constraintLayout != null) {
                ViewExtentionKt.ColorUtilsCompanion(constraintLayout);
            }
            setTitle(this.IsEnabledMessageCompanion);
            setTitleTextStyle(this.WakelockPlusApi);
            setImageResource(this.ToggleMessage);
            setButtonText(this.Messages_gKt);
            setResizeImagePercent(this.WakelockPlusApiCompanion);
            setButtonTextIsAllCaps(this.ToggleMessageCompanion);
            return;
        }
        if (i == 2) {
            removeAllViews();
            SomaCardImageActionSkeletonBinding somaCardImageActionSkeletonBindingColorUtilsCompanion = SomaCardImageActionSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)));
            this.ColorUtils = somaCardImageActionSkeletonBindingColorUtilsCompanion;
            ConstraintLayout constraintLayout2 = somaCardImageActionSkeletonBindingColorUtilsCompanion.FlutterError;
            if (constraintLayout2 != null) {
                constraintLayout2.setContentDescription(getContext().getString(R.string.Messages_gKt));
                return;
            }
            return;
        }
        if (i == 3) {
            removeAllViews();
            SomaCardImageActionBinding somaCardImageActionBindingIsEnabledMessage = SomaCardImageActionBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)));
            this.IsEnabledMessage = somaCardImageActionBindingIsEnabledMessage;
            ConstraintLayout constraintLayout3 = somaCardImageActionBindingIsEnabledMessage.IsEnabledMessage;
            if (constraintLayout3 != null) {
                constraintLayout3.setContentDescription(getContext().getString(R.string.ColorUtilsCompanion));
            }
            AppCompatImageView appCompatImageView2 = this.IsEnabledMessage.IsEnabledMessageCompanion;
            if (appCompatImageView2 != null) {
                ViewExtentionKt.ColorUtilsCompanion(appCompatImageView2);
            }
            SomaTextView somaTextView2 = this.IsEnabledMessage.ToggleMessage;
            if (somaTextView2 != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView2);
            }
            SomaButton somaButton = this.IsEnabledMessage.ColorUtils;
            if (somaButton != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaButton);
            }
            ConstraintLayout constraintLayout4 = this.IsEnabledMessage.ColorUtilsCompanion;
            if (constraintLayout4 != null) {
                ViewExtentionKt.FlutterError(constraintLayout4);
                return;
            }
            return;
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
    }

    public final int getTitleTextStyle() {
        return this.titleTextStyle;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final String getTitle() {
        return this.title;
    }

    public final float getResizeImagePercent() {
        return this.resizeImagePercent;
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

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final boolean getButtonTextIsAllCaps() {
        return this.buttonTextIsAllCaps;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final int getButtonResource() {
        return this.buttonResource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageAction(Context context, AttributeSet attributeSet, int i) {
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
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageAction(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardImageAction(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
