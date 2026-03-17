package br.com.xp.components;

import android.app.DatePickerDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.dynatrace.android.callback.Callback;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ1\u0010\u0013\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u0015\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\u000bJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020'¢\u0006\u0004\b\u001d\u0010(R\u0014\u0010&\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010)R\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010\"\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u001a\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010,R\u0018\u0010%\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010-R\u0016\u0010\u0019\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010."}, d2 = {"Lbr/com/xp/components/XPOrderDatePickerView;", "Landroid/widget/LinearLayout;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "ToggleMessage", "()V", "setViewTypeNormal", "Landroid/widget/DatePicker;", "p0", "", "p1", "p2", "p3", "onDateSet", "(Landroid/widget/DatePicker;III)V", "", "formatedDate", "setScheduledDate", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "IsEnabledMessage", "()Ljava/lang/String;", "", "FlutterError", "()Z", "it", "setViewType", "(I)V", "ColorUtils", "date", "setScheduled", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xp/components/DateSelectedListener;", "(Lbr/com/xp/components/DateSelectedListener;)V", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "Messages_gKt", "Landroid/widget/TextView;", "Lbr/com/xp/components/DateSelectedListener;", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPOrderDatePickerView extends LinearLayout implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LinearLayout ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;
    private final LinearLayout FlutterError;
    private final TextView IsEnabledMessage;
    private DateSelectedListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TextView ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | (~(i5 | i6)) | (~(i2 | i6));
        int i10 = ~i2;
        int i11 = (~(i10 | i6)) | i5;
        int i12 = (~(i6 | i5 | i2)) | (~(i8 | i10));
        int i13 = i5 + i2 + i4 + ((-373584967) * i3) + ((-1711780345) * i);
        int i14 = i13 * i13;
        int i15 = (i5 * 1075882953) + 1902575616 + (1075882953 * i2) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i4) + ((-375259136) * i3) + ((-1109524480) * i) + (585564160 * i14);
        int i16 = ((i5 * 235012993) - 778813113) + (i2 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i4 * 235013625) + (i3 * 915899377) + (i * (-1709701169)) + (i14 * 1974403072);
        int i17 = i15 + (i16 * i16 * (-848756736));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPOrderDatePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsService, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        LinearLayout linearLayout = (LinearLayout) getChildAt(0).findViewById(R.id.WakelockPlusApiCompanion);
        this.ColorUtilsCompanion = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) getChildAt(0).findViewById(R.id.ToggleMessageCompanion);
        this.FlutterError = linearLayout2;
        this.ColorUtils = (TextView) getChildAt(0).findViewById(R.id.write);
        this.IsEnabledMessage = (TextView) getChildAt(0).findViewById(R.id.IconCompatParcelizer);
        ToggleMessageCompanion();
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPOrderDatePickerView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    XPOrderDatePickerView.$r8$lambda$O1x08lKPtd9uFglmwbMT9hCPA8k(this.FlutterError, view);
                    throw null;
                }
                XPOrderDatePickerView.$r8$lambda$O1x08lKPtd9uFglmwbMT9hCPA8k(this.FlutterError, view);
                int i3 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPOrderDatePickerView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                XPOrderDatePickerView.$r8$lambda$JposLmu8wtcoD19135DjhPlq3rE(this.IsEnabledMessageCompanion, view);
                int i4 = FlutterError + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPOrderDatePickerView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void IsEnabledMessageCompanion(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
        xPOrderDatePickerView.ToggleMessageCompanion = false;
        Intrinsics.checkNotNull(view);
        KotlinExtensionsKt.ColorUtilsCompanion(view);
        KotlinExtensionsKt.IsEnabledMessage(xPOrderDatePickerView.FlutterError);
        int i4 = ToggleMessage + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }

    private static final void FlutterError(XPOrderDatePickerView xPOrderDatePickerView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
            xPOrderDatePickerView.ToggleMessage();
        } else {
            Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
            xPOrderDatePickerView.ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, calendar.get(5) + 1);
        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), R.style.IsEnabledMessage, this, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
        datePickerDialog.show();
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
            xPOrderDatePickerView.ToggleMessageCompanion = false;
            Intrinsics.checkNotNull(view);
            KotlinExtensionsKt.ColorUtilsCompanion(view);
            linearLayout = xPOrderDatePickerView.FlutterError;
        } else {
            Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
            xPOrderDatePickerView.ToggleMessageCompanion = false;
            Intrinsics.checkNotNull(view);
            KotlinExtensionsKt.ColorUtilsCompanion(view);
            linearLayout = xPOrderDatePickerView.FlutterError;
        }
        KotlinExtensionsKt.IsEnabledMessage(linearLayout);
    }

    public final void setViewTypeNormal() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.setVisibility(0);
        this.FlutterError.setVisibility(0);
        this.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPOrderDatePickerView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPOrderDatePickerView.$r8$lambda$RQ0znscXAF9yMyJl4NiHTSFv6Oc(this.FlutterError, view);
                int i5 = IsEnabledMessage + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPOrderDatePickerView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPOrderDatePickerView.$r8$lambda$q_KDv4IKL94WtMySN5OdtDhlZE4(this.ColorUtils, view);
                int i5 = ColorUtilsCompanion + 23;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(XPOrderDatePickerView xPOrderDatePickerView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPOrderDatePickerView, "");
        xPOrderDatePickerView.ToggleMessage();
        int i4 = ToggleMessage + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        Calendar calendar = Calendar.getInstance();
        calendar.set(p1, p2, p3);
        Intrinsics.checkNotNull(calendar);
        setScheduledDate((String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar}));
        this.ToggleMessageCompanion = true;
        KotlinExtensionsKt.ColorUtilsCompanion(this.FlutterError);
        KotlinExtensionsKt.IsEnabledMessage(this.ColorUtilsCompanion);
        DateSelectedListener dateSelectedListener = this.IsEnabledMessageCompanion;
        if (dateSelectedListener != null) {
            int i2 = WakelockPlusApi + 85;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            dateSelectedListener.ColorUtilsCompanion(KotlinExtensionsKt.ColorUtilsCompanion(calendar));
        }
        int i4 = ToggleMessage + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setScheduledDate(String formatedDate) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(formatedDate, "");
            this.ColorUtils.setText(formatedDate);
        } else {
            Intrinsics.checkNotNullParameter(formatedDate, "");
            this.ColorUtils.setText(formatedDate);
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.IsEnabledMessage;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "");
        textView.setText((String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar}));
        int i4 = WakelockPlusApi + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String IsEnabledMessage() {
        String string;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        if (!(!this.ToggleMessageCompanion)) {
            int i5 = i3 + 57;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                this.ColorUtils.getText().toString();
                obj.hashCode();
                throw null;
            }
            string = this.ColorUtils.getText().toString();
        } else {
            string = this.IsEnabledMessage.getText().toString();
        }
        int i6 = WakelockPlusApi + 111;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return string;
        }
        obj.hashCode();
        throw null;
    }

    public final void setViewType(int it) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 71;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (it == 1) {
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            IsEnabledMessageCompanion(d.g.ColorUtils(), -1523917121, d.g.ColorUtils(), iColorUtils2, new Object[]{this}, 1523917123, iColorUtils);
            return;
        }
        if (it == 2) {
            IsEnabledMessageCompanion();
            return;
        }
        if (it == 3) {
            setViewTypeNormal();
            return;
        }
        int i5 = i2 + 39;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            if (it != 2) {
                return;
            }
        } else if (it != 4) {
            return;
        }
        ColorUtils();
    }

    private final void ColorUtils() {
        LinearLayout linearLayout;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 101;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.ColorUtilsCompanion.setOnClickListener(null);
            this.ColorUtilsCompanion.setVisibility(30);
            linearLayout = this.FlutterError;
            i = 1;
        } else {
            this.ColorUtilsCompanion.setOnClickListener(null);
            this.ColorUtilsCompanion.setVisibility(8);
            linearLayout = this.FlutterError;
            i = 0;
        }
        linearLayout.setVisibility(i);
    }

    public final void setScheduled(String date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        this.ColorUtils.setText(date);
        this.ToggleMessageCompanion = true;
        KotlinExtensionsKt.ColorUtilsCompanion(this.FlutterError);
        KotlinExtensionsKt.IsEnabledMessage(this.ColorUtilsCompanion);
        int i4 = WakelockPlusApi + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setOnClickListener(null);
        this.FlutterError.setOnClickListener(null);
        this.ColorUtilsCompanion.setVisibility(0);
        this.FlutterError.setVisibility(8);
        int i4 = ToggleMessage + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPOrderDatePickerView xPOrderDatePickerView = (XPOrderDatePickerView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        xPOrderDatePickerView.ColorUtilsCompanion.setOnClickListener(null);
        xPOrderDatePickerView.FlutterError.setOnClickListener(null);
        xPOrderDatePickerView.ColorUtilsCompanion.setVisibility(8);
        xPOrderDatePickerView.FlutterError.setVisibility(0);
        int i4 = ToggleMessage + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPOrderDatePickerView xPOrderDatePickerView = (XPOrderDatePickerView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(xPOrderDatePickerView);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 43;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPOrderDatePickerView xPOrderDatePickerView = (XPOrderDatePickerView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(xPOrderDatePickerView, view);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(xPOrderDatePickerView, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 89;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void FlutterError(DateSelectedListener p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        int i4 = WakelockPlusApi + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        boolean z = this.ToggleMessageCompanion;
        int i5 = i3 + 91;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        IsEnabledMessageCompanion(d.g.ColorUtils(), -1523917121, d.g.ColorUtils(), iColorUtils2, new Object[]{this}, 1523917123, iColorUtils);
    }

    private static /* synthetic */ void ColorUtils(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        IsEnabledMessageCompanion(d.g.ColorUtils(), 291113813, d.g.ColorUtils(), iColorUtils2, new Object[]{xPOrderDatePickerView, view}, -291113812, iColorUtils);
    }

    private static /* synthetic */ void FlutterError(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(xPOrderDatePickerView);
                return;
            }
            FlutterError(xPOrderDatePickerView);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                Messages_gKt(xPOrderDatePickerView, view);
                Callback.onClick_exit();
                int i4 = 88 / 0;
            } else {
                Messages_gKt(xPOrderDatePickerView, view);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApi + 31;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        IsEnabledMessageCompanion(d.g.ColorUtils(), -1831788116, d.g.ColorUtils(), iColorUtils2, new Object[]{xPOrderDatePickerView, view}, 1831788116, iColorUtils);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$q_KDv4IKL94WtMySN5OdtDhlZE4(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            IsEnabledMessageCompanion(d.g.ColorUtils(), 291113813, d.g.ColorUtils(), iColorUtils2, new Object[]{xPOrderDatePickerView, view}, -291113812, iColorUtils);
            int i3 = 22 / 0;
        } else {
            int iColorUtils3 = d.g.ColorUtils();
            int iColorUtils4 = d.g.ColorUtils();
            IsEnabledMessageCompanion(d.g.ColorUtils(), 291113813, d.g.ColorUtils(), iColorUtils4, new Object[]{xPOrderDatePickerView, view}, -291113812, iColorUtils3);
        }
        int i4 = ToggleMessage + 77;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$RQ0znscXAF9yMyJl4NiHTSFv6Oc(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPOrderDatePickerView, view);
        int i4 = WakelockPlusApi + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$O1x08lKPtd9uFglmwbMT9hCPA8k(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            IsEnabledMessageCompanion(d.g.ColorUtils(), -1831788116, d.g.ColorUtils(), iColorUtils2, new Object[]{xPOrderDatePickerView, view}, 1831788116, iColorUtils);
            throw null;
        }
        int iColorUtils3 = d.g.ColorUtils();
        int iColorUtils4 = d.g.ColorUtils();
        IsEnabledMessageCompanion(d.g.ColorUtils(), -1831788116, d.g.ColorUtils(), iColorUtils4, new Object[]{xPOrderDatePickerView, view}, 1831788116, iColorUtils3);
        int i3 = WakelockPlusApi + 61;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$JposLmu8wtcoD19135DjhPlq3rE(XPOrderDatePickerView xPOrderDatePickerView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPOrderDatePickerView, view);
        int i4 = WakelockPlusApi + 95;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
