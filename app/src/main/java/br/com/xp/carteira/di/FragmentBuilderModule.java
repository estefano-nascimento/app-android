package br.com.xp.carteira.di;

import br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment;
import br.com.xp.productoperations.terms.presentation.TermsWebViewFragment;
import br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment;
import br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewFragment;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewFragment;
import br.com.xp.selectionfilter.SelectionView;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/carteira/di/FragmentBuilderModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;", "ToggleMessage", "()Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment;", "ColorUtils", "()Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment;", "FlutterError", "()Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment;", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment;", "IsEnabledMessage", "()Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment;", "WakelockPlusApiCompanion", "()Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment;", "Lbr/com/xp/selectionfilter/SelectionView;", "ColorUtilsCompanion", "()Lbr/com/xp/selectionfilter/SelectionView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FragmentBuilderModule {
    @ContributesAndroidInjector
    public abstract OrderViewFragment ColorUtils();

    @ContributesAndroidInjector
    public abstract SelectionView ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract PdfViewFragment FlutterError();

    @ContributesAndroidInjector
    public abstract PdfTermsFragment IsEnabledMessage();

    @ContributesAndroidInjector
    public abstract HtmlViewFragment IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    public abstract TermsWebViewFragment ToggleMessage();

    @ContributesAndroidInjector
    public abstract RolloutOrderViewFragment WakelockPlusApiCompanion();
}
