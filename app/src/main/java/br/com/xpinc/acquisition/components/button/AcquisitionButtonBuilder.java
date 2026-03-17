package br.com.xpinc.acquisition.components.button;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentValidationListener;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00002\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\r\u001a\u00020\u00002\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\f¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\n\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0016J\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\r\u0010\u0018R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\r\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR+\u0010\u0010\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR+\u0010\u001a\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\f¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/button/AcquisitionButtonBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentValidationListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/button/AcquisitionButtonBuilder;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "Lcom/xpinc/soma/typography/LinkText;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Lcom/xpinc/soma/typography/LinkText;", "Lcom/xpinc/soma/buttons/SomaButton;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Lcom/xpinc/soma/buttons/SomaButton;", "Landroid/view/View;", "(Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Landroid/view/View;", "", "(Z)V", "Landroid/content/Context;", "ColorUtilsCompanion", "Z", "Lkotlin/jvm/functions/Function1;", "Lcom/xpinc/soma/buttons/SomaButton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionButtonBuilder implements ComponentValidationListener {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super AcquisitionAnalyticsVO, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaButton ColorUtils;
    private final Context IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super AcquisitionActionVO, Unit> FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i3);
        int i9 = ~(i2 | i3);
        int i10 = ~i2;
        int i11 = ~i3;
        int i12 = i8 | i9 | (~(i10 | i11 | i4));
        int i13 = i8 | (~(i7 | i2)) | i9;
        int i14 = (~(i3 | i4)) | (~(i10 | i3)) | (~(i7 | i11 | i2));
        int i15 = i4 + i2 + i6 + (1880080305 * i) + (458392769 * i5);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i4) - Integer.MIN_VALUE) + (1582236324 * i2) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i6) + (1711276032 * i) + ((-973078528) * i5) + (68288512 * i16);
        int i18 = ((i4 * 319678698) - 2002258816) + (i2 * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i6 * 319678491) + (i * (-161570901)) + (i5 * (-1160779685)) + (i16 * (-1109000192));
        return i17 + ((i18 * i18) * (-1432485888)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public AcquisitionButtonBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
    }

    private static final void FlutterError(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionButtonBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionButtonVO, "");
        Function1<? super AcquisitionActionVO, Unit> function1 = acquisitionButtonBuilder.FlutterError;
        if (function1 != null) {
            int i4 = WakelockPlusApi + 27;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(acquisitionButtonVO.getAction());
            if (i5 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final LinkText FlutterError(final AcquisitionButtonVO p0) {
        int i = 2 % 2;
        LinkText linkText = new LinkText(this.IsEnabledMessage, null, 0, R.style.ICustomTabsService_Parcel, 6, null);
        linkText.setText(p0.getLabel());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        linkText.setLayoutParams(layoutParams);
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(linkText, new AcquisitionComponentSpacingVO(-1, -1, R.dimen.ICustomTabsCallback, R.dimen.ICustomTabsCallback));
        linkText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.button.AcquisitionButtonBuilder$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionButtonBuilder acquisitionButtonBuilder = this.ColorUtils;
                if (i4 != 0) {
                    AcquisitionButtonBuilder.IsEnabledMessageCompanion(acquisitionButtonBuilder, p0, view);
                } else {
                    AcquisitionButtonBuilder.IsEnabledMessageCompanion(acquisitionButtonBuilder, p0, view);
                    throw null;
                }
            }
        });
        this.IsEnabledMessageCompanion = p0.getWaitValidation();
        linkText.setEnabled(p0.isEnabled());
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
        return linkText;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionButtonBuilder acquisitionButtonBuilder = (AcquisitionButtonBuilder) objArr[0];
        AcquisitionButtonVO acquisitionButtonVO = (AcquisitionButtonVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionButtonBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionButtonVO, "");
        Function1<? super AcquisitionAnalyticsVO, Unit> function1 = acquisitionButtonBuilder.ColorUtilsCompanion;
        if (function1 != null) {
            int i2 = WakelockPlusApiCompanion + 37;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(acquisitionButtonVO.getAnalytics());
            int i4 = WakelockPlusApi + 23;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Function1<? super AcquisitionActionVO, Unit> function12 = acquisitionButtonBuilder.FlutterError;
        if (function12 == null) {
            return null;
        }
        int i6 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        function12.invoke(acquisitionButtonVO.getAction());
        return null;
    }

    private final SomaButton IsEnabledMessage(final AcquisitionButtonVO p0) {
        int i = 2 % 2;
        SomaButton somaButton = new SomaButton(this.IsEnabledMessage, null, p0.getType().getStyleAttr(), 0, 10, null);
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = p0.getWaitValidation();
        somaButton.setText(p0.getLabel());
        somaButton.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.button.AcquisitionButtonBuilder$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionButtonBuilder acquisitionButtonBuilder = this.ColorUtils;
                if (i4 != 0) {
                    AcquisitionButtonBuilder.FlutterError(acquisitionButtonBuilder, p0, view);
                    return;
                }
                AcquisitionButtonBuilder.FlutterError(acquisitionButtonBuilder, p0, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        somaButton.setEnabled(p0.isEnabled());
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(somaButton, new AcquisitionComponentSpacingVO(-1, -1, R.dimen.ICustomTabsCallbackDefault, R.dimen.ICustomTabsCallbackDefault));
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return somaButton;
    }

    public final View ColorUtils(AcquisitionButtonVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getType() != AcquisitionComponentButtonType.LINK_TEXT) {
            return IsEnabledMessage(p0);
        }
        int i4 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return FlutterError(p0);
        }
        FlutterError(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentValidationListener
    public final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        SomaButton somaButton = this.ColorUtils;
        if (somaButton != null) {
            int i2 = WakelockPlusApi + 17;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaButton.setEnabled(!p0);
            int i4 = WakelockPlusApi + 115;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AcquisitionButtonBuilder acquisitionButtonBuilder = (AcquisitionButtonBuilder) objArr[0];
        Function1<? super AcquisitionActionVO, Unit> function1 = (Function1) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        acquisitionButtonBuilder.FlutterError = function1;
        if (i3 != 0) {
            return acquisitionButtonBuilder;
        }
        throw null;
    }

    public final AcquisitionButtonBuilder ColorUtils(Function1<? super AcquisitionActionVO, Unit> p0) {
        return (AcquisitionButtonBuilder) ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1761796386, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1761796387, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{this, p0}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    public final AcquisitionButtonBuilder IsEnabledMessageCompanion(Function1<? super AcquisitionAnalyticsVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    private static /* synthetic */ void ColorUtilsCompanion(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(acquisitionButtonBuilder, acquisitionButtonVO);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 1;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{acquisitionButtonBuilder, acquisitionButtonVO}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
                return;
            }
            ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{acquisitionButtonBuilder, acquisitionButtonVO}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final void ColorUtils(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO) {
        ColorUtils(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -524247454, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), new Object[]{acquisitionButtonBuilder, acquisitionButtonVO}, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ void FlutterError(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(acquisitionButtonBuilder, acquisitionButtonVO, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AcquisitionButtonBuilder acquisitionButtonBuilder, AcquisitionButtonVO acquisitionButtonVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(acquisitionButtonBuilder, acquisitionButtonVO, view);
        int i4 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
