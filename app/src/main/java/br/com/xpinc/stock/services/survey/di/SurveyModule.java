package br.com.xpinc.stock.services.survey.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.survey.data.SurveyRepository;
import br.com.xpinc.stock.services.survey.data.SurveyRepositoryImpl;
import br.com.xpinc.stock.services.survey.data.SurveyService;
import br.com.xpinc.stock.services.survey.domain.SurveyAnalytics;
import br.com.xpinc.stock.services.survey.domain.SurveyAnalyticsImpl;
import br.com.xpinc.stock.services.survey.domain.SurveyInteractor;
import br.com.xpinc.stock.services.survey.domain.SurveyInteractorImpl;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyQuestionFragment;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u0005\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0005\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/survey/di/SurveyModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyQuestionFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyQuestionFragment;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractorImpl;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;", "(Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractorImpl;)Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;", "Lbr/com/xpinc/stock/services/survey/data/SurveyRepositoryImpl;", "Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/survey/data/SurveyRepositoryImpl;)Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalyticsImpl;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;", "(Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalyticsImpl;)Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SurveyModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    @Binds
    public abstract SurveyAnalytics ColorUtils(SurveyAnalyticsImpl p0);

    @Binds
    public abstract SurveyInteractor ColorUtils(SurveyInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract SurveyQuestionFragment ColorUtils();

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(SurveyViewModel p0);

    @Binds
    public abstract SurveyRepository IsEnabledMessage(SurveyRepositoryImpl p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/di/SurveyModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/services/survey/data/SurveyService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/services/survey/data/SurveyService;", "Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;)I", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;)Lbr/com/xpinc/stock/services/survey/domain/model/Survey;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SurveyService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(SurveyService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            SurveyService surveyService = (SurveyService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return surveyService;
        }

        @Provides
        @JvmStatic
        public final int ColorUtilsCompanion(SurveyActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int intExtra = p0.getIntent().getIntExtra("survey_activity_service_id", 0);
            int i4 = FlutterError + 109;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 55 / 0;
            }
            return intExtra;
        }

        @Provides
        @JvmStatic
        public final Survey IsEnabledMessageCompanion(SurveyActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Survey survey = (Survey) p0.getIntent().getParcelableExtra("survey_activity_survey_object");
            int i4 = ColorUtilsCompanion + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return survey;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final Survey ColorUtils(SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.IsEnabledMessageCompanion(surveyActivity);
        }
        companion.IsEnabledMessageCompanion(surveyActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final int IsEnabledMessage(SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(surveyActivity);
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return iColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final SurveyService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SurveyService surveyServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return surveyServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 25;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
