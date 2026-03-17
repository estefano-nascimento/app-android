package br.com.xpinc.mobile.soma.toggles;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.toggle.R;
import br.com.xpinc.mobile.soma.toggle.databinding.ViewSomaXpCheckboxTermsConditionsBinding;
import br.com.xpinc.mobile.soma.toggle.databinding.ViewSomaXpCheckboxTermsConditionsSkeletonBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.typography.LinkText;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001DB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR.\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0)8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u00102R*\u00105\u001a\u0002042\u0006\u0010\u0011\u001a\u0002048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010\u000f\u001a\u00020;8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010<R\"\u0010>\u001a\u00020=8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C"}, d2 = {"Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ToggleMessageCompanion", "()V", "IsEnabledMessage", "", "value", "checkboxTermConditionsLabel", "Ljava/lang/String;", "getCheckboxTermConditionsLabel", "()Ljava/lang/String;", "setCheckboxTermConditionsLabel", "(Ljava/lang/String;)V", "checkboxTermConditionsLinkText", "getCheckboxTermConditionsLinkText", "setCheckboxTermConditionsLinkText", "", "checkboxTermConditionsIsChecked", "Z", "getCheckboxTermConditionsIsChecked", "()Z", "setCheckboxTermConditionsIsChecked", "(Z)V", "Lkotlin/Function0;", "onLinkTextClickListener", "Lkotlin/jvm/functions/Function0;", "getOnLinkTextClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnLinkTextClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "onCheckboxChangeListener", "Lkotlin/jvm/functions/Function1;", "getOnCheckboxChangeListener", "()Lkotlin/jvm/functions/Function1;", "setOnCheckboxChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsView$ViewHolder;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsView$ViewHolder;", "FlutterError", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "Lbr/com/xpinc/mobile/soma/toggle/databinding/ViewSomaXpCheckboxTermsConditionsBinding;", "Lbr/com/xpinc/mobile/soma/toggle/databinding/ViewSomaXpCheckboxTermsConditionsBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCheckboxTermConditionsView extends ConstraintLayout implements StateComponent {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private ViewSomaXpCheckboxTermsConditionsBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewHolder FlutterError;
    private boolean checkboxTermConditionsIsChecked;
    private String checkboxTermConditionsLabel;
    private String checkboxTermConditionsLinkText;
    private StateComponent.State currentState;
    private View currentView;
    private Function1<? super Boolean, Unit> onCheckboxChangeListener;
    private Function0<Unit> onLinkTextClickListener;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~((~i) | i8 | i2);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i2);
        int i13 = (~(i | i7)) | (~(i7 | i6)) | i10;
        int i14 = i2 + i6 + i3 + (1787548100 * i4) + (1101416392 * i5);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i2) - 623378432) + (561581232 * i6) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i3) + ((-778043392) * i4) + ((-46137344) * i5) + (324403200 * i15);
        int i17 = (i2 * (-930662234)) + 656878810 + (i6 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i3 * (-930661477)) + (i4 * 2052861356) + (i5 * 749768216) + (i15 * (-2028863488));
        int i18 = i16 + (i17 * i17 * (-1850081280));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCheckboxTermConditionsView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i7 = FlutterError + 75;
            ColorUtils = i7 % 128;
            i2 = i7 % 2 != 0 ? 1 : 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCheckboxTermConditionsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.onLinkTextClickListener = new Function0() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtils = SomaXpCheckboxTermConditionsView.ColorUtils();
                int i6 = FlutterError + 23;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        this.onCheckboxChangeListener = new Function1() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 47;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return SomaXpCheckboxTermConditionsView.IsEnabledMessageCompanion();
                }
                SomaXpCheckboxTermConditionsView.IsEnabledMessageCompanion();
                throw null;
            }
        };
        this.currentState = StateComponent.State.Normal.INSTANCE;
        SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = this;
        ViewSomaXpCheckboxTermsConditionsBinding viewSomaXpCheckboxTermsConditionsBindingColorUtils = ViewSomaXpCheckboxTermsConditionsBinding.ColorUtils(LayoutInflater.from(context), somaXpCheckboxTermConditionsView);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCheckboxTermsConditionsBindingColorUtils, "");
        this.IsEnabledMessage = viewSomaXpCheckboxTermsConditionsBindingColorUtils;
        ConstraintLayout constraintLayoutIsEnabledMessage = viewSomaXpCheckboxTermsConditionsBindingColorUtils.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        this.currentView = constraintLayoutIsEnabledMessage;
        LayoutInflater.from(context).inflate(R.layout.ColorUtils, (ViewGroup) somaXpCheckboxTermConditionsView, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatResultReceiverWrapper1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.FlutterError = new ViewHolder(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken), typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper), typedArrayObtainStyledAttributes.getBoolean(R.styleable.ParcelableVolumeInfo, false));
        typedArrayObtainStyledAttributes.recycle();
        ToggleMessageCompanion();
    }

    public final void setCheckboxTermConditionsLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.checkboxTermConditionsLabel = str;
        this.IsEnabledMessage.ColorUtils.setText(str);
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCheckboxTermConditionsLinkText(String str) {
        String str2;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (str == null) {
            str2 = "";
        } else {
            int i4 = i2 + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str2 = str;
        }
        this.checkboxTermConditionsLinkText = str2;
        this.IsEnabledMessage.ColorUtilsCompanion.setText(this.checkboxTermConditionsLinkText);
        String str3 = str;
        if (str3 == null || StringsKt.isBlank(str3)) {
            LinkText linkText = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            ExtentionsKt.FlutterError(linkText);
            return;
        }
        int i6 = ColorUtils + 77;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        LinkText linkText2 = this.IsEnabledMessage.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linkText2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linkText2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
    }

    public final void setCheckboxTermConditionsIsChecked(boolean z) {
        int i = 2 % 2;
        this.checkboxTermConditionsIsChecked = z;
        this.IsEnabledMessage.IsEnabledMessage.setOnCheckedChangeListener(null);
        this.IsEnabledMessage.IsEnabledMessage.setChecked(z);
        this.IsEnabledMessage.IsEnabledMessage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCheckboxTermConditionsView.FlutterError(this.ColorUtilsCompanion, z2);
                int i5 = FlutterError + 45;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
            somaXpCheckboxTermConditionsView.onCheckboxChangeListener.invoke(Boolean.valueOf(z));
        } else {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
            somaXpCheckboxTermConditionsView.onCheckboxChangeListener.invoke(Boolean.valueOf(z));
            int i3 = 14 / 0;
        }
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ToggleMessageCompanion();
            int i3 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ToggleMessageCompanion();
        }
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State currentState = getCurrentState();
        if (Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE)) {
            removeAllViews();
            ViewSomaXpCheckboxTermsConditionsSkeletonBinding.IsEnabledMessage(LayoutInflater.from(getContext()), this).IsEnabledMessageCompanion.showShimmer(true);
            setCurrentView(this.IsEnabledMessage.IsEnabledMessage());
            return;
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            int i4 = ColorUtils + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        removeAllViews();
        ViewSomaXpCheckboxTermsConditionsBinding viewSomaXpCheckboxTermsConditionsBindingColorUtils = ViewSomaXpCheckboxTermsConditionsBinding.ColorUtils(LayoutInflater.from(getContext()), this);
        this.IsEnabledMessage = viewSomaXpCheckboxTermsConditionsBindingColorUtils;
        setCurrentView(viewSomaXpCheckboxTermsConditionsBindingColorUtils.IsEnabledMessage());
        IsEnabledMessage();
        int i5 = FlutterError + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void IsEnabledMessageCompanion(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
        somaXpCheckboxTermConditionsView.IsEnabledMessage.IsEnabledMessage.setChecked(!somaXpCheckboxTermConditionsView.IsEnabledMessage.IsEnabledMessage.isChecked());
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
            somaXpCheckboxTermConditionsView.onCheckboxChangeListener.invoke(Boolean.valueOf(z));
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
        somaXpCheckboxTermConditionsView.onCheckboxChangeListener.invoke(Boolean.valueOf(z));
        int i3 = ColorUtils + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtils(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
            somaXpCheckboxTermConditionsView.onLinkTextClickListener.invoke();
        } else {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsView, "");
            somaXpCheckboxTermConditionsView.onLinkTextClickListener.invoke();
            int i3 = 54 / 0;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        ViewHolder viewHolder = this.FlutterError;
        if (viewHolder != null) {
            setCheckboxTermConditionsLabel(viewHolder.FlutterError());
            setCheckboxTermConditionsLinkText(viewHolder.ColorUtils());
            setCheckboxTermConditionsIsChecked(viewHolder.IsEnabledMessage());
        }
        this.IsEnabledMessage.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    SomaXpCheckboxTermConditionsView.IsEnabledMessage(this.FlutterError, view);
                    throw null;
                }
                SomaXpCheckboxTermConditionsView.IsEnabledMessage(this.FlutterError, view);
                int i5 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        this.IsEnabledMessage.IsEnabledMessage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaXpCheckboxTermConditionsView.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), 635568660, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.ColorUtils, Boolean.valueOf(z)}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -635568660);
                int i6 = FlutterError + 33;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        });
        this.IsEnabledMessage.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 55;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                SomaXpCheckboxTermConditionsView.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), -141404917, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, view}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 141404918);
                int i6 = IsEnabledMessage + 91;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 50 / 0;
                }
            }
        });
        int i3 = ColorUtils + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsView$ViewHolder;", "", "", "p0", "p1", "", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "Z", "IsEnabledMessage", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class ViewHolder {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        public ViewHolder(String str, String str2, boolean z) {
            this.ColorUtils = str;
            this.FlutterError = str2;
            this.ColorUtilsCompanion = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            String str2 = this.FlutterError;
            boolean z = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ViewHolder(ColorUtils=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(str2);
            sb.append(", ColorUtilsCompanion=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final boolean IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 5;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            boolean z = this.ColorUtilsCompanion;
            int i4 = i2 + 45;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int iHashCode2 = 0;
            if (str == null) {
                int i5 = i3 + 95;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            String str2 = this.FlutterError;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
                int i7 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
            return (((iHashCode * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtils;
            if (i3 == 0) {
                int i4 = 40 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ViewHolder)) {
                return false;
            }
            ViewHolder viewHolder = (ViewHolder) p0;
            if (!Intrinsics.areEqual(this.ColorUtils, viewHolder.ColorUtils) || !Intrinsics.areEqual(this.FlutterError, viewHolder.FlutterError)) {
                return false;
            }
            if (this.ColorUtilsCompanion == viewHolder.ColorUtilsCompanion) {
                return true;
            }
            int i4 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = (SomaXpCheckboxTermConditionsView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaXpCheckboxTermConditionsView);
            Callback.onClick_exit();
            int i4 = ColorUtils + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = (SomaXpCheckboxTermConditionsView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCheckboxTermConditionsView, view);
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = (SomaXpCheckboxTermConditionsView) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpCheckboxTermConditionsView, zBooleanValue);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void setOnLinkTextClickListener(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onLinkTextClickListener = function0;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnCheckboxChangeListener(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onCheckboxChangeListener = function1;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnLinkTextClickListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onLinkTextClickListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<Boolean, Unit> getOnCheckboxChangeListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.onCheckboxChangeListener;
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        return function1;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return view;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return state;
    }

    public final String getCheckboxTermConditionsLinkText() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.checkboxTermConditionsLinkText;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCheckboxTermConditionsLabel() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.checkboxTermConditionsLabel;
            int i4 = 67 / 0;
        } else {
            str = this.checkboxTermConditionsLabel;
        }
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
        return str;
    }

    public final boolean getCheckboxTermConditionsIsChecked() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.checkboxTermConditionsIsChecked;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private static /* synthetic */ void FlutterError(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(somaXpCheckboxTermConditionsView);
                throw null;
            }
            ColorUtils(somaXpCheckboxTermConditionsView);
            Callback.onClick_exit();
            int i4 = ColorUtils + 93;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), -1706583855, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{somaXpCheckboxTermConditionsView, view}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1706583857);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView, boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaXpCheckboxTermConditionsView, z);
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
