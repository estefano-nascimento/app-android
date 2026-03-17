package br.com.xpinc.acquisition.components.datepickerinput;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import br.com.xpinc.acquisition.commons.formatter.DateExtKt;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.datepickerinput.model.AcquisitionDatePickerVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentValidationListener;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\tJ&\u0010\u000e\u001a\u00020\u00002\u0017\u0010\u0003\u001a\u0013\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R)\u0010\u0015\u001a\u0015\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepickerinput/AcquisitionDatePickerBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentValidationListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function0;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/acquisition/components/datepickerinput/AcquisitionDatePickerBuilder;", "FlutterError", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/datepickerinput/AcquisitionDatePickerBuilder;", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "Lcom/xpinc/soma/textfield/SomaInputLayout;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;)Lcom/xpinc/soma/textfield/SomaInputLayout;", "", "IsEnabledMessageCompanion", "(Z)V", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Lcom/xpinc/soma/buttons/SomaButton;", "Lcom/xpinc/soma/buttons/SomaButton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDatePickerBuilder implements ComponentValidationListener {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaButton IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super String, Unit> IsEnabledMessageCompanion;
    private Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i4);
        int i9 = ~(i4 | i3);
        int i10 = i7 | (~i4);
        int i11 = i9 | (~(i10 | i));
        int i12 = (~i) | i10;
        int i13 = i4 + i3 + i6 + (1134938392 * i5) + ((-1730424158) * i2);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i4) + 1061748736 + ((-382549644) * i3) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i6) + (1924136960 * i5) + (748945408 * i2) + (912850944 * i14);
        int i16 = (i4 * 1914917686) + 639827133 + (i3 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i6 * 1914918157) + (i5 * (-1451741640)) + (i2 * (-1338016710)) + (i14 * (-1605042176));
        return i15 + ((i16 * i16) * (-230752256)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public AcquisitionDatePickerBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }

    public static final /* synthetic */ Function1 ColorUtilsCompanion(AcquisitionDatePickerBuilder acquisitionDatePickerBuilder) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1<? super String, Unit> function1 = acquisitionDatePickerBuilder.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return function1;
        }
        throw null;
    }

    public final AcquisitionDatePickerBuilder IsEnabledMessage(Function0<Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        int i4 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final AcquisitionDatePickerBuilder FlutterError(Function0<Unit> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = p0;
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = p0;
        }
        return this;
    }

    public final AcquisitionDatePickerBuilder ColorUtilsCompanion(Function1<? super String, Unit> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        int i4 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void FlutterError(br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.WakelockPlusApiCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 36
            int r1 = r1 / 0
            if (r4 == 0) goto L26
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 == 0) goto L26
        L1f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r3.ColorUtils
            if (r3 == 0) goto L26
            r3.invoke()
        L26:
            int r3 = br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.WakelockPlusApiCompanion
            int r3 = r3 + 25
            int r4 = r3 % 128
            br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.Messages_gKt = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L32
            return
        L32:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.FlutterError(br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r3
      0x0023: PHI (r3v2 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r3v1 kotlin.jvm.functions.Function0<kotlin.Unit>), (r3v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.Messages_gKt
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r3.FlutterError
            r1 = 24
            int r1 = r1 / 0
            if (r3 == 0) goto L26
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r3.FlutterError
            if (r3 == 0) goto L26
        L23:
            r3.invoke()
        L26:
            int r3 = br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.WakelockPlusApiCompanion
            int r3 = r3 + 35
            int r1 = r3 % 128
            br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.Messages_gKt = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L32
            return
        L32:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder.IsEnabledMessage(br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder):void");
    }

    public final SomaInputLayout ColorUtils(AcquisitionDatePickerVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaInputLayout somaInputLayout = new SomaInputLayout(this.ColorUtilsCompanion, null, R.attr.ToggleMessageCompanion, R.style.ColorUtils, 2, null);
        somaInputLayout.setTag(p0.getUniqueId());
        somaInputLayout.setHint(p0.getLabel());
        Context context = somaInputLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaInputLayout.setStartIconDrawable(ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon()));
        somaInputLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(somaInputLayout, new AcquisitionComponentSpacingVO(0, 0, -1, -1, 3, null));
        SomaEditText somaEditText = new SomaEditText(new ContextThemeWrapper(somaInputLayout.getContext(), R.style.IEngagementSignalsCallbackStubProxy), null, 0, 0, 14, null);
        String uniqueId = p0.getUniqueId();
        StringBuilder sb = new StringBuilder();
        sb.append(uniqueId);
        sb.append("-date-picker-edit-text");
        somaEditText.setTag(sb.toString());
        somaEditText.setInputType(4);
        somaEditText.setEnabled(true);
        somaEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessageCompanion, Boolean.valueOf(z)};
                AcquisitionDatePickerBuilder.IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1900161279, 1900161280, RxAppBarLayout.ColorUtilsCompanion(), objArr, RxAppBarLayout.ColorUtilsCompanion());
                int i5 = IsEnabledMessage + 87;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        somaEditText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionDatePickerBuilder.IsEnabledMessage(this.IsEnabledMessage, view);
                if (i4 == 0) {
                    int i5 = 43 / 0;
                }
            }
        });
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.acquisition.components.datepickerinput.AcquisitionDatePickerBuilder$build$1$somaEditText$1$3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p02) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                Function1 function1ColorUtilsCompanion = AcquisitionDatePickerBuilder.ColorUtilsCompanion(this.IsEnabledMessage);
                if (function1ColorUtilsCompanion != null) {
                    int i3 = IsEnabledMessageCompanion + 123;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    function1ColorUtilsCompanion.invoke(p02.toString());
                    if (i4 == 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    int i5 = IsEnabledMessageCompanion + 3;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                int i5 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                int i5 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        somaEditText.setText(new SpannableStringBuilder(DateExtKt.ColorUtilsCompanion(p0.getText())));
        somaEditText.setInputType(0);
        somaEditText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        somaInputLayout.addView(somaEditText);
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return somaInputLayout;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentValidationListener
    public final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        SomaButton somaButton = this.IsEnabledMessage;
        if (somaButton != null) {
            int i5 = i3 + 81;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            somaButton.setEnabled(!p0);
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AcquisitionDatePickerBuilder acquisitionDatePickerBuilder = (AcquisitionDatePickerBuilder) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(acquisitionDatePickerBuilder, zBooleanValue);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionDatePickerBuilder acquisitionDatePickerBuilder = (AcquisitionDatePickerBuilder) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(acquisitionDatePickerBuilder);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 51;
            WakelockPlusApiCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(AcquisitionDatePickerBuilder acquisitionDatePickerBuilder, View view) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        IsEnabledMessageCompanion(iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1219654524, 1219654524, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{acquisitionDatePickerBuilder, view}, iColorUtilsCompanion2);
    }

    public static /* synthetic */ void ColorUtilsCompanion(AcquisitionDatePickerBuilder acquisitionDatePickerBuilder, boolean z) {
        Object[] objArr = {acquisitionDatePickerBuilder, Boolean.valueOf(z)};
        IsEnabledMessageCompanion(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1900161279, 1900161280, RxAppBarLayout.ColorUtilsCompanion(), objArr, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(AcquisitionDatePickerBuilder acquisitionDatePickerBuilder, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
            IsEnabledMessageCompanion(iColorUtilsCompanion, RxAppBarLayout.ColorUtilsCompanion(), -1219654524, 1219654524, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{acquisitionDatePickerBuilder, view}, iColorUtilsCompanion2);
            return;
        }
        int iColorUtilsCompanion3 = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = RxAppBarLayout.ColorUtilsCompanion();
        IsEnabledMessageCompanion(iColorUtilsCompanion3, RxAppBarLayout.ColorUtilsCompanion(), -1219654524, 1219654524, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{acquisitionDatePickerBuilder, view}, iColorUtilsCompanion4);
        throw null;
    }
}
