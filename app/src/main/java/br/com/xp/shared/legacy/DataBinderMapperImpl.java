package br.com.xp.shared.legacy;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.shared.legacy.databinding.ContainerNewErrorBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        int i = IsEnabledMessage + 3;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = IsEnabledMessageCompanion.get(i);
        Object obj = null;
        if (i5 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i5 == 1) {
                int i6 = ColorUtils + 107;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    "layout/container_new_error_0".equals(tag);
                    obj.hashCode();
                    throw null;
                }
                if ("layout/container_new_error_0".equals(tag)) {
                    return new ContainerNewErrorBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for container_new_error is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int i7 = FlutterError + 9;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = FlutterError + 63;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                IsEnabledMessageCompanion.get(i);
                throw null;
            }
            if (IsEnabledMessageCompanion.get(i) > 0) {
                int i4 = FlutterError + 19;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i5 = FlutterError + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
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
            int r1 = br.com.xp.shared.legacy.DataBinderMapperImpl.FlutterError
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.shared.legacy.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L22
        L14:
            if (r5 != 0) goto L22
        L16:
            int r2 = r2 + 67
            int r5 = r2 % 128
            br.com.xp.shared.legacy.DataBinderMapperImpl.FlutterError = r5
            int r2 = r2 % r0
            if (r2 != 0) goto L20
            return r3
        L20:
            r5 = 0
            throw r5
        L22:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xp.shared.legacy.DataBinderMapperImpl.InnerLayoutIdLookup.FlutterError
            java.lang.Object r5 = r1.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L39
            int r3 = r5.intValue()
            int r5 = br.com.xp.shared.legacy.DataBinderMapperImpl.ColorUtils
            int r5 = r5 + 81
            int r1 = r5 % 128
            br.com.xp.shared.legacy.DataBinderMapperImpl.FlutterError = r1
            int r5 = r5 % r0
        L39:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.legacy.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = FlutterError + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.feedback.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.mygoalprojection.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 7 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            FlutterError = map;
            map.put("layout/container_new_error_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = IsEnabledMessage + 105;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
