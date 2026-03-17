package br.com.xpinc.credit.component.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewBulletBinding extends ViewDataBinding {
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ViewBulletBinding(Object obj, View view, ImageView imageView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
    }
}
