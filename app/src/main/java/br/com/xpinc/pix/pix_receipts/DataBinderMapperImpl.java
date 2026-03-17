package br.com.xpinc.pix.pix_receipts;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_receipts.databinding.ActivityPixPendingReceiptBindingImpl;
import br.com.xpinc.pix.pix_receipts.databinding.ActivityPixReceiptExpandedBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessage, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        int i = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        if (i3 > 0) {
            int i4 = ColorUtils + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i6 = FlutterError + 43;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 != 0 ? i3 == 1 : i3 == 0) {
                if ("layout/activity_pix_pending_receipt_0".equals(tag)) {
                    return new ActivityPixPendingReceiptBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_pix_pending_receipt is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                int i8 = i7 + 61;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    "layout/activity_pix_receipt_expanded_0".equals(tag);
                    throw null;
                }
                if (!"layout/activity_pix_receipt_expanded_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for activity_pix_receipt_expanded is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                ActivityPixReceiptExpandedBindingImpl activityPixReceiptExpandedBindingImpl = new ActivityPixReceiptExpandedBindingImpl(dataBindingComponent, view);
                int i9 = ColorUtils + 41;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    return activityPixReceiptExpandedBindingImpl;
                }
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr == null) {
            return null;
        }
        int i3 = FlutterError + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 7 / 0;
            if (viewArr.length == 0) {
                return null;
            }
        } else if (viewArr.length == 0) {
            return null;
        }
        if (IsEnabledMessage.get(i) <= 0) {
            return null;
        }
        int i5 = FlutterError + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
            if (num == null) {
                return 0;
            }
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return num.intValue();
        }
        int i4 = FlutterError;
        int i5 = i4 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 105;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 77 / 0;
        }
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = FlutterError + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            IsEnabledMessageCompanion = map;
            map.put("layout/activity_pix_pending_receipt_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/activity_pix_receipt_expanded_0", Integer.valueOf(R.layout.FlutterError));
            int i = ColorUtilsCompanion + 121;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 67 / 0;
            }
        }
    }
}
