package br.com.xp.selectionfilter;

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
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (FlutterError.get(i) > 0) {
            int i5 = ColorUtils + 95;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                view.getTag();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if (viewArr.length != 0) {
                int i6 = i3 + 35;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    FlutterError.get(i);
                    throw null;
                }
                if (FlutterError.get(i) > 0) {
                    int i7 = ColorUtils + 1;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    if (viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 113;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = ColorUtilsCompanion + 89;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.ColorUtils.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtils.get(i);
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(16);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "actionControl");
            sparseArray.put(3, "adapter");
            sparseArray.put(4, "barChatAdapter");
            sparseArray.put(5, "clickCardControl");
            sparseArray.put(6, "contract");
            sparseArray.put(7, "control");
            sparseArray.put(8, "dynamic");
            sparseArray.put(9, "indexerChangeListener");
            sparseArray.put(10, "renderer");
            sparseArray.put(11, "riskColor");
            sparseArray.put(12, "textSelectedListener");
            sparseArray.put(13, "vm");
            sparseArray.put(14, "vo");
            sparseArray.put(15, "vo1");
            int i = IsEnabledMessage + 123;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 75;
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
