package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.brands.repository.XpIncBrandsRepositoryImpl;
import br.com.xpinc.global.customeradditionalquestions.QuestionsBrand;
import br.com.xpinc.global.customeradditionalquestions.features.data.AnswersCache;
import br.com.xpinc.global.customeradditionalquestions.features.data.AnswersCacheImpl;
import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository;
import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl;
import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsService;
import br.com.xpinc.global.customeradditionalquestions.features.domain.AdditionalQuestionsInteractor;
import br.com.xpinc.global.customeradditionalquestions.features.domain.AdditionalQuestionsInteractorImpl;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapper;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapperImpl;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/di/QuestionsSharedModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractorImpl;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractorImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractorImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractor;", "ColorUtils", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractorImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapperImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapperImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepositoryImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepositoryImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCacheImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCache;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCacheImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class QuestionsSharedModuleBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract AdditionalQuestionsInteractor ColorUtils(AdditionalQuestionsInteractorImpl p0);

    @Binds
    public abstract QuestionsMapper ColorUtils(QuestionsMapperImpl p0);

    @Binds
    public abstract QuestionsRepository ColorUtilsCompanion(QuestionsRepositoryImpl p0);

    @Binds
    public abstract AnswersCache IsEnabledMessage(AnswersCacheImpl p0);

    @Binds
    public abstract QuestionsInteractor IsEnabledMessage(QuestionsInteractorImpl p0);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/di/QuestionsSharedModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsService;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepositoryImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/QuestionsBrand;", "IsEnabledMessage", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepositoryImpl;)Lbr/com/xpinc/global/customeradditionalquestions/QuestionsBrand;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepositoryImpl;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final QuestionsService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(QuestionsService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(QuestionsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            QuestionsService questionsService = (QuestionsService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 27 / 0;
            }
            return questionsService;
        }

        @Provides
        @JvmStatic
        public final QuestionsBrand IsEnabledMessage(XpIncBrandsRepositoryImpl p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.IsEnabledMessageCompanion();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (!p0.IsEnabledMessageCompanion()) {
                return QuestionsBrand.FlutterError;
            }
            int i3 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return QuestionsBrand.ColorUtils;
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(XpIncBrandsRepositoryImpl p0, SelectedFlavor p1) {
            String strName;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.IsEnabledMessageCompanion();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.IsEnabledMessageCompanion()) {
                strName = p0.ColorUtils();
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            } else {
                strName = p1.IsEnabledMessage().name();
            }
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            return lowerCase;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(xpIncBrandsRepositoryImpl, selectedFlavor);
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final QuestionsService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion(retrofit);
            throw null;
        }
        QuestionsService questionsServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i3 = ColorUtils + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return questionsServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final QuestionsBrand ColorUtilsCompanion(XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrandIsEnabledMessage = INSTANCE.IsEnabledMessage(xpIncBrandsRepositoryImpl);
        int i4 = ColorUtils + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsBrandIsEnabledMessage;
    }

    static {
        int i = FlutterError + 85;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
