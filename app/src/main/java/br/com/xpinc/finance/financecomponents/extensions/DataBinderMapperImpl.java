package br.com.xpinc.finance.financecomponents.extensions;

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
    private static final SparseIntArray ColorUtilsCompanion = new SparseIntArray(0);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = FlutterError + 89;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 79 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        if (ColorUtilsCompanion.get(i) > 0) {
            int i3 = ColorUtils + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = ColorUtils + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i6 = i4 + 17;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                ColorUtilsCompanion.get(i);
                throw null;
            }
            if (ColorUtilsCompanion.get(i) > 0) {
                int i7 = ColorUtils + 25;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 49;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num != null) {
            int i6 = ColorUtils + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iIntValue = num.intValue();
        }
        int i8 = IsEnabledMessageCompanion + 31;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
            int i4 = 66 / 0;
        } else {
            str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        }
        int i5 = ColorUtils + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = FlutterError + 113;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 45;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
