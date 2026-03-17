package br.com.xpinc.mobile.soma.cardalert;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00138\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001b\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010,\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00108\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010<\u001a\u00020;8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010C\u001a\u00020B2\u0006\u0010\u001b\u001a\u00020B8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlert;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertBinding;", "Lkotlin/Function0;", "onClick", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subTitle", "getSubTitle", "setSubTitle", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "actionBackground", "I", "getActionBackground", "()I", "setActionBackground", "(I)V", "bgColor", "getBgColor", "setBgColor", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardAlert extends LinearLayout implements StateComponent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewSomaXpCardAlertBinding ColorUtilsCompanion;
    private int actionBackground;
    private int bgColor;
    private StateComponent.State currentState;
    private View currentView;
    private Drawable icon;
    private Integer iconColor;
    private Function0<Unit> onClick;
    private String subTitle;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardAlert(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 97 / 0;
            }
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0 : i;
        if ((i3 & 8) != 0) {
            int i6 = ColorUtils + 35;
            ColorUtilsCompanion = i6 % 128;
            i2 = i6 % 2 == 0 ? 1 : 0;
            int i7 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardAlert(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCardAlertBinding viewSomaXpCardAlertBindingIsEnabledMessageCompanion = ViewSomaXpCardAlertBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCardAlertBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = viewSomaXpCardAlertBindingIsEnabledMessageCompanion;
        this.title = ExtentionsKt.FlutterError(context);
        this.subTitle = ExtentionsKt.FlutterError(context);
        this.actionBackground = -1;
        LinearLayout linearLayout = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        this.currentView = linearLayout;
        this.currentState = StateComponent.State.Normal.INSTANCE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onRetainNonConfigurationInstance, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.setContentView);
        if (string != null) {
            setTitle(string);
            int i3 = ColorUtils + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.removeOnPictureInPictureModeChangedListener);
        if (string2 != null) {
            setSubTitle(string2);
            int i6 = ColorUtilsCompanion + 9;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.removeOnTrimMemoryListener);
        if (drawable != null) {
            int i9 = ColorUtilsCompanion + 35;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            setIcon(drawable);
            int i11 = ColorUtils + 47;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 % 2;
            }
        }
        setIconColor(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnMultiWindowModeChangedListener, -1)));
        setActionBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ComponentActivityExternalSyntheticLambda0, -1));
        setBgColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.removeOnNewIntentListener, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.ColorUtilsCompanion.IsEnabledMessage.setText(str);
        int i4 = ColorUtilsCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSubTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subTitle = str;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setText(str);
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        this.icon = drawable;
        if (drawable != null) {
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion.ColorUtils.setVisibility(0);
            int i4 = ColorUtilsCompanion + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ColorUtilsCompanion.ColorUtils.setImageDrawable(drawable);
        int i6 = ColorUtils + 57;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            this.iconColor = num;
            throw null;
        }
        this.iconColor = num;
        if (num != null) {
            int i4 = i2 + 19;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView, num.intValue());
                throw null;
            }
            AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView2, num.intValue());
        }
        int i5 = ColorUtils + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setActionBackground(int i) {
        int i2 = 2 % 2;
        this.actionBackground = i;
        if (i != -1) {
            int i3 = ColorUtils + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setBackgroundResource(i);
        }
        int i5 = ColorUtils + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setBgColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            this.bgColor = i;
            throw null;
        }
        this.bgColor = i;
        if (i != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), i));
            int i4 = ColorUtils + 87;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 2;
            }
        }
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        removeAllViews();
        StateComponent.State currentState = getCurrentState();
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE)) {
            if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
                if (!Intrinsics.areEqual(currentState, StateComponent.State.Empty.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            } else {
                ViewSomaXpCardAlertBinding viewSomaXpCardAlertBindingIsEnabledMessageCompanion = ViewSomaXpCardAlertBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()), this);
                this.ColorUtilsCompanion = viewSomaXpCardAlertBindingIsEnabledMessageCompanion;
                setCurrentView(viewSomaXpCardAlertBindingIsEnabledMessageCompanion.ColorUtilsCompanion);
                ColorUtilsCompanion();
                return;
            }
        }
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout._BOUNDARY, this));
            throw null;
        }
        setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout._BOUNDARY, this));
        int i3 = ColorUtils + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        setTitle(this.title);
        setSubTitle(this.subTitle);
        setIcon(this.icon);
        setIconColor(this.iconColor);
        setBgColor(this.bgColor);
        setActionBackground(this.actionBackground);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlert$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardAlert.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i5 = FlutterError + 5;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(SomaXpCardAlert somaXpCardAlert) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardAlert, "");
        Function0<Unit> function0 = somaXpCardAlert.onClick;
        if (function0 != null) {
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
        }
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }

    public final void setOnClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onClick = function0;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        int i5 = ColorUtilsCompanion + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getSubTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subTitle;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Function0<Unit> getOnClick() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onClick;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.iconColor;
        int i4 = i3 + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.icon;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View view = this.currentView;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBgColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bgColor;
        int i6 = i2 + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getActionBackground() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.actionBackground;
        int i6 = i2 + 17;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static /* synthetic */ void FlutterError(SomaXpCardAlert somaXpCardAlert, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(somaXpCardAlert);
                Callback.onClick_exit();
            } else {
                IsEnabledMessageCompanion(somaXpCardAlert);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlert(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlert(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlert(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCardAlert somaXpCardAlert, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCardAlert, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
