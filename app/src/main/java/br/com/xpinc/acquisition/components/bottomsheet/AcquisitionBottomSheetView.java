package br.com.xpinc.acquisition.components.bottomsheet;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.databinding.AcquisitionBottomSheetViewBinding;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R.\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionBottomSheetView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function0;", "", "action", "setupLinkButtonAction", "(Lkotlin/jvm/functions/Function0;)V", "dismiss", "setupViewAction", "p0", "ColorUtils", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;)V", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "", "(Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Z", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionBottomSheetViewBinding;", "Lbr/com/xpinc/acquisition/components/databinding/AcquisitionBottomSheetViewBinding;", "IsEnabledMessageCompanion", "value", "vo", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "getVo", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "setVo", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionBottomSheetView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AcquisitionBottomSheetViewBinding IsEnabledMessageCompanion;
    private AcquisitionBottomSheetVO vo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionBottomSheetView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionBottomSheetViewBinding acquisitionBottomSheetViewBindingColorUtils = AcquisitionBottomSheetViewBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionBottomSheetViewBindingColorUtils, "");
        this.IsEnabledMessageCompanion = acquisitionBottomSheetViewBindingColorUtils;
    }

    public final void setVo(AcquisitionBottomSheetVO acquisitionBottomSheetVO) {
        int i = 2 % 2;
        this.vo = acquisitionBottomSheetVO;
        SomaButton somaButton = this.IsEnabledMessageCompanion.ColorUtils;
        String buttonTitle = null;
        if (acquisitionBottomSheetVO != null) {
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                acquisitionBottomSheetVO.getButtonTitle();
                throw null;
            }
            buttonTitle = acquisitionBottomSheetVO.getButtonTitle();
            int i3 = IsEnabledMessageCompanion + 57;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if (buttonTitle == null) {
            buttonTitle = "";
        }
        somaButton.setText(buttonTitle);
        IsEnabledMessage(acquisitionBottomSheetVO);
    }

    public final void setupViewAction(Function0<Unit> dismiss) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dismiss, "");
        ColorUtils(dismiss);
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(final Function0<Unit> p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionBottomSheetView.FlutterError(p0, view);
                int i5 = ColorUtilsCompanion + 17;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(AcquisitionBottomSheetVO p0) {
        AcquisitionButtonVO linkButton;
        List<AcquisitionTitleDescriptionVO> body;
        int i = 2 % 2;
        Context context = getContext();
        if (context != null) {
            Object obj = null;
            if (p0 != null && (body = p0.getBody()) != null) {
                int i2 = IsEnabledMessageCompanion + 125;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    body.iterator();
                    obj.hashCode();
                    throw null;
                }
                for (AcquisitionTitleDescriptionVO acquisitionTitleDescriptionVO : body) {
                    LinearLayout linearLayout = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
                    AcquisitionTitleDescriptionView acquisitionTitleDescriptionView = new AcquisitionTitleDescriptionView(context, null, 0, 6, null);
                    acquisitionTitleDescriptionView.setViewObject(acquisitionTitleDescriptionVO);
                    linearLayout.addView(acquisitionTitleDescriptionView);
                }
            }
            if (p0 == null || (linkButton = p0.getLinkButton()) == null) {
                return;
            }
            int i3 = IsEnabledMessageCompanion + 35;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessage(linkButton);
                obj.hashCode();
                throw null;
            }
            if (IsEnabledMessage(linkButton)) {
                LinearLayout linearLayout2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                LinkText linkText = new LinkText(context2, null, 0, R.style.ICustomTabsService_Parcel, 6, null);
                linkText.setText(linkButton.getLabel());
                linkText.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                LinkText linkText2 = linkText;
                AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(linkText2, new AcquisitionComponentSpacingVO(R.dimen.ColorUtilsCompanion, R.dimen.ColorUtilsCompanion, R.dimen.ICustomTabsCallback, R.dimen.ICustomTabsCallback));
                linkText.setEnabled(true);
                linkText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetView$$ExternalSyntheticLambda1
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 15;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        AcquisitionBottomSheetView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                        int i7 = ColorUtils + 15;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                    }
                });
                linkText.setEnabled(linkButton.isEnabled());
                linearLayout2.addView(linkText2);
            }
        }
    }

    private static final void ColorUtils(AcquisitionBottomSheetView acquisitionBottomSheetView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionBottomSheetView, "");
        Function0<Unit> function0 = acquisitionBottomSheetView.ColorUtils;
        if (function0 == null) {
            int i4 = ColorUtils + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            function0 = null;
        }
        function0.invoke();
    }

    private static boolean IsEnabledMessage(AcquisitionButtonVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (p0.getLabel().length() > 0 && (!StringsKt.isBlank(p0.getLabel()))) {
            int i4 = ColorUtils + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (p0.getAction().getPath().length() > 0 && !StringsKt.isBlank(p0.getAction().getPath())) {
                return true;
            }
        }
        return false;
    }

    public final void setupLinkButtonAction(Function0<Unit> action) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        this.ColorUtils = action;
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    public final AcquisitionBottomSheetVO getVo() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = this.vo;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return acquisitionBottomSheetVO;
    }

    private static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = ColorUtils + 57;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(AcquisitionBottomSheetView acquisitionBottomSheetView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(acquisitionBottomSheetView);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 19;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0, view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AcquisitionBottomSheetView acquisitionBottomSheetView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(acquisitionBottomSheetView, view);
        int i4 = ColorUtils + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
