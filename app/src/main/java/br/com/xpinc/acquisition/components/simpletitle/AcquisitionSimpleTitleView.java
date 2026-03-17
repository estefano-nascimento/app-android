package br.com.xpinc.acquisition.components.simpletitle;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.AcquisitionSimpleTitleLayoutBinding;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleStyleVO;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 '2\u00020\u0001:\u0002'(B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0013J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0019\u0010\u001c\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\n¢\u0006\u0002\b\u001b\u0012\u0004\u0012\u00020\f0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0012\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010 R.\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defaultStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "p0", "", "FlutterError", "(Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;)V", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleStyleVO;)V", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Landroid/content/res/TypedArray;", "IsEnabledMessageCompanion", "(Landroid/content/res/TypedArray;)V", "", "iconReference", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "block", "setRightIcon", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionSimpleTitleLayoutBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionSimpleTitleLayoutBinding;", "value", "viewObject", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "getViewObject", "()Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "setViewObject", "Companion", "Listener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSimpleTitleView extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private AcquisitionSimpleTitleLayoutBinding IsEnabledMessage;
    private AcquisitionSimpleTitleVO viewObject;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Listener {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = ~i5;
        int i12 = i11 | i;
        int i13 = ~(i2 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i + i5 + i3 + ((-573665793) * i6) + ((-1595597844) * i4);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i) + 959184896 + (1033409659 * i5) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i3) + (1316749312 * i6) + (833617920 * i4) + (497221632 * i18);
        int i20 = ((i * 2143800573) - 1595758) + (i5 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i3 * 2143800411) + (i6 * 1405922725) + (i4 * (-1943733020)) + (i18 * 1827733504);
        if (i19 + (i20 * i20 * (-911933440)) != 1) {
            return ColorUtils(objArr);
        }
        AcquisitionSimpleTitleView acquisitionSimpleTitleView = (AcquisitionSimpleTitleView) objArr[0];
        int i21 = 2 % 2;
        int i22 = ColorUtilsCompanion + 47;
        FlutterError = i22 % 128;
        int i23 = i22 % 2;
        acquisitionSimpleTitleView.invalidate();
        acquisitionSimpleTitleView.requestLayout();
        int i24 = FlutterError + 125;
        ColorUtilsCompanion = i24 % 128;
        int i25 = i24 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionSimpleTitleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 63;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = R.style.ToggleMessageCompanion;
            int i6 = ColorUtilsCompanion + 69;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionSimpleTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionSimpleTitleLayoutBinding acquisitionSimpleTitleLayoutBindingIsEnabledMessage = AcquisitionSimpleTitleLayoutBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionSimpleTitleLayoutBindingIsEnabledMessage, "");
        this.IsEnabledMessage = acquisitionSimpleTitleLayoutBindingIsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0, R.attr.Messages_gKt, i);
        Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setViewObject(AcquisitionSimpleTitleVO acquisitionSimpleTitleVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.viewObject = acquisitionSimpleTitleVO;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.viewObject = acquisitionSimpleTitleVO;
        if (acquisitionSimpleTitleVO != null) {
            FlutterError(acquisitionSimpleTitleVO);
            int i3 = FlutterError + 95;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void FlutterError(AcquisitionSimpleTitleVO p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion.setText(p0.getTitle());
        ColorUtils(p0.getStyles());
        IsEnabledMessage(new Object[]{this}, 1673344553, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1673344552, RxAppBarLayout.ColorUtilsCompanion());
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
    }

    private final void ColorUtils(AcquisitionSimpleTitleStyleVO p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            obj.hashCode();
            throw null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) {
            case 1:
                IsEnabledMessage(new Object[]{this}, 5967717, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -5967717, RxAppBarLayout.ColorUtilsCompanion());
                break;
            case 2:
            case 3:
                ColorUtils();
                return;
            case 4:
            case 7:
                break;
            case 5:
                FlutterError();
                int i4 = ColorUtilsCompanion + 85;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return;
            case 6:
                ColorUtilsCompanion();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int i6 = FlutterError + 71;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AcquisitionSimpleTitleView acquisitionSimpleTitleView = (AcquisitionSimpleTitleView) objArr[0];
        int i = 2 % 2;
        acquisitionSimpleTitleView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        ConstraintLayout constraintLayoutFlutterError = acquisitionSimpleTitleView.IsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutFlutterError, new AcquisitionComponentSpacingVO(0, 0, R.dimen.WakelockPlusApiCodec, R.dimen.ICustomTabsCallback, 3, null));
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        ConstraintLayout constraintLayoutFlutterError = this.IsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutFlutterError, new AcquisitionComponentSpacingVO(0, 0, R.dimen._CREATION, R.dimen.ICustomTabsCallback, 3, null));
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        ConstraintLayout constraintLayoutFlutterError = this.IsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutFlutterError, new AcquisitionComponentSpacingVO(0, 0, R.dimen._BOUNDARY, R.dimen._CREATION, 3, null));
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        ConstraintLayout constraintLayoutFlutterError = this.IsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutFlutterError, new AcquisitionComponentSpacingVO(0, 0, R.dimen._BOUNDARY, R.dimen._BOUNDARY, 3, null));
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(TypedArray p0) {
        int i = 2 % 2;
        this.IsEnabledMessage.FlutterError().setBackgroundColor(p0.getColor(R.styleable.WakelockPlusApiCodec, ContextCompat.getColor(getContext(), R.color.Messages_gKt)));
        this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(p0.getColor(R.styleable.ICustomTabsCallbackDefault, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        this.IsEnabledMessage.ColorUtilsCompanion.setTextSize(0, p0.getDimension(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1, p0.getResources().getDimension(R.dimen.ColorUtils)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Typeface typefaceColorUtilsCompanion = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context, R.styleable.WakelockPlusApiCompanioncodec2, R.font.FlutterError);
        if (typefaceColorUtilsCompanion != null) {
            int i2 = FlutterError + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessage.ColorUtilsCompanion.setTypeface(typefaceColorUtilsCompanion);
                int i3 = 60 / 0;
            } else {
                this.IsEnabledMessage.ColorUtilsCompanion.setTypeface(typefaceColorUtilsCompanion);
            }
        }
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(Function1 function1, AcquisitionSimpleTitleView acquisitionSimpleTitleView) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionSimpleTitleView, "");
            function1.invoke(acquisitionSimpleTitleView.viewObject);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(acquisitionSimpleTitleView, "");
        function1.invoke(acquisitionSimpleTitleView.viewObject);
        int i3 = FlutterError + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setRightIcon(String iconReference, final Function1<? super AcquisitionSimpleTitleVO, Unit> block) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(iconReference, "");
            Intrinsics.checkNotNullParameter(block, "");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, iconReference)).intValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(iconReference, "");
        Intrinsics.checkNotNullParameter(block, "");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        Integer numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context2, iconReference));
        Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.simpletitle.AcquisitionSimpleTitleView$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 103;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    AcquisitionSimpleTitleView.IsEnabledMessage(block, this, view);
                    int i6 = IsEnabledMessage + 121;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }
            });
            appCompatImageView.setImageResource(iIntValue);
            Intrinsics.checkNotNull(appCompatImageView);
            ViewExtentionKt.FlutterError(appCompatImageView);
            int i3 = ColorUtilsCompanion + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final AcquisitionSimpleTitleVO getViewObject() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionSimpleTitleVO acquisitionSimpleTitleVO = this.viewObject;
        int i4 = i2 + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionSimpleTitleVO;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        IsEnabledMessage(new Object[]{this}, 1673344553, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1673344552, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function1 function1, AcquisitionSimpleTitleView acquisitionSimpleTitleView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function1, acquisitionSimpleTitleView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 97;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessage() {
        IsEnabledMessage(new Object[]{this}, 5967717, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -5967717, RxAppBarLayout.ColorUtilsCompanion());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[AcquisitionSimpleTitleStyleVO.values().length];
            try {
                iArr[AcquisitionSimpleTitleStyleVO.HEADER.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.SUBTITLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.SUBTITLE_TRANSPARENT.ordinal()] = 3;
                int i2 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.LIGHT_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.DESCRIPTION.ordinal()] = 5;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.INFORMATION.ordinal()] = 6;
                int i4 = ColorUtils + 77;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 / 4;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AcquisitionSimpleTitleStyleVO.DEFAULT.ordinal()] = 7;
                int i7 = FlutterError + 71;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, AcquisitionSimpleTitleView acquisitionSimpleTitleView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, acquisitionSimpleTitleView, view);
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
    }
}
