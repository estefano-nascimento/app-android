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
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardActionRowIconBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R.\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001a\u001a\u0004\u0018\u00010$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010+\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00101\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R*\u00104\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010B\u001a\u00020A2\u0006\u0010\u001a\u001a\u00020A8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrowicon/SomaXpCardActionRowIcon;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardActionRowIconBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardActionRowIconBinding;", "Lkotlin/Function0;", "onClick", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subTitle", "getSubTitle", "setSubTitle", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "chevronColor", "getChevronColor", "setChevronColor", "actionBackground", "I", "getActionBackground", "()I", "setActionBackground", "(I)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardActionRowIcon extends LinearLayout implements StateComponent {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewSomaXpCardActionRowIconBinding FlutterError;
    private int actionBackground;
    private Integer chevronColor;
    private StateComponent.State currentState;
    private View currentView;
    private Drawable icon;
    private Integer iconColor;
    private Function0<Unit> onClick;
    private String subTitle;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardActionRowIcon(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                i = R.attr.Messages_gKt;
                int i7 = 2 % 2;
            } else {
                int i8 = R.attr.Messages_gKt;
                throw null;
            }
        }
        if ((i3 & 8) != 0) {
            int i9 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardActionRowIcon(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCardActionRowIconBinding viewSomaXpCardActionRowIconBindingColorUtils = ViewSomaXpCardActionRowIconBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCardActionRowIconBindingColorUtils, "");
        this.FlutterError = viewSomaXpCardActionRowIconBindingColorUtils;
        this.title = ExtentionsKt.FlutterError(context);
        this.subTitle = ExtentionsKt.FlutterError(context);
        this.actionBackground = -1;
        LinearLayout linearLayout = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        this.currentView = linearLayout;
        this.currentState = StateComponent.State.Normal.INSTANCE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onMultiWindowModeChanged, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.onPictureInPictureModeChanged);
        if (string != null) {
            setTitle(string);
            int i3 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.onRequestPermissionsResult);
        if (string2 != null) {
            setSubTitle(string2);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.onNewIntent);
        if (drawable != null) {
            int i5 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            setIcon(drawable);
            int i7 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        setIconColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.onPreparePanel, 0)));
        setChevronColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.onPanelClosed, 0)));
        setActionBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.onRetainCustomNonConfigurationInstance, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.FlutterError.ColorUtils.setText(str);
        int i4 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSubTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subTitle = str;
        this.FlutterError.ColorUtilsCompanion.setText(str);
        int i4 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.icon = drawable;
        if (drawable != null) {
            this.FlutterError.IsEnabledMessage.setVisibility(0);
        }
        this.FlutterError.IsEnabledMessage.setImageDrawable(drawable);
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.iconColor = num;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.iconColor = num;
        if (num == null || num.intValue() == 0) {
            return;
        }
        AppCompatImageView appCompatImageView = this.FlutterError.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView, num.intValue());
        int i3 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setChevronColor(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.chevronColor = num;
        if (num != null) {
            AppCompatImageView appCompatImageView = this.FlutterError.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView, num.intValue());
            int i4 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setActionBackground(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.actionBackground = i;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.actionBackground = i;
        if (i != -1) {
            this.FlutterError.FlutterError.setBackgroundResource(i);
            int i4 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 2;
            }
        }
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtils();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtils();
            throw null;
        }
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        StateComponent.State currentState = getCurrentState();
        if (!(!Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE))) {
            int i4 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.ToggleMessage, this));
            int i6 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return;
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            if (!Intrinsics.areEqual(currentState, StateComponent.State.Empty.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ViewSomaXpCardActionRowIconBinding viewSomaXpCardActionRowIconBindingColorUtils = ViewSomaXpCardActionRowIconBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            this.FlutterError = viewSomaXpCardActionRowIconBindingColorUtils;
            setCurrentView(viewSomaXpCardActionRowIconBindingColorUtils.FlutterError);
            FlutterError();
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        setTitle(this.title);
        setSubTitle(this.subTitle);
        setIcon(this.icon);
        setIconColor(this.iconColor);
        setChevronColor(this.chevronColor);
        setActionBackground(this.actionBackground);
        this.FlutterError.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.actionrowicon.SomaXpCardActionRowIcon$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardActionRowIcon.IsEnabledMessage(this.ColorUtils, view);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(SomaXpCardActionRowIcon somaXpCardActionRowIcon) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardActionRowIcon, "");
        Function0<Unit> function0 = somaXpCardActionRowIcon.onClick;
        if (function0 != null) {
            function0.invoke();
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setOnClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.onClick = function0;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final String getSubTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onClick;
        }
        throw null;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconColor;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.icon;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return state;
    }

    public final Integer getChevronColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.chevronColor;
        int i4 = i2 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final int getActionBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.actionBackground;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void FlutterError(SomaXpCardActionRowIcon somaXpCardActionRowIcon, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(somaXpCardActionRowIcon);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardActionRowIcon(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardActionRowIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardActionRowIcon(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpCardActionRowIcon somaXpCardActionRowIcon, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCardActionRowIcon, view);
        int i4 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
