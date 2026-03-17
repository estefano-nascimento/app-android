package br.com.xpinc.preferencecenter;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.databinding.ActivityPreferenceCenterChannelsBindingImpl;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterBellBindingImpl;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterChannelBindingImpl;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterDescriptionBindingImpl;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterSingleChannelBindingImpl;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterTitleBindingImpl;
import br.com.xpinc.preferencecenter.databinding.PreferenceCenterCategoriesActivityBindingImpl;
import br.com.xpinc.preferencecenter.databinding.PreferenceCenterInformationActivityBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        sparseIntArray.put(R.layout.ColorUtils, 4);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 5);
        sparseIntArray.put(R.layout.Messages_gKt, 6);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.layout.WakelockPlusApi, 8);
        int i = IsEnabledMessageCompanion + 15;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = FlutterError + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                view.getTag();
                obj.hashCode();
                throw null;
            }
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            switch (i3) {
                case 1:
                    if ("layout/activity_preference_center_channels_0".equals(tag)) {
                        return new ActivityPreferenceCenterChannelsBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb = new StringBuilder("The tag for activity_preference_center_channels is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                case 2:
                    if ("layout/item_preference_center_bell_0".equals(tag)) {
                        return new ItemPreferenceCenterBellBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb2 = new StringBuilder("The tag for item_preference_center_bell is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                case 3:
                    if (!"layout/item_preference_center_channel_0".equals(tag)) {
                        StringBuilder sb3 = new StringBuilder("The tag for item_preference_center_channel is invalid. Received: ");
                        sb3.append(tag);
                        throw new IllegalArgumentException(sb3.toString());
                    }
                    ItemPreferenceCenterChannelBindingImpl itemPreferenceCenterChannelBindingImpl = new ItemPreferenceCenterChannelBindingImpl(dataBindingComponent, view);
                    int i5 = FlutterError + 9;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return itemPreferenceCenterChannelBindingImpl;
                case 4:
                    if ("layout/item_preference_center_description_0".equals(tag)) {
                        return new ItemPreferenceCenterDescriptionBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb4 = new StringBuilder("The tag for item_preference_center_description is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                case 5:
                    if ("layout/item_preference_center_single_channel_0".equals(tag)) {
                        return new ItemPreferenceCenterSingleChannelBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb5 = new StringBuilder("The tag for item_preference_center_single_channel is invalid. Received: ");
                    sb5.append(tag);
                    throw new IllegalArgumentException(sb5.toString());
                case 6:
                    if ("layout/item_preference_center_title_0".equals(tag)) {
                        return new ItemPreferenceCenterTitleBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb6 = new StringBuilder("The tag for item_preference_center_title is invalid. Received: ");
                    sb6.append(tag);
                    throw new IllegalArgumentException(sb6.toString());
                case 7:
                    if ("layout/preference_center_categories_activity_0".equals(tag)) {
                        return new PreferenceCenterCategoriesActivityBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb7 = new StringBuilder("The tag for preference_center_categories_activity is invalid. Received: ");
                    sb7.append(tag);
                    throw new IllegalArgumentException(sb7.toString());
                case 8:
                    if (!"layout/preference_center_information_activity_0".equals(tag)) {
                        StringBuilder sb8 = new StringBuilder("The tag for preference_center_information_activity is invalid. Received: ");
                        sb8.append(tag);
                        throw new IllegalArgumentException(sb8.toString());
                    }
                    PreferenceCenterInformationActivityBindingImpl preferenceCenterInformationActivityBindingImpl = new PreferenceCenterInformationActivityBindingImpl(dataBindingComponent, view);
                    int i7 = FlutterError + 29;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 86 / 0;
                    }
                    return preferenceCenterInformationActivityBindingImpl;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = FlutterError + 73;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (viewArr.length != 0 && IsEnabledMessage.get(i) > 0) {
                int i5 = FlutterError + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i7 = FlutterError + 107;
        ColorUtilsCompanion = i7 % 128;
        Object obj = null;
        if (i7 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int iIntValue = 0;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i3 = ColorUtilsCompanion + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 3;
            }
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = FlutterError + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.shared.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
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
            sparseArray.put(1, "vm");
            int i = IsEnabledMessage + 113;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 0;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(8);
            FlutterError = map;
            map.put("layout/activity_preference_center_channels_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/item_preference_center_bell_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/item_preference_center_channel_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/item_preference_center_description_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/item_preference_center_single_channel_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/item_preference_center_title_0", Integer.valueOf(R.layout.Messages_gKt));
            map.put("layout/preference_center_categories_activity_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/preference_center_information_activity_0", Integer.valueOf(R.layout.WakelockPlusApi));
            int i = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 72 / 0;
            }
        }
    }
}
