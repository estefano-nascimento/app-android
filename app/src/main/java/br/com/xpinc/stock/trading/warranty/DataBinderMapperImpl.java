package br.com.xpinc.stock.trading.warranty;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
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
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = IsEnabledMessage + 107;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if ("layout/stock_trading_warranty_fragment_0".equals(r1) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if ("layout/stock_trading_warranty_fragment_0".equals(r1) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        return new br.com.xpinc.stock.trading.warranty.databinding.StockTradingWarrantyFragmentBindingImpl(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        r5 = new java.lang.StringBuilder("The tag for stock_trading_warranty_fragment is invalid. Received: ");
        r5.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        throw new java.lang.IllegalArgumentException(r5.toString());
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r5, android.view.View r6, int r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.ColorUtilsCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L6d
            android.util.SparseIntArray r1 = br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.ColorUtils
            int r7 = r1.get(r7)
            if (r7 <= 0) goto L60
            java.lang.Object r1 = r6.getTag()
            if (r1 == 0) goto L58
            r3 = 1
            if (r7 != r3) goto L60
            int r7 = br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r7 = r7 + 77
            int r2 = r7 % 128
            br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.ColorUtilsCompanion = r2
            int r7 = r7 % r0
            java.lang.String r0 = "layout/stock_trading_warranty_fragment_0"
            if (r7 == 0) goto L38
            boolean r7 = r0.equals(r1)
            r0 = 93
            int r0 = r0 / 0
            if (r7 == 0) goto L44
            goto L3e
        L38:
            boolean r7 = r0.equals(r1)
            if (r7 == 0) goto L44
        L3e:
            br.com.xpinc.stock.trading.warranty.databinding.StockTradingWarrantyFragmentBindingImpl r7 = new br.com.xpinc.stock.trading.warranty.databinding.StockTradingWarrantyFragmentBindingImpl
            r7.<init>(r5, r6)
            return r7
        L44:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "The tag for stock_trading_warranty_fragment is invalid. Received: "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L58:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L60:
            int r5 = br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 109
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L6c
            return r2
        L6c:
            throw r2
        L6d:
            android.util.SparseIntArray r5 = br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.ColorUtils
            r5.get(r7)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtils.get(i);
                obj.hashCode();
                throw null;
            }
            if (ColorUtils.get(i) > 0) {
                int i4 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
            if (num == null) {
                return 0;
            }
            int i5 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return num.intValue();
        }
        int i7 = i2 + 83;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i2 + 47;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            InnerBrLookup.IsEnabledMessage.get(i);
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        static final SparseArray<String> IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = ColorUtilsCompanion + 35;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 64 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessageCompanion = map;
            map.put("layout/stock_trading_warranty_fragment_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = IsEnabledMessage + 71;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
