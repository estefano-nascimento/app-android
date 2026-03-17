package br.com.xpinc.mobile.soma.toggles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.toggle.R;
import br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView;
import com.qualtrics.digital.u;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001EB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0083D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR4\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R:\u0010)\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0'8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u00101\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u00108\u001a\u0002072\u0006\u00100\u001a\u0002078\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D"}, d2 = {"Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsListView;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsListView$TermConditionsVO;", "FlutterError", "(Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsListView$TermConditionsVO;)V", "", "Lkotlin/Lazy;", "()F", "ColorUtilsCompanion", "I", "checkboxTermConditionsDividerHeight", "getCheckboxTermConditionsDividerHeight", "()I", "setCheckboxTermConditionsDividerHeight", "(I)V", "checkboxTermConditionsSkeletonCount", "getCheckboxTermConditionsSkeletonCount", "setCheckboxTermConditionsSkeletonCount", "Lkotlin/Function2;", "onLinkTextClickListener", "Lkotlin/jvm/functions/Function2;", "getOnLinkTextClickListener", "()Lkotlin/jvm/functions/Function2;", "setOnLinkTextClickListener", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function3;", "", "onCheckboxChangeListener", "Lkotlin/jvm/functions/Function3;", "getOnCheckboxChangeListener", "()Lkotlin/jvm/functions/Function3;", "setOnCheckboxChangeListener", "(Lkotlin/jvm/functions/Function3;)V", "", "value", "termsConditionsVOs", "Ljava/util/List;", "getTermsConditionsVOs", "()Ljava/util/List;", "setTermsConditionsVOs", "(Ljava/util/List;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "TermConditionsVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCheckboxTermConditionsListView extends LinearLayout implements StateComponent {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private int checkboxTermConditionsDividerHeight;
    private int checkboxTermConditionsSkeletonCount;
    private StateComponent.State currentState;
    private View currentView;
    private Function3<? super SomaXpCheckboxTermConditionsListView, ? super Boolean, ? super TermConditionsVO, Unit> onCheckboxChangeListener;
    private Function2<? super SomaXpCheckboxTermConditionsListView, ? super TermConditionsVO, Unit> onLinkTextClickListener;
    private List<TermConditionsVO> termsConditionsVOs;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i3 | i6));
        int i11 = ~(i2 | i6);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i6);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i3 + i6 + i4 + (1349231875 * i) + (1735201104 * i5);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i3) + 1558183936 + (237349861 * i6) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i4) + ((-1337982976) * i) + (469762048 * i5) + (1272971264 * i16);
        int i18 = ((i3 * 236314795) - 374860141) + (i6 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i4 * 236313959) + (i * (-66979019)) + (i5 * (-1872492752)) + (i16 * (-417333248));
        return i17 + ((i18 * i18) * 639631360) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCheckboxTermConditionsListView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCheckboxTermConditionsListView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 47;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpCheckboxTermConditionsListView.ColorUtils(context));
                int i6 = IsEnabledMessageCompanion + 1;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return fValueOf;
                }
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = 2;
        this.checkboxTermConditionsDividerHeight = (int) FlutterError();
        this.checkboxTermConditionsSkeletonCount = 2;
        this.onLinkTextClickListener = new Function2() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 83;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unit = (Unit) SomaXpCheckboxTermConditionsListView.FlutterError(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -692205391, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 692205392, new Object[]{(SomaXpCheckboxTermConditionsListView) obj, (SomaXpCheckboxTermConditionsListView.TermConditionsVO) obj2});
                int i6 = FlutterError + 29;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return unit;
            }
        };
        this.onCheckboxChangeListener = new Function3() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unit = (Unit) SomaXpCheckboxTermConditionsListView.FlutterError(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2049872155, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -2049872155, new Object[]{(SomaXpCheckboxTermConditionsListView) obj, (SomaXpCheckboxTermConditionsListView.TermConditionsVO) obj3});
                int i6 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return unit;
            }
        };
        this.termsConditionsVOs = CollectionsKt.emptyList();
        this.currentState = StateComponent.State.Normal.INSTANCE;
        this.currentView = this;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatRegistrationCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.checkboxTermConditionsDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItem1, FlutterError());
        this.checkboxTermConditionsSkeletonCount = typedArrayObtainStyledAttributes.getInteger(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 2);
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
        ColorUtils();
    }

    private final float FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.ColorUtilsCompanion.getValue()).floatValue();
        }
        ((Number) this.ColorUtilsCompanion.getValue()).floatValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final float FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            ContextExtensionKt.ColorUtils(context, R.attr.ColorUtilsCompanion);
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        float fColorUtils = ContextExtensionKt.ColorUtils(context, R.attr.ColorUtilsCompanion);
        int i3 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 26 / 0;
        }
        return fColorUtils;
    }

    private static final Unit ToggleMessage(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
        Intrinsics.checkNotNullParameter(termConditionsVO, "");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtilsCompanion(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
            Intrinsics.checkNotNullParameter(termConditionsVO, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
        Intrinsics.checkNotNullParameter(termConditionsVO, "");
        int i3 = 38 / 0;
        return Unit.INSTANCE;
    }

    public final void setTermsConditionsVOs(List<TermConditionsVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.termsConditionsVOs = list;
        List<TermConditionsVO> list2 = list;
        if (list2 != null) {
            int i5 = i2 + 27;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                list2.isEmpty();
                throw null;
            }
            if (!list2.isEmpty()) {
                setCurrentState(StateComponent.State.Normal.INSTANCE);
            }
        }
        int i6 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtils();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private void ColorUtils() {
        Iterator it;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(getCurrentState(), StateComponent.State.Skeleton.INSTANCE)) {
            if (!Intrinsics.areEqual(r1, StateComponent.State.Normal.INSTANCE)) {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            }
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                removeAllViews();
                List<TermConditionsVO> list = this.termsConditionsVOs;
                if (list != null) {
                    int i3 = ColorUtilsCompanion + 51;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        it = list.iterator();
                        int i4 = 24 / 0;
                    } else {
                        it = list.iterator();
                    }
                    while (it.hasNext()) {
                        FlutterError((TermConditionsVO) it.next());
                    }
                    return;
                }
                return;
            }
            removeAllViews();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        removeAllViews();
        int i7 = this.checkboxTermConditionsSkeletonCount;
        for (int i8 = 0; i8 < i7; i8++) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = new SomaXpCheckboxTermConditionsView(context, null, 0, 0, 14, null);
            somaXpCheckboxTermConditionsView.setCurrentState(StateComponent.State.Skeleton.INSTANCE);
            addView(somaXpCheckboxTermConditionsView);
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setOrientation(1);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setIntrinsicHeight(this.checkboxTermConditionsDividerHeight);
        shapeDrawable.setAlpha(0);
        setDividerDrawable(shapeDrawable);
        setShowDividers(2);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(TermConditionsVO termConditionsVO, SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(termConditionsVO, "");
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
            termConditionsVO.setChecked(z);
            somaXpCheckboxTermConditionsListView.onCheckboxChangeListener.invoke(somaXpCheckboxTermConditionsListView, Boolean.valueOf(z), termConditionsVO);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(termConditionsVO, "");
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
        termConditionsVO.setChecked(z);
        somaXpCheckboxTermConditionsListView.onCheckboxChangeListener.invoke(somaXpCheckboxTermConditionsListView, Boolean.valueOf(z), termConditionsVO);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit FlutterError(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
            Intrinsics.checkNotNullParameter(termConditionsVO, "");
            somaXpCheckboxTermConditionsListView.onLinkTextClickListener.invoke(somaXpCheckboxTermConditionsListView, termConditionsVO);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCheckboxTermConditionsListView, "");
        Intrinsics.checkNotNullParameter(termConditionsVO, "");
        somaXpCheckboxTermConditionsListView.onLinkTextClickListener.invoke(somaXpCheckboxTermConditionsListView, termConditionsVO);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void FlutterError(final TermConditionsVO p0) {
        int i = 2 % 2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView = new SomaXpCheckboxTermConditionsView(context, null, 0, 0, 14, null);
        somaXpCheckboxTermConditionsView.setCheckboxTermConditionsLabel(p0.getLabel());
        somaXpCheckboxTermConditionsView.setCheckboxTermConditionsLinkText(p0.getLinkText());
        somaXpCheckboxTermConditionsView.setCheckboxTermConditionsIsChecked(p0.isChecked());
        somaXpCheckboxTermConditionsView.setLayoutParams(layoutParams);
        somaXpCheckboxTermConditionsView.setOnCheckboxChangeListener(new Function1() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCheckboxTermConditionsListView.TermConditionsVO termConditionsVO = p0;
                if (i4 != 0) {
                    return SomaXpCheckboxTermConditionsListView.ColorUtilsCompanion(termConditionsVO, this, ((Boolean) obj).booleanValue());
                }
                Unit unitColorUtilsCompanion = SomaXpCheckboxTermConditionsListView.ColorUtilsCompanion(termConditionsVO, this, ((Boolean) obj).booleanValue());
                int i5 = 46 / 0;
                return unitColorUtilsCompanion;
            }
        });
        somaXpCheckboxTermConditionsView.setOnLinkTextClickListener(new Function0() { // from class: br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsListView$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpCheckboxTermConditionsListView.IsEnabledMessageCompanion(this.ColorUtils, p0);
                int i5 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        somaXpCheckboxTermConditionsView.setTag(p0);
        addView(somaXpCheckboxTermConditionsView);
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011\"\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsListView$TermConditionsVO;", "", "", "id", "label", "linkText", "forwardUri", "", "isChecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/mobile/soma/toggles/SomaXpCheckboxTermConditionsListView$TermConditionsVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getLabel", "getLinkText", "getForwardUri", "Z", "setChecked", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TermConditionsVO {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String forwardUri;
        private final String id;
        private boolean isChecked;
        private final String label;
        private final String linkText;

        public TermConditionsVO(String str, String str2, String str3, String str4, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            this.id = str;
            this.label = str2;
            this.linkText = str3;
            this.forwardUri = str4;
            this.isChecked = z;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ TermConditionsVO(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 16) != 0) {
                int i2 = ColorUtilsCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                z = false;
            }
            this(str, str2, str3, str4, z);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            String str2 = this.label;
            String str3 = this.linkText;
            String str4 = this.forwardUri;
            boolean z = this.isChecked;
            StringBuilder sb = new StringBuilder("TermConditionsVO(id=");
            sb.append(str);
            sb.append(", label=");
            sb.append(str2);
            sb.append(", linkText=");
            sb.append(str3);
            sb.append(", forwardUri=");
            sb.append(str4);
            sb.append(", isChecked=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final void setChecked(boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.isChecked = z;
            int i5 = i2 + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean isChecked() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 105;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isChecked;
            int i5 = i2 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.linkText.hashCode()) * 31) + this.forwardUri.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isChecked);
            int i4 = ColorUtilsCompanion + 35;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 34 / 0;
            }
            return iHashCode;
        }

        public final String getLinkText() {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.linkText;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 29;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 7;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 32 / 0;
            }
            return str;
        }

        public final String getForwardUri() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.forwardUri;
            int i5 = i2 + 89;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermConditionsVO)) {
                return false;
            }
            TermConditionsVO termConditionsVO = (TermConditionsVO) other;
            if (!Intrinsics.areEqual(this.id, termConditionsVO.id)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.label, termConditionsVO.label)) {
                int i4 = ColorUtilsCompanion + 91;
                FlutterError = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.linkText, termConditionsVO.linkText)) {
                int i5 = ColorUtilsCompanion + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.forwardUri, termConditionsVO.forwardUri)) {
                return this.isChecked == termConditionsVO.isChecked;
            }
            int i7 = ColorUtilsCompanion + 67;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final TermConditionsVO copy(String id, String label, String linkText, String forwardUri, boolean isChecked) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(linkText, "");
            Intrinsics.checkNotNullParameter(forwardUri, "");
            TermConditionsVO termConditionsVO = new TermConditionsVO(id, label, linkText, forwardUri, isChecked);
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return termConditionsVO;
        }

        public final boolean component5() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.isChecked;
            if (i3 == 0) {
                int i4 = 42 / 0;
            }
            return z;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.forwardUri;
            int i4 = i3 + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.linkText;
            int i5 = i2 + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 41;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 59;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.id;
            int i4 = i2 + 73;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 22 / 0;
            }
            return str;
        }

        public static /* synthetic */ TermConditionsVO copy$default(TermConditionsVO termConditionsVO, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 119;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                if (i3 % 2 != 0) {
                    str = termConditionsVO.id;
                    int i5 = 30 / 0;
                } else {
                    str = termConditionsVO.id;
                }
                int i6 = i4 + 61;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            String str5 = str;
            if ((i & 2) != 0) {
                str2 = termConditionsVO.label;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = termConditionsVO.linkText;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = termConditionsVO.forwardUri;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                z = termConditionsVO.isChecked;
            }
            TermConditionsVO termConditionsVOCopy = termConditionsVO.copy(str5, str6, str7, str8, z);
            int i8 = ColorUtilsCompanion + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return termConditionsVOCopy;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView = (SomaXpCheckboxTermConditionsListView) objArr[0];
        TermConditionsVO termConditionsVO = (TermConditionsVO) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(somaXpCheckboxTermConditionsListView, termConditionsVO);
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView = (SomaXpCheckboxTermConditionsListView) objArr[0];
        TermConditionsVO termConditionsVO = (TermConditionsVO) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpCheckboxTermConditionsListView, termConditionsVO);
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public final void setOnLinkTextClickListener(Function2<? super SomaXpCheckboxTermConditionsListView, ? super TermConditionsVO, Unit> function2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function2, "");
        this.onLinkTextClickListener = function2;
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnCheckboxChangeListener(Function3<? super SomaXpCheckboxTermConditionsListView, ? super Boolean, ? super TermConditionsVO, Unit> function3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function3, "");
        this.onCheckboxChangeListener = function3;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCheckboxTermConditionsSkeletonCount(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object obj = null;
        this.checkboxTermConditionsSkeletonCount = i;
        if (i5 != 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 35;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCheckboxTermConditionsDividerHeight(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        this.checkboxTermConditionsDividerHeight = i;
        int i6 = i4 + 105;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final List<TermConditionsVO> getTermsConditionsVOs() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        List<TermConditionsVO> list = this.termsConditionsVOs;
        int i4 = i3 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final Function2<SomaXpCheckboxTermConditionsListView, TermConditionsVO, Unit> getOnLinkTextClickListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Function2 function2 = this.onLinkTextClickListener;
        int i4 = i2 + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return function2;
        }
        obj.hashCode();
        throw null;
    }

    public final Function3<SomaXpCheckboxTermConditionsListView, Boolean, TermConditionsVO, Unit> getOnCheckboxChangeListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onCheckboxChangeListener;
        }
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.currentState;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return state;
    }

    public final int getCheckboxTermConditionsSkeletonCount() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.checkboxTermConditionsSkeletonCount;
            int i5 = 88 / 0;
        } else {
            i = this.checkboxTermConditionsSkeletonCount;
        }
        int i6 = i3 + 65;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getCheckboxTermConditionsDividerHeight() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.checkboxTermConditionsDividerHeight;
        int i6 = i3 + 91;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCheckboxTermConditionsListView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ float ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(context);
            throw null;
        }
        float fFlutterError = FlutterError(context);
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        return (Unit) FlutterError(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -692205391, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 692205392, new Object[]{somaXpCheckboxTermConditionsListView, termConditionsVO});
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaXpCheckboxTermConditionsListView, termConditionsVO);
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        int i5 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, TermConditionsVO termConditionsVO) {
        return (Unit) FlutterError(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2049872155, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -2049872155, new Object[]{somaXpCheckboxTermConditionsListView, termConditionsVO});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TermConditionsVO termConditionsVO, SomaXpCheckboxTermConditionsListView somaXpCheckboxTermConditionsListView, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(termConditionsVO, somaXpCheckboxTermConditionsListView, z);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(termConditionsVO, somaXpCheckboxTermConditionsListView, z);
        int i3 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }
}
