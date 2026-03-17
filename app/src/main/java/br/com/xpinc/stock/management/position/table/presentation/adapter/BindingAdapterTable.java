package br.com.xpinc.stock.management.position.table.presentation.adapter;

import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import com.evrencoskun.tableview.TableView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/adapter/BindingAdapterTable;", "", "<init>", "()V", "Lcom/evrencoskun/tableview/TableView;", "p0", "Landroidx/lifecycle/MutableLiveData;", "", "p1", "", "ColorUtils", "(Lcom/evrencoskun/tableview/TableView;Landroidx/lifecycle/MutableLiveData;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapterTable {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    public static final BindingAdapterTable INSTANCE = new BindingAdapterTable();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    private BindingAdapterTable() {
    }

    @BindingAdapter({"scrollStateChangeTableView"})
    @JvmStatic
    public static final void ColorUtils(TableView p0, final MutableLiveData<Integer> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtils().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.management.position.table.presentation.adapter.BindingAdapterTable$setTableScrollStateChange$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p02, int p12) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                super.onScrollStateChanged(p02, p12);
                MutableLiveData<Integer> mutableLiveData = p1;
                if (mutableLiveData != null) {
                    int i5 = IsEnabledMessageCompanion + 111;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    mutableLiveData.setValue(Integer.valueOf(p12));
                }
                int i7 = IsEnabledMessageCompanion + 81;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        p0.WakelockPlusApiCompanion().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.management.position.table.presentation.adapter.BindingAdapterTable$setTableScrollStateChange$2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p02, int p12) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p02, "");
                    super.onScrollStateChanged(p02, p12);
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p02, "");
                super.onScrollStateChanged(p02, p12);
                MutableLiveData<Integer> mutableLiveData = p1;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Integer.valueOf(p12));
                }
                int i4 = ColorUtilsCompanion + 59;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        p0.ColorUtilsCompanion().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.management.position.table.presentation.adapter.BindingAdapterTable$setTableScrollStateChange$3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p02, int p12) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                super.onScrollStateChanged(p02, p12);
                MutableLiveData<Integer> mutableLiveData = p1;
                if (mutableLiveData != null) {
                    int i3 = IsEnabledMessageCompanion + 87;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    mutableLiveData.setValue(Integer.valueOf(p12));
                    int i5 = IsEnabledMessageCompanion + 57;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 85;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
