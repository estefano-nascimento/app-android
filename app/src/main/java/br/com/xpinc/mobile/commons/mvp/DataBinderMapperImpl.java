package br.com.xpinc.mobile.commons.mvp;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.mvp.databinding.ContainerNewErrorBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        int i = FlutterError + 93;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ColorUtilsCompanion.get(i);
        if (i5 <= 0) {
            return null;
        }
        int i6 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i5 != 1) {
            return null;
        }
        int i8 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        if ("layout/container_new_error_0".equals(tag)) {
            return new ContainerNewErrorBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb = new StringBuilder("The tag for container_new_error is invalid. Received: ");
        sb.append(tag);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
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
            int r0 = br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessage
            int r1 = r0 + 17
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r4
            r2 = 0
            if (r1 != 0) goto L15
            r1 = 97
            int r1 = r1 / r2
            if (r5 == 0) goto L43
            goto L17
        L15:
            if (r5 == 0) goto L43
        L17:
            int r1 = r5.length
            if (r1 == 0) goto L43
            int r0 = r0 + 117
            int r1 = r0 % 128
            br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r4
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.ColorUtilsCompanion
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L43
            int r6 = br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessage
            int r6 = r6 + 11
            int r0 = r6 % 128
            br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessageCompanion = r0
            int r6 = r6 % r4
            r5 = r5[r2]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L3b
            goto L43
        L3b:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L43:
            int r5 = br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r5 + 105
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.IsEnabledMessageCompanion = r6
            int r5 = r5 % r4
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return num.intValue();
        }
        int i5 = 37 / 0;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.FlutterError.get(i);
            int i4 = 36 / 0;
        } else {
            str = InnerBrLookup.FlutterError.get(i);
        }
        int i5 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final SparseArray<String> FlutterError;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 105;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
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
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessage = map;
            map.put("layout/container_new_error_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = ColorUtils + 1;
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
