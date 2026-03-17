package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewCollectionSomaCardServiceBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final RecyclerView ColorUtils;
    private final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    private ViewCollectionSomaCardServiceBinding(View view, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = view;
        this.ColorUtils = recyclerView;
        this.FlutterError = somaTextView;
    }

    public static ViewCollectionSomaCardServiceBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup);
            return IsEnabledMessageCompanion(viewGroup);
        }
        layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup);
        IsEnabledMessageCompanion(viewGroup);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewCollectionSomaCardServiceBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.IsEnabledMessage;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
            if (recyclerView != null) {
                i3 = R.id.FlutterError;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    ViewCollectionSomaCardServiceBinding viewCollectionSomaCardServiceBinding = new ViewCollectionSomaCardServiceBinding(view, recyclerView, somaTextView);
                    int i4 = IsEnabledMessageCompanion + 67;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        return viewCollectionSomaCardServiceBinding;
                    }
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        View view = this.ColorUtilsCompanion;
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }
}
