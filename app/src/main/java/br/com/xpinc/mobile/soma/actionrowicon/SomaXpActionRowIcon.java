package br.com.xpinc.mobile.soma.actionrowicon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\r\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00138\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u0010/\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\"\u00103\u001a\u0002028\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010:\u001a\u0002092\u0006\u0010\u001b\u001a\u0002098\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrowicon/SomaXpActionRowIcon;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessage", "()V", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpActionRowIconBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpActionRowIconBinding;", "Lkotlin/Function0;", "onClick", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "dividerColor", "getDividerColor", "setDividerColor", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpActionRowIcon extends LinearLayout implements StateComponent {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaXpActionRowIconBinding IsEnabledMessage;
    private StateComponent.State currentState;
    private View currentView;
    private Integer dividerColor;
    private Drawable icon;
    private Integer iconColor;
    private Function0<Unit> onClick;
    private String text;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpActionRowIcon(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtilsCompanion;
            int i7 = ColorUtils + 21;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i10 = ColorUtils + 17;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpActionRowIcon(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpActionRowIconBinding viewSomaXpActionRowIconBindingColorUtils = ViewSomaXpActionRowIconBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpActionRowIconBindingColorUtils, "");
        this.IsEnabledMessage = viewSomaXpActionRowIconBindingColorUtils;
        this.text = ExtentionsKt.FlutterError(context);
        LinearLayout linearLayout = this.IsEnabledMessage.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        this.currentView = linearLayout;
        this.currentState = StateComponent.State.Normal.INSTANCE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.accessgetReportFullyDrawnExecutorp, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.accessensureViewModelStore);
        if (string != null) {
            setText(string);
            int i3 = IsEnabledMessage + 3;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.accessaddObserverForBackInvoker);
        if (drawable != null) {
            int i5 = IsEnabledMessage + 73;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                setIcon(drawable);
            } else {
                setIcon(drawable);
                throw null;
            }
        }
        setIconColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable._init_lambda5, 0)));
        setDividerColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable._init_lambda4, 0)));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
            this.IsEnabledMessage.ColorUtils.setText(str);
            int i3 = 3 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
            this.IsEnabledMessage.ColorUtils.setText(str);
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.icon = drawable;
            this.IsEnabledMessage.FlutterError.setImageDrawable(drawable);
            int i3 = 22 / 0;
        } else {
            this.icon = drawable;
            this.IsEnabledMessage.FlutterError.setImageDrawable(drawable);
        }
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        this.iconColor = num;
        if (num != null && num.intValue() != 0) {
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                AppCompatImageView appCompatImageView = this.IsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView, num.intValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AppCompatImageView appCompatImageView2 = this.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView2, num.intValue());
        }
        int i3 = IsEnabledMessage + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setDividerColor(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.dividerColor = num;
        if (num != null) {
            this.IsEnabledMessage.IsEnabledMessage.setBackgroundColor(num.intValue());
            int i4 = IsEnabledMessage + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessage();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            IsEnabledMessage();
            int i3 = 19 / 0;
        }
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        StateComponent.State currentState = getCurrentState();
        if (!(!Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE))) {
            int i4 = IsEnabledMessage + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.ToggleMessage, this));
                return;
            } else {
                setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.ToggleMessage, this));
                int i5 = 8 / 0;
                return;
            }
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            if (!Intrinsics.areEqual(currentState, StateComponent.State.Empty.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ViewSomaXpActionRowIconBinding viewSomaXpActionRowIconBindingColorUtils = ViewSomaXpActionRowIconBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            this.IsEnabledMessage = viewSomaXpActionRowIconBindingColorUtils;
            setCurrentView(viewSomaXpActionRowIconBindingColorUtils.ColorUtilsCompanion);
            FlutterError();
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        setText(this.text);
        setIcon(this.icon);
        this.IsEnabledMessage.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.actionrowicon.SomaXpActionRowIcon$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SomaXpActionRowIcon.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
    }

    private static final void IsEnabledMessage(SomaXpActionRowIcon somaXpActionRowIcon) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpActionRowIcon, "");
            Function0<Unit> function0 = somaXpActionRowIcon.onClick;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpActionRowIcon, "");
        Function0<Unit> function02 = somaXpActionRowIcon.onClick;
        if (function02 != null) {
            int i3 = ColorUtils + 7;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
        }
    }

    public final void setOnClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onClick = function0;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Function0<Unit> getOnClick() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onClick;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconColor;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.icon;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return drawable;
    }

    public final Integer getDividerColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.dividerColor;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return num;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        View view = this.currentView;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    private static /* synthetic */ void FlutterError(SomaXpActionRowIcon somaXpActionRowIcon, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(somaXpActionRowIcon);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowIcon(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowIcon(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpActionRowIcon somaXpActionRowIcon, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpActionRowIcon, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
