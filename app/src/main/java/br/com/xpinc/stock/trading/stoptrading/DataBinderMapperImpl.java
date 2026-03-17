package br.com.xpinc.stock.trading.stoptrading;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = ColorUtils + 83;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 99 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (r6 != 1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if ("layout/stock_trading_stop_trade_fragment_0".equals(r1) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        r6 = new br.com.xpinc.stock.trading.stoptrading.databinding.StockTradingStopTradeFragmentBindingImpl(r4, r5);
        r4 = br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.FlutterError + 19;
        br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.IsEnabledMessageCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        r4 = new java.lang.StringBuilder("The tag for stock_trading_stop_trade_fragment is invalid. Received: ");
        r4.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r1 != null) goto L11;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View r5, int r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.FlutterError = r2
            int r1 = r1 % r0
            android.util.SparseIntArray r1 = br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.IsEnabledMessage
            int r6 = r1.get(r6)
            if (r6 <= 0) goto L66
            int r1 = br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L2a
            java.lang.Object r1 = r5.getTag()
            r2 = 58
            int r2 = r2 / 0
            if (r1 == 0) goto L5e
            goto L30
        L2a:
            java.lang.Object r1 = r5.getTag()
            if (r1 == 0) goto L5e
        L30:
            r2 = 1
            if (r6 != r2) goto L66
            java.lang.String r6 = "layout/stock_trading_stop_trade_fragment_0"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L4a
            br.com.xpinc.stock.trading.stoptrading.databinding.StockTradingStopTradeFragmentBindingImpl r6 = new br.com.xpinc.stock.trading.stoptrading.databinding.StockTradingStopTradeFragmentBindingImpl
            r6.<init>(r4, r5)
            int r4 = br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.FlutterError
            int r4 = r4 + 19
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            return r6
        L4a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "The tag for stock_trading_stop_trade_fragment is invalid. Received: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L5e:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L66:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 19;
        int i7 = i6 % 128;
        IsEnabledMessageCompanion = i7;
        int i8 = i6 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i9 = i7 + 15;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        if (IsEnabledMessage.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 89;
            FlutterError = i5 % 128;
            return i5 % 2 == 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i6 = FlutterError + 81;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 15;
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
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            IsEnabledMessageCompanion = sparseArray;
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
            int i = FlutterError + 91;
            ColorUtils = i % 128;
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
            map.put("layout/stock_trading_stop_trade_fragment_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = ColorUtilsCompanion + 65;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
