package br.com.xpinc.databinding;

import android.graphics.BitmapFactory;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ViewFlipper;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfoVO;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.appsamurai.storyly.j;
import com.dynatrace.android.agent.Global;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaInputLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0013J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\t\u0010\u001eJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u001f2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\r\u0010 J)\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\r\u0010\"J!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020#2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010$J!\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020#2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0019\u0010$J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020%2\b\u0010\u0007\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b\t\u0010'J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020(2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010)H\u0007¢\u0006\u0004\b\t\u0010*J!\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020+2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0019\u0010,"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters;", "", "<init>", "()V", "Lcom/xpinc/soma/textfield/SomaInputLayout;", "p0", "", "p1", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaInputLayout;Ljava/lang/String;)V", "Landroid/widget/ViewFlipper;", "", "IsEnabledMessageCompanion", "(Landroid/widget/ViewFlipper;Ljava/lang/Integer;)V", "Lbr/com/xpinc/financecomponenents/ScreenState;", "IsEnabledMessage", "(Landroid/widget/ViewFlipper;Lbr/com/xpinc/financecomponenents/ScreenState;)V", "Lcom/xpinc/soma/buttons/SomaButton;", "(Lcom/xpinc/soma/buttons/SomaButton;Ljava/lang/Integer;)V", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "ColorUtils", "(Lcom/xpinc/soma/buttons/SomaButton;Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", "Lcom/google/android/material/textfield/TextInputEditText;", "", "ColorUtilsCompanion", "(Lcom/google/android/material/textfield/TextInputEditText;Ljava/lang/Boolean;)V", "Landroid/widget/AutoCompleteTextView;", "", "p2", "(Landroid/widget/AutoCompleteTextView;Ljava/util/List;Ljava/lang/Boolean;)V", "Landroid/widget/Spinner;", "(Landroid/widget/Spinner;Ljava/util/List;)V", "Landroid/view/View;", "(Landroid/view/View;Z)V", "Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView;", "(Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpInfoSheetView;Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;)V", "Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView;", "Lkotlin/Function0;", "(Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView;Lkotlin/jvm/functions/Function0;)V", "Landroid/widget/ImageView;", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "ButtonState", "MaskTextWatcher"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public static final BindingAdapters INSTANCE = new BindingAdapters();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i5;
        int i11 = ~i;
        int i12 = i9 | (~(i10 | i11 | i6));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i6;
        int i15 = (~(i | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i6 + i5 + i3 + ((-327997910) * i2) + ((-604038433) * i4);
        int i18 = i17 * i17;
        int i19 = ((i6 * 234895570) - 128974848) + (234895570 * i5) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i3) + (36700160 * i2) + ((-297271296) * i4) + (1302134784 * i18);
        int i20 = (i6 * (-238133666)) + 182491156 + (i5 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i3 * (-238134313)) + (i2 * (-1022231738)) + (i4 * 4118089) + (i18 * (-35979264));
        return i19 + ((i20 * i20) * 1404239872) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private BindingAdapters() {
    }

    @BindingAdapter({"errorText"})
    @JvmStatic
    public static final void FlutterError(SomaInputLayout p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setError(p1);
        int i4 = IsEnabledMessage + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"displayedVisibleChild"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(ViewFlipper p0, Integer p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            if (p1.intValue() == -1) {
                p0.setVisibility(4);
                return;
            } else {
                p0.setVisibility(0);
                p0.setDisplayedChild(p1.intValue());
            }
        }
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i;
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(viewFlipper, "");
        Object obj = null;
        if (screenState == null) {
            int i3 = ColorUtils + 23;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[screenState.ordinal()];
        }
        if (i == 1 || i == 2 || i == 3) {
            viewFlipper.setDisplayedChild(screenState.ordinal());
            viewFlipper.setVisibility(0);
            return null;
        }
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        viewFlipper.setVisibility(4);
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$ButtonState;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ButtonState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ButtonState INSTANCE = new ButtonState();

        private ButtonState() {
        }

        static {
            int i = ColorUtilsCompanion + 65;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @androidx.databinding.BindingAdapter({"buttonState"})
    @kotlin.Deprecated(message = "Use setButtonState passing a FinanceButtonState instead")
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(com.xpinc.soma.buttons.SomaButton r6, java.lang.Integer r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            if (r7 == 0) goto L9e
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1 = 0
            r2 = 0
            r3 = 1
            if (r7 == 0) goto L7f
            if (r7 == r3) goto L4d
            if (r7 != r0) goto L9e
            int r7 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r7 = r7 + 55
            int r4 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r4
            int r7 = r7 % r0
            if (r7 != 0) goto L2c
            boolean r7 = r6 instanceof com.xpinc.soma.buttons.SomaLoadingButton
            r5 = 47
            int r5 = r5 / r1
            if (r7 == 0) goto L3b
            goto L31
        L2c:
            boolean r7 = r6 instanceof com.xpinc.soma.buttons.SomaLoadingButton
            if (r7 == r3) goto L31
            goto L3b
        L31:
            r2 = r6
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            int r4 = r4 + 113
            int r7 = r4 % 128
            br.com.xpinc.databinding.BindingAdapters.ColorUtils = r7
            int r4 = r4 % r0
        L3b:
            if (r2 == 0) goto L49
            int r7 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r7 = r7 + 89
            int r4 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r4
            int r7 = r7 % r0
            r2.setLoading(r3)
        L49:
            r6.setClickable(r1)
            return
        L4d:
            boolean r7 = r6 instanceof com.xpinc.soma.buttons.SomaLoadingButton
            if (r7 == 0) goto L6a
            int r7 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r7 = r7 + 105
            int r4 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r4
            int r7 = r7 % r0
            if (r7 == 0) goto L67
            r2 = r6
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            int r4 = r4 + 43
            int r7 = r4 % 128
            br.com.xpinc.databinding.BindingAdapters.ColorUtils = r7
            int r4 = r4 % r0
            goto L6a
        L67:
            com.xpinc.soma.buttons.SomaLoadingButton r6 = (com.xpinc.soma.buttons.SomaLoadingButton) r6
            throw r2
        L6a:
            if (r2 == 0) goto L78
            r2.setLoading(r1)
            int r7 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r1
            int r7 = r7 % r0
        L78:
            r6.setEnabled(r3)
            r6.setClickable(r3)
            return
        L7f:
            boolean r7 = r6 instanceof com.xpinc.soma.buttons.SomaLoadingButton
            if (r7 == r3) goto L84
            goto L92
        L84:
            int r7 = br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage
            int r7 = r7 + 25
            int r3 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters.ColorUtils = r3
            int r7 = r7 % r0
            if (r7 != 0) goto L9b
            r2 = r6
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
        L92:
            if (r2 == 0) goto L97
            r2.setLoading(r1)
        L97:
            r6.setEnabled(r1)
            goto L9e
        L9b:
            com.xpinc.soma.buttons.SomaLoadingButton r6 = (com.xpinc.soma.buttons.SomaLoadingButton) r6
            throw r2
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage(com.xpinc.soma.buttons.SomaButton, java.lang.Integer):void");
    }

    @BindingAdapter({"buttonState"})
    @JvmStatic
    public static final void ColorUtils(SomaButton p0, FinanceButtonState p1) {
        SomaLoadingButton somaLoadingButton;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setEnabled(p1.IsEnabledMessageCompanion());
            if (p0 instanceof SomaLoadingButton) {
                somaLoadingButton = (SomaLoadingButton) p0;
            } else {
                int i2 = ColorUtils + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                somaLoadingButton = null;
            }
            if (somaLoadingButton != null) {
                somaLoadingButton.setLoading(p1 instanceof FinanceButtonState.Loading);
            }
            if (!(p1 instanceof FinanceButtonState.Loading)) {
                int i4 = ColorUtils + 3;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                p0.setText(p0.getResources().getString(p1.FlutterError()));
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TextInputEditText textInputEditText = (TextInputEditText) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(textInputEditText, "");
        if (bool == null) {
            return null;
        }
        final String str = "-#";
        final String str2 = "#";
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.databinding.BindingAdapters$setMaskAsAccount$1$1
            private static int ToggleMessageCompanion = 0;
            private static int WakelockPlusApi = 1;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            public boolean ColorUtilsCompanion;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            public String ColorUtils = "";
            public boolean IsEnabledMessage;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i4 = 2 % 2;
                int i5 = ToggleMessageCompanion + 37;
                WakelockPlusApi = i5 % 128;
                Object obj = null;
                if (i5 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                if (this.IsEnabledMessage || p0.length() == 1) {
                    return;
                }
                this.IsEnabledMessage = true;
                String strColorUtilsCompanion = FinanceStringExtKt.ColorUtilsCompanion(p0.toString());
                String str3 = str2;
                ArrayList arrayList = new ArrayList(strColorUtilsCompanion.length());
                int i6 = ToggleMessageCompanion + 73;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                for (int i8 = 0; i8 < strColorUtilsCompanion.length(); i8++) {
                    arrayList.add(str3);
                }
                String strColorUtils = FinanceStringExtKt.ColorUtils(FinanceStringExtKt.ColorUtilsCompanion(p0.toString()), StringsKt.removePrefix(CollectionsKt.joinToString$default(arrayList, "", null, str, 0, null, null, 58, null), (CharSequence) str2));
                if (!StringsKt.endsWith$default(strColorUtils, Global.HYPHEN, false, 2, (Object) null)) {
                    int i9 = ToggleMessageCompanion + 87;
                    WakelockPlusApi = i9 % 128;
                    int i10 = i9 % 2;
                    this.ColorUtils = strColorUtils;
                    p0.clear();
                    p0.insert(0, this.ColorUtils);
                }
                this.IsEnabledMessage = false;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i4 = 2 % 2;
                int i5 = WakelockPlusApi + 3;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i6 != 0) {
                    throw null;
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                boolean z;
                int i4 = 2 % 2;
                int i5 = WakelockPlusApi + 77;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i6 != 0) {
                    throw null;
                }
                if (p2 > p3) {
                    int i7 = ToggleMessageCompanion + 21;
                    WakelockPlusApi = i7 % 128;
                    int i8 = i7 % 2;
                    z = true;
                } else {
                    z = false;
                }
                this.ColorUtilsCompanion = z;
            }
        });
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @BindingAdapter(requireAll = false, value = {"dropdownItems", "clearOnEmpty"})
    @JvmStatic
    public static final void FlutterError(AutoCompleteTextView p0, List<? extends Object> p1, Boolean p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setAdapter(new ArrayAdapter(p0.getContext(), R.layout.IsEnabledMessageCompanion, p1));
            if (Intrinsics.areEqual(p2, Boolean.TRUE) && p1.isEmpty()) {
                p0.clearListSelection();
                p0.getText().clear();
            }
        }
        int i4 = ColorUtils + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"dropdownItems"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(Spinner p0, List<? extends Object> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(p0.getContext(), R.layout.ColorUtils, p1);
            p0.setAdapter((SpinnerAdapter) arrayAdapter);
            arrayAdapter.setDropDownViewResource(R.layout.FlutterError);
        }
        int i3 = IsEnabledMessage + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
    }

    @BindingAdapter(requireAll = false, value = {"visible", "clearOnHide"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(View view, boolean z) {
        TextInputLayout textInputLayout;
        EditText editText;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        int i3 = 0;
        if (z) {
            int i4 = ColorUtils + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                if (view instanceof TextInputLayout) {
                    int i6 = IsEnabledMessage + 87;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        textInputLayout = (TextInputLayout) view;
                        int i7 = 7 / 0;
                    } else {
                        textInputLayout = (TextInputLayout) view;
                    }
                } else {
                    textInputLayout = null;
                }
                if (textInputLayout != null && (editText = textInputLayout.getEditText()) != null) {
                    int i8 = ColorUtils + 113;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                }
            }
            i3 = 8;
        }
        view.setVisibility(i3);
        int i10 = ColorUtils + 17;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"somaXpInfoSheetViewLabel"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(SomaXpInfoSheetView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            p0.setLabel(p1);
            int i3 = IsEnabledMessage + 87;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @BindingAdapter({"somaXpInfoSheetViewValue"})
    @JvmStatic
    public static final void ColorUtilsCompanion(SomaXpInfoSheetView p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i3 = IsEnabledMessage + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            p0.setValue(p1);
        }
    }

    @BindingAdapter({"bind:headerSummaryInfoVO"})
    @JvmStatic
    public static final void FlutterError(HeaderSummaryInfo p0, HeaderSummaryInfoVO p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            int i2 = IsEnabledMessage + 23;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                p0.setBank(p1.getBankName());
                p0.setAgency(p1.getAgency());
                p0.setAccount(p1.getAccount());
                p0.setValueText(p1.getTo());
                p0.setDocument(p1.getDocument());
                throw null;
            }
            p0.setBank(p1.getBankName());
            p0.setAgency(p1.getAgency());
            p0.setAccount(p1.getAccount());
            p0.setValueText(p1.getTo());
            p0.setDocument(p1.getDocument());
        }
        int i3 = IsEnabledMessage + 123;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @androidx.databinding.BindingAdapter({"onRetryClick"})
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(br.com.xpinc.mobile.soma.error.SomaXpErrorView r3, final kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 1
            int r1 = r1 / 0
            if (r4 == 0) goto L28
            goto L1e
        L19:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 == 0) goto L28
        L1e:
            br.com.xpinc.databinding.BindingAdapters$setOnRetryClickListener$1$1 r1 = new br.com.xpinc.databinding.BindingAdapters$setOnRetryClickListener$1$1
            r1.<init>()
            br.com.xpinc.mobile.soma.error.SomaXpErrorView$RetryClickListener r1 = (br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener) r1
            r3.setRetryClickListener(r1)
        L28:
            int r3 = br.com.xpinc.databinding.BindingAdapters.ColorUtils
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L37
            r3 = 53
            int r3 = r3 / 0
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.databinding.BindingAdapters.FlutterError(br.com.xpinc.mobile.soma.error.SomaXpErrorView, kotlin.jvm.functions.Function0):void");
    }

    @BindingAdapter({"imageBase64"})
    @JvmStatic
    public static final void ColorUtilsCompanion(ImageView p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            if (!(!StringsKt.startsWith$default(p1, "data:image/png;base64,", false, 2, (Object) null)) || StringsKt.startsWith$default(p1, "data:image/jpg;base64,", false, 2, (Object) null)) {
                p1 = (String) CollectionsKt.last(StringsKt.split$default((CharSequence) p1, new String[]{","}, false, 0, 6, (Object) null));
                int i4 = IsEnabledMessage + 91;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            byte[] bytes = p1.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            byte[] bArrDecode = Base64.decode(bytes, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            p0.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0012\u001a\u00020\u00158\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\u00158\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$MaskTextWatcher;", "Landroid/text/TextWatcher;", "<init>", "()V", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "ColorUtils", "Z", "ColorUtilsCompanion", "", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MaskTextWatcher implements TextWatcher {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public static boolean ColorUtilsCompanion = false;
        public static boolean IsEnabledMessageCompanion = false;
        private static int Messages_gKt = 0;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion;
        public static final MaskTextWatcher INSTANCE = new MaskTextWatcher();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public static String ColorUtils = "";
        public static String FlutterError = "";

        private MaskTextWatcher() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (ColorUtilsCompanion) {
                return;
            }
            int i2 = WakelockPlusApi;
            int i3 = i2 + 19;
            WakelockPlusApiCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (IsEnabledMessageCompanion) {
                return;
            }
            int i4 = i2 + 105;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.areEqual(ColorUtils, "");
                obj.hashCode();
                throw null;
            }
            if (!(!Intrinsics.areEqual(ColorUtils, ""))) {
                return;
            }
            ColorUtilsCompanion = true;
            FlutterError = FinanceStringExtKt.ColorUtils(FinanceStringExtKt.ColorUtilsCompanion(p0.toString()), ColorUtils);
            p0.clear();
            p0.insert(0, FlutterError);
            ColorUtilsCompanion = false;
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = WakelockPlusApi + 53;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void beforeTextChanged(java.lang.CharSequence r4, int r5, int r6, int r7) {
            /*
                r3 = this;
                r5 = 2
                int r0 = r5 % r5
                int r0 = br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.WakelockPlusApiCompanion
                int r0 = r0 + 21
                int r1 = r0 % 128
                br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.WakelockPlusApi = r1
                int r0 = r0 % r5
                r1 = 0
                java.lang.String r2 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                if (r0 != 0) goto L1a
                r4 = 42
                int r4 = r4 / r1
                if (r6 <= r7) goto L1e
                goto L1c
            L1a:
                if (r6 <= r7) goto L1e
            L1c:
                r1 = 1
                goto L27
            L1e:
                int r4 = br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.WakelockPlusApi
                int r4 = r4 + 51
                int r6 = r4 % 128
                br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.WakelockPlusApiCompanion = r6
                int r4 = r4 % r5
            L27:
                br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.IsEnabledMessageCompanion = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.databinding.BindingAdapters.MaskTextWatcher.beforeTextChanged(java.lang.CharSequence, int, int, int):void");
        }

        static {
            int i = ToggleMessageCompanion + 117;
            Messages_gKt = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @BindingAdapter({"maskAsAccount"})
    @JvmStatic
    public static final void ColorUtilsCompanion(TextInputEditText p0, Boolean p1) {
        ColorUtilsCompanion(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{p0, p1}, j.ColorUtils(), 1872768550, -1872768549);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[ScreenState.values().length];
            try {
                iArr[ScreenState.ColorUtilsCompanion.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 101;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenState.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenState.IsEnabledMessageCompanion.ordinal()] = 3;
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @BindingAdapter({"displayedVisibleChild"})
    @JvmStatic
    public static final void IsEnabledMessage(ViewFlipper p0, ScreenState p1) {
        ColorUtilsCompanion(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{p0, p1}, j.ColorUtils(), 1834606209, -1834606209);
    }

    static {
        int i = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
