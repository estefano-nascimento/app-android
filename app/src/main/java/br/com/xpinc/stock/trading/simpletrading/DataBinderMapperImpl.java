package br.com.xpinc.stock.trading.simpletrading;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.simpletrading.databinding.StockTradingSimpleTradeFragmentBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        int i = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ColorUtils.get(i);
        if (i5 > 0) {
            int i6 = FlutterError + 29;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i5 == 1) {
                if ("layout/stock_trading_simple_trade_fragment_0".equals(tag)) {
                    return new StockTradingSimpleTradeFragmentBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for stock_trading_simple_trade_fragment is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int i8 = FlutterError + 65;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = FlutterError + 41;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                if (ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            } else {
                ColorUtils.get(i);
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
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
            int r1 = br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L1e
        L14:
            if (r5 != 0) goto L1e
        L16:
            int r2 = r2 + 107
            int r5 = r2 % 128
            br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl.IsEnabledMessage = r5
            int r2 = r2 % r0
            return r3
        L1e:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl.InnerLayoutIdLookup.FlutterError
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2c
            int r3 = r5.intValue()
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = IsEnabledMessage + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "clickCardControl");
            sparseArray.put(4, "contract");
            sparseArray.put(5, "control");
            sparseArray.put(6, TtmlNode.END);
            sparseArray.put(7, "indexListener");
            sparseArray.put(8, "start");
            sparseArray.put(9, "viewmodel");
            sparseArray.put(10, "vm");
            sparseArray.put(11, "vo");
            int i = FlutterError + 105;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            FlutterError = map;
            map.put("layout/stock_trading_simple_trade_fragment_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = ColorUtilsCompanion + 59;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
