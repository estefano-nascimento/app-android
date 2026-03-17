package br.com.xpinc.acquisition.base.error.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.base.R;
import br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.components.adapter.AcquisitionComponentAdapter;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.types.AcquisitionErrorEnum;
import br.com.xpinc.acquisition.components.model.types.AcquisitionFeedbackEnum;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\u000e\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u000f\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0012J-\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J%\u0010\u0014\u001a\u00020\r2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J3\u0010\u001a\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u000f\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0014\u0010\u001dR\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010\u001e\u001a\u00020&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/presentation/AcquisitionErrorView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "", "p1", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "(Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "(Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;)V", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "ColorUtils", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "(Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Lbr/com/xpinc/acquisition/base/databinding/AcquisitionErrorLayoutBinding;", "Lbr/com/xpinc/acquisition/base/databinding/AcquisitionErrorLayoutBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionErrorView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionErrorLayoutBinding FlutterError;
    public IAcquisitionAnalytics analytics;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = (~(i8 | i)) | i7;
        int i10 = (~(i7 | (~i) | i2)) | (~(i8 | i7 | i));
        int i11 = (~(i | i2)) | (~(i4 | i2));
        int i12 = i4 + i2 + i6 + ((-1520811122) * i5) + (1880343047 * i3);
        int i13 = i12 * i12;
        int i14 = (((-88056299) * i4) - 1254686720) + (875799021 * i2) + ((-481927660) * i9) + (i10 * 481927660) + (481927660 * i11) + (393871360 * i6) + ((-206831616) * i5) + (408289280 * i3) + ((-683737088) * i13);
        int i15 = ((i4 * (-660833811)) - 1995073173) + (i2 * (-660833531)) + (i9 * (-140)) + (i10 * 140) + (i11 * 140) + (i6 * (-660833671)) + (i5 * 644061726) + (i3 * (-2012083377)) + (i13 * (-1027145728));
        return i14 + ((i15 * i15) * 814809088) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        AcquisitionErrorLayoutBinding acquisitionErrorLayoutBindingIsEnabledMessageCompanion = AcquisitionErrorLayoutBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(acquisitionErrorLayoutBindingIsEnabledMessageCompanion, "");
        this.FlutterError = acquisitionErrorLayoutBindingIsEnabledMessageCompanion;
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        Object obj = null;
        if (iAcquisitionAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 81;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return iAcquisitionAnalytics;
    }

    public final void IsEnabledMessageCompanion(AcquisitionErrorVO p0, Function1<? super AcquisitionActionVO, Unit> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.getType();
            AcquisitionErrorEnum acquisitionErrorEnum = AcquisitionErrorEnum.DEFAULT;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0.getType() == AcquisitionErrorEnum.DEFAULT) {
            ColorUtilsCompanion(p1);
        } else {
            IsEnabledMessage(p0, p1);
            IsEnabledMessageCompanion(p0.getLinkTextButton(), p1);
        }
        if (this.analytics != null) {
            int i3 = IsEnabledMessageCompanion + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.IsEnabledMessage(this, p0.getAnalytics().getScreenView()));
                obj.hashCode();
                throw null;
            }
            getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.IsEnabledMessage(this, p0.getAnalytics().getScreenView()));
            int i4 = FlutterError + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        postInvalidate();
        requestLayout();
    }

    private final void IsEnabledMessageCompanion(final AcquisitionErrorLinkTextVO p0, final Function1<? super AcquisitionActionVO, Unit> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            LinkText linkText = this.FlutterError.Messages_gKt;
            obj.hashCode();
            throw null;
        }
        LinkText linkText2 = this.FlutterError.Messages_gKt;
        if (p0 != null && p0.getLabel().length() > 0) {
            Intrinsics.checkNotNull(linkText2);
            ViewExtentionKt.FlutterError(linkText2);
            linkText2.setText(p0.getLabel());
            linkText2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 71;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Object[] objArr = {p1, p0, view};
                    AcquisitionErrorView.IsEnabledMessageCompanion(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -2107735475, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 2107735475, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
                    int i6 = IsEnabledMessage + 95;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
        }
        int i3 = IsEnabledMessageCompanion + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionErrorLinkTextVO, "");
            function1.invoke(acquisitionErrorLinkTextVO.getAction());
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(acquisitionErrorLinkTextVO, "");
            function1.invoke(acquisitionErrorLinkTextVO.getAction());
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO r22, kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.IsEnabledMessage(br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO, kotlin.jvm.functions.Function1):void");
    }

    private final void ColorUtilsCompanion(Function1<? super AcquisitionActionVO, Unit> p0) {
        int i = 2 % 2;
        String string = getContext().getString(R.string.ColorUtilsCompanion);
        String string2 = getContext().getString(R.string.ColorUtils);
        int i2 = R.drawable.ColorUtils;
        IsEnabledMessage(new SomaFeedbackVO(string, string2, Integer.valueOf(i2), getContext().getString(R.color.ColorUtils)));
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = AcquisitionComponentStylesVO.INSTANCE.getDEFAULT();
        AcquisitionComponentButtonType acquisitionComponentButtonType = AcquisitionComponentButtonType.PRIMARY_BLOCKED;
        AcquisitionActionVO retry_action = AcquisitionActionVO.INSTANCE.getRETRY_ACTION();
        String string3 = getContext().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        ColorUtils(CollectionsKt.listOf(new AcquisitionButtonVO("", acquisitionComponentStylesVO, acquisitionComponentButtonType, retry_action, string3, true, false, AcquisitionAnalyticsVO.INSTANCE.getDEFAULT())), p0);
        int i3 = IsEnabledMessageCompanion + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessage(SomaFeedbackVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorLayoutBinding acquisitionErrorLayoutBinding = this.FlutterError;
        acquisitionErrorLayoutBinding.IsEnabledMessage.setViewObject(p0);
        SomaFeedback somaFeedback = acquisitionErrorLayoutBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaFeedback, "");
        ViewExtentionKt.FlutterError(somaFeedback);
        ConstraintLayout constraintLayout = acquisitionErrorLayoutBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout);
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(List<? extends AcquisitionComponentVO> p0, final Function1<? super AcquisitionActionVO, Unit> p1) {
        int i = 2 % 2;
        this.FlutterError.ToggleMessageCompanion.removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        AcquisitionComponentAdapter acquisitionComponentAdapter = new AcquisitionComponentAdapter(context);
        Iterator<T> it = acquisitionComponentAdapter.IsEnabledMessage(p0).iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessageCompanion + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.ToggleMessageCompanion.addView((View) it.next());
                int i3 = 78 / 0;
            } else {
                this.FlutterError.ToggleMessageCompanion.addView((View) it.next());
            }
        }
        acquisitionComponentAdapter.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtils = AcquisitionErrorView.ColorUtils(p1, (AcquisitionActionVO) obj);
                if (i6 != 0) {
                    int i7 = 48 / 0;
                }
                return unitColorUtils;
            }
        });
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(Function1 function1, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(acquisitionActionVO);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(acquisitionActionVO);
        int i3 = 73 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionErrorView acquisitionErrorView = (AcquisitionErrorView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            acquisitionErrorView.FlutterError.ToggleMessage.setText(str);
            obj.hashCode();
            throw null;
        }
        acquisitionErrorView.FlutterError.ToggleMessage.setText(str);
        int i3 = IsEnabledMessageCompanion + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtils.setText(p0);
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:3:0x0009, B:7:0x0021, B:9:0x002d, B:11:0x005c, B:10:0x0051), top: B:24:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "illustration_lg_error_"
            java.lang.String r1 = ""
            r2 = 2
            int r3 = r2 % r2
            r3 = 0
            r4 = 0
            r5 = r13
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Exception -> L61
            java.lang.String r6 = "-"
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L61
            boolean r5 = kotlin.text.StringsKt.contains$default(r5, r6, r3, r2, r4)     // Catch: java.lang.Exception -> L61
            r6 = 1
            r5 = r5 ^ r6
            if (r5 == r6) goto L51
            int r5 = br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.FlutterError
            int r5 = r5 + 23
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.IsEnabledMessageCompanion = r6
            int r5 = r5 % r2
            r5 = r13
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Exception -> L61
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L61
            boolean r5 = kotlin.text.StringsKt.contains$default(r5, r6, r3, r2, r4)     // Catch: java.lang.Exception -> L61
            if (r5 != 0) goto L51
            android.content.Context r5 = r12.getContext()     // Catch: java.lang.Exception -> L61
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)     // Catch: java.lang.Exception -> L61
            java.lang.String r7 = "-"
            java.lang.String r8 = "_"
            r9 = 0
            r10 = 4
            r11 = 0
            r6 = r13
            java.lang.String r13 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L61
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L61
            r6.<init>(r0)     // Catch: java.lang.Exception -> L61
            r6.append(r13)     // Catch: java.lang.Exception -> L61
            java.lang.String r13 = r6.toString()     // Catch: java.lang.Exception -> L61
            int r13 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r5, r13)     // Catch: java.lang.Exception -> L61
            goto L5c
        L51:
            android.content.Context r0 = r12.getContext()     // Catch: java.lang.Exception -> L61
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Exception -> L61
            int r13 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r0, r13)     // Catch: java.lang.Exception -> L61
        L5c:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Exception -> L61
            goto L62
        L61:
            r13 = r4
        L62:
            if (r13 == 0) goto L88
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding r0 = r12.FlutterError
            android.widget.ImageView r0 = r0.FlutterError
            r0.setImageResource(r13)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r0)
            int r13 = br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.IsEnabledMessageCompanion
            int r13 = r13 + 113
            int r0 = r13 % 128
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.FlutterError = r0
            int r13 = r13 % r2
            if (r13 == 0) goto L87
            r13 = 36
            int r13 = r13 / r3
        L87:
            return
        L88:
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding r13 = r12.FlutterError
            android.widget.ImageView r13 = r13.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r1)
            android.view.View r13 = (android.view.View) r13
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r13)
            int r13 = br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.IsEnabledMessageCompanion
            int r13 = r13 + 107
            int r0 = r13 % 128
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.FlutterError = r0
            int r13 = r13 % r2
            if (r13 != 0) goto La0
            return
        La0:
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView.ColorUtilsCompanion(java.lang.String):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = (AcquisitionErrorLinkTextVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, acquisitionErrorLinkTextVO, view);
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(function1, acquisitionErrorLinkTextVO);
                throw null;
            }
            ColorUtilsCompanion(function1, acquisitionErrorLinkTextVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 123;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        IsEnabledMessageCompanion(iColorUtilsCompanion, -684243914, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 684243915, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this, p0}, iColorUtilsCompanion2);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[AcquisitionFeedbackEnum.values().length];
            try {
                iArr[AcquisitionFeedbackEnum.warning.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.error.ordinal()] = 3;
                int i = IsEnabledMessage + 65;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionFeedbackEnum.info.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 37;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static /* synthetic */ Unit ColorUtils(Function1 function1, AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, acquisitionActionVO);
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, View view) {
        int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
        IsEnabledMessageCompanion(iColorUtilsCompanion, -2107735475, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 2107735475, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{function1, acquisitionErrorLinkTextVO, view}, iColorUtilsCompanion2);
    }
}
