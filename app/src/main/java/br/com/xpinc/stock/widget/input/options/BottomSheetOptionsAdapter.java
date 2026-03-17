package br.com.xpinc.stock.widget.input.options;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.databinding.ItemBottomSheetOptionBinding;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.wallet.LineItem;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000b\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u0010R\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0011\u0010\u0007R*\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00138\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter$OptionHolder;", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter$OptionHolder;", "getItemCount", "()I", "", "(Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter$OptionHolder;I)V", "ColorUtilsCompanion", "Ljava/util/List;", "Lkotlin/Function1;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "OptionHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetOptionsAdapter extends RecyclerView.Adapter<OptionHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super BottomSheetOption, Unit> IsEnabledMessageCompanion;
    private List<BottomSheetOption> ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i2;
        int i11 = i9 | (~(i10 | i6));
        int i12 = (~(i6 | i7)) | (~(i8 | i10));
        int i13 = ~(i5 | i2);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i5 + i2 + i + ((-1585779005) * i4) + (640148872 * i3);
        int i17 = i16 * i16;
        int i18 = (i5 * 308833806) + 153878528 + (308833806 * i2) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i) + (1159200768 * i4) + ((-734003200) * i3) + (2089549824 * i17);
        int i19 = (i5 * (-1291220770)) + 263398195 + (i2 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i * (-1291221671)) + (i4 * (-1079815989)) + (i3 * 669414472) + (i17 * 145489920);
        return i18 + ((i19 * i19) * (-1699479552)) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    public BottomSheetOptionsAdapter(List<BottomSheetOption> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BottomSheetOptionsAdapter bottomSheetOptionsAdapter = (BottomSheetOptionsAdapter) objArr[0];
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        bottomSheetOptionsAdapter.IsEnabledMessage((OptionHolder) viewHolder, iIntValue);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        OptionHolder optionHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = IsEnabledMessageCompanion + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return optionHolderIsEnabledMessage;
    }

    private OptionHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemBottomSheetOptionBinding itemBottomSheetOptionBindingIsEnabledMessageCompanion = ItemBottomSheetOptionBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(itemBottomSheetOptionBindingIsEnabledMessageCompanion, "");
        OptionHolder optionHolder = new OptionHolder(this, itemBottomSheetOptionBindingIsEnabledMessageCompanion);
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return optionHolder;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private void IsEnabledMessage(final OptionHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.itemView.getContext();
        final BottomSheetOption bottomSheetOption = this.ColorUtilsCompanion.get(p1);
        p0.ColorUtils().ColorUtilsCompanion.setText(bottomSheetOption.getTitle());
        if (bottomSheetOption.getDescription().length() == 0) {
            SomaTextView somaTextView = p0.ColorUtils().FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
        } else {
            SomaTextView somaTextView2 = p0.ColorUtils().FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            p0.ColorUtils().FlutterError.setText(bottomSheetOption.getDescription());
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        if (bottomSheetOption.getIcon() != null) {
            p0.ColorUtils().ColorUtils.setImageDrawable(AppCompatResources.ColorUtilsCompanion(context, bottomSheetOption.getIcon().intValue()));
            p0.ColorUtils().ColorUtils.setVisibility(0);
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if (bottomSheetOption.getColor() != null) {
            p0.ColorUtils().ColorUtils.setColorFilter(bottomSheetOption.getColor().intValue());
            p0.ColorUtils().ColorUtilsCompanion.setTextColor(bottomSheetOption.getColor().intValue());
            p0.ColorUtils().FlutterError.setTextColor(bottomSheetOption.getColor().intValue());
            int i6 = FlutterError + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        p0.ColorUtils().IsEnabledMessageCompanion.setChecked(bottomSheetOption.isChecked());
        p0.ColorUtils().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.input.options.BottomSheetOptionsAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 35;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    Object[] objArr = {p0, this, bottomSheetOption, view};
                    BottomSheetOptionsAdapter.FlutterError(LineItem.Builder.ColorUtils(), -23089182, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 23089183, LineItem.Builder.ColorUtils(), objArr);
                } else {
                    Object[] objArr2 = {p0, this, bottomSheetOption, view};
                    BottomSheetOptionsAdapter.FlutterError(LineItem.Builder.ColorUtils(), -23089182, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 23089183, LineItem.Builder.ColorUtils(), objArr2);
                    throw null;
                }
            }
        });
    }

    private static final void IsEnabledMessageCompanion(OptionHolder optionHolder, final BottomSheetOptionsAdapter bottomSheetOptionsAdapter, final BottomSheetOption bottomSheetOption) {
        List<BottomSheetOption> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(optionHolder, "");
            Intrinsics.checkNotNullParameter(bottomSheetOptionsAdapter, "");
            Intrinsics.checkNotNullParameter(bottomSheetOption, "");
            optionHolder.ColorUtils().IsEnabledMessageCompanion.setChecked(true);
            list = bottomSheetOptionsAdapter.ColorUtilsCompanion;
        } else {
            Intrinsics.checkNotNullParameter(optionHolder, "");
            Intrinsics.checkNotNullParameter(bottomSheetOptionsAdapter, "");
            Intrinsics.checkNotNullParameter(bottomSheetOption, "");
            optionHolder.ColorUtils().IsEnabledMessageCompanion.setChecked(true);
            list = bottomSheetOptionsAdapter.ColorUtilsCompanion;
        }
        for (BottomSheetOption bottomSheetOption2 : list) {
            bottomSheetOption2.setChecked(Intrinsics.areEqual(bottomSheetOption2, bottomSheetOption));
        }
        bottomSheetOptionsAdapter.notifyDataSetChanged();
        KotlinExtensionsKt.FlutterError(optionHolder, 200L, new Function0() { // from class: br.com.xpinc.stock.widget.input.options.BottomSheetOptionsAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                BottomSheetOptionsAdapter bottomSheetOptionsAdapter2 = this.IsEnabledMessageCompanion;
                if (i5 == 0) {
                    return BottomSheetOptionsAdapter.IsEnabledMessageCompanion(bottomSheetOptionsAdapter2, bottomSheetOption);
                }
                BottomSheetOptionsAdapter.IsEnabledMessageCompanion(bottomSheetOptionsAdapter2, bottomSheetOption);
                throw null;
            }
        });
        int i3 = FlutterError + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit FlutterError(BottomSheetOptionsAdapter bottomSheetOptionsAdapter, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bottomSheetOptionsAdapter, "");
            Intrinsics.checkNotNullParameter(bottomSheetOption, "");
            Function1<? super BottomSheetOption, Unit> function1 = bottomSheetOptionsAdapter.IsEnabledMessageCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bottomSheetOptionsAdapter, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        Function1<? super BottomSheetOption, Unit> function12 = bottomSheetOptionsAdapter.IsEnabledMessageCompanion;
        if (function12 != null) {
            int i3 = FlutterError + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            function12.invoke(bottomSheetOption);
        }
        return Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter$OptionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/widget/databinding/ItemBottomSheetOptionBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/widget/input/options/BottomSheetOptionsAdapter;Lbr/com/xpinc/stock/widget/databinding/ItemBottomSheetOptionBinding;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/ItemBottomSheetOptionBinding;", "ColorUtils", "()Lbr/com/xpinc/stock/widget/databinding/ItemBottomSheetOptionBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OptionHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        final /* synthetic */ BottomSheetOptionsAdapter ColorUtils;
        private final ItemBottomSheetOptionBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionHolder(BottomSheetOptionsAdapter bottomSheetOptionsAdapter, ItemBottomSheetOptionBinding itemBottomSheetOptionBinding) {
            super(itemBottomSheetOptionBinding.FlutterError());
            Intrinsics.checkNotNullParameter(itemBottomSheetOptionBinding, "");
            this.ColorUtils = bottomSheetOptionsAdapter;
            this.IsEnabledMessage = itemBottomSheetOptionBinding;
        }

        public final ItemBottomSheetOptionBinding ColorUtils() {
            ItemBottomSheetOptionBinding itemBottomSheetOptionBinding;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 95;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                itemBottomSheetOptionBinding = this.IsEnabledMessage;
                int i4 = 4 / 0;
            } else {
                itemBottomSheetOptionBinding = this.IsEnabledMessage;
            }
            int i5 = i2 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return itemBottomSheetOptionBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        OptionHolder optionHolder = (OptionHolder) objArr[0];
        BottomSheetOptionsAdapter bottomSheetOptionsAdapter = (BottomSheetOptionsAdapter) objArr[1];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[2];
        View view = (View) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(optionHolder, bottomSheetOptionsAdapter, bottomSheetOption, view);
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        int i5 = FlutterError + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public final void FlutterError(Function1<? super BottomSheetOption, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = function1;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
    }

    public final void ColorUtilsCompanion(List<BottomSheetOption> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object[] objArr = {this, viewHolder, Integer.valueOf(i)};
        FlutterError(LineItem.Builder.ColorUtils(), 1934040574, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1934040574, LineItem.Builder.ColorUtils(), objArr);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(OptionHolder optionHolder, BottomSheetOptionsAdapter bottomSheetOptionsAdapter, BottomSheetOption bottomSheetOption, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(optionHolder, bottomSheetOptionsAdapter, bottomSheetOption);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 49;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 8 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BottomSheetOptionsAdapter bottomSheetOptionsAdapter, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bottomSheetOptionsAdapter, bottomSheetOption);
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(OptionHolder optionHolder, BottomSheetOptionsAdapter bottomSheetOptionsAdapter, BottomSheetOption bottomSheetOption, View view) {
        int iColorUtils = LineItem.Builder.ColorUtils();
        FlutterError(LineItem.Builder.ColorUtils(), -23089182, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 23089183, iColorUtils, new Object[]{optionHolder, bottomSheetOptionsAdapter, bottomSheetOption, view});
    }
}
