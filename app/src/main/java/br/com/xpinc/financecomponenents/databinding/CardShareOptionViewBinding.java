package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CardShareOptionViewBinding extends ViewDataBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView IsEnabledMessageCompanion;

    protected CardShareOptionViewBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static CardShareOptionViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CardShareOptionViewBinding cardShareOptionViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return cardShareOptionViewBindingColorUtilsCompanion;
    }

    @Deprecated
    private static CardShareOptionViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CardShareOptionViewBinding cardShareOptionViewBinding = (CardShareOptionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApi, viewGroup, true, obj);
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cardShareOptionViewBinding;
    }
}
