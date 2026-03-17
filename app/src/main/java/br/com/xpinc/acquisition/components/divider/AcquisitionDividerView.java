package br.com.xpinc.acquisition.components.divider;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO;
import br.com.xpinc.acquisition.components.databinding.AcquisitionDividerLayoutBinding;
import br.com.xpinc.acquisition.components.divider.model.AcquisitionDividerVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R.\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/acquisition/components/divider/AcquisitionDividerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p0", "", "FlutterError", "(I)V", "IsEnabledMessage", "()V", "Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/bounds/AcquisitionBoundsVO;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionDividerLayoutBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionDividerLayoutBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "value", "vo", "Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "getVo", "()Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;", "setVo", "(Lbr/com/xpinc/acquisition/components/divider/model/AcquisitionDividerVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDividerView extends FrameLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AcquisitionDividerLayoutBinding ColorUtilsCompanion;
    private AcquisitionDividerVO vo;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDividerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionDividerLayoutBinding acquisitionDividerLayoutBindingFlutterError = AcquisitionDividerLayoutBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionDividerLayoutBindingFlutterError, "");
        this.ColorUtilsCompanion = acquisitionDividerLayoutBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVo(br.com.xpinc.acquisition.components.divider.model.AcquisitionDividerVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.ColorUtilsCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            r4.vo = r5
            r1 = 31
            int r1 = r1 / 0
            if (r5 == 0) goto L30
            goto L1b
        L17:
            r4.vo = r5
            if (r5 == 0) goto L30
        L1b:
            int r2 = r2 + 99
            int r1 = r2 % 128
            br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.ColorUtilsCompanion = r1
            int r2 = r2 % r0
            int r1 = r5.getBarHeight()
            int r2 = br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.IsEnabledMessage
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            goto L32
        L30:
            int r1 = br.com.xpinc.acquisition.components.R.dimen.IsEnabledMessage
        L32:
            r4.FlutterError(r1)
            if (r5 == 0) goto L3e
            br.com.xpinc.acquisition.components.bounds.AcquisitionBoundsVO r5 = r5.getBounds()
            r4.IsEnabledMessageCompanion(r5)
        L3e:
            r4.IsEnabledMessage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.divider.AcquisitionDividerView.setVo(br.com.xpinc.acquisition.components.divider.model.AcquisitionDividerVO):void");
    }

    private final void FlutterError(int p0) {
        int i = 2 % 2;
        FrameLayout frameLayoutIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        frameLayoutIsEnabledMessageCompanion.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) ContextExtensionKt.IsEnabledMessage(context, p0)));
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        AcquisitionDividerVO acquisitionDividerVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionDividerVO = this.vo;
            int i3 = 71 / 0;
            if (acquisitionDividerVO == null) {
                return;
            }
        } else {
            acquisitionDividerVO = this.vo;
            if (acquisitionDividerVO == null) {
                return;
            }
        }
        String color = acquisitionDividerVO.getColor();
        if (color != null) {
            int i4 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            Integer numValueOf = Integer.valueOf(ContextExtensionKt.ColorUtilsCompanion(context, color));
            if (numValueOf.intValue() == 0) {
                int i6 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                numValueOf = null;
            }
            if (numValueOf != null) {
                int i8 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                this.ColorUtilsCompanion.IsEnabledMessageCompanion().setBackgroundColor(ContextCompat.getColor(getContext(), numValueOf.intValue()));
            }
        }
    }

    private final void IsEnabledMessageCompanion(AcquisitionBoundsVO p0) {
        int i = 2 % 2;
        int top = p0.getTop();
        int bottom = p0.getBottom();
        AcquisitionViewUiUtilsKt.ColorUtilsCompanion(this, new AcquisitionComponentSpacingVO(p0.getEnd(), p0.getStart(), top, bottom));
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final AcquisitionDividerVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionDividerVO acquisitionDividerVO = this.vo;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionDividerVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
