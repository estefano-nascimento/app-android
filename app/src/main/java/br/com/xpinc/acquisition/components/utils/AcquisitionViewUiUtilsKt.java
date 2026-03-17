package br.com.xpinc.acquisition.components.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Landroid/view/View;", "p0", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentSpacingVO;", "p1", "", "ColorUtilsCompanion", "(Landroid/view/View;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentSpacingVO;)V", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionViewUiUtilsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void ColorUtilsCompanion(View view, AcquisitionComponentSpacingVO acquisitionComponentSpacingVO) {
        int paddingLeft;
        int paddingRight;
        int paddingTop;
        int paddingBottom;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentSpacingVO, "");
        Context context = view.getContext();
        Integer numValueOf = Integer.valueOf(acquisitionComponentSpacingVO.getLeft());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Intrinsics.checkNotNull(context);
            paddingLeft = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue);
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            paddingLeft = view.getPaddingLeft();
        }
        Integer numValueOf2 = Integer.valueOf(acquisitionComponentSpacingVO.getRight());
        if (numValueOf2.intValue() == -1) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int iIntValue2 = numValueOf2.intValue();
            Intrinsics.checkNotNull(context);
            paddingRight = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue2);
        } else {
            paddingRight = view.getPaddingRight();
        }
        Integer numValueOf3 = Integer.valueOf(acquisitionComponentSpacingVO.getTop());
        if (numValueOf3.intValue() == -1) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            int iIntValue3 = numValueOf3.intValue();
            Intrinsics.checkNotNull(context);
            paddingTop = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue3);
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            paddingTop = view.getPaddingTop();
        }
        Integer numValueOf4 = Integer.valueOf(acquisitionComponentSpacingVO.getBottom());
        Integer num = numValueOf4.intValue() != -1 ? numValueOf4 : null;
        if (num != null) {
            int i6 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int iIntValue4 = num.intValue();
            Intrinsics.checkNotNull(context);
            paddingBottom = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue4);
        } else {
            paddingBottom = view.getPaddingBottom();
        }
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static final void IsEnabledMessageCompanion(View view, AcquisitionComponentSpacingVO acquisitionComponentSpacingVO) {
        int iIsEnabledMessage;
        int iIsEnabledMessage2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIsEnabledMessage3;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentSpacingVO, "");
        Context context = view.getContext();
        Integer numValueOf = Integer.valueOf(acquisitionComponentSpacingVO.getLeft());
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (numValueOf.intValue() == -1) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            numValueOf = null;
        }
        int iIsEnabledMessage4 = 0;
        if (numValueOf != null) {
            int i3 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int iIntValue = numValueOf.intValue();
                Intrinsics.checkNotNull(context);
                ContextExtensionKt.IsEnabledMessage(context, iIntValue);
                throw null;
            }
            int iIntValue2 = numValueOf.intValue();
            Intrinsics.checkNotNull(context);
            iIsEnabledMessage = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue2);
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            iIsEnabledMessage = marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0;
        }
        Integer numValueOf2 = Integer.valueOf(acquisitionComponentSpacingVO.getRight());
        if (numValueOf2.intValue() == -1) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int iIntValue3 = numValueOf2.intValue();
            Intrinsics.checkNotNull(context);
            iIsEnabledMessage2 = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue3);
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            iIsEnabledMessage2 = marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0;
        }
        Integer numValueOf3 = Integer.valueOf(acquisitionComponentSpacingVO.getTop());
        if (numValueOf3.intValue() == -1) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            int iIntValue4 = numValueOf3.intValue();
            Intrinsics.checkNotNull(context);
            iIsEnabledMessage3 = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue4);
        } else {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                int i4 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                marginLayoutParams = null;
            }
            iIsEnabledMessage3 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        }
        Integer numValueOf4 = Integer.valueOf(acquisitionComponentSpacingVO.getBottom());
        if (numValueOf4.intValue() == -1) {
            numValueOf4 = null;
        }
        if (numValueOf4 != null) {
            int iIntValue5 = numValueOf4.intValue();
            Intrinsics.checkNotNull(context);
            iIsEnabledMessage4 = (int) ContextExtensionKt.IsEnabledMessage(context, iIntValue5);
        } else {
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                int i6 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    marginLayoutParams2.hashCode();
                    throw null;
                }
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
            }
            if (marginLayoutParams2 != null) {
                iIsEnabledMessage4 = marginLayoutParams2.bottomMargin;
            }
        }
        ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
        if (layoutParams5 == null || !(layoutParams5 instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams5).setMargins(iIsEnabledMessage, iIsEnabledMessage3, iIsEnabledMessage2, iIsEnabledMessage4);
    }
}
