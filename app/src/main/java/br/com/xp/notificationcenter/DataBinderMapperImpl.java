package br.com.xp.notificationcenter;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = IsEnabledMessage + 121;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessageCompanion.get(i);
            throw null;
        }
        if (IsEnabledMessageCompanion.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 3;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i4 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            if (IsEnabledMessageCompanion.get(i) > 0) {
                int i7 = ColorUtils + 69;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i8 = ColorUtils + 59;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2 != 0 ? 1 : 0;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
        return i4;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 75;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            InnerBrLookup.IsEnabledMessageCompanion.get(i);
            obj.hashCode();
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 93;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 11;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
