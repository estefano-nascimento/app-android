package br.com.xpinc.stock.trading.settings;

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
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (FlutterError.get(i) > 0) {
            int i5 = ColorUtils + 79;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i7 = IsEnabledMessage + 37;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View[] r5, int r6) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r0 + 111
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r4
            if (r5 == 0) goto L3a
            int r0 = r0 + 21
            int r1 = r0 % 128
            br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r4
            r1 = 0
            if (r0 == 0) goto L1e
            int r0 = r5.length
            r2 = 2
            int r2 = r2 / r1
            if (r0 == 0) goto L3a
            goto L21
        L1e:
            int r0 = r5.length
            if (r0 == 0) goto L3a
        L21:
            android.util.SparseIntArray r0 = br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.FlutterError
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L3a
            r5 = r5[r1]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L32
            goto L3a
        L32:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L3a:
            int r5 = br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r5 + 125
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.ColorUtils = r6
            int r5 = r5 % r4
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.settings.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i3 = IsEnabledMessage + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = IsEnabledMessage + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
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
            int i = IsEnabledMessage + 97;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 107;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
