package br.com.xp.datefilter.presentation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.datefilter.databinding.ItemDateFilterOptionBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u000f2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u001c\u0010\u001e\u001a\u00020\u00058\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b\u0010\u0010 R$\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0016\u0010\u0018\u001a\u00020\"8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010#"}, d2 = {"Lbr/com/xp/datefilter/presentation/DateFilterItemAdapter;", "Landroid/widget/BaseAdapter;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "", "", "p1", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;[Ljava/lang/Long;)V", "", "Landroid/view/View;", "Landroid/view/ViewGroup;", "p2", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "", "FlutterError", "()V", "(I)Ljava/lang/Long;", "getItemId", "(I)J", "getCount", "()I", "Lkotlin/Function1;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "Landroidx/appcompat/app/AppCompatActivity;", "ColorUtilsCompanion", "[Ljava/lang/Long;", "IsEnabledMessage", "J", "(J)V", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xp/datefilter/databinding/ItemDateFilterOptionBinding;", "Lbr/com/xp/datefilter/databinding/ItemDateFilterOptionBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateFilterItemAdapter extends BaseAdapter {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppCompatActivity ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super Long, Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ItemDateFilterOptionBinding IsEnabledMessageCompanion;
    private long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Long[] ColorUtils;

    public DateFilterItemAdapter(AppCompatActivity appCompatActivity, Long[] lArr) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(lArr, "");
        this.ColorUtilsCompanion = appCompatActivity;
        this.ColorUtils = lArr;
        this.IsEnabledMessage = -1L;
    }

    @Override // android.widget.Adapter
    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 49;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            FlutterError(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Long lFlutterError = FlutterError(i);
        int i4 = ToggleMessageCompanion + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return lFlutterError;
    }

    private static final void FlutterError(DateFilterItemAdapter dateFilterItemAdapter, long j) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateFilterItemAdapter, "");
        dateFilterItemAdapter.IsEnabledMessage = j;
        Function1<? super Long, Unit> function1 = dateFilterItemAdapter.FlutterError;
        if (function1 != null) {
            int i4 = ToggleMessageCompanion + 125;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(Long.valueOf(j));
        }
        dateFilterItemAdapter.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final View getView(int p0, View p1, ViewGroup p2) {
        Context context;
        int i = 2 % 2;
        ItemDateFilterOptionBinding itemDateFilterOptionBinding = null;
        if (p2 != null) {
            int i2 = ToggleMessageCompanion + 97;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                context = p2.getContext();
                int i3 = 80 / 0;
            } else {
                context = p2.getContext();
            }
        } else {
            context = null;
        }
        ItemDateFilterOptionBinding itemDateFilterOptionBindingColorUtilsCompanion = ItemDateFilterOptionBinding.ColorUtilsCompanion(LayoutInflater.from(context), p2);
        this.IsEnabledMessageCompanion = itemDateFilterOptionBindingColorUtilsCompanion;
        if (itemDateFilterOptionBindingColorUtilsCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            itemDateFilterOptionBindingColorUtilsCompanion = null;
        }
        LinearLayout linearLayoutIsEnabledMessageCompanion = itemDateFilterOptionBindingColorUtilsCompanion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(linearLayoutIsEnabledMessageCompanion, "");
        LinearLayout linearLayout = linearLayoutIsEnabledMessageCompanion;
        this.ColorUtilsCompanion.setContentView(linearLayout);
        final long jLongValue = this.ColorUtils[p0].longValue();
        ItemDateFilterOptionBinding itemDateFilterOptionBinding2 = this.IsEnabledMessageCompanion;
        if (itemDateFilterOptionBinding2 == null) {
            int i4 = ToggleMessageCompanion + 87;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            itemDateFilterOptionBinding = itemDateFilterOptionBinding2;
        }
        TextView textView = itemDateFilterOptionBinding.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(jLongValue);
        sb.append(" dias");
        textView.setText(sb.toString());
        linearLayoutIsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.datefilter.presentation.DateFilterItemAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 7;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                DateFilterItemAdapter dateFilterItemAdapter = this.ColorUtilsCompanion;
                if (i7 == 0) {
                    DateFilterItemAdapter.$r8$lambda$dYYOdOwnHN_GAmbwQUTJDfjlb18(dateFilterItemAdapter, jLongValue, view);
                } else {
                    DateFilterItemAdapter.$r8$lambda$dYYOdOwnHN_GAmbwQUTJDfjlb18(dateFilterItemAdapter, jLongValue, view);
                    throw null;
                }
            }
        });
        if (jLongValue == this.IsEnabledMessage) {
            FlutterError();
        }
        return linearLayout;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ItemDateFilterOptionBinding itemDateFilterOptionBinding = this.IsEnabledMessageCompanion;
        if (itemDateFilterOptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            itemDateFilterOptionBinding = null;
        }
        TextView textView = itemDateFilterOptionBinding.ColorUtilsCompanion;
        ItemDateFilterOptionBinding itemDateFilterOptionBinding2 = this.IsEnabledMessageCompanion;
        if (itemDateFilterOptionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            itemDateFilterOptionBinding2 = null;
        }
        textView.setTypeface(itemDateFilterOptionBinding2.ColorUtilsCompanion.getTypeface(), 1);
        ItemDateFilterOptionBinding itemDateFilterOptionBinding3 = this.IsEnabledMessageCompanion;
        if (itemDateFilterOptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            itemDateFilterOptionBinding3 = null;
        }
        itemDateFilterOptionBinding3.FlutterError.setVisibility(0);
        int i3 = Messages_gKt + 119;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private Long FlutterError(int p0) {
        Long l;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 47;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            l = this.ColorUtils[p0];
            int i4 = 23 / 0;
        } else {
            l = this.ColorUtils[p0];
        }
        int i5 = i2 + 71;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        long jLongValue = this.ColorUtils[p0].longValue();
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return jLongValue;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 59;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int length = this.ColorUtils.length;
            throw null;
        }
        int length2 = this.ColorUtils.length;
        int i4 = i2 + 123;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return length2;
    }

    public final void FlutterError(long j) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 93;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessage = j;
        int i5 = i2 + 47;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(Function1<? super Long, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(DateFilterItemAdapter dateFilterItemAdapter, long j, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(dateFilterItemAdapter, j);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 21;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 56 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$dYYOdOwnHN_GAmbwQUTJDfjlb18(DateFilterItemAdapter dateFilterItemAdapter, long j, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(dateFilterItemAdapter, j, view);
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        int i5 = ToggleMessageCompanion + 7;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
