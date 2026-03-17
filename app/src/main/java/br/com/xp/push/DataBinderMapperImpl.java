package br.com.xp.push;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.databinding.ActivityShoppingCartBindingImpl;
import br.com.xp.push.databinding.FragmentPushHtmlBindingImpl;
import br.com.xp.push.databinding.FragmentPushOrderBindingImpl;
import br.com.xp.push.databinding.FragmentPushPdfBindingImpl;
import br.com.xp.push.databinding.FragmentPushSignBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, 2);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 3);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanioncodec2, 4);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, 5);
        int i = ColorUtils + 19;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = ColorUtilsCompanion + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                view.getTag();
                obj.hashCode();
                throw null;
            }
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i5 = FlutterError + 55;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            if (i5 % 2 != 0 ? i3 == 1 : i3 == 1) {
                if ("layout/activity_shopping_cart_0".equals(tag)) {
                    return new ActivityShoppingCartBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_shopping_cart is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if (!"layout/fragment_push_html_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for fragment_push_html is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                FragmentPushHtmlBindingImpl fragmentPushHtmlBindingImpl = new FragmentPushHtmlBindingImpl(dataBindingComponent, view);
                int i7 = FlutterError + 111;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return fragmentPushHtmlBindingImpl;
            }
            if (i3 == 3) {
                if (!"layout/fragment_push_order_0".equals(tag)) {
                    StringBuilder sb3 = new StringBuilder("The tag for fragment_push_order is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                }
                FragmentPushOrderBindingImpl fragmentPushOrderBindingImpl = new FragmentPushOrderBindingImpl(dataBindingComponent, view);
                int i9 = FlutterError + 47;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return fragmentPushOrderBindingImpl;
                }
                throw null;
            }
            int i10 = i6 + 113;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0 ? i3 == 4 : i3 == 4) {
                if ("layout/fragment_push_pdf_0".equals(tag)) {
                    return new FragmentPushPdfBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for fragment_push_pdf is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
            if (i3 == 5) {
                if ("layout/fragment_push_sign_0".equals(tag)) {
                    return new FragmentPushSignBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for fragment_push_sign is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = FlutterError;
            int i4 = i3 + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (viewArr.length != 0) {
                int i6 = i3 + 11;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    IsEnabledMessage.get(i);
                    throw null;
                }
                if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i7 = FlutterError + 57;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 73;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = FlutterError + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        if (i4 != 0) {
            int i5 = 13 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.notificationcenter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(17);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "actionControl");
            sparseArray.put(3, "adapter");
            sparseArray.put(4, "barChatAdapter");
            sparseArray.put(5, "clickCardControl");
            sparseArray.put(6, "contract");
            sparseArray.put(7, "control");
            sparseArray.put(8, "dynamic");
            sparseArray.put(9, "indexerChangeListener");
            sparseArray.put(10, "renderer");
            sparseArray.put(11, "riskColor");
            sparseArray.put(12, "textSelectedListener");
            sparseArray.put(13, "viewModel");
            sparseArray.put(14, "vm");
            sparseArray.put(15, "vo");
            sparseArray.put(16, "vo1");
            int i = IsEnabledMessageCompanion + 35;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            FlutterError = map;
            map.put("layout/activity_shopping_cart_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/fragment_push_html_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1));
            map.put("layout/fragment_push_order_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/fragment_push_pdf_0", Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2));
            map.put("layout/fragment_push_sign_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0));
            int i = IsEnabledMessage + 51;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
