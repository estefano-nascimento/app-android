package br.com.xpinc.stock.home.investment;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        int i = ColorUtils + 63;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        if (i3 > 0) {
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i6 = IsEnabledMessage + 5;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (i3 == 1) {
                if ("layout/investment_watchlist_selection_0".equals(tag)) {
                    return new InvestmentWatchlistSelectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for investment_watchlist_selection is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int i8 = FlutterError + 11;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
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
            int r0 = br.com.xpinc.stock.home.investment.DataBinderMapperImpl.FlutterError
            int r0 = r0 + 67
            int r1 = r0 % 128
            br.com.xpinc.stock.home.investment.DataBinderMapperImpl.IsEnabledMessage = r1
            int r0 = r0 % r4
            r2 = 0
            if (r0 != 0) goto L44
            if (r5 == 0) goto L43
            int r0 = r5.length
            if (r0 == 0) goto L43
            int r1 = r1 + 63
            int r0 = r1 % 128
            br.com.xpinc.stock.home.investment.DataBinderMapperImpl.FlutterError = r0
            int r1 = r1 % r4
            r4 = 0
            if (r1 != 0) goto L2a
            android.util.SparseIntArray r0 = br.com.xpinc.stock.home.investment.DataBinderMapperImpl.ColorUtilsCompanion
            int r6 = r0.get(r6)
            r0 = 92
            int r0 = r0 / r4
            if (r6 <= 0) goto L43
            goto L32
        L2a:
            android.util.SparseIntArray r0 = br.com.xpinc.stock.home.investment.DataBinderMapperImpl.ColorUtilsCompanion
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L43
        L32:
            r4 = r5[r4]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L3b
            goto L43
        L3b:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L43:
            return r2
        L44:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int iIntValue = 0;
        if (i2 % 2 == 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i3 = FlutterError + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = FlutterError + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.IsEnabledMessage.get(i);
            int i4 = 46 / 0;
        } else {
            str = InnerBrLookup.IsEnabledMessage.get(i);
        }
        int i5 = FlutterError + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(33);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl());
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
        arrayList.add(new br.com.xpinc.stock.searchasset.DataBinderMapperImpl());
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
        int i2 = IsEnabledMessage + 81;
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
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(17);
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
            sparseArray.put(11, "title");
            sparseArray.put(12, "viewmodel");
            sparseArray.put(13, "vm");
            sparseArray.put(14, "vmMain");
            sparseArray.put(15, "vo");
            sparseArray.put(16, "wd");
            int i = FlutterError + 59;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtilsCompanion = map;
            map.put("layout/investment_watchlist_selection_0", Integer.valueOf(R.layout.ColorUtils));
            int i = IsEnabledMessageCompanion + 29;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 54 / 0;
            }
        }
    }
}
