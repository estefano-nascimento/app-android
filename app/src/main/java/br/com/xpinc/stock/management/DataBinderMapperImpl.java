package br.com.xpinc.stock.management;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.databinding.ActivityOrderpositionOrderatableBindingImpl;
import br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBindingImpl;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionBindingImpl;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionGraphBindingImpl;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionLoadingStateBindingImpl;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionTableBindingImpl;
import br.com.xpinc.stock.management.databinding.IncludeStockPositionEmptyStateBindingImpl;
import br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl;
import br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateGraphBindingImpl;
import br.com.xpinc.stock.management.databinding.IncludeStockPositionFooterBindingImpl;
import br.com.xpinc.stock.management.databinding.IncludeStockPositionHeaderBindingImpl;
import br.com.xpinc.stock.management.databinding.ViewPositionDiaologDescriptionBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.ColorUtils, 3);
        sparseIntArray.put(R.layout.WakelockPlusApi, 4);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanion, 5);
        sparseIntArray.put(R.layout.ToggleMessage, 6);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.layout.Messages_gKt, 8);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, 9);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanioncodec2, 10);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 11);
        sparseIntArray.put(R.layout.ICustomTabsCallback, 12);
        int i = ColorUtils + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError.get(i);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        switch (i3) {
            case 1:
                if (!"layout/activity_orderposition_orderatable_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for activity_orderposition_orderatable is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                ActivityOrderpositionOrderatableBindingImpl activityOrderpositionOrderatableBindingImpl = new ActivityOrderpositionOrderatableBindingImpl(dataBindingComponent, view);
                int i6 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return activityOrderpositionOrderatableBindingImpl;
            case 2:
                if ("layout/activity_stock_position_faq_0".equals(tag)) {
                    return new ActivityStockPositionFaqBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_stock_position_faq is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            case 3:
                if ("layout/fragment_stock_position_0".equals(tag)) {
                    return new FragmentStockPositionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for fragment_stock_position is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            case 4:
                if ("layout/fragment_stock_position_graph_0".equals(tag)) {
                    return new FragmentStockPositionGraphBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for fragment_stock_position_graph is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            case 5:
                if ("layout/fragment_stock_position_loading_state_0".equals(tag)) {
                    return new FragmentStockPositionLoadingStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for fragment_stock_position_loading_state is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if ("layout/fragment_stock_position_table_0".equals(tag)) {
                    return new FragmentStockPositionTableBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb6 = new StringBuilder("The tag for fragment_stock_position_table is invalid. Received: ");
                sb6.append(tag);
                throw new IllegalArgumentException(sb6.toString());
            case 7:
                if ("layout/include_stock_position_empty_state_0".equals(tag)) {
                    return new IncludeStockPositionEmptyStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb7 = new StringBuilder("The tag for include_stock_position_empty_state is invalid. Received: ");
                sb7.append(tag);
                throw new IllegalArgumentException(sb7.toString());
            case 8:
                if ("layout/include_stock_position_error_state_0".equals(tag)) {
                    return new IncludeStockPositionErrorStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb8 = new StringBuilder("The tag for include_stock_position_error_state is invalid. Received: ");
                sb8.append(tag);
                throw new IllegalArgumentException(sb8.toString());
            case 9:
                if ("layout/include_stock_position_error_state_graph_0".equals(tag)) {
                    return new IncludeStockPositionErrorStateGraphBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb9 = new StringBuilder("The tag for include_stock_position_error_state_graph is invalid. Received: ");
                sb9.append(tag);
                throw new IllegalArgumentException(sb9.toString());
            case 10:
                if ("layout/include_stock_position_footer_0".equals(tag)) {
                    return new IncludeStockPositionFooterBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb10 = new StringBuilder("The tag for include_stock_position_footer is invalid. Received: ");
                sb10.append(tag);
                throw new IllegalArgumentException(sb10.toString());
            case 11:
                if ("layout/include_stock_position_header_0".equals(tag)) {
                    return new IncludeStockPositionHeaderBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb11 = new StringBuilder("The tag for include_stock_position_header is invalid. Received: ");
                sb11.append(tag);
                throw new IllegalArgumentException(sb11.toString());
            case 12:
                if ("layout/view_position_diaolog_description_0".equals(tag)) {
                    return new ViewPositionDiaologDescriptionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb12 = new StringBuilder("The tag for view_position_diaolog_description is invalid. Received: ");
                sb12.append(tag);
                throw new IllegalArgumentException(sb12.toString());
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (viewArr.length != 0) {
                int i6 = i3 + 97;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    if (FlutterError.get(i) > 0 && viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                } else {
                    FlutterError.get(i);
                    obj.hashCode();
                    throw null;
                }
            }
        }
        int i7 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 59 / 0;
        }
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
            int r1 = br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessage
            int r2 = r1 + 83
            int r3 = r2 % 128
            br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L2c
        L14:
            if (r5 != 0) goto L2c
        L16:
            int r5 = r1 + 21
            int r2 = r5 % 128
            br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r5 = r5 % r0
            int r1 = r1 + 53
            int r5 = r1 % 128
            br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L27
            return r3
        L27:
            r5 = 0
            r5.hashCode()
            throw r5
        L2c:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.stock.management.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtilsCompanion
            java.lang.Object r5 = r1.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L3a
            int r3 = r5.intValue()
        L3a:
            int r5 = br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 17
            int r1 = r5 % 128
            br.com.xpinc.stock.management.DataBinderMapperImpl.IsEnabledMessage = r1
            int r5 = r5 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(13);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "clickCardControl");
            sparseArray.put(4, "contract");
            sparseArray.put(5, "control");
            sparseArray.put(6, TtmlNode.END);
            sparseArray.put(7, "indexListener");
            sparseArray.put(8, "start");
            sparseArray.put(9, "text");
            sparseArray.put(10, "viewmodel");
            sparseArray.put(11, "vm");
            sparseArray.put(12, "vo");
            int i = FlutterError + 121;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(12);
            ColorUtilsCompanion = map;
            map.put("layout/activity_orderposition_orderatable_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_stock_position_faq_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/fragment_stock_position_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/fragment_stock_position_graph_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/fragment_stock_position_loading_state_0", Integer.valueOf(R.layout.WakelockPlusApiCompanion));
            map.put("layout/fragment_stock_position_table_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/include_stock_position_empty_state_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/include_stock_position_error_state_0", Integer.valueOf(R.layout.Messages_gKt));
            map.put("layout/include_stock_position_error_state_graph_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0));
            map.put("layout/include_stock_position_footer_0", Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2));
            map.put("layout/include_stock_position_header_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/view_position_diaolog_description_0", Integer.valueOf(R.layout.ICustomTabsCallback));
            int i = ColorUtils + 27;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 64 / 0;
            }
        }
    }
}
