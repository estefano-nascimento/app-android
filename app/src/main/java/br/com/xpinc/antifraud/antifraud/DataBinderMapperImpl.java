package br.com.xpinc.antifraud.antifraud;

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
        int i = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            int r0 = br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.ColorUtils
            int r0 = r0 + 103
            int r1 = r0 % 128
            br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.FlutterError = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L1b
            android.util.SparseIntArray r0 = br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r0.get(r5)
            r0 = 93
            int r0 = r0 / 0
            if (r5 <= 0) goto L32
            goto L23
        L1b:
            android.util.SparseIntArray r0 = br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L32
        L23:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L2a
            goto L32
        L2a:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L32:
            int r4 = br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.FlutterError
            int r4 = r4 + 49
            int r5 = r4 % 128
            br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.ColorUtils = r5
            int r4 = r4 % r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = FlutterError + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0) {
                int i5 = FlutterError + 15;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i6 = ColorUtils + 123;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0 ? str == null : str == null) {
            int i4 = i3 + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i6 = ColorUtils + 43;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        String str;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = InnerBrLookup.FlutterError.get(i);
            int i4 = 55 / 0;
        } else {
            str = InnerBrLookup.FlutterError.get(i);
        }
        int i5 = ColorUtils + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessage + 105;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion = new HashMap<>(0);
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 43;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
