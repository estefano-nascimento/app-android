package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellLabelValueValueItemBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final SomaTextView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpCellLabelValueValueItemBinding(SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ViewSomaXpCellLabelValueValueItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaTextView somaTextView = (SomaTextView) view;
        ViewSomaXpCellLabelValueValueItemBinding viewSomaXpCellLabelValueValueItemBinding = new ViewSomaXpCellLabelValueValueItemBinding(somaTextView, somaTextView);
        int i3 = FlutterError + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewSomaXpCellLabelValueValueItemBinding;
    }

    private SomaTextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SomaTextView somaTextView = this.ColorUtilsCompanion;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTextView;
        }
        throw null;
    }
}
