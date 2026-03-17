package br.com.xpinc.acquisition.components.welcomeinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.databinding.AcquisitionWelcomeInfoLayoutBinding;
import br.com.xpinc.acquisition.components.model.types.AcquisitionFeedbackEnum;
import br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;)V", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionWelcomeInfoLayoutBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionWelcomeInfoLayoutBinding;", "value", "viewObject", "Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "getViewObject", "()Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "setViewObject"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionWelcomeInfoView extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final AcquisitionWelcomeInfoLayoutBinding IsEnabledMessageCompanion;
    private AcquisitionWelcomeInfoVO viewObject;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionWelcomeInfoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 39;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionWelcomeInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionWelcomeInfoLayoutBinding acquisitionWelcomeInfoLayoutBindingColorUtils = AcquisitionWelcomeInfoLayoutBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionWelcomeInfoLayoutBindingColorUtils, "");
        this.IsEnabledMessageCompanion = acquisitionWelcomeInfoLayoutBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setViewObject(br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView.ColorUtils
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            r3.viewObject = r4
            r1 = 12
            int r1 = r1 / 0
            if (r4 == 0) goto L1e
            goto L1b
        L17:
            r3.viewObject = r4
            if (r4 == 0) goto L1e
        L1b:
            r3.IsEnabledMessageCompanion(r4)
        L1e:
            int r4 = br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView.IsEnabledMessage
            int r4 = r4 + 89
            int r1 = r4 % 128
            br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView.ColorUtils = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L2a
            return
        L2a:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.welcomeinfo.AcquisitionWelcomeInfoView.setViewObject(br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO):void");
    }

    private final void IsEnabledMessageCompanion(AcquisitionWelcomeInfoVO p0) {
        int i;
        int i2;
        int i3;
        int i4 = 2 % 2;
        AcquisitionWelcomeInfoLayoutBinding acquisitionWelcomeInfoLayoutBinding = this.IsEnabledMessageCompanion;
        AcquisitionFeedbackEnum.Companion companion = AcquisitionFeedbackEnum.INSTANCE;
        AcquisitionFeedbackEnum acquisitionFeedbackEnumColorUtils = AcquisitionFeedbackEnum.Companion.ColorUtils(p0.getType());
        SomaFeedback somaFeedback = acquisitionWelcomeInfoLayoutBinding.ColorUtils;
        String title = p0.getTitle();
        String message = p0.getMessage();
        int i5 = -1;
        if (acquisitionFeedbackEnumColorUtils == null) {
            int i6 = ColorUtils + 115;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[acquisitionFeedbackEnumColorUtils.ordinal()];
        }
        if (i == 1) {
            i2 = R.drawable.ToggleMessage;
        } else if (i == 2) {
            i2 = R.drawable.Messages_gKt;
        } else if (i == 3) {
            i2 = R.drawable.WakelockPlusApiCompanion;
        } else if (i != 4) {
            int i7 = ColorUtils + 65;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                i2 = R.drawable.WakelockPlusApi;
                int i8 = 27 / 0;
            } else {
                i2 = R.drawable.WakelockPlusApi;
            }
        } else {
            i2 = R.drawable.WakelockPlusApi;
        }
        Context context = getContext();
        if (acquisitionFeedbackEnumColorUtils != null) {
            i5 = WhenMappings.$EnumSwitchMapping$0[acquisitionFeedbackEnumColorUtils.ordinal()];
            int i9 = ColorUtils + 9;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 / 5;
            }
        }
        if (i5 != 1) {
            int i11 = ColorUtils + 115;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            if (i5 == 2) {
                i3 = R.color.ColorUtilsCompanion;
            } else if (i5 != 3) {
                i3 = i5 != 4 ? R.color.IsEnabledMessageCompanion : R.color.IsEnabledMessageCompanion;
            } else {
                int i13 = R.color.FlutterError;
                int i14 = IsEnabledMessage + 61;
                ColorUtils = i14 % 128;
                int i15 = i14 % 2;
                i3 = i13;
            }
        } else {
            i3 = R.color.ColorUtils;
        }
        somaFeedback.setViewObject(new SomaFeedbackVO(title, message, Integer.valueOf(i2), context.getString(i3)));
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[AcquisitionFeedbackEnum.values().length];
            try {
                iArr[AcquisitionFeedbackEnum.warning.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.success.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.error.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.info.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AcquisitionWelcomeInfoVO getViewObject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.viewObject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
