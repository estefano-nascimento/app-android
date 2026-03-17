package br.com.xpinc.mobile.commons.webview;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.webview.databinding.WebviewActivityBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        int i = ColorUtils + 81;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i6 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (i3 == 1) {
                if (!"layout/webview_activity_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for webview_activity is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                WebviewActivityBindingImpl webviewActivityBindingImpl = new WebviewActivityBindingImpl(dataBindingComponent, view);
                int i8 = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return webviewActivityBindingImpl;
                }
                obj.hashCode();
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
        int i3 = IsEnabledMessageCompanion + 115;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (viewArr.length == 0) {
            return null;
        }
        int i6 = i4 + 107;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        if (FlutterError.get(i) <= 0) {
            return null;
        }
        int i8 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            if (viewArr[1].getTag() != null) {
                return null;
            }
        } else if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        static final SparseArray<String> IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 49;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            ColorUtilsCompanion = map;
            map.put("layout/webview_activity_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            int i = FlutterError + 107;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
