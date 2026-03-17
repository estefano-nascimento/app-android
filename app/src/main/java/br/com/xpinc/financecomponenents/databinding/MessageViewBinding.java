package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MessageViewBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView IsEnabledMessageCompanion;

    protected MessageViewBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static MessageViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return FlutterError(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static MessageViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MessageViewBinding messageViewBinding = (MessageViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IPostMessageService_Parcel, viewGroup, true, obj);
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return messageViewBinding;
    }
}
