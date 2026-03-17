package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import androidx.view.MutableLiveData;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import br.com.xpinc.global.customeradditionalquestions.features.domain.exceptions.QuestionsInvalidException;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.StackTraceErrorEvent;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u00014B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0015\u001a\u00020\r2\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00172\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010&R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0016\u0010\u0010\u001a\u00020\u00178\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020)0+8\u0007¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b\u001e\u0010-R \u0010 \u001a\b\u0012\u0004\u0012\u00020.0+8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b\u001b\u0010-R \u0010!\u001a\b\u0012\u0004\u0012\u0002000+8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010,\u001a\u0004\b\u0015\u0010-R\u0016\u00103\u001a\u0002018\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u00102"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;", "p1", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "FlutterError", "()V", "WakelockPlusApi", "IsEnabledMessageCompanion", "", "Lkotlin/Pair;", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "", "ToggleMessageCompanion", "()I", "", "ColorUtils", "(I)Z", "(ILjava/util/List;)V", "IsEnabledMessage", "(I)V", "WakelockPlusApiCompanion", "Messages_gKt", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "Lio/reactivex/Scheduler;", "I", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsState;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsNavigation;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormDirection;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormDirection;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public QuestionsFormDirection WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int WakelockPlusApi;
    private final QuestionsFormAnalytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<FormGroup> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<FormGroup> ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final QuestionsInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Logger ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<QuestionsNavigation> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableLiveData<QuestionsState> WakelockPlusApiCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~(i | i5)) | i2;
        int i8 = ~i;
        int i9 = ~((~i2) | i8 | i5);
        int i10 = (~(i5 | i2)) | (~(i8 | (~i5)));
        int i11 = i + i2 + i4 + (1616745821 * i6) + (2077170981 * i3);
        int i12 = i11 * i11;
        int i13 = ((-162656556) * i) + 1587019776 + (806482222 * i2) + ((-484569389) * i7) + (i9 * 484569389) + (484569389 * i10) + (321912832 * i4) + ((-395313152) * i6) + (904921088 * i3) + (345505792 * i12);
        int i14 = (i * (-1558553916)) + 318941677 + (i2 * (-1558553002)) + (i7 * (-457)) + (i9 * 457) + (i10 * 457) + (i4 * (-1558553459)) + (i6 * 397062201) + (i3 * 609114465) + (i12 * (-138936320));
        int i15 = i13 + (i14 * i14 * 1630011392);
        if (i15 == 1) {
            return ColorUtils(objArr);
        }
        if (i15 != 2) {
            if (i15 == 3) {
                return FlutterError(objArr);
            }
            Function1 function1 = (Function1) objArr[0];
            Object obj = objArr[1];
            int i16 = 2 % 2;
            int i17 = ArtificialStackFrames + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i17 % 128;
            int i18 = i17 % 2;
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
            ArtificialStackFrames = i19 % 128;
            int i20 = i19 % 2;
            return null;
        }
        QuestionsFormViewModel questionsFormViewModel = (QuestionsFormViewModel) objArr[0];
        int i21 = 2 % 2;
        int i22 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i22 % 128;
        if (i22 % 2 == 0) {
            questionsFormViewModel.WakelockPlusApi = questionsFormViewModel.WakelockPlusApi;
            questionsFormViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = QuestionsFormDirection.FlutterError;
            if (questionsFormViewModel.WakelockPlusApi != 123) {
                return null;
            }
        } else {
            questionsFormViewModel.WakelockPlusApi--;
            questionsFormViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = QuestionsFormDirection.FlutterError;
            if (questionsFormViewModel.WakelockPlusApi != -2) {
                return null;
            }
        }
        questionsFormViewModel.Messages_gKt.setValue(QuestionsNavigation.FlutterError);
        int i23 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i23 % 128;
        int i24 = i23 % 2;
        return null;
    }

    @Inject
    public QuestionsFormViewModel(QuestionsInteractor questionsInteractor, QuestionsFormAnalytics questionsFormAnalytics, Logger logger, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(questionsInteractor, "");
        Intrinsics.checkNotNullParameter(questionsFormAnalytics, "");
        Intrinsics.checkNotNullParameter(logger, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = questionsInteractor;
        this.FlutterError = questionsFormAnalytics;
        this.ColorUtils = logger;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.WakelockPlusApi = -1;
        this.ToggleMessageCompanion = new ArrayList();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = QuestionsFormDirection.IsEnabledMessageCompanion;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(QuestionsFormViewModel questionsFormViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(questionsFormViewModel, "");
            questionsFormViewModel.WakelockPlusApiCompanion.setValue(QuestionsState.IsEnabledMessageCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(questionsFormViewModel, "");
        questionsFormViewModel.WakelockPlusApiCompanion.setValue(QuestionsState.IsEnabledMessageCompanion);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel r24, java.util.Map r25, br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm r26) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.IsEnabledMessage(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel, java.util.Map, br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm):kotlin.Unit");
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(QuestionsFormViewModel questionsFormViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(questionsFormViewModel, "");
            questionsFormViewModel.WakelockPlusApiCompanion.setValue(QuestionsState.IsEnabledMessage);
            QuestionsFormAnalytics questionsFormAnalytics = questionsFormViewModel.FlutterError;
            Intrinsics.checkNotNull(th);
            questionsFormAnalytics.IsEnabledMessage(th);
            unit = Unit.INSTANCE;
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(questionsFormViewModel, "");
            questionsFormViewModel.WakelockPlusApiCompanion.setValue(QuestionsState.IsEnabledMessage);
            QuestionsFormAnalytics questionsFormAnalytics2 = questionsFormViewModel.FlutterError;
            Intrinsics.checkNotNull(th);
            questionsFormAnalytics2.IsEnabledMessage(th);
            unit = Unit.INSTANCE;
        }
        int i4 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        List<FormGroup> list = this.ToggleMessageCompanion;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<Question> questions = ((FormGroup) it.next()).getQuestions();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions, 10));
            Iterator<T> it2 = questions.iterator();
            while (!(!it2.hasNext())) {
                int i2 = ArtificialStackFrames + 49;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                if (i2 % 2 == 0) {
                    Question question = (Question) it2.next();
                    arrayList2.add(TuplesKt.to(question.getId(), question.getAnswers()));
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Question question2 = (Question) it2.next();
                arrayList2.add(TuplesKt.to(question2.getId(), question2.getAnswers()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
            ArtificialStackFrames = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 % 4;
            }
        }
        final Map map = MapsKt.toMap(arrayList);
        Single<QuestionForm> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage().observeOn(this.ColorUtilsCompanion).subscribeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 23;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return (Unit) QuestionsFormViewModel.IsEnabledMessage(624620228, -624620225, new Object[]{this.IsEnabledMessage}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
                }
                int i7 = 95 / 0;
                return (Unit) QuestionsFormViewModel.IsEnabledMessage(624620228, -624620225, new Object[]{this.IsEnabledMessage}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
            }
        };
        Single<QuestionForm> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 85;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                QuestionsFormViewModel.IsEnabledMessage(function1, obj2);
                int i8 = ColorUtilsCompanion + 55;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit unitColorUtils;
                int i5 = 2 % 2;
                int i6 = ColorUtils + 93;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    unitColorUtils = QuestionsFormViewModel.ColorUtils(this.IsEnabledMessage, map, (QuestionForm) obj2);
                    int i7 = 1 / 0;
                } else {
                    unitColorUtils = QuestionsFormViewModel.ColorUtils(this.IsEnabledMessage, map, (QuestionForm) obj2);
                }
                int i8 = ColorUtils + 95;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
        Consumer<? super QuestionForm> consumer = new Consumer() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 125;
                FlutterError = i6 % 128;
                Object obj3 = null;
                if (i6 % 2 != 0) {
                    QuestionsFormViewModel.ColorUtilsCompanion(function12, obj2);
                    obj3.hashCode();
                    throw null;
                }
                QuestionsFormViewModel.ColorUtilsCompanion(function12, obj2);
                int i7 = FlutterError + 45;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                obj3.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Unit unitIsEnabledMessage = QuestionsFormViewModel.IsEnabledMessage(this.FlutterError, (Throwable) obj2);
                int i8 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unitIsEnabledMessage;
            }
        };
        Disposable disposableSubscribe = singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                QuestionsFormViewModel.IsEnabledMessageCompanion(function13, obj2);
                int i8 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        if (this.WakelockPlusApi + 1 >= this.ToggleMessageCompanion.size()) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
            this.Messages_gKt.setValue(QuestionsNavigation.IsEnabledMessage);
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        MutableLiveData<FormGroup> mutableLiveData = this.ToggleMessage;
        List<FormGroup> list = this.ToggleMessageCompanion;
        int i6 = this.WakelockPlusApi + 1;
        this.WakelockPlusApi = i6;
        mutableLiveData.setValue(list.get(i6));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = QuestionsFormDirection.ColorUtilsCompanion;
    }

    public final void ColorUtilsCompanion(List<Pair<String, String>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iToggleMessageCompanion = ToggleMessageCompanion();
        if (!ColorUtils(iToggleMessageCompanion)) {
            IsEnabledMessage(-999521954, 999521955, new Object[]{this, Integer.valueOf(iToggleMessageCompanion)}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
        } else {
            ColorUtils(iToggleMessageCompanion, p0);
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = QuestionsFormDirection.IsEnabledMessageCompanion;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int ToggleMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.ArtificialStackFrames
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L23
            int r1 = r4.WakelockPlusApiCompanion()
            int r2 = r4.WakelockPlusApi
            int r2 = r2 - r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 >= 0) goto L41
            goto L37
        L23:
            int r1 = r4.WakelockPlusApiCompanion()
            int r2 = r4.WakelockPlusApi
            int r2 = r2 + r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 >= 0) goto L41
        L37:
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r1 = 0
        L41:
            if (r1 == 0) goto L48
            int r1 = r1.intValue()
            goto L49
        L48:
            r1 = 0
        L49:
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 13
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.ArtificialStackFrames = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel.ToggleMessageCompanion():int");
    }

    private final boolean ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        if ((!this.ToggleMessageCompanion.isEmpty()) && p0 >= 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            if (p0 < this.ToggleMessageCompanion.size()) {
                return true;
            }
        }
        return false;
    }

    private final void ColorUtils(int p0, List<Pair<String, String>> p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.get(p0).setQuestions(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ToggleMessageCompanion.get(p0).getQuestions(), p1));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuestionsFormViewModel questionsFormViewModel = (QuestionsFormViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int size = questionsFormViewModel.ToggleMessageCompanion.size();
        StringBuilder sb = new StringBuilder("[Activation][UPDATE] Invalid position or empty formGroups: position=");
        sb.append(iIntValue);
        sb.append(", formGroups.size=");
        sb.append(size);
        String string = sb.toString();
        QuestionsInvalidException questionsInvalidException = new QuestionsInvalidException(string);
        questionsFormViewModel.FlutterError.IsEnabledMessage(questionsInvalidException);
        questionsFormViewModel.ColorUtils.ColorUtilsCompanion(new StackTraceErrorEvent(string, questionsInvalidException));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final int WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.WakelockPlusApiCompanionExternalSyntheticLambda1.ordinal()];
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            int i3 = ArtificialStackFrames + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return -1;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i6 = i5 + 45;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0 ? i2 != 3 : i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i7 = i5 + 61;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return 0;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuestionsFormViewModel questionsFormViewModel = (QuestionsFormViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(questionsFormViewModel);
        }
        ColorUtilsCompanion(questionsFormViewModel);
        throw null;
    }

    public final void WakelockPlusApi() {
        IsEnabledMessage(158099087, -158099085, new Object[]{this}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
    }

    public final MutableLiveData<QuestionsState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<QuestionsState> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<QuestionsNavigation> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<QuestionsNavigation> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<FormGroup> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<FormGroup> mutableLiveData = this.ToggleMessage;
        int i5 = i3 + 49;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(int p0) {
        IsEnabledMessage(-999521954, 999521955, new Object[]{this, Integer.valueOf(p0)}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessage(1413598971, -1413598971, new Object[]{function1, obj}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(QuestionsFormViewModel questionsFormViewModel, Map map, QuestionForm questionForm) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(questionsFormViewModel, map, questionForm);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(1413598971, -1413598971, new Object[]{function1, obj}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(QuestionsFormViewModel questionsFormViewModel) {
        return (Unit) IsEnabledMessage(624620228, -624620225, new Object[]{questionsFormViewModel}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(QuestionsFormViewModel questionsFormViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(questionsFormViewModel, th);
            throw null;
        }
        Unit unitFlutterError = FlutterError(questionsFormViewModel, th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[QuestionsFormDirection.values().length];
            try {
                iArr[QuestionsFormDirection.FlutterError.ordinal()] = 1;
                int i = ColorUtilsCompanion + 11;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionsFormDirection.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuestionsFormDirection.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }
}
