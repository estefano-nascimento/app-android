package br.com.xpinc.finance.financecomponents.components.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u000e\"\b\b\u0000\u0010\u0016*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/group/FinanceConstraintRadioGroupView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "p0", "", "p1", "Landroid/view/ViewGroup$LayoutParams;", "p2", "", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "onFinishInflate", "()V", "Landroid/widget/CompoundButton;", "FlutterError", "(Landroid/widget/CompoundButton;)V", "T", "Lkotlin/Function1;", "ColorUtils", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "Landroid/widget/CompoundButton;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkedChangeListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getCheckedChangeListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceConstraintRadioGroupView extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private CompoundButton ColorUtils;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceConstraintRadioGroupView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 117;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceConstraintRadioGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
    }

    private static final void IsEnabledMessage(FinanceConstraintRadioGroupView financeConstraintRadioGroupView, CompoundButton compoundButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeConstraintRadioGroupView, "");
        Intrinsics.checkNotNull(compoundButton);
        financeConstraintRadioGroupView.FlutterError(compoundButton);
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(final FinanceConstraintRadioGroupView financeConstraintRadioGroupView, CompoundButton compoundButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeConstraintRadioGroupView, "");
        Intrinsics.checkNotNullParameter(compoundButton, "");
        if (compoundButton.isChecked()) {
            int i4 = IsEnabledMessageCompanion + 103;
            int i5 = i4 % 128;
            ColorUtils = i5;
            if (i4 % 2 == 0) {
                financeConstraintRadioGroupView.ColorUtils = compoundButton;
                int i6 = 96 / 0;
            } else {
                financeConstraintRadioGroupView.ColorUtils = compoundButton;
            }
            int i7 = i5 + 55;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        compoundButton.setChecked(false);
        compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                int i9 = 2 % 2;
                int i10 = FlutterError + 107;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    FinanceConstraintRadioGroupView.IsEnabledMessageCompanion(this.IsEnabledMessage, compoundButton2);
                    int i11 = 12 / 0;
                } else {
                    FinanceConstraintRadioGroupView.IsEnabledMessageCompanion(this.IsEnabledMessage, compoundButton2);
                }
                int i12 = FlutterError + 13;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
            }
        });
        return Unit.INSTANCE;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View p0, int p1, ViewGroup.LayoutParams p2) {
        CompoundButton compoundButton;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 instanceof CompoundButton) {
            int i5 = i2 + 117;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            compoundButton = (CompoundButton) p0;
            int i8 = i6 + 27;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            compoundButton = null;
        }
        ColorUtils(compoundButton, new Function1() { // from class: br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
                Unit unitColorUtilsCompanion = FinanceConstraintRadioGroupView.ColorUtilsCompanion(this.IsEnabledMessage, (CompoundButton) obj);
                int i13 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i13 % 128;
                if (i13 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        super.addView(p0, p1, p2);
    }

    @Override // android.view.View
    protected final void onFinishInflate() {
        int i = 2 % 2;
        super.onFinishInflate();
        CompoundButton compoundButton = this.ColorUtils;
        if (compoundButton != null) {
            int i2 = ColorUtils + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            compoundButton.setChecked(true);
        }
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(CompoundButton p0) {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this.ColorUtils, p0)) {
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(p0, p0.isChecked());
            }
            p0.setChecked(true);
            CompoundButton compoundButton = this.ColorUtils;
            if (compoundButton != null) {
                int i4 = ColorUtils + 17;
                IsEnabledMessageCompanion = i4 % 128;
                compoundButton.setChecked(i4 % 2 != 0);
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
            this.ColorUtils = p0;
        }
    }

    private static <T extends View> void ColorUtils(T p0, Function1<? super T, Unit> p1) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
            if (p0 == null) {
                return;
            }
        } else if (p0 == null) {
            return;
        }
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        p1.invoke(p0);
        if (i6 != 0) {
            throw null;
        }
    }

    public final void setCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.checkedChangeListener = onCheckedChangeListener;
        if (i4 == 0) {
            int i5 = 33 / 0;
        }
        int i6 = i3 + 9;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final CompoundButton.OnCheckedChangeListener getCheckedChangeListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return onCheckedChangeListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceConstraintRadioGroupView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FinanceConstraintRadioGroupView financeConstraintRadioGroupView, CompoundButton compoundButton) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(financeConstraintRadioGroupView, compoundButton);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceConstraintRadioGroupView financeConstraintRadioGroupView, CompoundButton compoundButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(financeConstraintRadioGroupView, compoundButton);
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return unitFlutterError;
    }
}
