package br.com.xpinc.pix.withdraw;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawLandingInfoBindingImpl;
import br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawPlacesBindingImpl;
import br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawSearchBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        int i = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 97 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            ColorUtilsCompanion.get(i);
            throw null;
        }
        int i4 = ColorUtilsCompanion.get(i);
        if (i4 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i4 == 1) {
                if ("layout/activity_pix_withdraw_landing_info_0".equals(tag)) {
                    return new ActivityPixWithdrawLandingInfoBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_pix_withdraw_landing_info is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i4 == 2) {
                if ("layout/activity_pix_withdraw_places_0".equals(tag)) {
                    return new ActivityPixWithdrawPlacesBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_pix_withdraw_places is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            }
            if (i4 == 3) {
                int i5 = ColorUtils + 91;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    "layout/activity_pix_withdraw_search_0".equals(tag);
                    throw null;
                }
                if ("layout/activity_pix_withdraw_search_0".equals(tag)) {
                    return new ActivityPixWithdrawSearchBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for activity_pix_withdraw_search is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
        }
        int i6 = ColorUtils + 37;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr == null) {
            return null;
        }
        int i6 = i3 + 109;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i8 = i3 + 89;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        if (ColorUtilsCompanion.get(i) <= 0) {
            return null;
        }
        int i10 = ColorUtils + 25;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0 ? str == null : str == null) {
            int i4 = i3 + 85;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i6 = ColorUtils + 117;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 73 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = ColorUtils + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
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
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessageCompanion = 1;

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
            int i = IsEnabledMessageCompanion + 59;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            ColorUtilsCompanion = map;
            map.put("layout/activity_pix_withdraw_landing_info_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/activity_pix_withdraw_places_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_pix_withdraw_search_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = ColorUtils + 69;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
