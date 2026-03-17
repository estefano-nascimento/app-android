package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.databinding.SomaCardPendingBinding;
import com.xpinc.soma.cards.databinding.SomaCardPendingSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b6\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R*\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00103\u001a\u00020.2\u0006\u0010'\u001a\u00020.8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00104\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0014\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u00109\u001a\u0004\u0018\u00010\"2\b\u0010'\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010>\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0014\u001a\u0004\b?\u00106\"\u0004\b@\u00108R*\u0010A\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0014\u001a\u0004\bB\u00106\"\u0004\bC\u00108R*\u0010D\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0014\u001a\u0004\bE\u00106\"\u0004\bF\u00108R.\u0010G\u001a\u0004\u0018\u00010\f2\b\u0010'\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u001e\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010L\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0014\u001a\u0004\bM\u00106\"\u0004\bN\u00108R.\u0010O\u001a\u0004\u0018\u00010\f2\b\u0010'\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001e\u001a\u0004\bP\u0010I\"\u0004\bQ\u0010KR*\u0010R\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0014\u001a\u0004\bS\u00106\"\u0004\bT\u00108R.\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010'\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001e\u001a\u0004\bU\u0010I\"\u0004\b\u0011\u0010KR*\u0010V\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0014\u001a\u0004\bW\u00106\"\u0004\bX\u00108R.\u0010Y\u001a\u0004\u0018\u00010\"2\b\u0010'\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010#\u001a\u0004\bZ\u0010;\"\u0004\b[\u0010=R.\u0010\\\u001a\u0004\u0018\u00010\"2\b\u0010'\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010#\u001a\u0004\b]\u0010;\"\u0004\b^\u0010=R*\u0010_\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0014\u001a\u0004\b`\u00106\"\u0004\ba\u00108R*\u0010b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0014\u001a\u0004\bc\u00106\"\u0004\bd\u00108"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardPending;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "label", "Lkotlin/Function0;", "", "action", "setAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "FlutterError", "I", "Lcom/xpinc/soma/cards/databinding/SomaCardPendingBinding;", "WakelockPlusApi", "Lcom/xpinc/soma/cards/databinding/SomaCardPendingBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardPendingSkeletonBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardPendingSkeletonBinding;", "ColorUtilsCompanion", "ToggleMessage", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessage", "WakelockPlusApiCompanion", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "currentView", "iconResource", "getIconResource", "()I", "setIconResource", "(I)V", "iconDrawable", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "iconColor", "getIconColor", "setIconColor", "titleColor", "getTitleColor", "setTitleColor", "descriptionColor", "getDescriptionColor", "setDescriptionColor", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "getTitleResource", "setTitleResource", "description", "getDescription", "setDescription", "descriptionResource", "getDescriptionResource", "setDescriptionResource", "getAction", "actionResource", "getActionResource", "setActionResource", "imageBackground", "getImageBackground", "setImageBackground", "image", "getImage", "setImage", "backgroundImageResource", "getBackgroundImageResource", "setBackgroundImageResource", "imageResource", "getImageResource", "setImageResource"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardPending extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function0<Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Drawable ToggleMessageCompanion;
    private Drawable Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SomaCardPendingSkeletonBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SomaCardPendingBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Drawable ToggleMessage;
    private String action;
    private int actionResource;
    private int backgroundImageResource;
    private StateComponent.State currentState;
    private String description;
    private int descriptionColor;
    private int descriptionResource;
    private int iconColor;
    private Drawable iconDrawable;
    private int iconResource;
    private Drawable image;
    private Drawable imageBackground;
    private int imageResource;
    private String title;
    private int titleColor;
    private int titleResource;

    public /* synthetic */ SomaCardPending(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.ToggleMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardPending(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = i2;
        SomaCardPendingSkeletonBinding somaCardPendingSkeletonBindingIsEnabledMessageCompanion = SomaCardPendingSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCardPendingSkeletonBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = somaCardPendingSkeletonBindingIsEnabledMessageCompanion;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ActivityViewModelLazyKtviewModels1, i, i2);
        if (typedArrayObtainStyledAttributes != null) {
            setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.Api26Impl));
            this.ColorUtils = this.title;
            setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1));
            this.IsEnabledMessage = this.description;
            setAction(typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiver1));
            this.WakelockPlusApiCompanion = this.action;
            setImageBackground(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2));
            this.ToggleMessage = this.imageBackground;
            Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ActivityViewModelLazyKt, 0));
            numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
            if (numValueOf != null) {
                setBackgroundImageResource(numValueOf.intValue());
            }
            setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.Api34Impl, 0));
            setTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.BackEventCompatSwipeEdge, 0));
            setDescriptionColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels4, 0));
            setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActivityViewModelLazyKtviewModels2));
            this.ToggleMessageCompanion = this.iconDrawable;
            Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ActivityViewModelLazyKtviewModels3, 0));
            Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
            if (num != null) {
                setImageResource(num.intValue());
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setBackgroundColor(ContextCompat.getColor(context, android.R.color.transparent));
    }

    public final void setIconResource(int i) {
        AppCompatImageView appCompatImageView;
        this.iconResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.ToggleMessage) == null) {
            return;
        }
        appCompatImageView.setImageResource(i);
        Drawable drawable = appCompatImageView.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void setIconDrawable(Drawable drawable) {
        AppCompatImageView appCompatImageView;
        this.iconDrawable = drawable;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.ToggleMessage) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(drawable);
        Drawable drawable2 = appCompatImageView.getDrawable();
        if (drawable2 != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void setIconColor(int i) {
        AppCompatImageView appCompatImageView;
        Drawable drawable;
        this.iconColor = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.ToggleMessage) == null || (drawable = appCompatImageView.getDrawable()) == null) {
            return;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
    }

    public final void setTitleColor(int i) {
        SomaTextView somaTextView;
        this.titleColor = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.ToggleMessageCompanion) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    public final void setDescriptionColor(int i) {
        SomaTextView somaTextView;
        this.descriptionColor = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.FlutterError) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    public final void setTitle(String str) {
        SomaTextView somaTextView;
        this.title = str;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.ToggleMessageCompanion) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setTitleResource(int i) {
        SomaTextView somaTextView;
        this.titleResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.ToggleMessageCompanion) == null) {
            return;
        }
        somaTextView.setText(i);
    }

    public final void setDescription(String str) {
        SomaTextView somaTextView;
        this.description = str;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.FlutterError) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setDescriptionResource(int i) {
        SomaTextView somaTextView;
        this.descriptionResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaTextView = somaCardPendingBinding.FlutterError) == null) {
            return;
        }
        somaTextView.setText(i);
    }

    public final void setAction(String str) {
        SomaButton somaButton;
        this.action = str;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaButton = somaCardPendingBinding.IsEnabledMessage) == null) {
            return;
        }
        somaButton.setText(this.action);
    }

    public final void setActionResource(int i) {
        SomaButton somaButton;
        this.actionResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaButton = somaCardPendingBinding.IsEnabledMessage) == null) {
            return;
        }
        somaButton.setText(this.actionResource);
    }

    public final void setImageBackground(Drawable drawable) {
        AppCompatImageView appCompatImageView;
        this.imageBackground = drawable;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.ColorUtils) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(this.imageBackground);
    }

    public final void setImage(Drawable drawable) {
        AppCompatImageView appCompatImageView;
        this.image = drawable;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.Messages_gKt) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(this.image);
    }

    public final void setBackgroundImageResource(int i) {
        AppCompatImageView appCompatImageView;
        this.backgroundImageResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.ColorUtils) == null) {
            return;
        }
        appCompatImageView.setImageResource(this.backgroundImageResource);
    }

    public final void setImageResource(int i) {
        AppCompatImageView appCompatImageView;
        this.imageResource = i;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (appCompatImageView = somaCardPendingBinding.Messages_gKt) == null) {
            return;
        }
        appCompatImageView.setImageResource(this.imageResource);
    }

    public static /* synthetic */ void setAction$default(SomaCardPending somaCardPending, String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        somaCardPending.setAction(str, function0);
    }

    public final void setAction(String label, Function0<Unit> action) {
        SomaButton somaButton;
        if (label != null) {
            setAction(label);
        }
        this.WakelockPlusApi = action;
        SomaCardPendingBinding somaCardPendingBinding = this.IsEnabledMessageCompanion;
        if (somaCardPendingBinding == null || (somaButton = somaCardPendingBinding.IsEnabledMessage) == null) {
            return;
        }
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardPending$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardPending.IsEnabledMessage(this.IsEnabledMessage, view);
            }
        });
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCardPending somaCardPending, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardPending, "");
            Function0<Unit> function0 = somaCardPending.WakelockPlusApi;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final View getCurrentView() {
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout, "");
        return shimmerFrameLayout;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        if (this.currentState == StateComponent.State.WakelockPlusApi) {
            this.ColorUtilsCompanion = SomaCardPendingSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)), this);
            return;
        }
        if (this.currentState == StateComponent.State.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion = SomaCardPendingBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)), this);
            setTitle(this.ColorUtils);
            setDescription(this.IsEnabledMessage);
            setAction(this.action, this.WakelockPlusApi);
            setIconDrawable(this.ToggleMessageCompanion);
            setIconColor(this.iconColor);
            setTitleColor(this.titleColor);
            setDescriptionColor(this.descriptionColor);
            int i = this.backgroundImageResource;
            if (i != 0) {
                setBackgroundImageResource(i);
            } else {
                setImageBackground(this.ToggleMessage);
            }
            int i2 = this.imageResource;
            if (i2 != 0) {
                setImageResource(i2);
            } else {
                setImage(this.Messages_gKt);
            }
        }
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getImageResource() {
        return this.imageResource;
    }

    public final Drawable getImageBackground() {
        return this.imageBackground;
    }

    public final Drawable getImage() {
        return this.image;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final int getDescriptionResource() {
        return this.descriptionResource;
    }

    public final int getDescriptionColor() {
        return this.descriptionColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final int getBackgroundImageResource() {
        return this.backgroundImageResource;
    }

    public final int getActionResource() {
        return this.actionResource;
    }

    public final String getAction() {
        return this.action;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardPending(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardPending(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardPending(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
