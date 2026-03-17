package br.com.xpinc.deeplinkhandler;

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
    private static final SparseIntArray ColorUtilsCompanion = new SparseIntArray(0);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = FlutterError + 45;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 66 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            ColorUtilsCompanion.get(i);
            throw null;
        }
        if (ColorUtilsCompanion.get(i) > 0) {
            int i4 = ColorUtils + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 31;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (viewArr == null || viewArr.length == 0) {
            return null;
        }
        int i6 = i4 + 81;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 70 / 0;
            if (ColorUtilsCompanion.get(i) <= 0) {
                return null;
            }
        } else if (ColorUtilsCompanion.get(i) <= 0) {
            return null;
        }
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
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
            int r1 = br.com.xpinc.deeplinkhandler.DataBinderMapperImpl.ColorUtils
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xpinc.deeplinkhandler.DataBinderMapperImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L1e
        L14:
            if (r5 != 0) goto L1e
        L16:
            int r1 = r1 + 59
            int r5 = r1 % 128
            br.com.xpinc.deeplinkhandler.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r1 = r1 % r0
            return r3
        L1e:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = br.com.xpinc.deeplinkhandler.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtilsCompanion
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2c
            int r3 = r5.intValue()
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.deeplinkhandler.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        if (i4 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = IsEnabledMessage + 105;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> ColorUtilsCompanion = new HashMap<>(0);
        private static int FlutterError;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtils + 105;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }
}
