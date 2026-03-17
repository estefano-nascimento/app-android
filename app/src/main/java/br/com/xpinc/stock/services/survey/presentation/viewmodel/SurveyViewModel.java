package br.com.xpinc.stock.services.survey.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.domain.model.Link;
import br.com.xpinc.stock.services.survey.domain.SurveyAnalytics;
import br.com.xpinc.stock.services.survey.domain.SurveyInteractor;
import br.com.xpinc.stock.services.survey.domain.model.Answer;
import br.com.xpinc.stock.services.survey.domain.model.Question;
import br.com.xpinc.stock.services.survey.domain.model.QuestionAnswers;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.FooterButtonClickState;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState;
import com.google.android.gms.wallet.LineItem;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0015J\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010 \u001a\u00020\u001cH\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0000¢\u0006\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u0014\u0010.\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0011\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R\u0014\u00105\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010*\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00106R\u0014\u0010\u001a\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00107R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020%088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00109R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020%0:8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010;R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010>R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020=0:8G¢\u0006\u0006\u001a\u0004\b-\u0010;R\u001e\u0010&\u001a\f\u0012\b\u0012\u0006*\u00020\u001c0\u001c088\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u00109R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0:8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010;R\u001a\u00103\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b0\u0010?R\u001c\u0010@\u001a\u00020\u00058\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\b.\u0010?R\u0016\u0010C\u001a\u0004\u0018\u00010A8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u0010BR&\u0010G\u001a\u0014\u0012\u0004\u0012\u00020E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160D8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010FR\u0014\u0010H\u001a\u00020\u001c8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010!R\u0016\u0010J\u001a\u00020\u001c8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0018\u0010I"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "", "p2", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "p3", "Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;", "p4", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p5", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p6", "Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;", "p7", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;ILbr/com/xpinc/stock/services/survey/domain/model/Survey;Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;)V", "", "WakelockPlusApiCompanioncodec2", "()V", "", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "ColorUtils", "(Ljava/util/Set;)V", "ToggleMessageCompanion", "WakelockPlusApi", "", "FlutterError", "(Z)V", "WakelockPlusApiCodec", "ArtificialStackFrames", "()Z", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState$Error;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/ScreenState;", "", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "ToggleMessage", "()Ljava/util/List;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Messages_gKt", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/FooterButtonClickState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()I", "_BOUNDARY", "Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "()Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "ICustomTabsCallback", "", "", "Ljava/util/Map;", "ICustomTabsCallbackDefault", "_CREATION", "Z", "CoroutineDebuggingKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyViewModel extends BaseViewModel {
    private static int ICustomTabsCallbackDefault = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final RemoteConfigRepository ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<FooterButtonClickState> WakelockPlusApiCompanioncodec2;
    public Survey IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SurveyAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SurveyInteractor ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final CrashReporter Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Map<String, Set<Answer>> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i4)) | i8 | (~(i | i4));
        int i10 = (~((~i) | i6)) | (~(i6 | i4));
        int i11 = (~((~i4) | i7)) | i8;
        int i12 = i6 + i + i2 + (1821889583 * i5) + ((-349070011) * i3);
        int i13 = i12 * i12;
        int i14 = (575745661 * i6) + 325058560 + (1920428227 * i) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i2) + (473956352 * i5) + (1723858944 * i3) + ((-1436549120) * i13);
        int i15 = (i6 * 921699331) + 387174459 + (i * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i2 * 921699455) + (i5 * 347275089) + (i3 * 1925323067) + (i13 * 94371840);
        int i16 = i14 + (i15 * i15 * (-174063616));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? IsEnabledMessage(objArr) : Messages_gKt(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public SurveyViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, int i, Survey survey, SurveyInteractor surveyInteractor, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, SurveyAnalytics surveyAnalytics) {
        List<Question> questions;
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(surveyInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(surveyAnalytics, "");
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = survey;
        this.ColorUtils = surveyInteractor;
        this.Messages_gKt = crashReporter;
        this.ToggleMessage = remoteConfigRepository;
        this.ToggleMessageCompanion = surveyAnalytics;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = mutableLiveData;
        this.WakelockPlusApiCompanioncodec2 = new SingleLiveEvent<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableLiveData<>(Boolean.FALSE);
        Survey survey2 = this.IsEnabledMessageCompanion;
        int size = 0;
        if (survey2 != null && (questions = survey2.getQuestions()) != null) {
            int i2 = _BOUNDARY + 33;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            size = questions.size() - 1;
            int i4 = ICustomTabsCallbackDefault + 11;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = size;
        this.ICustomTabsCallbackDefault = new LinkedHashMap();
        mutableLiveData.setValue(WakelockPlusApiCompanionExternalSyntheticLambda1());
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SurveyViewModel surveyViewModel = (SurveyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return surveyViewModel.WakelockPlusApiCompanion;
        }
        int i3 = 21 / 0;
        return surveyViewModel.WakelockPlusApiCompanion;
    }

    public final LiveData<FooterButtonClickState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanioncodec2;
        }
        int i3 = 47 / 0;
        return this.WakelockPlusApiCompanioncodec2;
    }

    public final LiveData<Boolean> ColorUtils() {
        MutableLiveData<Boolean> mutableLiveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 71;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = 5 / 0;
        } else {
            mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        int i5 = i2 + 5;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r1
      0x001c: PHI (r1v5 br.com.xpinc.stock.services.survey.domain.model.Survey) = 
      (r1v4 br.com.xpinc.stock.services.survey.domain.model.Survey)
      (r1v11 br.com.xpinc.stock.services.survey.domain.model.Survey)
     binds: [B:8:0x001a, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.stock.services.survey.domain.model.Question Messages_gKt() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            r2 = 57
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L18
            br.com.xpinc.stock.services.survey.domain.model.Survey r1 = r5.IsEnabledMessageCompanion
            r3 = 92
            int r3 = r3 / 0
            if (r1 == 0) goto L2b
            goto L1c
        L18:
            br.com.xpinc.stock.services.survey.domain.model.Survey r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L2b
        L1c:
            java.util.List r1 = r1.getQuestions()
            if (r1 == 0) goto L2b
            int r3 = r5._BOUNDARY
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r3)
            br.com.xpinc.stock.services.survey.domain.model.Question r1 = (br.com.xpinc.stock.services.survey.domain.model.Question) r1
            goto L2c
        L2b:
            r1 = 0
        L2c:
            int r3 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r3 = r3 + 51
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L39
            int r2 = r2 / 0
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.Messages_gKt():br.com.xpinc.stock.services.survey.domain.model.Question");
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        Map<String, Set<Answer>> map = this.ICustomTabsCallbackDefault;
        Question questionMessages_gKt = Messages_gKt();
        String id = null;
        if (questionMessages_gKt != null) {
            int i2 = ICustomTabsCallbackDefault + 45;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                questionMessages_gKt.getId();
                throw null;
            }
            id = questionMessages_gKt.getId();
        }
        Set<Answer> set = map.get(id);
        if (set == null) {
            return false;
        }
        int i3 = ICustomTabsCallbackDefault + 37;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        boolean zIsEmpty = set.isEmpty();
        if (i4 == 0) {
            if (zIsEmpty) {
                return false;
            }
        } else if (zIsEmpty) {
            return false;
        }
        int i5 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        int iColorUtils = LineItem.Builder.ColorUtils();
        Single<Feedback> singleObserveOn = this.ColorUtils.ColorUtils(this.FlutterError, (List) ColorUtils(1975378240, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, iColorUtils, LineItem.Builder.ColorUtils(), -1975378237)).subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = SurveyViewModel.FlutterError(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 13;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single<Feedback> singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SurveyViewModel.FlutterError(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SurveyViewModel.ColorUtils(801171677, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this.IsEnabledMessage}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -801171677);
                int i5 = IsEnabledMessageCompanion + 21;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SurveyViewModel.ColorUtilsCompanion(this.ColorUtils, (Feedback) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = SurveyViewModel.ColorUtilsCompanion(this.ColorUtils, (Feedback) obj);
                int i4 = IsEnabledMessageCompanion + 111;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        Consumer<? super Feedback> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SurveyViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    SurveyViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = SurveyViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = ColorUtils + 115;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoAfterTerminate.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SurveyViewModel.IsEnabledMessage(function13, obj);
                if (i4 != 0) {
                    int i5 = 20 / 0;
                }
            }
        }));
        int i2 = ICustomTabsCallbackDefault + 95;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(SurveyViewModel surveyViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(surveyViewModel, "");
            surveyViewModel.WakelockPlusApiCompanioncodec2.setValue(FooterButtonClickState.Loading.INSTANCE);
            surveyViewModel.WakelockPlusApiCodec();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(surveyViewModel, "");
        surveyViewModel.WakelockPlusApiCompanioncodec2.setValue(FooterButtonClickState.Loading.INSTANCE);
        surveyViewModel.WakelockPlusApiCodec();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(SurveyViewModel surveyViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(surveyViewModel, "");
        surveyViewModel.WakelockPlusApiCodec();
        int i4 = ICustomTabsCallbackDefault + 91;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit FlutterError(SurveyViewModel surveyViewModel, Feedback feedback) {
        Link linkCopy$default;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyViewModel, "");
        surveyViewModel.ToggleMessageCompanion.IsEnabledMessage(true);
        Link link = feedback.getLink();
        if (link != null) {
            linkCopy$default = Link.copy$default(link, null, null, surveyViewModel.ToggleMessageCompanion.IsEnabledMessage(feedback.getLink().getText()), 3, null);
        } else {
            int i2 = ICustomTabsCallbackDefault + 27;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 3;
            }
            linkCopy$default = null;
        }
        surveyViewModel.WakelockPlusApiCompanioncodec2.setValue(new FooterButtonClickState.GoToFeedback(Feedback.copy$default(feedback, null, null, null, null, null, linkCopy$default, 31, null)));
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 101;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 121;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(SurveyViewModel surveyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(surveyViewModel, "");
        surveyViewModel.ToggleMessageCompanion.IsEnabledMessage(false);
        CrashReporter crashReporter = surveyViewModel.Messages_gKt;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        surveyViewModel.WakelockPlusApiCompanioncodec2.setValue(FooterButtonClickState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 5;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return unit;
    }

    public final void ColorUtils(Set<Answer> p0) {
        String id;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 53;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Question questionMessages_gKt = Messages_gKt();
        if (questionMessages_gKt != null && (id = questionMessages_gKt.getId()) != null) {
            int i3 = ICustomTabsCallbackDefault + 15;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            Map<String, Set<Answer>> map = this.ICustomTabsCallbackDefault;
            if (i4 == 0) {
                map.put(id, p0);
                int i5 = 95 / 0;
            } else {
                map.put(id, p0);
            }
        }
        WakelockPlusApiCodec();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r1
      0x0032: PHI (r1v11 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics) = 
      (r1v4 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics)
      (r1v5 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics)
      (r1v12 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics)
     binds: [B:8:0x0021, B:10:0x0030, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1 r2
      0x0023: PHI (r1v5 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics) = 
      (r1v4 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics)
      (r1v12 br.com.xpinc.stock.services.survey.domain.SurveyAnalytics)
     binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r2v2 br.com.xpinc.stock.services.survey.domain.model.Question) = 
      (r2v1 br.com.xpinc.stock.services.survey.domain.model.Question)
      (r2v10 br.com.xpinc.stock.services.survey.domain.model.Question)
     binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ToggleMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ToggleMessageCompanion():void");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SurveyViewModel surveyViewModel = (SurveyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 83;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Question questionMessages_gKt = surveyViewModel.Messages_gKt();
        if (questionMessages_gKt != null) {
            int i4 = _BOUNDARY + 45;
            ICustomTabsCallbackDefault = i4 % 128;
            if (i4 % 2 != 0) {
                questionMessages_gKt.getId();
                throw null;
            }
            String id = questionMessages_gKt.getId();
            if (id != null) {
                surveyViewModel.ICustomTabsCallbackDefault.remove(id);
            }
        }
        surveyViewModel._BOUNDARY--;
        surveyViewModel.WakelockPlusApiCompanion.setValue(surveyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1());
        int i5 = _BOUNDARY + 105;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            this.CoroutineDebuggingKt = p0;
            WakelockPlusApiCodec();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.CoroutineDebuggingKt = p0;
        WakelockPlusApiCodec();
        int i3 = _BOUNDARY + 97;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void WakelockPlusApiCodec() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r11.WakelockPlusApiCompanionExternalSyntheticLambda1
            r2 = 1
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r10 = 0
            r6[r10] = r11
            int r7 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r4 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r8 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r5 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            r9 = 2050520277(0x7a3874d5, float:2.3943806E35)
            r3 = -2050520273(0xffffffff85c78b2f, float:-1.8764998E-35)
            java.lang.Object r3 = ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L60
            int r3 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r4
            int r3 = r3 % r0
            boolean r3 = r11.WakelockPlusApiCompanionExternalSyntheticLambda0()
            if (r3 == 0) goto L60
            int r3 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r3 = r3 + 95
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r4
            int r3 = r3 % r0
            androidx.lifecycle.LiveData r3 = r11.IsEnabledMessage()
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.services.survey.presentation.viewmodel.FooterButtonClickState$Loading r4 = br.com.xpinc.stock.services.survey.presentation.viewmodel.FooterButtonClickState.Loading.INSTANCE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L56
            goto L60
        L56:
            int r3 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            int r3 = r3 + 101
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r4
            int r3 = r3 % r0
            goto L6f
        L60:
            int r2 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r2 = r2 + 23
            int r3 = r2 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L6e
            r0 = 5
            int r0 = r0 % 4
        L6e:
            r2 = r10
        L6f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.WakelockPlusApiCodec():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel r6 = (br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel) r6
            r1 = 2
            int r2 = r1 % r1
            boolean r2 = r6.CoroutineDebuggingKt
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == r3) goto Lf
            goto L5d
        Lf:
            int r2 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            int r2 = r2 + 85
            int r4 = r2 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r4
            int r2 = r2 % r1
            int r2 = r6._BOUNDARY
            int r5 = r6.WakelockPlusApiCompanionExternalSyntheticLambda0
            if (r2 < r5) goto L5d
            int r2 = r4 + 81
            int r5 = r2 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r5
            int r2 = r2 % r1
            r5 = 0
            if (r2 == 0) goto L5a
            br.com.xpinc.stock.services.survey.domain.model.Survey r6 = r6.IsEnabledMessageCompanion
            if (r6 == 0) goto L4c
            int r4 = r4 + 91
            int r2 = r4 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r2
            int r4 = r4 % r1
            br.com.xpinc.stock.services.survey.domain.model.Footer r6 = r6.getFooter()
            if (r6 == 0) goto L4c
            int r2 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r2 = r2 + 45
            int r4 = r2 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r4
            int r2 = r2 % r1
            java.lang.String r6 = r6.getCheckbox()
            if (r2 != 0) goto L4b
            r2 = 92
            int r2 = r2 / r0
        L4b:
            r5 = r6
        L4c:
            if (r5 == 0) goto L5d
            int r6 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r6 = r6 + 117
            int r2 = r6 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r2
            int r6 = r6 % r1
            if (r6 != 0) goto L5e
            goto L5d
        L5a:
            br.com.xpinc.stock.services.survey.domain.model.Survey r6 = r6.IsEnabledMessageCompanion
            throw r5
        L5d:
            r0 = r3
        L5e:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private ScreenState.Error WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ScreenState.Error error = new ScreenState.Error(this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda0(), this.ToggleMessage.ArtificialStackFrames());
        int i2 = _BOUNDARY + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 36 / 0;
        }
        return error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return WakelockPlusApiCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r3 = Messages_gKt();
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r3 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r1 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault + 25;
        br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if ((r1 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return WakelockPlusApiCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r0 = WakelockPlusApiCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        r7.ToggleMessageCompanion.FlutterError(r3.getId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r7._BOUNDARY != r7.WakelockPlusApiCompanionExternalSyntheticLambda0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r2 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        r5 = r1.getFooter().getCheckbox();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        r5 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault + 81;
        br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r5 % 128;
        r5 = r5 % 2;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r2 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        r2 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY + 23;
        br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if ((r2 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        r0 = r1.getFooter().getButtonSend();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        r1.getFooter().getButtonSend();
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        r0 = r1.getFooter().getButtonNextQuestion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        return new br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState.Success(new br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen(r3, r5, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState WakelockPlusApiCompanionExternalSyntheticLambda1() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            br.com.xpinc.stock.services.survey.domain.model.Survey r1 = r7.IsEnabledMessageCompanion
            r3 = 93
            int r3 = r3 / r2
            if (r1 != 0) goto L22
            goto L1b
        L17:
            br.com.xpinc.stock.services.survey.domain.model.Survey r1 = r7.IsEnabledMessageCompanion
            if (r1 != 0) goto L22
        L1b:
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState$Error r0 = r7.WakelockPlusApiCompanion()
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState r0 = (br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState) r0
            return r0
        L22:
            br.com.xpinc.stock.services.survey.domain.model.Question r3 = r7.Messages_gKt()
            r4 = 0
            if (r3 != 0) goto L42
            int r1 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3b
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState$Error r0 = r7.WakelockPlusApiCompanion()
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState r0 = (br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState) r0
            return r0
        L3b:
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState$Error r0 = r7.WakelockPlusApiCompanion()
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState r0 = (br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState) r0
            throw r4
        L42:
            br.com.xpinc.stock.services.survey.domain.SurveyAnalytics r5 = r7.ToggleMessageCompanion
            java.lang.String r6 = r3.getId()
            r5.FlutterError(r6)
            int r5 = r7._BOUNDARY
            int r6 = r7.WakelockPlusApiCompanionExternalSyntheticLambda0
            if (r5 != r6) goto L52
            r2 = 1
        L52:
            if (r2 == 0) goto L5d
            br.com.xpinc.stock.services.survey.domain.model.Footer r5 = r1.getFooter()
            java.lang.String r5 = r5.getCheckbox()
            goto L67
        L5d:
            int r5 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault
            int r5 = r5 + 81
            int r6 = r5 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY = r6
            int r5 = r5 % r0
            r5 = r4
        L67:
            if (r2 == 0) goto L88
            int r2 = br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel._BOUNDARY
            int r2 = r2 + 23
            int r6 = r2 % 128
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ICustomTabsCallbackDefault = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L7d
            br.com.xpinc.stock.services.survey.domain.model.Footer r0 = r1.getFooter()
            java.lang.String r0 = r0.getButtonSend()
            goto L90
        L7d:
            br.com.xpinc.stock.services.survey.domain.model.Footer r0 = r1.getFooter()
            r0.getButtonSend()
            r4.hashCode()
            throw r4
        L88:
            br.com.xpinc.stock.services.survey.domain.model.Footer r0 = r1.getFooter()
            java.lang.String r0 = r0.getButtonNextQuestion()
        L90:
            br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen r1 = new br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen
            r1.<init>(r3, r5, r0)
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState$Success r0 = new br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState$Success
            r0.<init>(r1)
            br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState r0 = (br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1():br.com.xpinc.stock.services.survey.presentation.viewmodel.ScreenState");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        Map<String, Set<Answer>> map = ((SurveyViewModel) objArr[0]).ICustomTabsCallbackDefault;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Set<Answer>> entry : map.entrySet()) {
            String key = entry.getKey();
            Set<Answer> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            int i2 = ICustomTabsCallbackDefault + 13;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 5;
            }
            while (it.hasNext()) {
                int i4 = ICustomTabsCallbackDefault + 91;
                _BOUNDARY = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList2.add(((Answer) it.next()).getId());
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                arrayList2.add(((Answer) it.next()).getId());
                int i5 = ICustomTabsCallbackDefault + 29;
                _BOUNDARY = i5 % 128;
                int i6 = i5 % 2;
            }
            arrayList.add(new QuestionAnswers(key, arrayList2));
        }
        return arrayList;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SurveyViewModel surveyViewModel = (SurveyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        int i5 = surveyViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i4 != 0) {
            throw null;
        }
        int i6 = i3 + 89;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return Integer.valueOf(i5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SurveyViewModel surveyViewModel = (SurveyViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 37;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils(surveyViewModel);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 33;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private boolean ArtificialStackFrames() {
        return ((Boolean) ColorUtils(-2050520273, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 2050520277)).booleanValue();
    }

    public final void WakelockPlusApi() {
        int iColorUtils = LineItem.Builder.ColorUtils();
        ColorUtils(1031861882, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, iColorUtils, LineItem.Builder.ColorUtils(), -1031861877);
    }

    public final int IsEnabledMessageCompanion() {
        return ((Integer) ColorUtils(2041641457, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -2041641456)).intValue();
    }

    public final LiveData<ScreenState> FlutterError() {
        return (LiveData) ColorUtils(-791768737, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 791768739);
    }

    private List<QuestionAnswers> ToggleMessage() {
        return (List) ColorUtils(1975378240, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{this}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1975378237);
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 79;
        ICustomTabsCallbackDefault = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this._BOUNDARY;
        int i5 = i2 + 59;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SurveyViewModel surveyViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(surveyViewModel, th);
        }
        ColorUtilsCompanion(surveyViewModel, th);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SurveyViewModel surveyViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(surveyViewModel);
        int i4 = _BOUNDARY + 95;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = _BOUNDARY + 21;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 49;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 93;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = _BOUNDARY + 37;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SurveyViewModel surveyViewModel, Feedback feedback) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(surveyViewModel, feedback);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(surveyViewModel, feedback);
        int i3 = ICustomTabsCallbackDefault + 17;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SurveyViewModel surveyViewModel) {
        int iColorUtils = LineItem.Builder.ColorUtils();
        ColorUtils(801171677, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{surveyViewModel}, iColorUtils, LineItem.Builder.ColorUtils(), -801171677);
    }
}
