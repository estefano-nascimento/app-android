package br.com.xp.push.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel;
import com.github.barteksc.pdfviewer.PDFView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPushPdfBinding extends ViewDataBinding {
    public final ImageView ColorUtils;

    @Bindable
    protected PushPdfViewModel ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final PDFView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;

    public abstract void IsEnabledMessageCompanion(PushPdfViewModel pushPdfViewModel);

    protected FragmentPushPdfBinding(Object obj, View view, SomaButton somaButton, ImageView imageView, PDFView pDFView, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, 2);
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = pDFView;
        this.FlutterError = constraintLayout;
        this.WakelockPlusApi = imageView2;
        this.Messages_gKt = textView;
        this.ToggleMessageCompanion = textView2;
    }
}
