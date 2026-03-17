package br.com.xpinc.stock.searchasset;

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
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            int r0 = br.com.xpinc.stock.searchasset.DataBinderMapperImpl.FlutterError
            int r0 = r0 + 31
            int r1 = r0 % 128
            br.com.xpinc.stock.searchasset.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L1b
            android.util.SparseIntArray r0 = br.com.xpinc.stock.searchasset.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r0.get(r5)
            r0 = 90
            int r0 = r0 / 0
            if (r5 <= 0) goto L32
            goto L23
        L1b:
            android.util.SparseIntArray r0 = br.com.xpinc.stock.searchasset.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L32
        L23:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L2a
            goto L32
        L2a:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L32:
            int r4 = br.com.xpinc.stock.searchasset.DataBinderMapperImpl.ColorUtils
            int r4 = r4 + 99
            int r5 = r4 % 128
            br.com.xpinc.stock.searchasset.DataBinderMapperImpl.FlutterError = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 != 0) goto L42
            r4 = 82
            int r4 = r4 / 0
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.searchasset.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 93;
        FlutterError = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                IsEnabledMessage.get(i);
                obj.hashCode();
                throw null;
            }
            if (IsEnabledMessage.get(i) > 0) {
                int i6 = FlutterError + 57;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i8 = ColorUtils + 73;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 ? str != null : str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i4 = i2 + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = ColorUtils + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(30);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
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
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(15);
            IsEnabledMessage = sparseArray;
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
            int i = FlutterError + 15;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        static final HashMap<String, Integer> IsEnabledMessage = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 79;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
