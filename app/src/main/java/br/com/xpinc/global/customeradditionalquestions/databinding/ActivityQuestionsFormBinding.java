package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityQuestionsFormBinding extends ViewDataBinding {
    public final SomaProgressView ColorUtils;
    public final SomaToolbar FlutterError;
    public final FragmentContainerView IsEnabledMessageCompanion;

    protected ActivityQuestionsFormBinding(Object obj, View view, FragmentContainerView fragmentContainerView, SomaProgressView somaProgressView, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = fragmentContainerView;
        this.ColorUtils = somaProgressView;
        this.FlutterError = somaToolbar;
    }
}
