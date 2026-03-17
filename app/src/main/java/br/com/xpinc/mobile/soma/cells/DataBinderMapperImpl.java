package br.com.xpinc.mobile.soma.cells;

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
    private static final SparseIntArray ColorUtils = new SparseIntArray(0);
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (ColorUtils.get(i) > 0) {
            int i5 = IsEnabledMessage + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                view.getTag();
                obj.hashCode();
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
            int i3 = IsEnabledMessage + 67;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = FlutterError + 121;
        IsEnabledMessage = i5 % 128;
        Object obj = null;
        if (i5 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 == null) goto L8;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.FlutterError
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L14
            if (r4 != 0) goto L12
            goto L16
        L12:
            r2 = 1
            goto L17
        L14:
            if (r4 != 0) goto L17
        L16:
            return r2
        L17:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.InnerLayoutIdLookup.IsEnabledMessage
            java.lang.Object r4 = r1.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L2e
            int r2 = r4.intValue()
            int r4 = br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.FlutterError
            int r4 = r4 + 91
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.IsEnabledMessage = r1
            int r4 = r4 % r0
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = FlutterError + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.IsEnabledMessage.get(i);
            int i4 = 63 / 0;
        } else {
            str = InnerBrLookup.IsEnabledMessage.get(i);
        }
        int i5 = IsEnabledMessage + 111;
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
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int FlutterError = 1;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = FlutterError + 43;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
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
            int i = FlutterError + 31;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 88 / 0;
            }
        }
    }
}
