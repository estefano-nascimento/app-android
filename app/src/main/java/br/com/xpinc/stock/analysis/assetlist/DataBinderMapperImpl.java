package br.com.xpinc.stock.analysis.assetlist;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.assetlist.databinding.FragmentStockAssetsListBindingImpl;
import br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListItemBindingImpl;
import br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListLoadingStateBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        sparseIntArray.put(R.layout.IsEnabledMessage, 2);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 3);
        int i = ColorUtils + 115;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = FlutterError + 123;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                view.getTag();
                obj.hashCode();
                throw null;
            }
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if (!"layout/fragment_stock_assets_list_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for fragment_stock_assets_list is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                FragmentStockAssetsListBindingImpl fragmentStockAssetsListBindingImpl = new FragmentStockAssetsListBindingImpl(dataBindingComponent, view);
                int i5 = FlutterError + 89;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return fragmentStockAssetsListBindingImpl;
            }
            int i7 = FlutterError;
            int i8 = i7 + 71;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            if (i3 == 2) {
                if ("layout/stock_assets_list_item_0".equals(tag)) {
                    return new StockAssetsListItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for stock_assets_list_item is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            int i10 = i7 + 93;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            if (i3 == 3) {
                if (!"layout/stock_assets_list_loading_state_0".equals(tag)) {
                    StringBuilder sb3 = new StringBuilder("The tag for stock_assets_list_loading_state is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                }
                StockAssetsListLoadingStateBindingImpl stockAssetsListLoadingStateBindingImpl = new StockAssetsListLoadingStateBindingImpl(dataBindingComponent, view);
                int i12 = FlutterError + 55;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
                return stockAssetsListLoadingStateBindingImpl;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr == null || viewArr.length == 0) {
            return null;
        }
        int i6 = i4 + 57;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        if (ColorUtilsCompanion.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r5 == null) goto L8;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl.FlutterError
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L1e
        L14:
            if (r5 != 0) goto L1e
        L16:
            int r2 = r2 + 97
            int r5 = r2 % 128
            br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl.FlutterError = r5
            int r2 = r2 % r0
            return r3
        L1e:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl.InnerLayoutIdLookup.FlutterError
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2c
            int r3 = r5.intValue()
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = FlutterError + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(30);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.insight.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.watchlistdetail.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.booking.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.characteristic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.custody.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.data.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.externalorder.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.order.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.settings.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.suitabilityterm.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.termtrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.tradinginformation.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.turbotrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(15);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "candle");
            sparseArray.put(4, "clickCardControl");
            sparseArray.put(5, "contract");
            sparseArray.put(6, "control");
            sparseArray.put(7, TtmlNode.END);
            sparseArray.put(8, "indexListener");
            sparseArray.put(9, "isContainerVisible");
            sparseArray.put(10, "start");
            sparseArray.put(11, "viewmodel");
            sparseArray.put(12, "vm");
            sparseArray.put(13, "vo");
            sparseArray.put(14, "wd");
            int i = ColorUtils + 91;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            FlutterError = map;
            map.put("layout/fragment_stock_assets_list_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/stock_assets_list_item_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/stock_assets_list_loading_state_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = IsEnabledMessage + 37;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
