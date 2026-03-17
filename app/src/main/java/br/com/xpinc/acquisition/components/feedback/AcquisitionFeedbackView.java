package br.com.xpinc.acquisition.components.feedback;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.AcquisitionFeedbackLayoutBinding;
import br.com.xpinc.acquisition.components.feedback.model.AcquisitionFeedbackVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0015\u001a\u00020\f2\u0019\u0010\u0014\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\n¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defaultStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;)V", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "block", "setOnPressView", "(Lkotlin/jvm/functions/Function1;)V", "()V", "FlutterError", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionFeedbackLayoutBinding;", "ColorUtils", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionFeedbackLayoutBinding;", "IsEnabledMessageCompanion", "value", "vo", "Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "getVo", "()Lbr/com/xpinc/acquisition/components/feedback/model/AcquisitionFeedbackVO;", "setVo", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFeedbackView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionFeedbackLayoutBinding IsEnabledMessageCompanion;
    private AcquisitionFeedbackVO vo;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionFeedbackView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        if ((i2 & 4) != 0) {
            int i3 = ColorUtilsCompanion + 7;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = R.style.IsEnabledMessageCompanion;
            int i5 = ColorUtilsCompanion + 83;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionFeedbackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionFeedbackLayoutBinding acquisitionFeedbackLayoutBindingColorUtils = AcquisitionFeedbackLayoutBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionFeedbackLayoutBindingColorUtils, "");
        this.IsEnabledMessageCompanion = acquisitionFeedbackLayoutBindingColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ColorUtils, R.attr.WakelockPlusApi, i);
        Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
        IsEnabledMessage(typedArrayObtainStyledAttributes);
        IsEnabledMessage();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/feedback/AcquisitionFeedbackView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setVo(AcquisitionFeedbackVO acquisitionFeedbackVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.vo = acquisitionFeedbackVO;
            int i3 = 38 / 0;
            if (acquisitionFeedbackVO == null) {
                return;
            }
        } else {
            this.vo = acquisitionFeedbackVO;
            if (acquisitionFeedbackVO == null) {
                return;
            }
        }
        ColorUtilsCompanion(acquisitionFeedbackVO);
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(AcquisitionFeedbackVO p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils.setText(p0.getTitle());
        FlutterError();
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils.setTextColor(p0.getColor(R.styleable.FlutterError, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Typeface typefaceColorUtilsCompanion = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context, R.styleable.IsEnabledMessage, R.font.FlutterError);
        if (typefaceColorUtilsCompanion != null) {
            int i4 = FlutterError + 19;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                this.IsEnabledMessageCompanion.ColorUtils.setTypeface(typefaceColorUtilsCompanion);
                throw null;
            }
            this.IsEnabledMessageCompanion.ColorUtils.setTypeface(typefaceColorUtilsCompanion);
            int i5 = FlutterError + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        this.IsEnabledMessageCompanion.ColorUtils.setTextSize(0, p0.getDimension(R.styleable.WakelockPlusApiCompanion, p0.getResources().getDimension(R.dimen.ColorUtils)));
        this.IsEnabledMessageCompanion.IsEnabledMessage.setColorFilter(p0.getColor(R.styleable.IsEnabledMessageCompanion, ContextCompat.getColor(getContext(), R.color.IsEnabledMessage)));
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setColorFilter(p0.getColor(R.styleable.ColorUtilsCompanion, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        int i7 = ColorUtilsCompanion + 43;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setOnPressView(final Function1<? super AcquisitionFeedbackVO, Unit> block) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(block, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.feedback.AcquisitionFeedbackView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    AcquisitionFeedbackView.ColorUtils(block, this, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                AcquisitionFeedbackView.ColorUtils(block, this, view);
                int i4 = ColorUtils + 15;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 3 / 0;
                }
            }
        });
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, AcquisitionFeedbackView acquisitionFeedbackView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionFeedbackView, "");
            function1.invoke(acquisitionFeedbackView.vo);
            int i3 = 78 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionFeedbackView, "");
            function1.invoke(acquisitionFeedbackView.vo);
        }
        int i4 = ColorUtilsCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(constraintLayoutIsEnabledMessageCompanion, new AcquisitionComponentSpacingVO(R.dimen._CREATION, R.dimen._CREATION, R.dimen._CREATION, R.dimen._CREATION));
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion2 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion2, "");
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(constraintLayoutIsEnabledMessageCompanion2, new AcquisitionComponentSpacingVO(R.dimen._CREATION, R.dimen._CREATION, R.dimen._CREATION, R.dimen._CREATION));
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        invalidate();
        requestLayout();
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionFeedbackVO getVo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFeedbackVO acquisitionFeedbackVO = this.vo;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionFeedbackVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, AcquisitionFeedbackView acquisitionFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(function1, acquisitionFeedbackView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 75;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 44 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, AcquisitionFeedbackView acquisitionFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, acquisitionFeedbackView, view);
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
