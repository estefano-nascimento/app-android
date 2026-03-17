package br.com.xpinc.mobile.soma.mygoalprojection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.mygoalprojection.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpIntervalTextViewBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final SomaTextView ColorUtils;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextViewFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return somaTextViewFlutterError;
    }

    private ViewSomaXpIntervalTextViewBinding(SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ViewSomaXpIntervalTextViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtils, viewGroup, true) : layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static ViewSomaXpIntervalTextViewBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaTextView somaTextView = (SomaTextView) view;
        ViewSomaXpIntervalTextViewBinding viewSomaXpIntervalTextViewBinding = new ViewSomaXpIntervalTextViewBinding(somaTextView, somaTextView);
        int i4 = FlutterError + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpIntervalTextViewBinding;
    }

    private SomaTextView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SomaTextView somaTextView = this.ColorUtils;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTextView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
