package br.com.xp.components;

import android.app.DatePickerDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\t\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b"}, d2 = {"Lbr/com/xp/components/XPPeriodicView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "", "FlutterError", "()Ljava/lang/String;", "ColorUtils", "", "IsEnabledMessage", "()I", "startDate", "setSelectedStartDate", "(Ljava/lang/String;)V", "endDate", "setSelectedEndDate", "Lcom/google/android/material/textfield/TextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Ljava/util/Calendar;", "Ljava/util/Calendar;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPPeriodicView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextInputLayout ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextInputLayout IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Calendar IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Calendar ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~i6;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i6 | i5);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i5)) | (~(i7 | i9)) | (~(i9 | i5));
        int i14 = i5 + i2 + i4 + (669352129 * i3) + (266941808 * i);
        int i15 = i14 * i14;
        int i16 = (720661947 * i5) + 1572077568 + ((-1243901369) * i2) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i4) + ((-1100480512) * i3) + ((-1249902592) * i) + ((-491520000) * i15);
        int i17 = (i5 * 1617402437) + 56426783 + (i2 * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i4 * 1617401855) + (i3 * 1244927807) + (i * (-404665712)) + (i15 * (-45350912));
        return i16 + ((i17 * i17) * 1565261824) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPPeriodicView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsService_Parcel, (ViewGroup) this, true);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.INotificationSideChannelDefault);
        this.IsEnabledMessage = textInputLayout;
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R.id.ITrustedWebActivityCallbackStubProxy);
        this.ColorUtils = textInputLayout2;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "");
        this.IsEnabledMessageCompanion = (Calendar) KotlinExtensionsKt.ColorUtilsCompanion(1746819896, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1746819893, new Object[]{calendar, 30});
        this.ColorUtilsCompanion = Calendar.getInstance();
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPPeriodicView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 73;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    XPPeriodicView.$r8$lambda$fPxF7volZDD5ETzpc5rphuJuvbk(this.IsEnabledMessage, view);
                    int i4 = ColorUtils + 101;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                }
            });
            int i = WakelockPlusApi + 9;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 % 2;
            }
        }
        EditText editText2 = textInputLayout2.getEditText();
        if (editText2 != null) {
            editText2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPPeriodicView$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 15;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    XPPeriodicView.m113$r8$lambda$mZeBs4O_zDuQSpasMc76aWXzSU(this.IsEnabledMessageCompanion, view);
                    int i6 = ColorUtilsCompanion + 111;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 53 / 0;
                    }
                }
            });
        }
        int i3 = WakelockPlusApi + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IsEnabledMessage(XPPeriodicView xPPeriodicView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPPeriodicView, "");
            xPPeriodicView.ColorUtilsCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPPeriodicView, "");
        xPPeriodicView.ColorUtilsCompanion();
        int i3 = WakelockPlusApi + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(XPPeriodicView xPPeriodicView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPPeriodicView, "");
            xPPeriodicView.IsEnabledMessageCompanion();
            int i3 = 49 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPPeriodicView, "");
            xPPeriodicView.IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 19;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPPeriodicView xPPeriodicView = (XPPeriodicView) objArr[0];
        DatePicker datePicker = (DatePicker) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int iIntValue2 = ((Number) objArr[3]).intValue();
        int iIntValue3 = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPPeriodicView, "");
        Intrinsics.checkNotNullParameter(datePicker, "");
        Calendar calendar = Calendar.getInstance();
        calendar.set(iIntValue, iIntValue2, iIntValue3);
        xPPeriodicView.IsEnabledMessageCompanion = calendar;
        TextInputLayout textInputLayout = xPPeriodicView.IsEnabledMessage;
        if (textInputLayout == null) {
            return null;
        }
        int i4 = ColorUtils + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        EditText editText = textInputLayout.getEditText();
        if (i5 == 0) {
            int i6 = 14 / 0;
            if (editText == null) {
                return null;
            }
        } else if (editText == null) {
            return null;
        }
        editText.setText((String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{xPPeriodicView.IsEnabledMessageCompanion}));
        return null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), R.style.IsEnabledMessage, new DatePickerDialog.OnDateSetListener() { // from class: br.com.xp.components.XPPeriodicView$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 13;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                XPPeriodicView.m114$r8$lambda$tiTilDv5FnBZBdfOTuWXzbHiW4(this.IsEnabledMessage, datePicker, i2, i3, i4);
                if (i7 == 0) {
                    throw null;
                }
            }
        }, this.IsEnabledMessageCompanion.get(1), this.IsEnabledMessageCompanion.get(2), this.IsEnabledMessageCompanion.get(5));
        datePickerDialog.getDatePicker().setMaxDate(new Date().getTime());
        datePickerDialog.show();
        int i2 = ColorUtils + 109;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a A[PHI: r11
      0x003a: PHI (r11v3 com.google.android.material.textfield.TextInputLayout) = 
      (r11v2 com.google.android.material.textfield.TextInputLayout)
      (r11v7 com.google.android.material.textfield.TextInputLayout)
     binds: [B:8:0x0038, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xp.components.XPPeriodicView r10, android.widget.DatePicker r11, int r12, int r13, int r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPPeriodicView.WakelockPlusApi
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xp.components.XPPeriodicView.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.util.Calendar r11 = java.util.Calendar.getInstance()
            r11.set(r12, r13, r14)
            r10.ColorUtilsCompanion = r11
            com.google.android.material.textfield.TextInputLayout r11 = r10.ColorUtils
            int r12 = r2 / r2
            if (r11 == 0) goto L9c
            goto L3a
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.util.Calendar r11 = java.util.Calendar.getInstance()
            r11.set(r12, r13, r14)
            r10.ColorUtilsCompanion = r11
            com.google.android.material.textfield.TextInputLayout r11 = r10.ColorUtils
            if (r11 == 0) goto L9c
        L3a:
            android.widget.EditText r11 = r11.getEditText()
            if (r11 == 0) goto L9c
            int r12 = br.com.xp.components.XPPeriodicView.WakelockPlusApi
            int r12 = r12 + 3
            int r13 = r12 % 128
            br.com.xp.components.XPPeriodicView.ColorUtils = r13
            int r12 = r12 % r0
            r13 = 1
            java.util.Calendar r10 = r10.ColorUtilsCompanion
            java.lang.Object[] r9 = new java.lang.Object[r13]
            if (r12 != 0) goto L74
            r9[r2] = r10
            int r4 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r7 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r5 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r6 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            r8 = -446578999(0xffffffffe561bec9, float:-6.662824E22)
            r3 = 446579001(0x1a9e4139, float:6.545264E-23)
            java.lang.Object r10 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r11.setText(r10)
            goto L9c
        L74:
            r9[r2] = r10
            int r4 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r7 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r5 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r6 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            r8 = -446578999(0xffffffffe561bec9, float:-6.662824E22)
            r3 = 446579001(0x1a9e4139, float:6.545264E-23)
            java.lang.Object r10 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r11.setText(r10)
            r10 = 0
            r10.hashCode()
            throw r10
        L9c:
            int r10 = br.com.xp.components.XPPeriodicView.ColorUtils
            int r10 = r10 + 39
            int r11 = r10 % 128
            br.com.xp.components.XPPeriodicView.WakelockPlusApi = r11
            int r10 = r10 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPPeriodicView.IsEnabledMessage(br.com.xp.components.XPPeriodicView, android.widget.DatePicker, int, int, int):void");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), R.style.IsEnabledMessage, new DatePickerDialog.OnDateSetListener() { // from class: br.com.xp.components.XPPeriodicView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 125;
                ColorUtilsCompanion = i6 % 128;
                Object obj = null;
                if (i6 % 2 == 0) {
                    XPPeriodicView.$r8$lambda$gLs01kzMIXuhry9QSJr8etskgz4(this.IsEnabledMessage, datePicker, i2, i3, i4);
                    obj.hashCode();
                    throw null;
                }
                XPPeriodicView.$r8$lambda$gLs01kzMIXuhry9QSJr8etskgz4(this.IsEnabledMessage, datePicker, i2, i3, i4);
                int i7 = ColorUtilsCompanion + 9;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }, this.ColorUtilsCompanion.get(1), this.ColorUtilsCompanion.get(2), this.ColorUtilsCompanion.get(5));
        datePickerDialog.getDatePicker().setMaxDate(new Date().getTime());
        datePickerDialog.show();
        int i2 = ColorUtils + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{this.IsEnabledMessageCompanion});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPPeriodicView xPPeriodicView = (XPPeriodicView) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{xPPeriodicView.ColorUtilsCompanion});
        int i3 = ColorUtils + 89;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int days = (int) TimeUnit.MILLISECONDS.toDays(Math.abs(this.ColorUtilsCompanion.getTimeInMillis() - this.IsEnabledMessageCompanion.getTimeInMillis()));
        int i4 = WakelockPlusApi + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return days;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelectedStartDate(String startDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(startDate, "");
        this.IsEnabledMessageCompanion = KotlinExtensionsKt.FlutterError(startDate);
        TextInputLayout textInputLayout = this.IsEnabledMessage;
        if (textInputLayout != null) {
            int i2 = WakelockPlusApi + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            EditText editText = textInputLayout.getEditText();
            if (editText != null) {
                editText.setText(startDate);
                int i4 = ColorUtils + 97;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    public final void setSelectedEndDate(String endDate) {
        EditText editText;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(endDate, "");
            this.ColorUtilsCompanion = KotlinExtensionsKt.FlutterError(endDate);
            throw null;
        }
        Intrinsics.checkNotNullParameter(endDate, "");
        this.ColorUtilsCompanion = KotlinExtensionsKt.FlutterError(endDate);
        TextInputLayout textInputLayout = this.ColorUtils;
        if (textInputLayout != null && (editText = textInputLayout.getEditText()) != null) {
            editText.setText(endDate);
        }
        int i3 = ColorUtils + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public final String ColorUtils() {
        Object[] objArr = {this};
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        return (String) IsEnabledMessage(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1058649016, com.xpinc.soma.progress.R.ColorUtilsCompanion(), objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1058649015, iColorUtilsCompanion);
    }

    private static final void IsEnabledMessageCompanion(XPPeriodicView xPPeriodicView, DatePicker datePicker, int i, int i2, int i3) {
        Object[] objArr = {xPPeriodicView, datePicker, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)};
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        IsEnabledMessage(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 214032477, com.xpinc.soma.progress.R.ColorUtilsCompanion(), objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -214032477, iColorUtilsCompanion);
    }

    private static /* synthetic */ void ColorUtils(XPPeriodicView xPPeriodicView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(xPPeriodicView);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(XPPeriodicView xPPeriodicView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(xPPeriodicView);
                Callback.onClick_exit();
                throw null;
            }
            IsEnabledMessage(xPPeriodicView);
            Callback.onClick_exit();
            int i4 = ColorUtils + 23;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$tiTil-Dv5FnBZBdfOTuWXzbHiW4, reason: not valid java name */
    public static /* synthetic */ void m114$r8$lambda$tiTilDv5FnBZBdfOTuWXzbHiW4(XPPeriodicView xPPeriodicView, DatePicker datePicker, int i, int i2, int i3) {
        int i4 = 2 % 2;
        int i5 = WakelockPlusApi + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        Object[] objArr = {xPPeriodicView, datePicker, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)};
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        IsEnabledMessage(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 214032477, com.xpinc.soma.progress.R.ColorUtilsCompanion(), objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -214032477, iColorUtilsCompanion);
        int i7 = ColorUtils + 125;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$mZeBs4O_zDuQSpasMc7-6aWXzSU, reason: not valid java name */
    public static /* synthetic */ void m113$r8$lambda$mZeBs4O_zDuQSpasMc76aWXzSU(XPPeriodicView xPPeriodicView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPPeriodicView, view);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = ColorUtils + 15;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$gLs01kzMIXuhry9QSJr8etskgz4(XPPeriodicView xPPeriodicView, DatePicker datePicker, int i, int i2, int i3) {
        int i4 = 2 % 2;
        int i5 = ColorUtils + 91;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessage(xPPeriodicView, datePicker, i, i2, i3);
        if (i6 == 0) {
            throw null;
        }
        int i7 = ColorUtils + 77;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
    }

    public static /* synthetic */ void $r8$lambda$fPxF7volZDD5ETzpc5rphuJuvbk(XPPeriodicView xPPeriodicView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPPeriodicView, view);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        int i5 = WakelockPlusApi + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
    }
}
