package br.com.xpinc.stock.trading.pretrading;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.pretrading.databinding.OverviewDialogItemLoadingBindingImpl;
import br.com.xpinc.stock.trading.pretrading.databinding.OverviewDialogLoadingBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        int i = FlutterError + 47;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        if (i3 > 0) {
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i6 = IsEnabledMessageCompanion + 67;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0 ? i3 == 1 : i3 == 0) {
                if ("layout/overview_dialog_item_loading_0".equals(tag)) {
                    return new OverviewDialogItemLoadingBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for overview_dialog_item_loading is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if ("layout/overview_dialog_loading_0".equals(tag)) {
                    return new OverviewDialogLoadingBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for overview_dialog_loading is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        int i7 = ColorUtils + 59;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r5, android.view.View[] r6, int r7) {
        /*
            r4 = this;
            r5 = 2
            int r0 = r5 % r5
            int r0 = br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl.ColorUtils
            int r1 = r0 + 63
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r5
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 78
            int r1 = r1 / r2
            if (r6 == 0) goto L42
            goto L18
        L16:
            if (r6 == 0) goto L42
        L18:
            int r0 = r0 + 1
            int r1 = r0 % 128
            br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r5
            if (r0 != 0) goto L3d
            int r5 = r6.length
            if (r5 == 0) goto L42
            android.util.SparseIntArray r5 = br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r5.get(r7)
            if (r5 <= 0) goto L42
            r5 = r6[r2]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L35
            goto L42
        L35:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L3d:
            int r5 = r6.length
            r3.hashCode()
            throw r3
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        int i3 = ColorUtils + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            InnerBrLookup.IsEnabledMessageCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = FlutterError + 61;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            ColorUtils = map;
            map.put("layout/overview_dialog_item_loading_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/overview_dialog_loading_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
