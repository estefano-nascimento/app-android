package br.com.xpinc.stock.dynamic;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.databinding.ItemSimpleLinearHorizontalBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewActionSwipeStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicBookTradingItemStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicExchangeItemStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsHeaderStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsIconItemStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsItemStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionsFilterVmStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicSelectableDatabindingTextViewStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicUnderButtonDataBindingStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicWatchlistEmptyStateBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewFooterItemStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBindingImpl;
import br.com.xpinc.stock.dynamic.databinding.ViewXpbuttonStockBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(16);
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.ColorUtils, 2);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 3);
        sparseIntArray.put(R.layout.IsEnabledMessage, 4);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 5);
        sparseIntArray.put(R.layout.Messages_gKt, 6);
        sparseIntArray.put(R.layout.WakelockPlusApi, 7);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanion, 8);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 9);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, 10);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanioncodec2, 11);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 12);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, 13);
        sparseIntArray.put(R.layout.ArtificialStackFrames, 14);
        sparseIntArray.put(R.layout.ICustomTabsCallback, 15);
        sparseIntArray.put(R.layout._CREATION, 16);
        int i = IsEnabledMessage + 9;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion.get(i);
        if (i3 <= 0) {
            return null;
        }
        int i4 = FlutterError + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i3) {
            case 1:
                if ("layout/item_simple_linear_horizontal_0".equals(tag)) {
                    return new ItemSimpleLinearHorizontalBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for item_simple_linear_horizontal is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            case 2:
                if (!"layout/view_action_swipe_stock_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for view_action_swipe_stock is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                ViewActionSwipeStockBindingImpl viewActionSwipeStockBindingImpl = new ViewActionSwipeStockBindingImpl(dataBindingComponent, view);
                int i6 = FlutterError + 33;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return viewActionSwipeStockBindingImpl;
            case 3:
                if ("layout/view_dynamic_book_trading_item_stock_0".equals(tag)) {
                    return new ViewDynamicBookTradingItemStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for view_dynamic_book_trading_item_stock is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            case 4:
                if (!"layout/view_dynamic_card_swipe_stock_0".equals(tag)) {
                    StringBuilder sb4 = new StringBuilder("The tag for view_dynamic_card_swipe_stock is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                }
                ViewDynamicCardSwipeStockBindingImpl viewDynamicCardSwipeStockBindingImpl = new ViewDynamicCardSwipeStockBindingImpl(dataBindingComponent, view);
                int i8 = ColorUtilsCompanion + 109;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return viewDynamicCardSwipeStockBindingImpl;
            case 5:
                if ("layout/view_dynamic_exchange_item_stock_0".equals(tag)) {
                    return new ViewDynamicExchangeItemStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for view_dynamic_exchange_item_stock is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if ("layout/view_dynamic_news_header_stock_0".equals(tag)) {
                    return new ViewDynamicNewsHeaderStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb6 = new StringBuilder("The tag for view_dynamic_news_header_stock is invalid. Received: ");
                sb6.append(tag);
                throw new IllegalArgumentException(sb6.toString());
            case 7:
                if ("layout/view_dynamic_news_icon_item_stock_0".equals(tag)) {
                    return new ViewDynamicNewsIconItemStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb7 = new StringBuilder("The tag for view_dynamic_news_icon_item_stock is invalid. Received: ");
                sb7.append(tag);
                throw new IllegalArgumentException(sb7.toString());
            case 8:
                if ("layout/view_dynamic_news_item_stock_0".equals(tag)) {
                    return new ViewDynamicNewsItemStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb8 = new StringBuilder("The tag for view_dynamic_news_item_stock is invalid. Received: ");
                sb8.append(tag);
                throw new IllegalArgumentException(sb8.toString());
            case 9:
                if ("layout/view_dynamic_option_preview_with_button_stock_0".equals(tag)) {
                    return new ViewDynamicOptionPreviewWithButtonStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb9 = new StringBuilder("The tag for view_dynamic_option_preview_with_button_stock is invalid. Received: ");
                sb9.append(tag);
                throw new IllegalArgumentException(sb9.toString());
            case 10:
                if (!"layout/view_dynamic_options_filter_vm_stock_0".equals(tag)) {
                    StringBuilder sb10 = new StringBuilder("The tag for view_dynamic_options_filter_vm_stock is invalid. Received: ");
                    sb10.append(tag);
                    throw new IllegalArgumentException(sb10.toString());
                }
                ViewDynamicOptionsFilterVmStockBindingImpl viewDynamicOptionsFilterVmStockBindingImpl = new ViewDynamicOptionsFilterVmStockBindingImpl(dataBindingComponent, view);
                int i10 = ColorUtilsCompanion + 119;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                return viewDynamicOptionsFilterVmStockBindingImpl;
            case 11:
                if ("layout/view_dynamic_selectable_databinding_text_view_stock_0".equals(tag)) {
                    return new ViewDynamicSelectableDatabindingTextViewStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb11 = new StringBuilder("The tag for view_dynamic_selectable_databinding_text_view_stock is invalid. Received: ");
                sb11.append(tag);
                throw new IllegalArgumentException(sb11.toString());
            case 12:
                if ("layout/view_dynamic_under_button_data_binding_stock_0".equals(tag)) {
                    return new ViewDynamicUnderButtonDataBindingStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb12 = new StringBuilder("The tag for view_dynamic_under_button_data_binding_stock is invalid. Received: ");
                sb12.append(tag);
                throw new IllegalArgumentException(sb12.toString());
            case 13:
                if ("layout/view_dynamic_watchlist_empty_state_0".equals(tag)) {
                    return new ViewDynamicWatchlistEmptyStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb13 = new StringBuilder("The tag for view_dynamic_watchlist_empty_state is invalid. Received: ");
                sb13.append(tag);
                throw new IllegalArgumentException(sb13.toString());
            case 14:
                if ("layout/view_footer_item_stock_0".equals(tag)) {
                    return new ViewFooterItemStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb14 = new StringBuilder("The tag for view_footer_item_stock is invalid. Received: ");
                sb14.append(tag);
                throw new IllegalArgumentException(sb14.toString());
            case 15:
                if ("layout/view_xp_underline_button_stock_0".equals(tag)) {
                    return new ViewXpUnderlineButtonStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb15 = new StringBuilder("The tag for view_xp_underline_button_stock is invalid. Received: ");
                sb15.append(tag);
                throw new IllegalArgumentException(sb15.toString());
            case 16:
                if ("layout/view_xpbutton_stock_0".equals(tag)) {
                    return new ViewXpbuttonStockBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb16 = new StringBuilder("The tag for view_xpbutton_stock is invalid. Received: ");
                sb16.append(tag);
                throw new IllegalArgumentException(sb16.toString());
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 69;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i4 + 47;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i9 = i7 + 67;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 6 / 0;
            if (IsEnabledMessageCompanion.get(i) <= 0) {
                return null;
            }
        } else if (IsEnabledMessageCompanion.get(i) <= 0) {
            return null;
        }
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 119;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = ColorUtilsCompanion + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 111;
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
            SparseArray<String> sparseArray = new SparseArray<>(7);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "clickCardControl");
            sparseArray.put(3, "contract");
            sparseArray.put(4, "control");
            sparseArray.put(5, "viewmodel");
            sparseArray.put(6, "vo");
            int i = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(16);
            IsEnabledMessage = map;
            map.put("layout/item_simple_linear_horizontal_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/view_action_swipe_stock_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/view_dynamic_book_trading_item_stock_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/view_dynamic_card_swipe_stock_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/view_dynamic_exchange_item_stock_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/view_dynamic_news_header_stock_0", Integer.valueOf(R.layout.Messages_gKt));
            map.put("layout/view_dynamic_news_icon_item_stock_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/view_dynamic_news_item_stock_0", Integer.valueOf(R.layout.WakelockPlusApiCompanion));
            map.put("layout/view_dynamic_option_preview_with_button_stock_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/view_dynamic_options_filter_vm_stock_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0));
            map.put("layout/view_dynamic_selectable_databinding_text_view_stock_0", Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2));
            map.put("layout/view_dynamic_under_button_data_binding_stock_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/view_dynamic_watchlist_empty_state_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1));
            map.put("layout/view_footer_item_stock_0", Integer.valueOf(R.layout.ArtificialStackFrames));
            map.put("layout/view_xp_underline_button_stock_0", Integer.valueOf(R.layout.ICustomTabsCallback));
            map.put("layout/view_xpbutton_stock_0", Integer.valueOf(R.layout._CREATION));
            int i = ColorUtils + 101;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 72 / 0;
            }
        }
    }
}
