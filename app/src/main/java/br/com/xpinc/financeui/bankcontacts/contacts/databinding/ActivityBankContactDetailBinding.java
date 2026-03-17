package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityBankContactDetailBinding extends ViewDataBinding {
    public final SomaLoadingButton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaXpFeedbackMessageView FlutterError;
    public final RecyclerView IsEnabledMessage;

    @Bindable
    protected BankContactDetailViewModel IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;
    public final ViewFlipper WakelockPlusApiCompanion;

    public abstract void IsEnabledMessage(BankContactDetailViewModel bankContactDetailViewModel);

    protected ActivityBankContactDetailBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaXpFeedbackMessageView somaXpFeedbackMessageView, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        super(obj, view, 1);
        this.ColorUtils = somaLoadingButton;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = recyclerView;
        this.FlutterError = somaXpFeedbackMessageView;
        this.Messages_gKt = somaToolbar;
        this.WakelockPlusApiCompanion = viewFlipper;
    }
}
