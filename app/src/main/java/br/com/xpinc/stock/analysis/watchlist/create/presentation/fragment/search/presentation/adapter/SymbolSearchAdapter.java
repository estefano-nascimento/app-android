package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.stock.analysis.databinding.NewSymbolItemBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001&BQ\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\u001d¢\u0006\u0004\b\u0016\u0010\u001eJ\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b \u0010!R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010$R&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter$NewListSymbolAdapterViewHolder;", "Lkotlin/Function0;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "Lio/reactivex/subjects/PublishSubject;", "Lkotlin/Pair;", "", "p2", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lio/reactivex/subjects/PublishSubject;)V", "Landroid/view/ViewGroup;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter$NewListSymbolAdapterViewHolder;", "getItemCount", "()I", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter$NewListSymbolAdapterViewHolder;I)V", "FlutterError", "(Ljava/util/List;)V", "", "getItemId", "(I)J", "Lio/reactivex/Observable;", "()Lio/reactivex/Observable;", "()V", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "Ljava/util/ArrayList;", "Lio/reactivex/subjects/PublishSubject;", "NewListSymbolAdapterViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SymbolSearchAdapter extends RecyclerView.Adapter<NewListSymbolAdapterViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PublishSubject<Pair<QuoteSearchItem, Integer>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<List<QuoteSearchItem>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ArrayList<QuoteSearchItem> IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = i | i2 | i7;
        int i9 = ~i;
        int i10 = (~i2) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i2 | i7 | i9)) | (~(i10 | i));
        int i13 = i6 + i + i4 + (2053704882 * i5) + ((-167119771) * i3);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i6) - 1543503872) + (1501345335 * i) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i4) + (511705088 * i5) + ((-1639972864) * i3) + (1278279680 * i14);
        int i16 = ((i6 * (-1228230693)) - 288632672) + (i * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i4 * (-1228230607)) + (i5 * 927583762) + (i3 * (-1784727723)) + (i14 * 1163984896);
        return i15 + ((i16 * i16) * 992935936) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ PublishSubject IsEnabledMessage(SymbolSearchAdapter symbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject = symbolSearchAdapter.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return publishSubject;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SymbolSearchAdapter symbolSearchAdapter = (SymbolSearchAdapter) objArr[0];
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NewListSymbolAdapterViewHolder newListSymbolAdapterViewHolder = (NewListSymbolAdapterViewHolder) viewHolder;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object[] objArr2 = new Object[3];
        if (i3 == 0) {
            objArr2[0] = symbolSearchAdapter;
            objArr2[1] = newListSymbolAdapterViewHolder;
            objArr2[2] = numValueOf;
            IsEnabledMessageCompanion(84855662, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -84855662, objArr2);
            throw null;
        }
        objArr2[0] = symbolSearchAdapter;
        objArr2[1] = newListSymbolAdapterViewHolder;
        objArr2[2] = numValueOf;
        IsEnabledMessageCompanion(84855662, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -84855662, objArr2);
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static final /* synthetic */ Function0 IsEnabledMessageCompanion(SymbolSearchAdapter symbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function0<List<QuoteSearchItem>> function0 = symbolSearchAdapter.IsEnabledMessageCompanion;
        if (i4 == 0) {
            int i5 = 22 / 0;
        }
        int i6 = i3 + 73;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 64 / 0;
        }
        return function0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        NewListSymbolAdapterViewHolder newListSymbolAdapterViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            throw null;
        }
        int i5 = IsEnabledMessage + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return newListSymbolAdapterViewHolderIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ SymbolSearchAdapter(Function0 function0, ArrayList arrayList, PublishSubject publishSubject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            arrayList = new ArrayList();
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            publishSubject = PublishSubject.IsEnabledMessage();
        }
        this(function0, arrayList, publishSubject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SymbolSearchAdapter(Function0<? extends List<QuoteSearchItem>> function0, ArrayList<QuoteSearchItem> arrayList, PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.IsEnabledMessageCompanion = function0;
        this.IsEnabledMessage = arrayList;
        this.ColorUtilsCompanion = publishSubject;
    }

    private NewListSymbolAdapterViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        NewSymbolItemBinding newSymbolItemBindingIsEnabledMessage = NewSymbolItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(newSymbolItemBindingIsEnabledMessage, "");
        NewListSymbolAdapterViewHolder newListSymbolAdapterViewHolder = new NewListSymbolAdapterViewHolder(this, newSymbolItemBindingIsEnabledMessage);
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return newListSymbolAdapterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return size;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SymbolSearchAdapter symbolSearchAdapter = (SymbolSearchAdapter) objArr[0];
        NewListSymbolAdapterViewHolder newListSymbolAdapterViewHolder = (NewListSymbolAdapterViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(newListSymbolAdapterViewHolder, "");
            QuoteSearchItem quoteSearchItem = symbolSearchAdapter.IsEnabledMessage.get(iIntValue);
            Intrinsics.checkNotNullExpressionValue(quoteSearchItem, "");
            newListSymbolAdapterViewHolder.FlutterError(quoteSearchItem, iIntValue);
            int i3 = 31 / 0;
        } else {
            Intrinsics.checkNotNullParameter(newListSymbolAdapterViewHolder, "");
            QuoteSearchItem quoteSearchItem2 = symbolSearchAdapter.IsEnabledMessage.get(iIntValue);
            Intrinsics.checkNotNullExpressionValue(quoteSearchItem2, "");
            newListSymbolAdapterViewHolder.FlutterError(quoteSearchItem2, iIntValue);
        }
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void FlutterError(List<QuoteSearchItem> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.addAll(p0);
        notifyDataSetChanged();
        int i4 = IsEnabledMessage + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
    }

    public final Observable<Pair<QuoteSearchItem, Integer>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject = this.ColorUtilsCompanion;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return publishSubject;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.clear();
            notifyDataSetChanged();
        } else {
            this.IsEnabledMessage.clear();
            notifyDataSetChanged();
            int i3 = 90 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r5
      0x002c: PHI (r5v2 int) = (r5v1 int), (r5v7 int) binds: [B:8:0x002a, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(br.com.xpinc.stock.exchange.model.QuoteSearchItem r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter.FlutterError
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = -1
            java.lang.String r3 = ""
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            java.util.ArrayList<br.com.xpinc.stock.exchange.model.QuoteSearchItem> r1 = r4.IsEnabledMessage
            int r5 = r1.indexOf(r5)
            r1 = 64
            int r1 = r1 / 0
            if (r5 == r2) goto L2f
            goto L2c
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            java.util.ArrayList<br.com.xpinc.stock.exchange.model.QuoteSearchItem> r1 = r4.IsEnabledMessage
            int r5 = r1.indexOf(r5)
            if (r5 == r2) goto L2f
        L2c:
            r4.notifyItemChanged(r5)
        L2f:
            int r5 = br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter.IsEnabledMessage
            int r5 = r5 + 83
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter.FlutterError = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L3b
            return
        L3b:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter.ColorUtils(br.com.xpinc.stock.exchange.model.QuoteSearchItem):void");
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter$NewListSymbolAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/databinding/NewSymbolItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/adapter/SymbolSearchAdapter;Lbr/com/xpinc/stock/analysis/databinding/NewSymbolItemBinding;)V", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;I)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/databinding/NewSymbolItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class NewListSymbolAdapterViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final NewSymbolItemBinding FlutterError;
        final /* synthetic */ SymbolSearchAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewListSymbolAdapterViewHolder(SymbolSearchAdapter symbolSearchAdapter, NewSymbolItemBinding newSymbolItemBinding) {
            super(newSymbolItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(newSymbolItemBinding, "");
            this.FlutterError = symbolSearchAdapter;
            this.FlutterError = newSymbolItemBinding;
        }

        public final void FlutterError(final QuoteSearchItem p0, final int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            NewSymbolItemBinding newSymbolItemBinding = this.FlutterError;
            final SymbolSearchAdapter symbolSearchAdapter = this.FlutterError;
            SomaTextView somaTextView = newSymbolItemBinding.FlutterError;
            String description = p0.getDescription();
            String strColorUtilsCompanion = null;
            if (description != null) {
                int i2 = IsEnabledMessageCompanion + 115;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    StringExtensionsKt.ColorUtilsCompanion(description);
                    throw null;
                }
                strColorUtilsCompanion = StringExtensionsKt.ColorUtilsCompanion(description);
            }
            somaTextView.setText(strColorUtilsCompanion);
            newSymbolItemBinding.ColorUtilsCompanion.setText(p0.getName());
            SomaCheckBox somaCheckBox = newSymbolItemBinding.IsEnabledMessage;
            Iterable iterable = (Iterable) SymbolSearchAdapter.IsEnabledMessageCompanion(symbolSearchAdapter).invoke();
            boolean z = false;
            if (!(iterable instanceof Collection) || (!((Collection) iterable).isEmpty())) {
                Iterator it = iterable.iterator();
                int i3 = ColorUtils + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i5 = IsEnabledMessageCompanion + 47;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    if (Intrinsics.areEqual(((QuoteSearchItem) it.next()).getName(), p0.getName())) {
                        int i7 = IsEnabledMessageCompanion + 17;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        z = true;
                        break;
                    }
                }
            }
            somaCheckBox.setChecked(z);
            newSymbolItemBinding.FlutterError().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.adapter.SymbolSearchAdapter$NewListSymbolAdapterViewHolder$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i9 = 2 % 2;
                    int i10 = IsEnabledMessageCompanion + 105;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    SymbolSearchAdapter symbolSearchAdapter2 = symbolSearchAdapter;
                    if (i11 == 0) {
                        SymbolSearchAdapter.NewListSymbolAdapterViewHolder.FlutterError(symbolSearchAdapter2, p0, p1, view);
                        return;
                    }
                    SymbolSearchAdapter.NewListSymbolAdapterViewHolder.FlutterError(symbolSearchAdapter2, p0, p1, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }

        private static final void FlutterError(SymbolSearchAdapter symbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(symbolSearchAdapter, "");
            Intrinsics.checkNotNullParameter(quoteSearchItem, "");
            SymbolSearchAdapter.IsEnabledMessage(symbolSearchAdapter).onNext(new Pair(quoteSearchItem, Integer.valueOf(i)));
            int i3 = IsEnabledMessageCompanion + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }

        private static /* synthetic */ void IsEnabledMessage(SymbolSearchAdapter symbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Callback.onClick_enter(view);
            try {
                if (i4 == 0) {
                    FlutterError(symbolSearchAdapter, quoteSearchItem, i);
                } else {
                    FlutterError(symbolSearchAdapter, quoteSearchItem, i);
                    Callback.onClick_exit();
                    throw null;
                }
            } finally {
                Callback.onClick_exit();
            }
        }

        public static /* synthetic */ void FlutterError(SymbolSearchAdapter symbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            IsEnabledMessage(symbolSearchAdapter, quoteSearchItem, i, view);
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = IsEnabledMessageCompanion + 61;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }

    private void IsEnabledMessageCompanion(NewListSymbolAdapterViewHolder p0, int p1) {
        IsEnabledMessageCompanion(84855662, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -84855662, new Object[]{this, p0, Integer.valueOf(p1)});
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IsEnabledMessageCompanion(-814795399, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 814795400, new Object[]{this, viewHolder, Integer.valueOf(i)});
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return p0;
        }
        throw null;
    }
}
