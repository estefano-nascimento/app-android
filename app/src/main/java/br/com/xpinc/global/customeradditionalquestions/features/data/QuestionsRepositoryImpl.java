package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.global.customeradditionalquestions.QuestionsBrand;
import br.com.xpinc.global.customeradditionalquestions.extensions.StringExtKt;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.AdditionalQuestionsAnswersResponse;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.CustomerQuestionsDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ErrorNotAuthorized;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ErrorUnknown;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.Success;
import br.com.xpinc.global.customeradditionalquestions.features.domain.exceptions.QuestionsInvalidException;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.StackTraceErrorEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.agent.Global;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\u001c\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u001c\u0010\u001f\u001a\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepositoryImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "service", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsService;", "cache", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCache;", "brand", "Lbr/com/xpinc/global/customeradditionalquestions/QuestionsBrand;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "monitorLogger", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsService;Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCache;Lbr/com/xpinc/global/customeradditionalquestions/QuestionsBrand;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;)V", "getQuestions", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "sendAnswers", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/AdditionalQuestionsAnswersResponse;", "signatureKeys", "", "", "saveAnswers", "", "answers", "Ljava/util/HashMap;", "", "hasCachedAnswers", "", "getWelcomeAsset", "", "getErrorMessage", "request", "httpMessage", "Companion", "customeradditionalquestions_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsRepositoryImpl implements QuestionsRepository {
    public static final Companion ColorUtils = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private final AnswersCache ColorUtilsCompanion;
    private final IReporter FlutterError;
    private final QuestionsBrand IsEnabledMessage;
    private final Logger IsEnabledMessageCompanion;
    private final QuestionsService WakelockPlusApiCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i | i6);
        int i9 = (~((~i6) | i)) | (~(i | i4));
        int i10 = i + i4 + i2 + (32217706 * i5) + (238734613 * i3);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i) - 528416768) + (677943110 * i4) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i2) + ((-154927104) * i5) + ((-131989504) * i3) + ((-1876361216) * i11);
        int i13 = ((i * 1127137324) - 440746823) + (i4 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i2 * 1127136485) + (i5 * 976419026) + (i3 * 1106960329) + (i11 * 279773184);
        int i14 = i12 + (i13 * i13 * (-1943076864));
        if (i14 == 1) {
            QuestionsRepositoryImpl questionsRepositoryImpl = (QuestionsRepositoryImpl) objArr[0];
            HashMap<String, Object> map = (HashMap) objArr[1];
            int i15 = 2 % 2;
            int i16 = Messages_gKt + 3;
            WakelockPlusApi = i16 % 128;
            int i17 = i16 % 2;
            Intrinsics.checkNotNullParameter(map, "");
            questionsRepositoryImpl.ColorUtilsCompanion.IsEnabledMessage(map);
            int i18 = WakelockPlusApi + 87;
            Messages_gKt = i18 % 128;
            int i19 = i18 % 2;
            return null;
        }
        if (i14 != 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        Pair pair = (Pair) objArr[0];
        int i20 = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Object first = pair.getFirst();
        String strIsEnabledMessageCompanion = StringExtKt.IsEnabledMessageCompanion((String) pair.getSecond());
        StringBuilder sb = new StringBuilder("Question ID: ");
        sb.append(first);
        sb.append(", Answer: ");
        sb.append(strIsEnabledMessageCompanion);
        String string = sb.toString();
        int i21 = Messages_gKt + 87;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % 2;
        return string;
    }

    @Inject
    public QuestionsRepositoryImpl(QuestionsService questionsService, AnswersCache answersCache, QuestionsBrand questionsBrand, IReporter iReporter, Logger logger) {
        Intrinsics.checkNotNullParameter(questionsService, "");
        Intrinsics.checkNotNullParameter(answersCache, "");
        Intrinsics.checkNotNullParameter(questionsBrand, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(logger, "");
        this.WakelockPlusApiCompanion = questionsService;
        this.ColorUtilsCompanion = answersCache;
        this.IsEnabledMessage = questionsBrand;
        this.FlutterError = iReporter;
        this.IsEnabledMessageCompanion = logger;
    }

    private static final CustomerQuestionsDTO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CustomerQuestionsDTO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CustomerQuestionsDTO customerQuestionsDTO = (CustomerQuestionsDTO) function1.invoke(obj);
        int i3 = 5 / 0;
        return customerQuestionsDTO;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository
    public final Single<CustomerQuestionsDTO> ColorUtils() {
        int i = 2 % 2;
        Single<Response<CustomerQuestionsDTO>> singleIsEnabledMessage = this.WakelockPlusApiCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws QuestionsServerException, QuestionsUnknownException, QuestionsNotAuthorizedException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CustomerQuestionsDTO customerQuestionsDTOFlutterError = QuestionsRepositoryImpl.FlutterError(this.FlutterError, (Response) obj);
                int i5 = IsEnabledMessageCompanion + 39;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return customerQuestionsDTOFlutterError;
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomerQuestionsDTO customerQuestionsDTOIsEnabledMessageCompanion = QuestionsRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return customerQuestionsDTOIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApi + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final CustomerQuestionsDTO ColorUtils(QuestionsRepositoryImpl questionsRepositoryImpl, Response response) throws QuestionsServerException, QuestionsUnknownException, QuestionsNotAuthorizedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questionsRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            String strColorUtils = ColorUtils(response.rawResponse.message());
            if (response.rawResponse.code() == 401) {
                throw new QuestionsNotAuthorizedException(strColorUtils, response.rawResponse.code());
            }
            throw new QuestionsServerException(strColorUtils, response.rawResponse.code());
        }
        CustomerQuestionsDTO customerQuestionsDTO = (CustomerQuestionsDTO) response.body;
        if (customerQuestionsDTO == null) {
            throw new QuestionsUnknownException();
        }
        int i2 = WakelockPlusApi;
        int i3 = i2 + 59;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = i2 + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return customerQuestionsDTO;
    }

    private static final AdditionalQuestionsAnswersResponse ColorUtilsCompanion(Function1 function1, Object obj) {
        AdditionalQuestionsAnswersResponse additionalQuestionsAnswersResponse;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            additionalQuestionsAnswersResponse = (AdditionalQuestionsAnswersResponse) function1.invoke(obj);
            int i3 = 45 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            additionalQuestionsAnswersResponse = (AdditionalQuestionsAnswersResponse) function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 125;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return additionalQuestionsAnswersResponse;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuestionsRepositoryImpl questionsRepositoryImpl = (QuestionsRepositoryImpl) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(questionsRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(response, "");
            response.rawResponse.isSuccessful();
            throw null;
        }
        Intrinsics.checkNotNullParameter(questionsRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.isSuccessful()) {
            int i3 = WakelockPlusApi + 11;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            questionsRepositoryImpl.ColorUtilsCompanion.IsEnabledMessageCompanion();
            return Success.INSTANCE;
        }
        String strColorUtils = ColorUtils(response.rawResponse.message());
        int iCode = response.rawResponse.code();
        if (iCode != 400) {
            return iCode != 401 ? new ErrorUnknown(response.rawResponse.code(), strColorUtils) : new ErrorNotAuthorized(response.rawResponse.code(), strColorUtils);
        }
        HashMap<String, Object> mapIsEnabledMessage = questionsRepositoryImpl.ColorUtilsCompanion.IsEnabledMessage();
        ArrayList arrayList = new ArrayList(mapIsEnabledMessage.size());
        for (Map.Entry<String, Object> entry : mapIsEnabledMessage.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue().toString()));
            int i5 = Messages_gKt + 81;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        }
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        StringBuilder sb = new StringBuilder("[Activation][BAD_REQUEST] - Invalid answers or empty cache. ");
        sb.append(size);
        sb.append(" answers found:\n");
        String string = sb.toString();
        QuestionsInvalidException questionsInvalidException = new QuestionsInvalidException(CollectionsKt.joinToString$default(arrayList2, Global.NEWLINE, string, null, 0, null, new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 53;
                ColorUtils = i8 % 128;
                Pair pair = (Pair) obj;
                if (i8 % 2 == 0) {
                    QuestionsRepositoryImpl.IsEnabledMessageCompanion(pair);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                CharSequence charSequenceIsEnabledMessageCompanion = QuestionsRepositoryImpl.IsEnabledMessageCompanion(pair);
                int i9 = ColorUtilsCompanion + 95;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return charSequenceIsEnabledMessageCompanion;
            }
        }, 28, null));
        questionsRepositoryImpl.IsEnabledMessageCompanion.ColorUtilsCompanion(new StackTraceErrorEvent(string, questionsInvalidException));
        questionsRepositoryImpl.FlutterError.FlutterError(questionsInvalidException);
        return new ErrorUnknown(response.rawResponse.code(), strColorUtils);
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.ColorUtilsCompanion();
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ String ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils("", str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils("", str);
        int i3 = Messages_gKt + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtils(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r1 = r1 ^ 1
            java.lang.String r2 = ".\n"
            if (r1 == 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Request: "
            r1.<init>(r3)
            r1.append(r5)
            r1.append(r2)
            java.lang.String r5 = r1.toString()
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl.Messages_gKt
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L2e
            int r1 = r0 % 5
        L2e:
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L52
            int r3 = br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl.WakelockPlusApi
            int r3 = r3 + 55
            int r4 = r3 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl.Messages_gKt = r4
            int r3 = r3 % r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L52
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            goto L54
        L52:
            java.lang.String r6 = ""
        L54:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepositoryImpl.ColorUtils(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository
    public final void IsEnabledMessageCompanion(HashMap<String, Object> map) {
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        IsEnabledMessage(-91821168, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 91821169, SamplingUtil.IsEnabledMessage(), new Object[]{this, map}, iIsEnabledMessage);
    }

    private static final CharSequence FlutterError(Pair pair) {
        return (CharSequence) IsEnabledMessage(-92420243, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 92420245, SamplingUtil.IsEnabledMessage(), new Object[]{pair}, SamplingUtil.IsEnabledMessage());
    }

    private static final AdditionalQuestionsAnswersResponse ColorUtilsCompanion(QuestionsRepositoryImpl questionsRepositoryImpl, Response response) {
        return (AdditionalQuestionsAnswersResponse) IsEnabledMessage(-1547573737, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 1547573737, SamplingUtil.IsEnabledMessage(), new Object[]{questionsRepositoryImpl, response}, SamplingUtil.IsEnabledMessage());
    }

    static {
        int i = ToggleMessage + 71;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ CustomerQuestionsDTO FlutterError(QuestionsRepositoryImpl questionsRepositoryImpl, Response response) throws QuestionsServerException, QuestionsUnknownException, QuestionsNotAuthorizedException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        CustomerQuestionsDTO customerQuestionsDTOColorUtils = ColorUtils(questionsRepositoryImpl, response);
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        int i5 = Messages_gKt + 79;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return customerQuestionsDTOColorUtils;
    }

    public static /* synthetic */ CustomerQuestionsDTO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CustomerQuestionsDTO customerQuestionsDTOColorUtils = ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return customerQuestionsDTOColorUtils;
    }

    public static /* synthetic */ AdditionalQuestionsAnswersResponse IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AdditionalQuestionsAnswersResponse additionalQuestionsAnswersResponseColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = Messages_gKt + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return additionalQuestionsAnswersResponseColorUtilsCompanion;
    }

    public static /* synthetic */ AdditionalQuestionsAnswersResponse IsEnabledMessage(QuestionsRepositoryImpl questionsRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        AdditionalQuestionsAnswersResponse additionalQuestionsAnswersResponse = (AdditionalQuestionsAnswersResponse) IsEnabledMessage(-1547573737, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 1547573737, SamplingUtil.IsEnabledMessage(), new Object[]{questionsRepositoryImpl, response}, iIsEnabledMessage);
        int i4 = WakelockPlusApi + 41;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return additionalQuestionsAnswersResponse;
    }

    public static /* synthetic */ CharSequence IsEnabledMessageCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        CharSequence charSequence = (CharSequence) IsEnabledMessage(-92420243, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 92420245, SamplingUtil.IsEnabledMessage(), new Object[]{pair}, iIsEnabledMessage);
        int i4 = Messages_gKt + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return charSequence;
    }
}
