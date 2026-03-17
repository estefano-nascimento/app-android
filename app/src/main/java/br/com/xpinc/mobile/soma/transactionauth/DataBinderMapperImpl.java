package br.com.xpinc.mobile.soma.transactionauth;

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
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessage + 101;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (FlutterError.get(i) > 0) {
            int i5 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i7 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 72 / 0;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View[] r4, int r5) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            if (r4 == 0) goto L3f
            int r0 = br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.ColorUtilsCompanion
            int r0 = r0 + 25
            int r1 = r0 % 128
            br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r3
            int r0 = r4.length
            if (r0 == 0) goto L3f
            int r1 = r1 + 115
            int r0 = r1 % 128
            br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.ColorUtilsCompanion = r0
            int r1 = r1 % r3
            r0 = 0
            if (r1 != 0) goto L26
            android.util.SparseIntArray r1 = br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.FlutterError
            int r5 = r1.get(r5)
            r1 = 3
            int r1 = r1 / r0
            if (r5 <= 0) goto L3f
            goto L2e
        L26:
            android.util.SparseIntArray r1 = br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.FlutterError
            int r5 = r1.get(r5)
            if (r5 <= 0) goto L3f
        L2e:
            r4 = r4[r0]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L37
            goto L3f
        L37:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L3f:
            int r4 = br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.ColorUtilsCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2 != 0 ? 1 : 0;
            int i5 = i3 + 89;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtils + 73;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 84 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion = new HashMap<>(0);
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 101;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
