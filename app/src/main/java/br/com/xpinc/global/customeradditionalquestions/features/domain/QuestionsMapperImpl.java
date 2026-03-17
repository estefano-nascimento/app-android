package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.extensions.StringExtKt;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.CustomerQuestionsDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.DependsOnQuestionDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.QuestionDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.QuestionGroupDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.QuestionOptionsDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.TextDTO;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ValidationDTO;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Action;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.DependsOn;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Option;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionType;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Validation;
import br.com.xpinc.mobile.commons.extensions.MasksUtilsKt;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\b\u0010\u0010J3\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\b\u0010\u0013J3\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J;\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0017J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001d0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u001eJ\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0006\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\b\u0010\u001fJ%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020!0\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u001eJ\u001b\u0010\b\u001a\u0004\u0018\u00010#2\b\u0010\u0006\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b\b\u0010$J\u001b\u0010\u0015\u001a\u0004\u0018\u00010&2\b\u0010\u0006\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b\u0015\u0010'J\u001b\u0010\u001b\u001a\u0004\u0018\u00010)2\b\u0010\u0006\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b\u001b\u0010*J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020+H\u0002¢\u0006\u0004\b\u0012\u0010,J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020+H\u0002¢\u0006\u0004\b\u0015\u0010,J\u0017\u0010\u0012\u001a\u00020-2\u0006\u0010\u0006\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010."}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapperImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "<init>", "()V", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "FlutterError", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "(Ljava/util/List;)Ljava/util/HashMap;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "ColorUtils", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;)Ljava/util/HashMap;", "ColorUtilsCompanion", "IsEnabledMessage", "p1", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/HashMap;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionGroupDTO;", "(Ljava/util/List;)Ljava/util/List;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionGroupDTO;)Ljava/util/List;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionOptionsDTO;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Option;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionDTO;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionDTO;)Ljava/lang/String;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "(Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsMapperImpl implements QuestionsMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i5));
        int i12 = (~(i5 | i7)) | (~(i8 | i10));
        int i13 = ~(i3 | i4);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i3 + i4 + i2 + ((-1585779005) * i) + (640148872 * i6);
        int i17 = i16 * i16;
        int i18 = (i3 * 308833806) + 153878528 + (308833806 * i4) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i2) + (1159200768 * i) + ((-734003200) * i6) + (2089549824 * i17);
        int i19 = (i3 * (-1291220770)) + 263398195 + (i4 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i2 * (-1291221671)) + (i * (-1079815989)) + (i6 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        if (i20 == 1) {
            return FlutterError(objArr);
        }
        if (i20 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i20 == 3) {
            return ColorUtils(objArr);
        }
        DependsOnQuestionDTO dependsOnQuestionDTO = (DependsOnQuestionDTO) objArr[0];
        int i21 = 2 % 2;
        int i22 = ColorUtilsCompanion;
        int i23 = i22 + 123;
        FlutterError = i23 % 128;
        int i24 = i23 % 2;
        if (dependsOnQuestionDTO != null) {
            return new DependsOn(dependsOnQuestionDTO.getQuestionId(), dependsOnQuestionDTO.getOptionId());
        }
        int i25 = i22 + 27;
        FlutterError = i25 % 128;
        int i26 = i25 % 2;
        return null;
    }

    @Inject
    public QuestionsMapperImpl() {
    }

    private static final QuestionForm IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        QuestionForm questionForm = (QuestionForm) function1.invoke(obj);
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionForm;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapper
    public final Single<QuestionForm> FlutterError(Single<CustomerQuestionsDTO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapperImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuestionsMapperImpl questionsMapperImpl = this.IsEnabledMessage;
                CustomerQuestionsDTO customerQuestionsDTO = (CustomerQuestionsDTO) obj;
                if (i4 == 0) {
                    return QuestionsMapperImpl.ColorUtils(questionsMapperImpl, customerQuestionsDTO);
                }
                QuestionsMapperImpl.ColorUtils(questionsMapperImpl, customerQuestionsDTO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = p0.map(new Function() { // from class: br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapperImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuestionForm questionFormColorUtilsCompanion = QuestionsMapperImpl.ColorUtilsCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 1 / 0;
                }
                return questionFormColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final QuestionForm IsEnabledMessage(QuestionsMapperImpl questionsMapperImpl, CustomerQuestionsDTO customerQuestionsDTO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(questionsMapperImpl, "");
        Intrinsics.checkNotNullParameter(customerQuestionsDTO, "");
        QuestionForm questionFormColorUtilsCompanion = questionsMapperImpl.ColorUtilsCompanion(customerQuestionsDTO);
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return questionFormColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            for (Question question : ((FormGroup) it.next()).getQuestions()) {
                if (!question.getAnswers().isEmpty()) {
                    int i6 = WhenMappings.$EnumSwitchMapping$0[question.getType().ordinal()];
                    if (i6 == 1) {
                        HashMap<String, Object> mapColorUtils = ColorUtils(question);
                        Set<String> setKeySet = mapColorUtils.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "");
                        Object objFirst = CollectionsKt.first(setKeySet);
                        Collection<Object> collectionValues = mapColorUtils.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "");
                        map.put(objFirst, CollectionsKt.first(collectionValues));
                    } else if (i6 == 2 || i6 == 3) {
                        HashMap<String, Object> mapColorUtilsCompanion = ColorUtilsCompanion(question);
                        Set<String> setKeySet2 = mapColorUtilsCompanion.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet2, "");
                        Object objFirst2 = CollectionsKt.first(setKeySet2);
                        Collection<Object> collectionValues2 = mapColorUtilsCompanion.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "");
                        map.put(objFirst2, CollectionsKt.first(collectionValues2));
                    } else {
                        int i7 = ColorUtilsCompanion + 49;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        if (i6 != 4) {
                            Iterator it2 = ((HashMap) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1628623323, -1628623320, new Object[]{question}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion())).entrySet().iterator();
                            while (!(!it2.hasNext())) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                map.put(entry.getKey(), entry.getValue());
                            }
                        } else {
                            HashMap<String, Object> mapFlutterError = FlutterError(question);
                            Set<String> setKeySet3 = mapFlutterError.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet3, "");
                            Object objFirst3 = CollectionsKt.first(setKeySet3);
                            Collection<Object> collectionValues3 = mapFlutterError.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues3, "");
                            map.put(objFirst3, CollectionsKt.first(collectionValues3));
                        }
                    }
                }
            }
        }
        return map;
    }

    private static HashMap<String, Object> ColorUtils(Question p0) {
        Object next;
        int i = 2 % 2;
        String id = p0.getId();
        List<Pair<String, String>> answers = p0.getAnswers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = answers.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                next = it.next();
                int i3 = 47 / 0;
                if (Intrinsics.areEqual(((Pair) next).getFirst(), p0.getId())) {
                    arrayList.add(next);
                    int i4 = ColorUtilsCompanion + 63;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                }
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((Pair) next).getFirst(), p0.getId())) {
                    arrayList.add(next);
                    int i42 = ColorUtilsCompanion + 63;
                    FlutterError = i42 % 128;
                    int i52 = i42 % 2;
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((String) ((Pair) it2.next()).getSecond());
            int i6 = ColorUtilsCompanion + 33;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return ColorUtils(id, arrayList3);
    }

    private static HashMap<String, Object> ColorUtilsCompanion(Question p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(p0.getId(), MasksUtilsKt.ColorUtils((String) ((Pair) CollectionsKt.first((List) p0.getAnswers())).getSecond()));
            throw null;
        }
        HashMap<String, Object> mapColorUtils = ColorUtils(p0.getId(), MasksUtilsKt.ColorUtils((String) ((Pair) CollectionsKt.first((List) p0.getAnswers())).getSecond()));
        int i3 = ColorUtilsCompanion + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return mapColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static HashMap<String, Object> FlutterError(Question p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        HashMap<String, Object> mapColorUtils = ColorUtils(p0.getId(), Double.valueOf(Double.parseDouble(StringExtKt.IsEnabledMessageCompanion((String) ((Pair) CollectionsKt.first((List) p0.getAnswers())).getSecond(), p0.getSymbol()))));
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return mapColorUtils;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Question question = (Question) objArr[0];
        int i = 2 % 2;
        HashMap map = new HashMap();
        Iterator<T> it = question.getAnswers().iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Pair pair = (Pair) it.next();
            HashMap<String, Object> mapColorUtils = ColorUtils((String) pair.getFirst(), pair.getSecond());
            Set<String> setKeySet = mapColorUtils.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "");
            Object objFirst = CollectionsKt.first(setKeySet);
            Collection<Object> collectionValues = mapColorUtils.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "");
            map.put(objFirst, CollectionsKt.first(collectionValues));
            int i4 = FlutterError + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return map;
    }

    private static HashMap<String, Object> ColorUtils(String p0, Object p1) {
        int i = 2 % 2;
        HashMap<String, Object> map = new HashMap<>();
        map.put(p0, p1);
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private final QuestionForm ColorUtilsCompanion(CustomerQuestionsDTO p0) {
        int i = 2 % 2;
        QuestionForm questionForm = new QuestionForm(p0.getEnable(), ColorUtils(p0.getGroups()));
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionForm;
    }

    private static Action IsEnabledMessageCompanion(ActionDTO p0) {
        int i = 2 % 2;
        Action action = new Action(p0.getId(), p0.getTitle(), p0.getAnalytics());
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return action;
    }

    private final List<FormGroup> ColorUtils(List<QuestionGroupDTO> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            QuestionGroupDTO questionGroupDTO = (QuestionGroupDTO) it.next();
            arrayList.add(new FormGroup(FlutterError(questionGroupDTO), questionGroupDTO.getAnalytics(), IsEnabledMessageCompanion(questionGroupDTO.getAction())));
            i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
        }
    }

    private static List<Question> FlutterError(QuestionGroupDTO p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        for (QuestionDTO questionDTO : p0.getQuestions()) {
            String id = questionDTO.getId();
            Text textIsEnabledMessageCompanion = IsEnabledMessageCompanion(questionDTO.getTitle());
            Text textIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(questionDTO.getSubtitle());
            QuestionType questionTypeColorUtils = ColorUtils(questionDTO.getType());
            boolean zIsRequired = questionDTO.isRequired();
            String strColorUtils = ColorUtils(questionDTO);
            Validation validationIsEnabledMessage = IsEnabledMessage(questionDTO.getValidation());
            Object[] objArr = {questionDTO.getDependsOn()};
            int iColorUtilsCompanion = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion();
            arrayList.add(new Question(id, textIsEnabledMessageCompanion, textIsEnabledMessageCompanion2, questionTypeColorUtils, zIsRequired, strColorUtils, validationIsEnabledMessage, (DependsOn) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1672450228, 1672450228, objArr, iColorUtilsCompanion, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()), IsEnabledMessage(questionDTO.getOptions()), null, (String) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -2100453211, 2100453212, new Object[]{questionDTO}, iColorUtilsCompanion2, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion()), 512, null));
        }
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    private static List<Option> IsEnabledMessage(List<QuestionOptionsDTO> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        if (p0 != null) {
            int i2 = FlutterError + 93;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                for (QuestionOptionsDTO questionOptionsDTO : p0) {
                    arrayList.add(new Option(questionOptionsDTO.getId(), questionOptionsDTO.getDescription(), questionOptionsDTO.getValue()));
                    int i3 = ColorUtilsCompanion + 13;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 4 / 2;
                    }
                }
            } else {
                p0.iterator();
                throw null;
            }
        }
        return arrayList;
    }

    private static Validation IsEnabledMessage(ValidationDTO p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (p0 != null) {
            return new Validation(p0.getRequiredMessage(), p0.getInvalidMessage());
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static Text IsEnabledMessageCompanion(TextDTO p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            return null;
        }
        Text text = new Text(p0.getTheme(), p0.getText());
        int i4 = ColorUtilsCompanion + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return text;
    }

    private static String ColorUtils(QuestionDTO p0) {
        int i = 2 % 2;
        String placeholder = p0.getPlaceholder();
        if (placeholder == null) {
            int i2 = FlutterError + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            placeholder = "";
        }
        int i4 = FlutterError + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return placeholder;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuestionDTO questionDTO = (QuestionDTO) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String symbol = questionDTO.getSymbol();
        if (symbol == null) {
            symbol = "";
        }
        int i4 = ColorUtilsCompanion + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return symbol;
        }
        throw null;
    }

    private static QuestionType ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        switch (p0.hashCode()) {
            case -689994667:
                if (p0.equals("cnpjField")) {
                    int i4 = ColorUtilsCompanion + 33;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return QuestionType.CNPJ;
                }
                break;
            case 48776929:
                if (p0.equals("cpfField")) {
                    return QuestionType.CPF;
                }
                break;
            case 737314414:
                if (p0.equals("multipleOptions")) {
                    int i6 = FlutterError + 99;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    QuestionType questionType = QuestionType.Multi;
                    int i8 = ColorUtilsCompanion + 85;
                    FlutterError = i8 % 128;
                    if (i8 % 2 != 0) {
                        return questionType;
                    }
                    int i9 = 5 % 2;
                    return questionType;
                }
                break;
            case 1085809513:
                if (p0.equals("currencyField")) {
                    int i10 = FlutterError + 107;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    return QuestionType.CurrencyField;
                }
                break;
            case 1689625309:
                if (p0.equals("singleOption")) {
                    return QuestionType.Radio;
                }
                break;
        }
        return QuestionType.TextField;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapperImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsMapper
    public final HashMap<String, Object> FlutterError(List<FormGroup> p0) {
        return (HashMap) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 2000685039, -2000685037, new Object[]{this, p0}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    private static String IsEnabledMessage(QuestionDTO p0) {
        return (String) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -2100453211, 2100453212, new Object[]{p0}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    private static DependsOn FlutterError(DependsOnQuestionDTO p0) {
        return (DependsOn) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1672450228, 1672450228, new Object[]{p0}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    private static HashMap<String, Object> IsEnabledMessage(Question p0) {
        return (HashMap) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1628623323, -1628623320, new Object[]{p0}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 27;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[QuestionType.values().length];
            try {
                iArr[QuestionType.Multi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionType.CPF.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuestionType.CNPJ.ordinal()] = 3;
                int i4 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuestionType.CurrencyField.ordinal()] = 4;
                int i7 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ QuestionForm ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuestionForm questionFormIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return questionFormIsEnabledMessageCompanion;
    }

    public static /* synthetic */ QuestionForm ColorUtils(QuestionsMapperImpl questionsMapperImpl, CustomerQuestionsDTO customerQuestionsDTO) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionForm questionFormIsEnabledMessage = IsEnabledMessage(questionsMapperImpl, customerQuestionsDTO);
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        int i5 = ColorUtilsCompanion + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return questionFormIsEnabledMessage;
    }
}
