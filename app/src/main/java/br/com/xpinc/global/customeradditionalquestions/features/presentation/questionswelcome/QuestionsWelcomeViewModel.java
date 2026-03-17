package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionswelcome;

import androidx.view.MutableLiveData;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalytics;)V", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionswelcome/QuestionsWelcomeAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "", "IsEnabledMessage", "Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsWelcomeViewModel extends BaseViewModel {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final QuestionsInteractor ColorUtilsCompanion;
    private final MutableLiveData<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final QuestionsWelcomeAnalytics FlutterError;

    @Inject
    public QuestionsWelcomeViewModel(QuestionsInteractor questionsInteractor, QuestionsWelcomeAnalytics questionsWelcomeAnalytics) {
        Intrinsics.checkNotNullParameter(questionsInteractor, "");
        Intrinsics.checkNotNullParameter(questionsWelcomeAnalytics, "");
        this.ColorUtilsCompanion = questionsInteractor;
        this.FlutterError = questionsWelcomeAnalytics;
        this.IsEnabledMessage = new MutableLiveData<>();
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setValue(Integer.valueOf(this.ColorUtilsCompanion.IsEnabledMessageCompanion()));
        int i4 = ColorUtils + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.IsEnabledMessage();
        } else {
            this.FlutterError.IsEnabledMessage();
            throw null;
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtils();
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
