package br.com.xpinc.acquisition.components.iconvalue;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.AcquisitionIconValueViewBinding;
import br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R.\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defaultStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;)V", "", "(Ljava/lang/String;)V", "Landroid/content/res/TypedArray;", "FlutterError", "(Landroid/content/res/TypedArray;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionIconValueViewBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionIconValueViewBinding;", "IsEnabledMessage", "value", "vo", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "getVo", "()Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "setVo", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionIconValueView extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionIconValueViewBinding IsEnabledMessage;
    private AcquisitionIconValueVO vo;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionIconValueView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 3;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 123;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                i = R.style.FlutterError;
                int i6 = 9 / 0;
            } else {
                i = R.style.FlutterError;
            }
            int i7 = IsEnabledMessageCompanion + 107;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 4;
            } else {
                int i9 = 2 % 2;
            }
        }
        this(context, attributeSet, i);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionIconValueView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionIconValueViewBinding acquisitionIconValueViewBindingFlutterError = AcquisitionIconValueViewBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionIconValueViewBindingFlutterError, "");
        this.IsEnabledMessage = acquisitionIconValueViewBindingFlutterError;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Messages_gKt, R.attr.Messages_gKt, i);
        Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
        FlutterError(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setVo(AcquisitionIconValueVO acquisitionIconValueVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.vo = acquisitionIconValueVO;
        if (acquisitionIconValueVO != null) {
            int i5 = i3 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils(acquisitionIconValueVO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView.IsEnabledMessageCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L26
            br.com.xpinc.acquisition.components.databinding.AcquisitionIconValueViewBinding r1 = r3.IsEnabledMessage
            com.xpinc.soma.typography.SomaTextView r1 = r1.ColorUtilsCompanion
            java.lang.String r2 = r4.getLabel()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            java.lang.String r4 = r4.getIcon()
            r1 = 56
            int r1 = r1 / 0
            if (r4 != 0) goto L44
            goto L39
        L26:
            br.com.xpinc.acquisition.components.databinding.AcquisitionIconValueViewBinding r1 = r3.IsEnabledMessage
            com.xpinc.soma.typography.SomaTextView r1 = r1.ColorUtilsCompanion
            java.lang.String r2 = r4.getLabel()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            java.lang.String r4 = r4.getIcon()
            if (r4 != 0) goto L44
        L39:
            int r4 = br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView.ColorUtils
            int r4 = r4 + 99
            int r1 = r4 % 128
            br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            java.lang.String r4 = ""
        L44:
            r3.ColorUtils(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.iconvalue.AcquisitionIconValueView.ColorUtils(br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO):void");
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, p0));
        if (numValueOf.intValue() == 0) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessageCompanion;
            appCompatImageView.setImageResource(iIntValue);
            Intrinsics.checkNotNull(appCompatImageView);
            ViewExtentionKt.FlutterError(appCompatImageView);
            int i3 = ColorUtils + 17;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final void FlutterError(TypedArray p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(p0.getColor(R.styleable.ArtificialStackFrames, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        this.IsEnabledMessage.ColorUtilsCompanion.setTextSize(0, p0.getDimension(R.styleable.ToggleMessageCompanion, p0.getResources().getDimension(R.dimen.ColorUtils)));
        this.IsEnabledMessage.IsEnabledMessageCompanion.setColorFilter(p0.getColor(R.styleable.ToggleMessage, ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanion)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Typeface typefaceColorUtilsCompanion = AcquisitionResourcesUiUtilsKt.ColorUtilsCompanion(p0, context, R.styleable.WakelockPlusApi, R.font.FlutterError);
        if (typefaceColorUtilsCompanion != null) {
            int i4 = IsEnabledMessageCompanion + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessage.ColorUtilsCompanion.setTypeface(typefaceColorUtilsCompanion);
        }
    }

    public final AcquisitionIconValueVO getVo() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionIconValueVO acquisitionIconValueVO = this.vo;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionIconValueVO;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 49;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
