package br.com.xp.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import br.com.xp.components.XPCheckboxButton;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\n"}, d2 = {"Lbr/com/xp/components/XPCheckboxButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setButtonSquareDrawable", "()V", "setButtonCircleDrawable", "", "boolean", "setButtonChecked", "(Z)V", "setButtonEnabled", "ColorUtilsCompanion", "()Z", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCheckboxButton extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCheckboxButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.FlutterError, (ViewGroup) this, true).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPCheckboxButton$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 69;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                XPCheckboxButton.m106$r8$lambda$D6ViGTeiq6SH_37btBnbyE8DL4(this.IsEnabledMessageCompanion, view);
                int i4 = FlutterError + 5;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 1 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessage(XPCheckboxButton xPCheckboxButton) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCheckboxButton, "");
        View childAt = xPCheckboxButton.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        Intrinsics.checkNotNull(xPCheckboxButton.getChildAt(0), "");
        ((CheckBox) childAt).setChecked(!((CheckBox) r4).isChecked());
        int i4 = ColorUtils + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonSquareDrawable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ((CheckBox) childAt).setButtonDrawable(ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.IsEnabledMessage));
    }

    public final void setButtonCircleDrawable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ((CheckBox) childAt).setButtonDrawable(ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils));
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonChecked(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        ((CheckBox) childAt).setChecked(z);
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonEnabled(boolean z) {
        CheckBox checkBox;
        int iColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (!z) {
            int i5 = i3 + 47;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                View childAt = getChildAt(1);
                Intrinsics.checkNotNull(childAt, "");
                checkBox = (CheckBox) childAt;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                iColorUtilsCompanion = com.xpinc.soma.utils.ContextExtensionKt.ColorUtilsCompanion(context, R.color._CREATION);
            } else {
                View childAt2 = getChildAt(0);
                Intrinsics.checkNotNull(childAt2, "");
                checkBox = (CheckBox) childAt2;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                iColorUtilsCompanion = com.xpinc.soma.utils.ContextExtensionKt.ColorUtilsCompanion(context2, R.color._CREATION);
            }
            checkBox.setButtonTintList(ColorStateList.valueOf(iColorUtilsCompanion));
        }
        View childAt3 = getChildAt(0);
        Intrinsics.checkNotNull(childAt3, "");
        ((CheckBox) childAt3).setEnabled(z);
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        View childAt = getChildAt(i2 % 2 == 0 ? 1 : 0);
        Intrinsics.checkNotNull(childAt, "");
        return ((CheckBox) childAt).isChecked();
    }

    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        ((CheckBox) childAt).setOnCheckedChangeListener(listener);
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        ((CheckBox) childAt).setOnCheckedChangeListener(null);
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/components/XPCheckboxButton$Companion;", "", "<init>", "()V", "Lbr/com/xp/components/XPCheckboxButton;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xp/components/XPCheckboxButton;Ljava/lang/Boolean;)V", "Landroidx/databinding/InverseBindingListener;", "ColorUtilsCompanion", "(Lbr/com/xp/components/XPCheckboxButton;Landroidx/databinding/InverseBindingListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter({"selected"})
        @JvmStatic
        public static void FlutterError(XPCheckboxButton p0, Boolean p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            if (p1 != null) {
                int i4 = ColorUtilsCompanion + 75;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    p0.setButtonChecked(p1.booleanValue());
                    obj.hashCode();
                    throw null;
                }
                p0.setButtonChecked(p1.booleanValue());
                int i5 = ColorUtilsCompanion + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            int i7 = FlutterError + 105;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
        }

        @BindingAdapter({"onSelectChangedAttrChanged"})
        @JvmStatic
        public static void ColorUtilsCompanion(XPCheckboxButton p0, final InverseBindingListener p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                return;
            }
            p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xp.components.XPCheckboxButton$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 113;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    XPCheckboxButton.Companion.m107$r8$lambda$MgBjGWw3y2R0XUrW5YhBFq57VA(p1, compoundButton, z);
                    int i7 = IsEnabledMessage + 93;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            int i4 = FlutterError + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        private static final void ColorUtils(InverseBindingListener inverseBindingListener) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            inverseBindingListener.onChange();
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: $r8$lambda$MgBjGWw3y2R0XUr-W5YhBFq57VA, reason: not valid java name */
        public static /* synthetic */ void m107$r8$lambda$MgBjGWw3y2R0XUrW5YhBFq57VA(InverseBindingListener inverseBindingListener, CompoundButton compoundButton, boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(inverseBindingListener);
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @BindingAdapter({"selected"})
    @JvmStatic
    public static final void setSelected(XPCheckboxButton xPCheckboxButton, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPCheckboxButton, bool);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }

    @BindingAdapter({"onSelectChangedAttrChanged"})
    @JvmStatic
    public static final void setListeners(XPCheckboxButton xPCheckboxButton, InverseBindingListener inverseBindingListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPCheckboxButton, inverseBindingListener);
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void ColorUtils(XPCheckboxButton xPCheckboxButton, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(xPCheckboxButton);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(xPCheckboxButton);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$D6ViGTeiq6SH_37btB-nbyE8DL4, reason: not valid java name */
    public static /* synthetic */ void m106$r8$lambda$D6ViGTeiq6SH_37btBnbyE8DL4(XPCheckboxButton xPCheckboxButton, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPCheckboxButton, view);
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
