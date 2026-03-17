package com.xpinc.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.databinding.SomaCellTagBinding;
import com.xpinc.soma.cells.databinding.SomaCellTagSkeletonBinding;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u0010.\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-"}, d2 = {"Lcom/xpinc/soma/cells/SomaCellTag;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "Lcom/xpinc/soma/cells/databinding/SomaCellTagBinding;", "FlutterError", "Lcom/xpinc/soma/cells/databinding/SomaCellTagBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleColor", "Ljava/lang/Integer;", "getTitleColor", "()Ljava/lang/Integer;", "setTitleColor", "(Ljava/lang/Integer;)V", "tagBackground", "getTagBackground", "setTagBackground"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellTag extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaCellTagBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private StateComponent.State currentState;
    private View currentView;
    private Integer tagBackground;
    private String title;
    private Integer titleColor;

    public /* synthetic */ SomaCellTag(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.ToggleMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCellTag(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = i2;
        SomaCellTagBinding somaCellTagBindingColorUtilsCompanion = SomaCellTagBinding.ColorUtilsCompanion(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(somaCellTagBindingColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = somaCellTagBindingColorUtilsCompanion;
        CardView cardView = somaCellTagBindingColorUtilsCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        this.currentView = cardView;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompat, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBackground(null);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat1));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, 0));
        setTitleColor(numValueOf.intValue() == 0 ? null : numValueOf);
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo1, 0));
        setTagBackground(numValueOf2.intValue() != 0 ? numValueOf2 : null);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
    }

    public final void setTitle(String str) {
        this.title = str;
        this.IsEnabledMessageCompanion.FlutterError.setText(str);
    }

    public final void setTitleColor(Integer num) {
        this.titleColor = num;
        if (num != null) {
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(num.intValue());
        }
    }

    public final void setTagBackground(Integer num) {
        this.tagBackground = num;
        if (num != null) {
            this.IsEnabledMessageCompanion.ColorUtils.setCardBackgroundColor(ContextCompat.getColor(getContext(), num.intValue()));
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        CardView cardView;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] != 1) {
            this.IsEnabledMessageCompanion = SomaCellTagBinding.ColorUtilsCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this);
            String str = this.title;
            if (str != null) {
                setTitle(str);
            }
            Integer num = this.titleColor;
            if (num != null) {
                setTitleColor(Integer.valueOf(num.intValue()));
            }
            Integer num2 = this.tagBackground;
            if (num2 != null) {
                setTagBackground(Integer.valueOf(num2.intValue()));
            }
            CardView cardView2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(cardView2);
            cardView = cardView2;
        } else {
            ShimmerFrameLayout shimmerFrameLayout = SomaCellTagSkeletonBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(getContext(), this.ColorUtilsCompanion)), this).IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(shimmerFrameLayout);
            cardView = shimmerFrameLayout;
        }
        setCurrentView(cardView);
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

    public final Integer getTagBackground() {
        return this.tagBackground;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellTag(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellTag(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellTag(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
