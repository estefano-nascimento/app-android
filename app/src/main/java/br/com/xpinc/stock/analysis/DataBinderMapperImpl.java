package br.com.xpinc.stock.analysis;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.databinding.ActivityAddSymbolBindingImpl;
import br.com.xpinc.stock.analysis.databinding.ActivityCreateTradeListBindingImpl;
import br.com.xpinc.stock.analysis.databinding.ActivityRenameTradeListBindingImpl;
import br.com.xpinc.stock.analysis.databinding.ActivityWatchlistOrdinationBindingImpl;
import br.com.xpinc.stock.analysis.databinding.FragmentNewWatchlistNameBindingImpl;
import br.com.xpinc.stock.analysis.databinding.FragmentSymbolSearchBindingImpl;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBindingImpl;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBindingImpl;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetListButtonBindingImpl;
import br.com.xpinc.stock.analysis.databinding.ViewItemStockWatchlistBindingImpl;
import br.com.xpinc.stock.analysis.databinding.ViewWatchlistsBottomSheetBindingImpl;
import br.com.xpinc.stock.analysis.databinding.WatchlistFragmentLoadingStateBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.layout.FlutterError, 3);
        sparseIntArray.put(R.layout.ColorUtils, 4);
        sparseIntArray.put(R.layout.IsEnabledMessage, 5);
        sparseIntArray.put(R.layout.WakelockPlusApi, 6);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanion, 7);
        sparseIntArray.put(R.layout.ToggleMessage, 8);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 9);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 10);
        sparseIntArray.put(R.layout.ArtificialStackFrames, 11);
        sparseIntArray.put(R.layout.CoroutineDebuggingKt, 12);
        int i = FlutterError + 119;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = ColorUtilsCompanion + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            switch (i3) {
                case 1:
                    if ("layout/activity_add_symbol_0".equals(tag)) {
                        return new ActivityAddSymbolBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb = new StringBuilder("The tag for activity_add_symbol is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                case 2:
                    if ("layout/activity_create_trade_list_0".equals(tag)) {
                        return new ActivityCreateTradeListBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb2 = new StringBuilder("The tag for activity_create_trade_list is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                case 3:
                    if ("layout/activity_rename_trade_list_0".equals(tag)) {
                        return new ActivityRenameTradeListBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb3 = new StringBuilder("The tag for activity_rename_trade_list is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                case 4:
                    if ("layout/activity_watchlist_ordination_0".equals(tag)) {
                        return new ActivityWatchlistOrdinationBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb4 = new StringBuilder("The tag for activity_watchlist_ordination is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                case 5:
                    if (!"layout/fragment_new_watchlist_name_0".equals(tag)) {
                        StringBuilder sb5 = new StringBuilder("The tag for fragment_new_watchlist_name is invalid. Received: ");
                        sb5.append(tag);
                        throw new IllegalArgumentException(sb5.toString());
                    }
                    FragmentNewWatchlistNameBindingImpl fragmentNewWatchlistNameBindingImpl = new FragmentNewWatchlistNameBindingImpl(dataBindingComponent, view);
                    int i5 = ColorUtilsCompanion + 61;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return fragmentNewWatchlistNameBindingImpl;
                case 6:
                    if ("layout/fragment_symbol_search_0".equals(tag)) {
                        return new FragmentSymbolSearchBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb6 = new StringBuilder("The tag for fragment_symbol_search is invalid. Received: ");
                    sb6.append(tag);
                    throw new IllegalArgumentException(sb6.toString());
                case 7:
                    if ("layout/fragment_watchlist_0".equals(tag)) {
                        return new FragmentWatchlistBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb7 = new StringBuilder("The tag for fragment_watchlist is invalid. Received: ");
                    sb7.append(tag);
                    throw new IllegalArgumentException(sb7.toString());
                case 8:
                    if ("layout/fragment_watchlists_bottom_sheet_0".equals(tag)) {
                        return new FragmentWatchlistsBottomSheetBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb8 = new StringBuilder("The tag for fragment_watchlists_bottom_sheet is invalid. Received: ");
                    sb8.append(tag);
                    throw new IllegalArgumentException(sb8.toString());
                case 9:
                    if (!"layout/fragment_watchlists_bottom_sheet_list_button_0".equals(tag)) {
                        StringBuilder sb9 = new StringBuilder("The tag for fragment_watchlists_bottom_sheet_list_button is invalid. Received: ");
                        sb9.append(tag);
                        throw new IllegalArgumentException(sb9.toString());
                    }
                    FragmentWatchlistsBottomSheetListButtonBindingImpl fragmentWatchlistsBottomSheetListButtonBindingImpl = new FragmentWatchlistsBottomSheetListButtonBindingImpl(dataBindingComponent, view);
                    int i7 = ColorUtilsCompanion + 21;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        return fragmentWatchlistsBottomSheetListButtonBindingImpl;
                    }
                    throw null;
                case 10:
                    if ("layout/view_item_stock_watchlist_0".equals(tag)) {
                        return new ViewItemStockWatchlistBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb10 = new StringBuilder("The tag for view_item_stock_watchlist is invalid. Received: ");
                    sb10.append(tag);
                    throw new IllegalArgumentException(sb10.toString());
                case 11:
                    if ("layout/view_watchlists_bottom_sheet_0".equals(tag)) {
                        return new ViewWatchlistsBottomSheetBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb11 = new StringBuilder("The tag for view_watchlists_bottom_sheet is invalid. Received: ");
                    sb11.append(tag);
                    throw new IllegalArgumentException(sb11.toString());
                case 12:
                    if ("layout/watchlist_fragment_loading_state_0".equals(tag)) {
                        return new WatchlistFragmentLoadingStateBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb12 = new StringBuilder("The tag for watchlist_fragment_loading_state is invalid. Received: ");
                    sb12.append(tag);
                    throw new IllegalArgumentException(sb12.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
            if (viewArr == null) {
                return null;
            }
        } else if (viewArr == null) {
            return null;
        }
        if (viewArr.length == 0 || IsEnabledMessage.get(i) <= 0) {
            return null;
        }
        int i5 = ColorUtilsCompanion + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            if (viewArr[1].getTag() != null) {
                return null;
            }
        } else if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = ColorUtils + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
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
        int i3 = ColorUtils + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.IsEnabledMessageCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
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
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(17);
            IsEnabledMessageCompanion = sparseArray;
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
            int i = IsEnabledMessage + 121;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(12);
            ColorUtilsCompanion = map;
            map.put("layout/activity_add_symbol_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_create_trade_list_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/activity_rename_trade_list_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/activity_watchlist_ordination_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/fragment_new_watchlist_name_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_symbol_search_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/fragment_watchlist_0", Integer.valueOf(R.layout.WakelockPlusApiCompanion));
            map.put("layout/fragment_watchlists_bottom_sheet_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/fragment_watchlists_bottom_sheet_list_button_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/view_item_stock_watchlist_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/view_watchlists_bottom_sheet_0", Integer.valueOf(R.layout.ArtificialStackFrames));
            map.put("layout/watchlist_fragment_loading_state_0", Integer.valueOf(R.layout.CoroutineDebuggingKt));
            int i = ColorUtils + 1;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
