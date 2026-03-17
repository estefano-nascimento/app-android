package br.com.xpinc.finance.transference.scheduled_list;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.scheduled_list.databinding.ActivityTransferenceScheduledListBindingImpl;
import br.com.xpinc.finance.transference.scheduled_list.databinding.ItemTransferenceScheduledListBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        int i = IsEnabledMessage + 45;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = FlutterError.get(i);
        if (i5 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i6 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0 ? i5 == 1 : i5 == 0) {
            if ("layout/activity_transference_scheduled_list_0".equals(tag)) {
                return new ActivityTransferenceScheduledListBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb = new StringBuilder("The tag for activity_transference_scheduled_list is invalid. Received: ");
            sb.append(tag);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i5 != 2) {
            return null;
        }
        if ("layout/item_transference_scheduled_list_0".equals(tag)) {
            return new ItemTransferenceScheduledListBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb2 = new StringBuilder("The tag for item_transference_scheduled_list is invalid. Received: ");
        sb2.append(tag);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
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
            if (r4 == 0) goto L40
            int r0 = br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r0 = r0 + 33
            int r1 = r0 % 128
            br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.ColorUtilsCompanion = r1
            int r0 = r0 % r3
            int r0 = r4.length
            if (r0 == 0) goto L40
            int r1 = r1 + 79
            int r0 = r1 % 128
            br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.IsEnabledMessageCompanion = r0
            int r1 = r1 % r3
            r0 = 0
            if (r1 != 0) goto L27
            android.util.SparseIntArray r1 = br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.FlutterError
            int r5 = r1.get(r5)
            r1 = 73
            int r1 = r1 / r0
            if (r5 <= 0) goto L40
            goto L2f
        L27:
            android.util.SparseIntArray r1 = br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.FlutterError
            int r5 = r1.get(r5)
            if (r5 <= 0) goto L40
        L2f:
            r4 = r4[r0]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L38
            goto L40
        L38:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L40:
            int r4 = br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r4 = r4 + 125
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.ColorUtilsCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(17);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewModel");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = IsEnabledMessage + 11;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            FlutterError = map;
            map.put("layout/activity_transference_scheduled_list_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/item_transference_scheduled_list_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            int i = ColorUtils + 37;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
