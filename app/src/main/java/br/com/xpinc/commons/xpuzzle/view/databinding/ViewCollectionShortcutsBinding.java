package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewCollectionShortcutsBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final RecyclerView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewCollectionShortcutsBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static ViewCollectionShortcutsBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.FlutterError, viewGroup, true) : layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewCollectionShortcutsBinding viewCollectionShortcutsBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i3 = IsEnabledMessage + 103;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 76 / 0;
        }
        return viewCollectionShortcutsBindingColorUtilsCompanion;
    }

    private static ViewCollectionShortcutsBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanion;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
        if (recyclerView != null) {
            i4 = R.id.WakelockPlusApiCodec;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                ViewCollectionShortcutsBinding viewCollectionShortcutsBinding = new ViewCollectionShortcutsBinding((ConstraintLayout) view, recyclerView, somaTextView);
                int i5 = IsEnabledMessage + 61;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return viewCollectionShortcutsBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            constraintLayout = this.FlutterError;
            int i4 = 65 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
