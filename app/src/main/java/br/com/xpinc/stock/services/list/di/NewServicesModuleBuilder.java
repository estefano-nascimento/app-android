package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import br.com.xpinc.stock.services.list.presentation.view.TermActivity;
import br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/list/di/NewServicesModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageActivity;", "ColorUtils", "()Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageActivity;", "Lbr/com/xpinc/stock/services/list/presentation/view/TermActivity;", "Messages_gKt", "()Lbr/com/xpinc/stock/services/list/presentation/view/TermActivity;", "Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/view/ServicesDeeplinkHandlerActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/view/ServicesDeeplinkHandlerActivity;", "Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;", "FlutterError", "()Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class NewServicesModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract NewServicesTabLandingPageActivity ColorUtils();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract ServicesFeedbackActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract SurveyActivity FlutterError();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract CancellationActivity IsEnabledMessage();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract ServicesDeeplinkHandlerActivity IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract TermActivity Messages_gKt();
}
