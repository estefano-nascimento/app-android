package br.com.xpinc.stock.commonsui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.databinding.ActivityCalendarViewBindingImpl;
import br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBindingImpl;
import br.com.xpinc.stock.commonsui.databinding.ViewLoaderBottomSheetSelectionBindingImpl;
import br.com.xpinc.stock.commonsui.databinding.XpViewCalendarBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 2);
        sparseIntArray.put(R.layout.ToggleMessage, 3);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanion, 4);
        int i = FlutterError + 123;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = ColorUtils + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 1) {
                if (!"layout/activity_calendar_view_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for activity_calendar_view is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                ActivityCalendarViewBindingImpl activityCalendarViewBindingImpl = new ActivityCalendarViewBindingImpl(dataBindingComponent, view);
                int i6 = IsEnabledMessage + 85;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return activityCalendarViewBindingImpl;
                }
                obj.hashCode();
                throw null;
            }
            if (i3 == 2) {
                if ("layout/view_calendar_item_0".equals(tag)) {
                    return new ViewCalendarItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for view_calendar_item is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i3 == 3) {
                if ("layout/view_loader_bottom_sheet_selection_0".equals(tag)) {
                    return new ViewLoaderBottomSheetSelectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for view_loader_bottom_sheet_selection is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            int i7 = ColorUtils + 63;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            if (i3 == 4) {
                if ("layout/xp_view_calendar_0".equals(tag)) {
                    return new XpViewCalendarBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for xp_view_calendar is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr == null) {
            return null;
        }
        int i3 = ColorUtils + 71;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i6 = i4 + 67;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        if (ColorUtilsCompanion.get(i) <= 0) {
            return null;
        }
        int i8 = ColorUtils + 117;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 ? str != null : str != null) {
            Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
            int iIntValue = num != null ? num.intValue() : 0;
            int i4 = IsEnabledMessage + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iIntValue;
        }
        int i6 = i2 + 105;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = IsEnabledMessage + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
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
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            FlutterError = sparseArray;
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
            int i = ColorUtilsCompanion + 113;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(4);
            ColorUtils = map;
            map.put("layout/activity_calendar_view_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/view_calendar_item_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/view_loader_bottom_sheet_selection_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/xp_view_calendar_0", Integer.valueOf(R.layout.WakelockPlusApiCompanion));
            int i = FlutterError + 17;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
