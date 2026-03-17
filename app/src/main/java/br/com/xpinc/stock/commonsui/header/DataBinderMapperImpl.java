package br.com.xpinc.stock.commonsui.header;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        int i = ColorUtilsCompanion + 31;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if ("layout/stock_header_fragment_0".equals(r1) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if ("layout/stock_header_fragment_0".equals(r1) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        return new br.com.xpinc.stock.commonsui.header.databinding.StockHeaderFragmentBindingImpl(r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r6 = new java.lang.StringBuilder("The tag for stock_header_fragment is invalid. Received: ");
        r6.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        throw new java.lang.IllegalArgumentException(r6.toString());
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r6, android.view.View r7, int r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.FlutterError
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            android.util.SparseIntArray r1 = br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.IsEnabledMessage
            int r8 = r1.get(r8)
            r1 = 49
            int r1 = r1 / 0
            if (r8 <= 0) goto L78
            goto L23
        L1b:
            android.util.SparseIntArray r1 = br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.IsEnabledMessage
            int r8 = r1.get(r8)
            if (r8 <= 0) goto L78
        L23:
            java.lang.Object r1 = r7.getTag()
            if (r1 == 0) goto L70
            int r2 = br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.FlutterError
            int r2 = r2 + 107
            int r3 = r2 % 128
            br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            if (r2 != 0) goto L38
            if (r8 != r4) goto L78
            goto L3a
        L38:
            if (r8 != r4) goto L78
        L3a:
            int r3 = r3 + 15
            int r8 = r3 % 128
            br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.FlutterError = r8
            int r3 = r3 % r0
            java.lang.String r8 = "layout/stock_header_fragment_0"
            if (r3 == 0) goto L50
            boolean r8 = r8.equals(r1)
            r0 = 8
            int r0 = r0 / 0
            if (r8 == 0) goto L5c
            goto L56
        L50:
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L5c
        L56:
            br.com.xpinc.stock.commonsui.header.databinding.StockHeaderFragmentBindingImpl r8 = new br.com.xpinc.stock.commonsui.header.databinding.StockHeaderFragmentBindingImpl
            r8.<init>(r6, r7)
            return r8
        L5c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "The tag for stock_header_fragment is invalid. Received: "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L70:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "view must have a tag"
            r6.<init>(r7)
            throw r6
        L78:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 107;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (viewArr != null) {
            int i5 = i4 + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (viewArr.length != 0) {
                int i7 = i4 + 41;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i9 = FlutterError + 97;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            int i2 = FlutterError + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        Object obj = null;
        if (num != null) {
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                num.intValue();
                throw null;
            }
            iIntValue = num.intValue();
        }
        int i5 = FlutterError + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return iIntValue;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 63;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.ColorUtils.get(i);
            int i4 = 27 / 0;
        } else {
            str = InnerBrLookup.ColorUtils.get(i);
        }
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 50 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtilsCompanion = map;
            map.put("layout/stock_header_fragment_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = FlutterError + 121;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
