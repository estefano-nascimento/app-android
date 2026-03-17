package br.com.xpinc.stock.trading.suitabilityterm;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtilsCompanion + 19;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 21 / 0;
            if (FlutterError.get(i) <= 0) {
                return null;
            }
        } else if (FlutterError.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            Object tag = view.getTag();
            int i6 = 95 / 0;
            if (tag != null) {
                return null;
            }
        } else if (view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 25;
        int i4 = i3 % 128;
        ColorUtils = i4;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i4 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (FlutterError.get(i) > 0) {
                int i7 = IsEnabledMessageCompanion + 103;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i8 = IsEnabledMessageCompanion + 21;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            int i2 = ColorUtils + 31;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        Object obj = null;
        if (num != null) {
            int i3 = ColorUtils + 41;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                num.intValue();
                obj.hashCode();
                throw null;
            }
            iIntValue = num.intValue();
        }
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iIntValue;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = ColorUtils + 81;
        IsEnabledMessageCompanion = i5 % 128;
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
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(12);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "clickCardControl");
            sparseArray.put(4, "contract");
            sparseArray.put(5, "control");
            sparseArray.put(6, TtmlNode.END);
            sparseArray.put(7, "indexListener");
            sparseArray.put(8, "start");
            sparseArray.put(9, "viewmodel");
            sparseArray.put(10, "vm");
            sparseArray.put(11, "vo");
            int i = IsEnabledMessage + 123;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 30 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> IsEnabledMessage = new HashMap<>(0);
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
