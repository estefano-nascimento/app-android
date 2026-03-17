package br.com.xpinc.financecomponenents.bottomsheet.filter.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.R;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.chip.Chip;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterChip;", "Lcom/google/android/material/chip/Chip;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "", "callback", "setClickListeners", "(Lkotlin/jvm/functions/Function0;)V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "()V", "ColorUtils", "IsEnabledMessage", "(I)V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FilterChip extends Chip {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = i7 | i3;
        int i11 = (~i10) | i9;
        int i12 = ~i3;
        int i13 = (~(i2 | i10)) | (~(i8 | i12)) | (~(i12 | i6));
        int i14 = i6 + i3 + i5 + ((-1017789379) * i) + (461141949 * i4);
        int i15 = i14 * i14;
        int i16 = ((-551480932) * i6) + 431816704 + ((-1613042074) * i3) + ((-1061561142) * i11) + (i13 * (-1616703077)) + ((-1616703077) * i9) + (1065222144 * i5) + ((-1727660032) * i) + (1912995840 * i4) + ((-1005256704) * i15);
        int i17 = ((i6 * (-1063000396)) - 360994079) + (i3 * (-1063001374)) + (i11 * (-978)) + (i13 * 489) + (i9 * 489) + (i5 * (-1063000885)) + (i * (-90181537)) + (i4 * (-1548859681)) + (i15 * 816250880);
        return i16 + ((i17 * i17) * 1493368832) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterChip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        IsEnabledMessage();
        ColorUtilsCompanion();
        ColorUtils();
        FlutterError();
        ColorUtilsCompanion(R.color.ToggleMessageCompanion);
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i3 = FlutterError + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setClickListeners(final Function0<Unit> callback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(callback, "");
        setOnCloseIconClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.filter.view.FilterChip$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FilterChip.ColorUtilsCompanion(callback, view);
                int i5 = FlutterError + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        DebounceClickListener.Companion.IsEnabledMessage(this, new Function0() { // from class: br.com.xpinc.financecomponenents.bottomsheet.filter.view.FilterChip$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unit = (Unit) FilterChip.ColorUtils(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), -185334922, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{callback}, 185334922);
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setActivated(true);
        ColorUtilsCompanion(R.color.WakelockPlusApi);
        setCloseIconTintResource(R.color.Messages_gKt);
        setText(p0);
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setChipBackgroundColor(AppCompatResources.IsEnabledMessage(getContext(), R.color.FlutterError));
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setTextColor(AppCompatResources.IsEnabledMessage(getContext(), R.color.ColorUtils));
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        layoutParams.setMargins(0, getResources().getDimensionPixelOffset(R.dimen.ToggleMessageCompanion), 0, getResources().getDimensionPixelOffset(R.dimen.ToggleMessageCompanion));
        setLayoutParams(layoutParams);
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            setChipStrokeColor(AppCompatResources.IsEnabledMessage(getContext(), p0));
            setChipStrokeWidth(getResources().getDimension(R.dimen.IsEnabledMessage));
        } else {
            setChipStrokeColor(AppCompatResources.IsEnabledMessage(getContext(), p0));
            setChipStrokeWidth(getResources().getDimension(R.dimen.IsEnabledMessage));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setCloseIcon(AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.WakelockPlusApi));
        setCloseIconTintResource(R.color.ToggleMessageCompanion);
        setCloseIconSize(getResources().getDimension(R.dimen.ColorUtilsCompanion));
        setCloseIconVisible(true);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(function0);
            Callback.onClick_exit();
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 89 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function0);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function0);
        int i3 = IsEnabledMessageCompanion + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), 88946736, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{function0, view}, -88946735);
        } else {
            ColorUtils(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), 88946736, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{function0, view}, -88946735);
            int i3 = 18 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function0 function0) {
        return (Unit) ColorUtils(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), -185334922, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{function0}, 185334922);
    }
}
