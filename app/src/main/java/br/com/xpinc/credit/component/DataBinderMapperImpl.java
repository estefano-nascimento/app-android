package br.com.xpinc.credit.component;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.databinding.ViewBulletBindingImpl;
import br.com.xpinc.credit.component.databinding.ViewContractItemBindingImpl;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyBindingImpl;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyInfoBindingImpl;
import br.com.xpinc.credit.component.databinding.ViewInfoPillBindingImpl;
import br.com.xpinc.credit.component.databinding.ViewLoadingIconButtonBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.ColorUtils, 3);
        sparseIntArray.put(R.layout.IsEnabledMessage, 4);
        sparseIntArray.put(R.layout.WakelockPlusApi, 5);
        sparseIntArray.put(R.layout.ToggleMessage, 6);
        int i = ColorUtilsCompanion + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils.get(i);
        Object obj = null;
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = IsEnabledMessageCompanion + 51;
            int i5 = i4 % 128;
            FlutterError = i5;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            switch (i3) {
                case 1:
                    if ("layout/view_bullet_0".equals(tag)) {
                        return new ViewBulletBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb = new StringBuilder("The tag for view_bullet is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                case 2:
                    if ("layout/view_contract_item_0".equals(tag)) {
                        return new ViewContractItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb2 = new StringBuilder("The tag for view_contract_item is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                case 3:
                    if ("layout/view_contract_item_body_0".equals(tag)) {
                        return new ViewContractItemBodyBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb3 = new StringBuilder("The tag for view_contract_item_body is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                case 4:
                    if (!"layout/view_contract_item_body_info_0".equals(tag)) {
                        StringBuilder sb4 = new StringBuilder("The tag for view_contract_item_body_info is invalid. Received: ");
                        sb4.append(tag);
                        throw new IllegalArgumentException(sb4.toString());
                    }
                    ViewContractItemBodyInfoBindingImpl viewContractItemBodyInfoBindingImpl = new ViewContractItemBodyInfoBindingImpl(dataBindingComponent, view);
                    int i6 = IsEnabledMessageCompanion + 73;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return viewContractItemBodyInfoBindingImpl;
                case 5:
                    if ("layout/view_info_pill_0".equals(tag)) {
                        return new ViewInfoPillBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb5 = new StringBuilder("The tag for view_info_pill is invalid. Received: ");
                    sb5.append(tag);
                    throw new IllegalArgumentException(sb5.toString());
                case 6:
                    if ("layout/view_loading_icon_button_0".equals(tag)) {
                        return new ViewLoadingIconButtonBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb6 = new StringBuilder("The tag for view_loading_icon_button is invalid. Received: ");
                    sb6.append(tag);
                    throw new IllegalArgumentException(sb6.toString());
                default:
                    int i8 = i5 + 103;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    break;
            }
        }
        int i10 = IsEnabledMessageCompanion + 67;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = FlutterError + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i5 = FlutterError + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        if (num != null) {
            int i2 = IsEnabledMessageCompanion + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = num.intValue();
            int i4 = FlutterError + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = FlutterError + 25;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return iIntValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = FlutterError + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            int i = FlutterError + 15;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(6);
            IsEnabledMessage = map;
            map.put("layout/view_bullet_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/view_contract_item_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/view_contract_item_body_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/view_contract_item_body_info_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/view_info_pill_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/view_loading_icon_button_0", Integer.valueOf(R.layout.ToggleMessage));
            int i = ColorUtilsCompanion + 77;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
