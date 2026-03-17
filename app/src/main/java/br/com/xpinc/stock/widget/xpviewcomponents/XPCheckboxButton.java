package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPCheckboxButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "boolean", "", "setButtonChecked", "(Z)V", "ColorUtils", "()Z", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCheckboxButton extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCheckboxButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ToggleMessage, (ViewGroup) this, true).setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPCheckboxButton.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
    }

    private static final void IsEnabledMessageCompanion(XPCheckboxButton xPCheckboxButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCheckboxButton, "");
        View childAt = xPCheckboxButton.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        Intrinsics.checkNotNull(xPCheckboxButton.getChildAt(0), "");
        ((CheckBox) childAt).setChecked(!((CheckBox) r4).isChecked());
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
    }

    public final void setButtonChecked(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        ((CheckBox) childAt).setChecked(z);
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        boolean zIsChecked = ((CheckBox) childAt).isChecked();
        int i4 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return zIsChecked;
    }

    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        View childAt;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            childAt = getChildAt(1);
            Intrinsics.checkNotNull(childAt, "");
        } else {
            childAt = getChildAt(0);
            Intrinsics.checkNotNull(childAt, "");
        }
        ((CheckBox) childAt).setOnCheckedChangeListener(listener);
        int i3 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPCheckboxButton$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPCheckboxButton;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPCheckboxButton;Ljava/lang/Boolean;)V", "Landroidx/databinding/InverseBindingListener;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPCheckboxButton;Landroidx/databinding/InverseBindingListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
        @androidx.databinding.BindingAdapter({"selected"})
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton r3, java.lang.Boolean r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.FlutterError
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                r1 = 57
                int r1 = r1 / 0
                if (r4 == 0) goto L2f
                goto L1f
            L1a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                if (r4 == 0) goto L2f
            L1f:
                boolean r4 = r4.booleanValue()
                r3.setButtonChecked(r4)
                int r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.FlutterError
                int r3 = r3 + 107
                int r4 = r3 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.ColorUtils = r4
                int r3 = r3 % r0
            L2f:
                int r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.ColorUtils
                int r3 = r3 + 5
                int r4 = r3 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.FlutterError = r4
                int r3 = r3 % r0
                if (r3 != 0) goto L3b
                return
            L3b:
                r3 = 0
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton.Companion.ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton, java.lang.Boolean):void");
        }

        @BindingAdapter({"onSelectChangedAttrChanged"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPCheckboxButton p0, final InverseBindingListener p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton$Companion$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        int i4 = 2 % 2;
                        int i5 = FlutterError + 23;
                        ColorUtilsCompanion = i5 % 128;
                        Object obj = null;
                        if (i5 % 2 != 0) {
                            XPCheckboxButton.Companion.FlutterError(p1);
                            throw null;
                        }
                        XPCheckboxButton.Companion.FlutterError(p1);
                        int i6 = ColorUtilsCompanion + 25;
                        FlutterError = i6 % 128;
                        if (i6 % 2 != 0) {
                            return;
                        }
                        obj.hashCode();
                        throw null;
                    }
                });
                return;
            }
            int i4 = FlutterError + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void IsEnabledMessageCompanion(InverseBindingListener inverseBindingListener) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            inverseBindingListener.onChange();
            if (i3 != 0) {
                throw null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void FlutterError(InverseBindingListener inverseBindingListener) {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(inverseBindingListener);
            int i4 = ColorUtils + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    @BindingAdapter({"selected"})
    @JvmStatic
    public static final void setSelected(XPCheckboxButton xPCheckboxButton, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(xPCheckboxButton, bool);
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"onSelectChangedAttrChanged"})
    @JvmStatic
    public static final void setListeners(XPCheckboxButton xPCheckboxButton, InverseBindingListener inverseBindingListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPCheckboxButton, inverseBindingListener);
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(XPCheckboxButton xPCheckboxButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(xPCheckboxButton);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(xPCheckboxButton);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 29;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPCheckboxButton xPCheckboxButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPCheckboxButton, view);
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
    }
}
