package br.com.xpinc.financecomponenents.dateoption;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import androidx.transition.TransitionManager;
import br.com.xpinc.financecomponenents.databinding.DateOptionViewBinding;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010\u001fR$\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u001f"}, d2 = {"Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;", "Landroid/widget/LinearLayout;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/CompoundButton;", "p0", "", "p1", "", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Lkotlin/Function1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckListener", "(Lkotlin/jvm/functions/Function1;)V", "", "ColorUtils", "(I)V", "Lkotlin/Function0;", "setOnDateSelectionClick", "(Lkotlin/jvm/functions/Function0;)V", "ColorUtilsCompanion", "()V", "", "selectedDate", "setupDate", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "operationWindow", "setupOperationWindow", "(Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;)V", "text", "setupScheduleMessage", "FlutterError", "Lkotlin/jvm/functions/Function1;", "showDateOptionWhenToggle", "Z", "getShowDateOptionWhenToggle", "()Z", "setShowDateOptionWhenToggle", "(Z)V", "Lbr/com/xpinc/financecomponenents/databinding/DateOptionViewBinding;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/DateOptionViewBinding;", "getBinding", "()Lbr/com/xpinc/financecomponenents/databinding/DateOptionViewBinding;", "setBinding", "(Lbr/com/xpinc/financecomponenents/databinding/DateOptionViewBinding;)V", "value", "Ljava/lang/String;", "getSelectedDate", "()Ljava/lang/String;", "setSelectedDate", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateOptionView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Function1<? super Boolean, Unit> FlutterError;
    private DateOptionViewBinding binding;
    private String selectedDate;
    private boolean showDateOptionWhenToggle;

    public static final /* synthetic */ void ColorUtilsCompanion(DateOptionView dateOptionView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        dateOptionView.ColorUtils(i2 % 2 == 0 ? 1 : 0);
        int i3 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateOptionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.showDateOptionWhenToggle = true;
        DateOptionViewBinding dateOptionViewBindingIsEnabledMessage = DateOptionViewBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(dateOptionViewBindingIsEnabledMessage, "");
        this.binding = dateOptionViewBindingIsEnabledMessage;
        dateOptionViewBindingIsEnabledMessage.ColorUtilsCompanion.setOnCheckedChangeListener(this);
        this.selectedDate = "__/__/____";
    }

    public final void setSelectedDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.binding.IsEnabledMessage.setText(str);
        this.selectedDate = str;
        requestLayout();
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton p0, boolean p1) {
        Integer num;
        int i = 2 % 2;
        if (p1) {
            boolean z = this.showDateOptionWhenToggle;
            if (z) {
                num = 0;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                num = null;
            }
        } else {
            if (p1) {
                throw new NoWhenBranchMatchedException();
            }
            num = 8;
        }
        if (num != null) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(num.intValue());
        }
        Function1<? super Boolean, Unit> function1 = this.FlutterError;
        if (function1 != null) {
            int i4 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(Boolean.valueOf(p1));
        }
    }

    private final void ColorUtils(int p0) {
        DateOptionView dateOptionView;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.binding.ColorUtils.setVisibility(p0);
        this.binding.IsEnabledMessageCompanion.setVisibility(p0);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            dateOptionView = (ViewGroup) parent;
            int i4 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            dateOptionView = null;
        }
        if (dateOptionView == null) {
            dateOptionView = this;
            int i6 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        TransitionManager.ColorUtils(dateOptionView);
    }

    public final void setOnDateSelectionClick(final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.binding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.dateoption.DateOptionView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DateOptionView.ColorUtils(function0, view);
                int i5 = FlutterError + 65;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i3 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.binding.IsEnabledMessage.setText((CharSequence) null);
        ColorUtils(8);
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setupDate(String selectedDate) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectedDate, "");
        } else {
            Intrinsics.checkNotNullParameter(selectedDate, "");
        }
        setSelectedDate(selectedDate);
        ColorUtils(0);
        int i3 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setupOperationWindow(OperationWindow operationWindow) {
        int i = 2 % 2;
        if (operationWindow != null) {
            int i2 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                if (operationWindow instanceof OperationWindow.Outside) {
                    this.binding.ColorUtilsCompanion.setChecked(true);
                    this.binding.ColorUtilsCompanion.setEnabled(false);
                    setSelectedDate(((OperationWindow.Outside) operationWindow).getClosestDate());
                    return;
                } else {
                    if (!(operationWindow instanceof OperationWindow.Inside)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.binding.ColorUtilsCompanion.setEnabled(true);
                    Editable text = this.binding.IsEnabledMessage.getText();
                    if (text != null) {
                        int i3 = IsEnabledMessage + 63;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        text.clear();
                        int i5 = IsEnabledMessage + 11;
                        ColorUtilsCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            throw null;
                        }
                        return;
                    }
                    return;
                }
            }
            boolean z = operationWindow instanceof OperationWindow.Outside;
            throw null;
        }
    }

    public final void setupScheduleMessage(String text) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (text != null) {
            int i5 = i2 + 111;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                this.binding.ColorUtils.setSuccess(text);
                int i6 = 10 / 0;
            } else {
                this.binding.ColorUtils.setSuccess(text);
            }
        }
        int i7 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u000e\u0010\u0013J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;)V", "FlutterError", "Lbr/com/xpinc/financecomponenents/dateoption/DateOptionListener;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;Lbr/com/xpinc/financecomponenents/dateoption/DateOptionListener;)V", "Lkotlin/Function0;", "(Lbr/com/xpinc/financecomponenents/dateoption/DateOptionView;Lkotlin/jvm/functions/Function0;)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter({"selectedDate"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(DateOptionView p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.ColorUtils(), null, null, new DateOptionView$Companion$setSelectedDate$1$1(p0, p1, null), 3, null);
                int i2 = ColorUtilsCompanion + 85;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtilsCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"operationWindow"})
        @JvmStatic
        public static void IsEnabledMessage(DateOptionView p0, OperationWindow p1) {
            Editable text;
            OperationWindow.Outside outside;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                if (p1 instanceof OperationWindow.Outside) {
                    int i2 = ColorUtilsCompanion + 21;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        p0.getBinding().ColorUtilsCompanion.setChecked(false);
                        p0.getBinding().ColorUtilsCompanion.setEnabled(true);
                        outside = (OperationWindow.Outside) p1;
                    } else {
                        p0.getBinding().ColorUtilsCompanion.setChecked(true);
                        p0.getBinding().ColorUtilsCompanion.setEnabled(false);
                        outside = (OperationWindow.Outside) p1;
                    }
                    p0.setSelectedDate(outside.getClosestDate());
                    return;
                }
                if (!(p1 instanceof OperationWindow.Inside)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i3 = ColorUtilsCompanion + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    p0.getBinding().ColorUtilsCompanion.setEnabled(true);
                    text = p0.getBinding().IsEnabledMessage.getText();
                    if (text == null) {
                        return;
                    }
                } else {
                    p0.getBinding().ColorUtilsCompanion.setEnabled(true);
                    text = p0.getBinding().IsEnabledMessage.getText();
                    if (text == null) {
                        return;
                    }
                }
                text.clear();
            }
        }

        @BindingAdapter({"startSelectedDate"})
        @JvmStatic
        public static void FlutterError(DateOptionView p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i3 = 59 / 0;
                if (p1 == null) {
                    return;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                if (p1 == null) {
                    return;
                }
            }
            p0.setSelectedDate(p1);
            int i4 = FlutterError + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"onDateOptionToggle"})
        @JvmStatic
        public static void ColorUtils(DateOptionView p0, final DateOptionListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnCheckListener(new Function1() { // from class: br.com.xpinc.financecomponenents.dateoption.DateOptionView$Companion$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = ColorUtils + 75;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unitIsEnabledMessage = DateOptionView.Companion.IsEnabledMessage(p1, ((Boolean) obj).booleanValue());
                        int i5 = ColorUtilsCompanion + 115;
                        ColorUtils = i5 % 128;
                        if (i5 % 2 != 0) {
                            return unitIsEnabledMessage;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                int i2 = ColorUtilsCompanion + 27;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = FlutterError + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        private static final Unit IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Unit unit = Unit.INSTANCE;
                obj.hashCode();
                throw null;
            }
            Unit unit2 = Unit.INSTANCE;
            int i3 = ColorUtilsCompanion + 115;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return unit2;
            }
            obj.hashCode();
            throw null;
        }

        @BindingAdapter({"scheduleMessage"})
        @JvmStatic
        public static void ColorUtils(DateOptionView p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = FlutterError + 115;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                p0.getBinding().ColorUtils.setSuccess(p1);
                if (i3 == 0) {
                    throw null;
                }
                int i4 = FlutterError + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        @BindingAdapter({"setOnDateSelectionClick"})
        @JvmStatic
        public static void FlutterError(DateOptionView p0, Function0<Unit> p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnDateSelectionClick(p1);
                int i3 = FlutterError + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        @BindingAdapter({"scheduleForLabel"})
        @JvmStatic
        public static void ColorUtilsCompanion(DateOptionView p0, String p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.getBinding().FlutterError.setText(p1);
            }
            int i3 = FlutterError + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit IsEnabledMessage(DateOptionListener dateOptionListener, boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion();
                throw null;
            }
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = FlutterError + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return unitIsEnabledMessageCompanion;
        }
    }

    public final void setShowDateOptionWhenToggle(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.showDateOptionWhenToggle = z;
        if (i4 != 0) {
            int i5 = 9 / 0;
        }
        int i6 = i2 + 37;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOnCheckListener(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBinding(DateOptionViewBinding dateOptionViewBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateOptionViewBinding, "");
        this.binding = dateOptionViewBinding;
        int i4 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowDateOptionWhenToggle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.showDateOptionWhenToggle;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getSelectedDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.selectedDate;
        int i4 = i3 + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final DateOptionViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        DateOptionViewBinding dateOptionViewBinding = this.binding;
        int i4 = i2 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dateOptionViewBinding;
    }

    @BindingAdapter({"startSelectedDate"})
    @JvmStatic
    public static final void setStartSelectedDate(DateOptionView dateOptionView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(dateOptionView, str);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"selectedDate"})
    @JvmStatic
    public static final void setSelectedDate(DateOptionView dateOptionView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(dateOptionView, str);
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"scheduleMessage"})
    @JvmStatic
    public static final void setScheduleMessage(DateOptionView dateOptionView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(dateOptionView, str);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
    }

    @BindingAdapter({"scheduleForLabel"})
    @JvmStatic
    public static final void setScheduleForLabel(DateOptionView dateOptionView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(dateOptionView, str);
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
    }

    @BindingAdapter({"operationWindow"})
    @JvmStatic
    public static final void setOperationWindow(DateOptionView dateOptionView, OperationWindow operationWindow) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(dateOptionView, operationWindow);
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        int i5 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
    }

    @BindingAdapter({"setOnDateSelectionClick"})
    @JvmStatic
    public static final void setOnDateSelectionClick(DateOptionView dateOptionView, Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(dateOptionView, function0);
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"onDateOptionToggle"})
    @JvmStatic
    public static final void setOnDateOptionToggle(DateOptionView dateOptionView, DateOptionListener dateOptionListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(dateOptionView, dateOptionListener);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(function0);
                return;
            }
            IsEnabledMessage(function0);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static {
        int i = ColorUtils + 13;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function0, view);
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
