package br.com.xpinc.acquisition.components.bottomsheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO;
import br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R.\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionTitleDescriptionView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defaultStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;)V", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)V", "ColorUtils", "()V", "FlutterError", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionTitleDescriptionLayoutBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionTitleDescriptionLayoutBinding;", "IsEnabledMessageCompanion", "value", "viewObject", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "getViewObject", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "setViewObject", "Listener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleDescriptionView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AcquisitionTitleDescriptionLayoutBinding IsEnabledMessageCompanion;
    private AcquisitionTitleDescriptionVO viewObject;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionTitleDescriptionView$Listener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Listener {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionTitleDescriptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 59;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 95;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                i = R.style.ArtificialStackFrames;
                int i6 = 2 % 2;
            } else {
                int i7 = R.style.ArtificialStackFrames;
                throw null;
            }
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionTitleDescriptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionTitleDescriptionLayoutBinding acquisitionTitleDescriptionLayoutBindingColorUtilsCompanion = AcquisitionTitleDescriptionLayoutBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionTitleDescriptionLayoutBindingColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = acquisitionTitleDescriptionLayoutBindingColorUtilsCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable._CREATION, R.attr.WakelockPlusApiCompanion, i);
        FlutterError();
        Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
        IsEnabledMessage(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setViewObject(AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO) {
        int i = 2 % 2;
        this.viewObject = acquisitionTitleDescriptionVO;
        if (acquisitionTitleDescriptionVO != null) {
            ColorUtilsCompanion(acquisitionTitleDescriptionVO);
            int i2 = ColorUtils + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
    }

    private final void ColorUtilsCompanion(AcquisitionTitleDescriptionVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            String title = p0.getTitle();
            if (title != null && !StringsKt.isBlank(title)) {
                int i3 = ColorUtils + 119;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    this.IsEnabledMessageCompanion.FlutterError.setText(p0.getTitle());
                    SomaTextView somaTextView = this.IsEnabledMessageCompanion.FlutterError;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ViewExtentionKt.FlutterError(somaTextView);
                } else {
                    this.IsEnabledMessageCompanion.FlutterError.setText(p0.getTitle());
                    SomaTextView somaTextView2 = this.IsEnabledMessageCompanion.FlutterError;
                    Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                    ViewExtentionKt.FlutterError(somaTextView2);
                    obj.hashCode();
                    throw null;
                }
            }
            this.IsEnabledMessageCompanion.IsEnabledMessage.setText(p0.getDescription());
            ColorUtils();
            return;
        }
        p0.getTitle();
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(TypedArray p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage().setBackgroundColor(p0.getColor(R.styleable.ICustomTabsCallback, ContextCompat.getColor(getContext(), R.color.Messages_gKt)));
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        if (somaTextView.getVisibility() == 0) {
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(p0.getColor(R.styleable.ICustomTabsCallback_Parcel, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(p0.getColor(R.styleable.CoroutineDebuggingKt, ContextCompat.getColor(getContext(), R.color.ToggleMessage)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Typeface typefaceColorUtilsCompanion = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context, R.styleable.ICustomTabsCallbackStubProxy, R.font.FlutterError);
        if (typefaceColorUtilsCompanion != null) {
            int i4 = ColorUtilsCompanion + 75;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                this.IsEnabledMessageCompanion.FlutterError.setTypeface(typefaceColorUtilsCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.IsEnabledMessageCompanion.FlutterError.setTypeface(typefaceColorUtilsCompanion);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        Typeface typefaceColorUtilsCompanion2 = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context2, R.styleable._BOUNDARY, R.font.FlutterError);
        if (typefaceColorUtilsCompanion2 != null) {
            this.IsEnabledMessageCompanion.IsEnabledMessage.setTypeface(typefaceColorUtilsCompanion2);
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            invalidate();
            requestLayout();
        } else {
            invalidate();
            requestLayout();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final AcquisitionTitleDescriptionVO getViewObject() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.viewObject;
        }
        throw null;
    }
}
