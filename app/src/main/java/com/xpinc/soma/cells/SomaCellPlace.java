package com.xpinc.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.databinding.SomaCellPlaceBinding;
import com.xpinc.soma.cells.databinding.SomaCellPlaceSkeletonBinding;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001bB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0019\u001a\u00020\u00188\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010(\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u0010.\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u00104\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R.\u00107\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R.\u0010:\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R.\u0010=\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010/\u001a\u0004\b>\u00101\"\u0004\b?\u00103R.\u0010A\u001a\u0004\u0018\u00010@2\b\u0010 \u001a\u0004\u0018\u00010@8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010G\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010/\u001a\u0004\bH\u00101\"\u0004\bI\u00103R.\u0010J\u001a\u0004\u0018\u00010@2\b\u0010 \u001a\u0004\u0018\u00010@8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010B\u001a\u0004\bK\u0010D\"\u0004\bL\u0010FR.\u0010M\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010/\u001a\u0004\bN\u00101\"\u0004\bO\u00103R.\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010/\u001a\u0004\bQ\u00101\"\u0004\bR\u00103R.\u0010S\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010/\u001a\u0004\bT\u00101\"\u0004\bU\u00103R.\u0010W\u001a\u0004\u0018\u00010V2\b\u0010 \u001a\u0004\u0018\u00010V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R.\u0010]\u001a\u0004\u0018\u00010V2\b\u0010 \u001a\u0004\u0018\u00010V8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010X\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010\\R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b`\u0010a"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellPlace;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lcom/xpinc/soma/cells/SomaCellTag;", "tags", "", "setTags", "(Ljava/util/List;)V", "FlutterError", "I", "Lcom/xpinc/soma/cells/databinding/SomaCellPlaceBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cells/databinding/SomaCellPlaceBinding;", "ColorUtilsCompanion", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleColor", "Ljava/lang/Integer;", "getTitleColor", "()Ljava/lang/Integer;", "setTitleColor", "(Ljava/lang/Integer;)V", "subtitle", "getSubtitle", "setSubtitle", "subtitleColor", "getSubtitleColor", "setSubtitleColor", "description", "getDescription", "setDescription", "descriptionColor", "getDescriptionColor", "setDescriptionColor", "Landroid/graphics/drawable/Drawable;", "subtitleIconDrawable", "Landroid/graphics/drawable/Drawable;", "getSubtitleIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setSubtitleIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "subtitleIconColor", "getSubtitleIconColor", "setSubtitleIconColor", "descriptionIconDrawable", "getDescriptionIconDrawable", "setDescriptionIconDrawable", "descriptionIconColor", "getDescriptionIconColor", "setDescriptionIconColor", "chevronColor", "getChevronColor", "setChevronColor", "dividerColor", "getDividerColor", "setDividerColor", "", "hasAction", "Ljava/lang/Boolean;", "getHasAction", "()Ljava/lang/Boolean;", "setHasAction", "(Ljava/lang/Boolean;)V", "hasDivider", "getHasDivider", "setHasDivider", "IsEnabledMessageCompanion", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellPlace extends LinearLayout implements StateComponent {
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaCellPlaceBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<SomaCellTag> IsEnabledMessage;
    private Integer chevronColor;
    private StateComponent.State currentState;
    private View currentView;
    private String description;
    private Integer descriptionColor;
    private Integer descriptionIconColor;
    private Drawable descriptionIconDrawable;
    private Integer dividerColor;
    private Boolean hasAction;
    private Boolean hasDivider;
    private String subtitle;
    private Integer subtitleColor;
    private Integer subtitleIconColor;
    private Drawable subtitleIconDrawable;
    private String title;
    private Integer titleColor;

    public /* synthetic */ SomaCellPlace(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.ToggleMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCellPlace(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = i2;
        Boolean bool = Boolean.TRUE;
        SomaCellPlaceBinding somaCellPlaceBindingColorUtils = SomaCellPlaceBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(somaCellPlaceBindingColorUtils, "");
        this.ColorUtilsCompanion = somaCellPlaceBindingColorUtils;
        ConstraintLayout constraintLayout = somaCellPlaceBindingColorUtils.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        this.currentView = constraintLayout;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatOnActiveChangeListener, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBackground(null);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi21Impl, 0));
        setTitleColor(numValueOf.intValue() == 0 ? null : numValueOf);
        setSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken));
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatResultReceiverWrapper1, 0));
        setSubtitleColor(numValueOf2.intValue() == 0 ? null : numValueOf2);
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatRegistrationCallback));
        Integer numValueOf3 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItemApi21Impl, 0));
        setDescriptionColor(numValueOf3.intValue() == 0 ? null : numValueOf3);
        setSubtitleIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatToken1));
        Integer numValueOf4 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo, 0));
        setSubtitleIconColor(numValueOf4.intValue() == 0 ? null : numValueOf4);
        setDescriptionIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatQueueItem));
        Integer numValueOf5 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatQueueItem1, 0));
        setDescriptionIconColor(numValueOf5.intValue() == 0 ? null : numValueOf5);
        Integer numValueOf6 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, 0));
        setChevronColor(numValueOf6.intValue() == 0 ? null : numValueOf6);
        Integer numValueOf7 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 0));
        setDividerColor(numValueOf7.intValue() != 0 ? numValueOf7 : null);
        setHasAction(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, true)));
        setHasDivider(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatMediaSessionImplBase1, true)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.hasAction = bool;
        this.hasDivider = bool;
    }

    public final void setTitle(String str) {
        this.title = str;
        this.ColorUtilsCompanion.Messages_gKt.setText(str);
    }

    public final void setTitleColor(Integer num) {
        this.titleColor = num;
        if (num != null) {
            this.ColorUtilsCompanion.Messages_gKt.setTextColor(num.intValue());
        }
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        this.ColorUtilsCompanion.WakelockPlusApiCompanion.setText(str);
    }

    public final void setSubtitleColor(Integer num) {
        this.subtitleColor = num;
        if (num != null) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanion.setTextColor(num.intValue());
        }
    }

    public final void setDescription(String str) {
        this.description = str;
        this.ColorUtilsCompanion.WakelockPlusApi.setText(str);
    }

    public final void setDescriptionColor(Integer num) {
        this.descriptionColor = num;
        if (num != null) {
            this.ColorUtilsCompanion.WakelockPlusApi.setTextColor(num.intValue());
        }
    }

    public final void setSubtitleIconDrawable(Drawable drawable) {
        this.subtitleIconDrawable = drawable;
        if (drawable != null) {
            this.ColorUtilsCompanion.IsEnabledMessage.setImageDrawable(drawable);
        }
    }

    public final void setSubtitleIconColor(Integer num) {
        this.subtitleIconColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, iIntValue);
        }
    }

    public final void setDescriptionIconDrawable(Drawable drawable) {
        this.descriptionIconDrawable = drawable;
        if (drawable != null) {
            this.ColorUtilsCompanion.FlutterError.setImageDrawable(drawable);
        }
    }

    public final void setDescriptionIconColor(Integer num) {
        this.descriptionIconColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, iIntValue);
        }
    }

    public final void setChevronColor(Integer num) {
        this.chevronColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, iIntValue);
        }
    }

    public final void setDividerColor(Integer num) {
        this.dividerColor = num;
        if (num != null) {
            this.ColorUtilsCompanion.ColorUtils.setBackgroundColor(num.intValue());
        }
    }

    public final void setHasAction(Boolean bool) {
        this.hasAction = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            appCompatImageView.setVisibility(zBooleanValue ? 0 : 8);
        }
    }

    public final void setHasDivider(Boolean bool) {
        this.hasDivider = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            View view = this.ColorUtilsCompanion.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(view, "");
            view.setVisibility(zBooleanValue ? 0 : 8);
        }
    }

    public final void setTags(List<SomaCellTag> tags) {
        Intrinsics.checkNotNullParameter(tags, "");
        LinearLayout linearLayout = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        int i = 0;
        linearLayout.setVisibility(tags.isEmpty() ^ true ? 0 : 8);
        for (Object obj : CollectionsKt.take(tags, 4)) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaCellTag somaCellTag = (SomaCellTag) obj;
            this.ColorUtilsCompanion.ColorUtilsCompanion.addView(somaCellTag);
            if (i != 0) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(somaCellTag.getLayoutParams());
                layoutParams.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.ToggleMessageCompanion));
                somaCellTag.setLayoutParams(layoutParams);
            }
            i++;
        }
        this.IsEnabledMessage = tags;
    }

    public final void setCurrentState(StateComponent.State state) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        this.ColorUtilsCompanion.ColorUtilsCompanion.removeAllViews();
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] != 1) {
            this.ColorUtilsCompanion = SomaCellPlaceBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)), this);
            String str = this.title;
            if (str != null) {
                setTitle(str);
            }
            Integer num = this.titleColor;
            if (num != null) {
                setTitleColor(Integer.valueOf(num.intValue()));
            }
            String str2 = this.subtitle;
            if (str2 != null) {
                setSubtitle(str2);
            }
            Integer num2 = this.subtitleColor;
            if (num2 != null) {
                setSubtitleColor(Integer.valueOf(num2.intValue()));
            }
            String str3 = this.description;
            if (str3 != null) {
                setDescription(str3);
            }
            Integer num3 = this.descriptionColor;
            if (num3 != null) {
                setDescriptionColor(Integer.valueOf(num3.intValue()));
            }
            Drawable drawable = this.subtitleIconDrawable;
            if (drawable != null) {
                setSubtitleIconDrawable(drawable);
            }
            Integer num4 = this.subtitleIconColor;
            if (num4 != null) {
                setSubtitleIconColor(Integer.valueOf(num4.intValue()));
            }
            Drawable drawable2 = this.descriptionIconDrawable;
            if (drawable2 != null) {
                setDescriptionIconDrawable(drawable2);
            }
            Integer num5 = this.descriptionIconColor;
            if (num5 != null) {
                setDescriptionIconColor(Integer.valueOf(num5.intValue()));
            }
            Boolean bool = this.hasAction;
            if (bool != null) {
                setHasAction(Boolean.valueOf(bool.booleanValue()));
            }
            Boolean bool2 = this.hasDivider;
            if (bool2 != null) {
                setHasDivider(Boolean.valueOf(bool2.booleanValue()));
            }
            List<SomaCellTag> list = this.IsEnabledMessage;
            if (list != null) {
                setTags(list);
            }
            ConstraintLayout constraintLayout2 = this.ColorUtilsCompanion.ToggleMessage;
            Intrinsics.checkNotNull(constraintLayout2);
            constraintLayout = constraintLayout2;
        } else {
            ShimmerFrameLayout shimmerFrameLayout = SomaCellPlaceSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.FlutterError)), this).Messages_gKt;
            Intrinsics.checkNotNull(shimmerFrameLayout);
            constraintLayout = shimmerFrameLayout;
        }
        setCurrentView(constraintLayout);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final Integer getTitleColor() {
        return this.titleColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Drawable getSubtitleIconDrawable() {
        return this.subtitleIconDrawable;
    }

    public final Integer getSubtitleIconColor() {
        return this.subtitleIconColor;
    }

    public final Integer getSubtitleColor() {
        return this.subtitleColor;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final Boolean getHasDivider() {
        return this.hasDivider;
    }

    public final Boolean getHasAction() {
        return this.hasAction;
    }

    public final Integer getDividerColor() {
        return this.dividerColor;
    }

    public final Drawable getDescriptionIconDrawable() {
        return this.descriptionIconDrawable;
    }

    public final Integer getDescriptionIconColor() {
        return this.descriptionIconColor;
    }

    public final Integer getDescriptionColor() {
        return this.descriptionColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final Integer getChevronColor() {
        return this.chevronColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellPlace(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellPlace(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellPlace(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
