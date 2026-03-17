package br.com.xp.dynamic.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.SimpleHeaderVO;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicSimpleHeaderBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;

    @Bindable
    protected SimpleHeaderVO ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    public abstract void ColorUtilsCompanion(SimpleHeaderVO simpleHeaderVO);

    protected ViewDynamicSimpleHeaderBinding(Object obj, View view, SomaButton somaButton, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.FlutterError = somaTextView;
    }
}
