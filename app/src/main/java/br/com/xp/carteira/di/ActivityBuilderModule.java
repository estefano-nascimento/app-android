package br.com.xp.carteira.di;

import br.com.xp.carteira.splash.presentation.SplashActivity;
import br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity;
import br.com.xp.carteira.wallet.WalletActivity;
import br.com.xp.main.v2.main.presentation.LinkupN1Activity;
import br.com.xp.main.v2.main.presentation.MainActivity;
import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xp.productoperations.success.presentation.SuccessActivity;
import br.com.xp.push.approvals.presentation.ApprovalsActivity;
import br.com.xp.push.approvals.presentation.NotificationIntentActivity;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment;
import br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity;
import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.summary.presentation.PushSummaryActivity;
import br.com.xp.signature.forget.presentation.ForgotSignatureActivity;
import br.com.xp.signature.screen.presentation.ElectronicSignatureActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH'¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H'¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H'¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H'¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H'¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H'¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H'¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H'¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H'¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H'¢\u0006\u0004\b;\u0010<"}, d2 = {"Lbr/com/xp/carteira/di/ActivityBuilderModule;", "", "<init>", "()V", "Lbr/com/xp/carteira/wallet/WalletActivity;", "_BOUNDARY", "()Lbr/com/xp/carteira/wallet/WalletActivity;", "Lbr/com/xp/carteira/splash/presentation/SplashActivity;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xp/carteira/splash/presentation/SplashActivity;", "Lbr/com/xp/main/v2/main/presentation/MainActivity;", "WakelockPlusApi", "()Lbr/com/xp/main/v2/main/presentation/MainActivity;", "Lbr/com/xp/main/v2/main/presentation/LinkupN1Activity;", "Messages_gKt", "()Lbr/com/xp/main/v2/main/presentation/LinkupN1Activity;", "Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionActivity;", "CoroutineDebuggingKt", "()Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionActivity;", "Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;", "Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity;", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;", "Lbr/com/xp/productoperations/success/presentation/SuccessActivity;", "ICustomTabsCallback", "()Lbr/com/xp/productoperations/success/presentation/SuccessActivity;", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity;", "ICustomTabsCallbackDefault", "()Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity;", "Lbr/com/xp/push/summary/presentation/PushSummaryActivity;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lbr/com/xp/push/summary/presentation/PushSummaryActivity;", "Lbr/com/xp/push/approvals/presentation/ApprovalsActivity;", "IsEnabledMessage", "()Lbr/com/xp/push/approvals/presentation/ApprovalsActivity;", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/RedirectingSubscriptionActivity;", "WakelockPlusApiCodec", "()Lbr/com/xp/push/pendingItem/fragments/html/presentation/RedirectingSubscriptionActivity;", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity;", "ToggleMessageCompanion", "()Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity;", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity;", "WakelockPlusApiCompanion", "()Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity;", "Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity;", "FlutterError", "()Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment;", "ColorUtils", "()Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment;", "Lbr/com/xp/push/approvals/presentation/NotificationIntentActivity;", "ToggleMessage", "()Lbr/com/xp/push/approvals/presentation/NotificationIntentActivity;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity;", "ArtificialStackFrames", "()Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ActivityBuilderModule {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract ShoppingCartActivity ArtificialStackFrames();

    @ContributesAndroidInjector
    public abstract EditOrderViewFragment ColorUtils();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract AcquisitionFlowActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract UnauthenticatedSessionActivity CoroutineDebuggingKt();

    @ContributesAndroidInjector
    public abstract ForgotSignatureActivity FlutterError();

    @ContributesAndroidInjector
    public abstract SuccessActivity ICustomTabsCallback();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract SuccessDeflectorActivity ICustomTabsCallbackDefault();

    @ContributesAndroidInjector
    public abstract ApprovalsActivity IsEnabledMessage();

    @ContributesAndroidInjector
    public abstract ElectronicSignatureActivity IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    public abstract LinkupN1Activity Messages_gKt();

    @ContributesAndroidInjector
    public abstract NotificationIntentActivity ToggleMessage();

    @ContributesAndroidInjector
    public abstract PendingItemsViewActivity ToggleMessageCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract MainActivity WakelockPlusApi();

    @ContributesAndroidInjector
    public abstract RedirectingSubscriptionActivity WakelockPlusApiCodec();

    @ContributesAndroidInjector
    public abstract FullScreenPdfActivity WakelockPlusApiCompanion();

    @ContributesAndroidInjector
    public abstract PushSummaryActivity WakelockPlusApiCompanionExternalSyntheticLambda0();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract RedemptionFlowActivity WakelockPlusApiCompanionExternalSyntheticLambda1();

    @ContributesAndroidInjector
    public abstract SplashActivity WakelockPlusApiCompanioncodec2();

    @ContributesAndroidInjector
    public abstract WalletActivity _BOUNDARY();
}
