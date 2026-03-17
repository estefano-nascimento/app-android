package br.com.xp.xpviewcomponents;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.xpviewcomponents.databinding.ViewOrderHeaderBindingImpl;
import br.com.xp.xpviewcomponents.databinding.ViewTooltipXpBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackStub, 1);
        sparseIntArray.put(R.layout.IPostMessageServiceDefault, 2);
        int i = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = FlutterError.get(i);
        if (i5 <= 0) {
            return null;
        }
        int i6 = ColorUtilsCompanion + 21;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i5 == 1) {
            if ("layout/view_order_header_0".equals(tag)) {
                return new ViewOrderHeaderBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb = new StringBuilder("The tag for view_order_header is invalid. Received: ");
            sb.append(tag);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i5 != 2) {
            return null;
        }
        if ("layout/view_tooltip_xp_0".equals(tag)) {
            return new ViewTooltipXpBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb2 = new StringBuilder("The tag for view_tooltip_xp is invalid. Received: ");
        sb2.append(tag);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 73;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (viewArr != null && viewArr.length != 0 && FlutterError.get(i) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iIntValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtils.get(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(3);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "vm");
            sparseArray.put(2, "vo1");
            int i = FlutterError + 113;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            FlutterError = map;
            map.put("layout/view_order_header_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackStub));
            map.put("layout/view_tooltip_xp_0", Integer.valueOf(R.layout.IPostMessageServiceDefault));
            int i = ColorUtilsCompanion + 91;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
