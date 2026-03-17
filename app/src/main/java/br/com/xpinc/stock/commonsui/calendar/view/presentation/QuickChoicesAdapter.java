package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.stock.commonsui.databinding.ItemFastSelectionBinding;
import com.dynatrace.android.callback.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0017\"\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/SelectionViewHolder;", "", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/SelectionViewHolder;", "getItemCount", "()I", "ColorUtils", "(Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/SelectionViewHolder;I)V", "IsEnabledMessageCompanion", "()V", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "Ljava/util/List;", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickChoicesAdapter extends RecyclerView.Adapter<SelectionViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<QuickChoicesVO, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<QuickChoicesVO> ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i4);
        int i11 = i9 | i10 | (~(i | i2));
        int i12 = i8 | i;
        int i13 = (~((~i2) | i)) | i10;
        int i14 = i + i4 + i3 + (111814883 * i5) + (1975835455 * i6);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i) - 1583611904) + (47848387 * i4) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i3) + ((-648806400) * i5) + (1432616960 * i6) + (442957824 * i15);
        int i17 = ((i * 961080817) - 60187382) + (i4 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i3 * 961079685) + (i5 * 1618335983) + (i6 * 193609403) + (i15 * 1988296704);
        return i16 + ((i17 * i17) * 176226304) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private QuickChoicesAdapter(List<QuickChoicesVO> list, Function1<? super QuickChoicesVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = function1;
        this.ColorUtils = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuickChoicesAdapter(List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = FlutterError + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 79;
            IsEnabledMessageCompanion = i7 % 128;
            Object obj = null;
            if (i7 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i8 = 2 % 2;
            function1 = null;
        }
        this(list, function1);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuickChoicesAdapter quickChoicesAdapter = (QuickChoicesAdapter) objArr[0];
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        quickChoicesAdapter.ColorUtils((SelectionViewHolder) viewHolder, iIntValue);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        int i5 = FlutterError + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SelectionViewHolder selectionViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = IsEnabledMessageCompanion + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return selectionViewHolderColorUtilsCompanion;
    }

    public final void IsEnabledMessageCompanion(List<QuickChoicesVO> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = list;
            notifyDataSetChanged();
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = list;
            notifyDataSetChanged();
            int i3 = 34 / 0;
        }
    }

    private static SelectionViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemFastSelectionBinding itemFastSelectionBindingIsEnabledMessageCompanion = ItemFastSelectionBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(itemFastSelectionBindingIsEnabledMessageCompanion, "");
        SelectionViewHolder selectionViewHolder = new SelectionViewHolder(itemFastSelectionBindingIsEnabledMessageCompanion);
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return selectionViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtils.size();
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(SelectionViewHolder p0, final int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final QuickChoicesVO quickChoicesVO = this.ColorUtils.get(p1);
        p0.ColorUtilsCompanion().FlutterError.setText(quickChoicesVO.getText());
        p0.ColorUtilsCompanion().FlutterError.setSelected(quickChoicesVO.getSelected());
        p0.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.commonsui.calendar.view.presentation.QuickChoicesAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuickChoicesAdapter quickChoicesAdapter = this.ColorUtils;
                if (i4 == 0) {
                    QuickChoicesAdapter.ColorUtilsCompanion(quickChoicesAdapter, quickChoicesVO, p1, view);
                } else {
                    QuickChoicesAdapter.ColorUtilsCompanion(quickChoicesAdapter, quickChoicesVO, p1, view);
                    int i5 = 25 / 0;
                }
            }
        });
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(QuickChoicesAdapter quickChoicesAdapter, QuickChoicesVO quickChoicesVO, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(quickChoicesAdapter, "");
        Intrinsics.checkNotNullParameter(quickChoicesVO, "");
        int i3 = IsEnabledMessageCompanion + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = 0;
        for (Object obj : quickChoicesAdapter.ColorUtils) {
            int i6 = FlutterError + 125;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
                int i8 = IsEnabledMessageCompanion + 109;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
            ((QuickChoicesVO) obj).setSelected(i5 == i);
            i5++;
        }
        Function1<QuickChoicesVO, Unit> function1 = quickChoicesAdapter.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(quickChoicesVO);
        }
        quickChoicesAdapter.notifyDataSetChanged();
    }

    public final void IsEnabledMessageCompanion() {
        QuickChoicesVO quickChoicesVO;
        boolean z;
        int i = 2 % 2;
        Iterator<T> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                quickChoicesVO = (QuickChoicesVO) it.next();
                z = true;
            } else {
                quickChoicesVO = (QuickChoicesVO) it.next();
                z = false;
            }
            quickChoicesVO.setSelected(z);
            int i3 = IsEnabledMessageCompanion + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        notifyDataSetChanged();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuickChoicesAdapter quickChoicesAdapter = (QuickChoicesAdapter) objArr[0];
        QuickChoicesVO quickChoicesVO = (QuickChoicesVO) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        View view = (View) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(quickChoicesAdapter, quickChoicesVO, iIntValue);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ColorUtilsCompanion(new Object[]{this, viewHolder, Integer.valueOf(i)}, 1631113636, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1631113636, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
    }

    public QuickChoicesAdapter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void ColorUtilsCompanion(QuickChoicesAdapter quickChoicesAdapter, QuickChoicesVO quickChoicesVO, int i, View view) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            ColorUtilsCompanion(new Object[]{quickChoicesAdapter, quickChoicesVO, Integer.valueOf(i), view}, -361774156, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 361774157, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        } else {
            ColorUtilsCompanion(new Object[]{quickChoicesAdapter, quickChoicesVO, Integer.valueOf(i), view}, -361774156, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 361774157, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
            throw null;
        }
    }
}
