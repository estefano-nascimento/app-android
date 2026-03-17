package com.xpinc.soma.shortcuts;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import com.xpinc.soma.shortcuts.databinding.SomaShortcutBinding;
import com.xpinc.soma.shortcuts.databinding.SomaShortcutSkeletonBinding;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This component will be removed", replaceWith = @ReplaceWith(expression = "Pleas use SomaShortcutLG instead", imports = {}))
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0011\u001a\u0006*\u00020\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\u001c8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010,\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u00108\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R.\u0010<\u001a\u0004\u0018\u00010;2\b\u0010$\u001a\u0004\u0018\u00010;8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u00103\u001a\u0004\bC\u00105\"\u0004\bD\u00107R*\u0010F\u001a\u00020E2\u0006\u0010$\u001a\u00020E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010L\u001a\u00020E2\u0006\u0010$\u001a\u00020E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010G\u001a\u0004\bM\u0010I\"\u0004\bN\u0010KR*\u0010O\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u00103\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R*\u0010R\u001a\u00020E2\u0006\u0010$\u001a\u00020E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010G\u001a\u0004\bS\u0010I\"\u0004\bT\u0010KR*\u0010U\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u00103\u001a\u0004\bV\u00105\"\u0004\bW\u00107R*\u0010X\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u00103\u001a\u0004\bY\u00105\"\u0004\bZ\u00107R*\u0010[\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u00103\u001a\u0004\b\\\u00105\"\u0004\b]\u00107R*\u0010^\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u00103\u001a\u0004\b_\u00105\"\u0004\b`\u00107R*\u0010a\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u00103\u001a\u0004\bb\u00105\"\u0004\bc\u00107R*\u0010d\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u00103\u001a\u0004\be\u00105\"\u0004\bf\u00107R*\u0010g\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u00103\u001a\u0004\bh\u00105\"\u0004\bi\u00107R\"\u0010k\u001a\u00020j8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR.\u0010q\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010-\u001a\u0004\br\u0010/\"\u0004\bs\u00101"}, d2 = {"Lcom/xpinc/soma/shortcuts/SomaShortcut;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "onClickListener", "", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "IsEnabledMessageCompanion", "()V", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutBinding;", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutSkeletonBinding;", "FlutterError", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutSkeletonBinding;", "ColorUtils", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "shortcutTitleStyle", "I", "getShortcutTitleStyle", "()I", "setShortcutTitleStyle", "(I)V", "badgeText", "getBadgeText", "setBadgeText", "Landroid/graphics/drawable/Drawable;", "shortcutBackground", "Landroid/graphics/drawable/Drawable;", "getShortcutBackground", "()Landroid/graphics/drawable/Drawable;", "setShortcutBackground", "(Landroid/graphics/drawable/Drawable;)V", "shortcutIconColor", "getShortcutIconColor", "setShortcutIconColor", "", "shortcutIconSize", CoreConstants.Wrapper.Type.FLUTTER, "getShortcutIconSize", "()F", "setShortcutIconSize", "(F)V", "skeletonTextHeight", "getSkeletonTextHeight", "setSkeletonTextHeight", "skeletonViewBackgroundColor", "getSkeletonViewBackgroundColor", "setSkeletonViewBackgroundColor", "skeletonIconCornerRadius", "getSkeletonIconCornerRadius", "setSkeletonIconCornerRadius", "shortcutTagColor", "getShortcutTagColor", "setShortcutTagColor", "shortcutBadgeTextColor", "getShortcutBadgeTextColor", "setShortcutBadgeTextColor", "shortcutBadgeBackgroundColor", "getShortcutBadgeBackgroundColor", "setShortcutBadgeBackgroundColor", "shortcutShortcutTitleColor", "getShortcutShortcutTitleColor", "setShortcutShortcutTitleColor", "shortcutTagTextStyle", "getShortcutTagTextStyle", "setShortcutTagTextStyle", "iconResource", "getIconResource", "setIconResource", "titleResource", "getTitleResource", "setTitleResource", "", "analyticsEnabled", "Z", "getAnalyticsEnabled", "()Z", "setAnalyticsEnabled", "(Z)V", "tagText", "getTagText", "setTagText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcut extends LinearLayout implements StateComponent {
    private SomaShortcutBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaShortcutSkeletonBinding ColorUtils;
    private final LayoutInflater IsEnabledMessageCompanion;
    private boolean analyticsEnabled;
    private String badgeText;
    private StateComponent.State currentState;
    private View currentView;
    private int iconResource;
    private Drawable shortcutBackground;
    private int shortcutBadgeBackgroundColor;
    private int shortcutBadgeTextColor;
    private int shortcutIconColor;
    private float shortcutIconSize;
    private int shortcutShortcutTitleColor;
    private int shortcutTagColor;
    private int shortcutTagTextStyle;
    private int shortcutTitleStyle;
    private float skeletonIconCornerRadius;
    private float skeletonTextHeight;
    private int skeletonViewBackgroundColor;
    private String tagText;
    private String title;
    private int titleResource;

    public /* synthetic */ SomaShortcut(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaShortcut(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.IsEnabledMessageCompanion = layoutInflaterFrom;
        SomaShortcut somaShortcut = this;
        SomaShortcutBinding somaShortcutBindingIsEnabledMessage = SomaShortcutBinding.IsEnabledMessage(layoutInflaterFrom, somaShortcut);
        Intrinsics.checkNotNullExpressionValue(somaShortcutBindingIsEnabledMessage, "");
        this.ColorUtilsCompanion = somaShortcutBindingIsEnabledMessage;
        SomaShortcutSkeletonBinding somaShortcutSkeletonBindingIsEnabledMessage = SomaShortcutSkeletonBinding.IsEnabledMessage(layoutInflaterFrom, somaShortcut, false);
        Intrinsics.checkNotNullExpressionValue(somaShortcutSkeletonBindingIsEnabledMessage, "");
        this.ColorUtils = somaShortcutSkeletonBindingIsEnabledMessage;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        this.currentView = constraintLayout;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.analyticsEnabled = true;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiverStubProxy));
        setShortcutBackground(typedArrayObtainStyledAttributes.getDrawable(R.styleable.PlaybackStateCompatActions));
        setShortcutIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomActionBuilder, 0));
        setShortcutShortcutTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2, 0));
        setShortcutTagColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver, 0));
        setShortcutBadgeTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi21Impl, 0));
        setShortcutBadgeBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompat1, 0));
        setIconResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatApi22Impl, 0));
        this.analyticsEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatToken, true);
        setTagText(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatMediaKeyAction));
        setBadgeText(typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo1));
        setShortcutIconSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatCustomAction1, 0.0f));
        setShortcutTagTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatShuffleMode, 0));
        setShortcutTitleStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IResultReceiverDefault, 0));
        setSkeletonTextHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatRepeatMode, 0.0f));
        setSkeletonViewBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatState, 0));
        setSkeletonIconCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatBuilder, 0.0f));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.IResultReceiverStub, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompat, 0.0f);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatCustomAction, 0.0f);
        setLayoutParams(new LinearLayout.LayoutParams((int) dimension, (int) dimension2));
        setPadding(dimension3, dimension3, dimension3, dimension3);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.shortcuts.SomaShortcut$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaShortcut.IsEnabledMessage(view);
            }
        });
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(this, false, true, str, 1);
    }

    public final void setShortcutTitleStyle(int i) {
        this.shortcutTitleStyle = i;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setTextAppearance(getContext(), i);
        }
        SomaTextView somaTextView2 = this.ColorUtils.ColorUtils;
        if (somaTextView2 != null) {
            somaTextView2.setTextAppearance(getContext(), i);
        }
    }

    public final void setBadgeText(String str) {
        this.badgeText = str;
        SomaBadgeNotification somaBadgeNotification = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (somaBadgeNotification != null) {
            somaBadgeNotification.setText(str);
        }
        IsEnabledMessageCompanion();
    }

    public final void setShortcutBackground(Drawable drawable) {
        this.shortcutBackground = drawable;
        setBackground(drawable);
    }

    public final void setShortcutIconColor(int i) {
        this.shortcutIconColor = i;
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setColorFilter(new PorterDuffColorFilter(this.shortcutIconColor, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void setShortcutIconSize(float f) {
        this.shortcutIconSize = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtilsCompanion.IsEnabledMessageCompanion.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = this.ColorUtils.FlutterError.getLayoutParams();
        }
        int i = (int) f;
        layoutParams.width = i;
        layoutParams.height = i;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setLayoutParams(layoutParams);
        this.ColorUtils.FlutterError.setLayoutParams(layoutParams);
    }

    public final void setSkeletonTextHeight(float f) {
        this.skeletonTextHeight = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtils.getLayoutParams();
        layoutParams.height = (int) f;
        this.ColorUtils.ColorUtils.setLayoutParams(layoutParams);
    }

    public final void setSkeletonViewBackgroundColor(int i) {
        this.skeletonViewBackgroundColor = i;
        SomaTextView somaTextView = this.ColorUtils.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setBackgroundColor(i);
        }
        CardView cardView = this.ColorUtils.FlutterError;
        if (cardView != null) {
            cardView.setCardBackgroundColor(i);
        }
    }

    public final void setSkeletonIconCornerRadius(float f) {
        this.skeletonIconCornerRadius = f;
        CardView cardView = this.ColorUtils.FlutterError;
        if (cardView != null) {
            cardView.setRadius(f);
        }
    }

    public final void setShortcutTagColor(int i) {
        this.shortcutTagColor = i;
        SomaTextView somaTextView = this.ColorUtilsCompanion.FlutterError;
        if (somaTextView != null) {
            somaTextView.setTextColor(this.shortcutTagColor);
        }
    }

    public final void setShortcutBadgeTextColor(int i) {
        this.shortcutBadgeTextColor = i;
        SomaBadgeNotification somaBadgeNotification = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (somaBadgeNotification != null) {
            somaBadgeNotification.setTextColor(this.shortcutBadgeTextColor);
        }
    }

    public final void setShortcutBadgeBackgroundColor(int i) {
        this.shortcutBadgeBackgroundColor = i;
        SomaBadgeNotification somaBadgeNotification = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (somaBadgeNotification != null) {
            somaBadgeNotification.setBadgeBackgroundColor(this.shortcutBadgeBackgroundColor);
        }
    }

    public final void setShortcutShortcutTitleColor(int i) {
        this.shortcutShortcutTitleColor = i;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setTextColor(this.shortcutShortcutTitleColor);
        }
    }

    public final void setShortcutTagTextStyle(int i) {
        this.shortcutTagTextStyle = i;
        SomaTextView somaTextView = this.ColorUtilsCompanion.FlutterError;
        if (somaTextView != null) {
            somaTextView.setTextAppearance(new ContextThemeWrapper(getContext(), i), 0);
        }
    }

    public final void setIconResource(int i) {
        this.iconResource = i;
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setTagText(String str) {
        SomaTextView somaTextView;
        this.tagText = str;
        if (str != null && (somaTextView = this.ColorUtilsCompanion.FlutterError) != null) {
            somaTextView.setText(str);
        }
        IsEnabledMessageCompanion();
    }

    @Override // android.view.View
    public final void setOnClickListener(final View.OnClickListener onClickListener) {
        super.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.shortcuts.SomaShortcut$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaShortcut.IsEnabledMessage(this.IsEnabledMessageCompanion, onClickListener, view);
            }
        });
    }

    private final void IsEnabledMessageCompanion() {
        SomaShortcutBinding somaShortcutBinding = this.ColorUtilsCompanion;
        String str = this.badgeText;
        if (str != null && !StringsKt.isBlank(str)) {
            SomaBadgeNotification somaBadgeNotification = somaShortcutBinding.ColorUtilsCompanion;
            if (somaBadgeNotification != null) {
                ViewExtentionKt.FlutterError(somaBadgeNotification);
            }
            SomaTextView somaTextView = somaShortcutBinding.FlutterError;
            if (somaTextView != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
                return;
            }
            return;
        }
        String str2 = this.tagText;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            SomaTextView somaTextView2 = this.ColorUtilsCompanion.FlutterError;
            if (somaTextView2 != null) {
                ViewExtentionKt.FlutterError(somaTextView2);
            }
        } else {
            SomaTextView somaTextView3 = this.ColorUtilsCompanion.FlutterError;
            if (somaTextView3 != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaTextView3);
            }
        }
        SomaBadgeNotification somaBadgeNotification2 = somaShortcutBinding.ColorUtilsCompanion;
        if (somaBadgeNotification2 != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaBadgeNotification2);
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaShortcut somaShortcut, View.OnClickListener onClickListener, View view) {
        String str = "";
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaShortcut, "");
            if (somaShortcut.analyticsEnabled) {
                SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
                Context context = somaShortcut.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                SomaAnalyticsAction somaAnalyticsAction = SomaAnalyticsAction.IsEnabledMessageCompanion;
                String str2 = somaShortcut.title;
                if (str2 != null) {
                    str = str2;
                }
                SomaAnalyticsManager.Companion.FlutterError(context, "shortcut", TtmlNode.RUBY_BASE, somaAnalyticsAction, str);
            }
            if (onClickListener != null) {
                onClickListener.onClick(somaShortcut);
            }
        } finally {
            Callback.onClick_exit();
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
        removeAllViewsInLayout();
        if (getCurrentState() == StateComponent.State.WakelockPlusApi) {
            SomaShortcutSkeletonBinding somaShortcutSkeletonBindingIsEnabledMessage = SomaShortcutSkeletonBinding.IsEnabledMessage(this.IsEnabledMessageCompanion, this, true);
            this.ColorUtils = somaShortcutSkeletonBindingIsEnabledMessage;
            setCurrentView(somaShortcutSkeletonBindingIsEnabledMessage.IsEnabledMessage);
            setSkeletonIconCornerRadius(this.skeletonIconCornerRadius);
            setSkeletonViewBackgroundColor(this.skeletonViewBackgroundColor);
            setSkeletonTextHeight(this.skeletonTextHeight);
        } else if (getCurrentState() == StateComponent.State.ColorUtilsCompanion) {
            SomaShortcutBinding somaShortcutBindingIsEnabledMessage = SomaShortcutBinding.IsEnabledMessage(this.IsEnabledMessageCompanion, this);
            this.ColorUtilsCompanion = somaShortcutBindingIsEnabledMessage;
            setCurrentView(somaShortcutBindingIsEnabledMessage.IsEnabledMessage);
            setTitle(this.title);
            setShortcutBackground(this.shortcutBackground);
            setShortcutIconColor(this.shortcutIconColor);
            setShortcutTagColor(this.shortcutTagColor);
            setShortcutBadgeTextColor(this.shortcutBadgeTextColor);
            setShortcutBadgeBackgroundColor(this.shortcutBadgeBackgroundColor);
            setShortcutShortcutTitleColor(this.shortcutShortcutTitleColor);
            setIconResource(this.iconResource);
            setTagText(this.tagText);
            setBadgeText(this.badgeText);
            setShortcutTagTextStyle(this.shortcutTagTextStyle);
        }
        setShortcutTitleStyle(this.shortcutTitleStyle);
        setShortcutIconSize(this.shortcutIconSize);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final int getSkeletonViewBackgroundColor() {
        return this.skeletonViewBackgroundColor;
    }

    public final float getSkeletonTextHeight() {
        return this.skeletonTextHeight;
    }

    public final float getSkeletonIconCornerRadius() {
        return this.skeletonIconCornerRadius;
    }

    public final int getShortcutTitleStyle() {
        return this.shortcutTitleStyle;
    }

    public final int getShortcutTagTextStyle() {
        return this.shortcutTagTextStyle;
    }

    public final int getShortcutTagColor() {
        return this.shortcutTagColor;
    }

    public final int getShortcutShortcutTitleColor() {
        return this.shortcutShortcutTitleColor;
    }

    public final float getShortcutIconSize() {
        return this.shortcutIconSize;
    }

    public final int getShortcutIconColor() {
        return this.shortcutIconColor;
    }

    public final int getShortcutBadgeTextColor() {
        return this.shortcutBadgeTextColor;
    }

    public final int getShortcutBadgeBackgroundColor() {
        return this.shortcutBadgeBackgroundColor;
    }

    public final Drawable getShortcutBackground() {
        return this.shortcutBackground;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final boolean getAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcut(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcut(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcut(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
