package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.extensions.StringExtKt;
import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository;
import br.com.xpinc.global.customeradditionalquestions.features.domain.exceptions.QuestionsInvalidException;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.DependsOn;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.HierarchyState;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionType;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.StackTraceErrorEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.internal.measurement.zzee;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 22\u00020\u0001:\u00012B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JQ\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00152\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010\u001c\u001a\u00020!2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\"J=\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\u0017H\u0016¢\u0006\u0004\b\u0013\u0010#J\u001d\u0010$\u001a\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010\u0013\u001a\u00020!H\u0016¢\u0006\u0004\b\u0013\u0010&J)\u0010\u000e\u001a\u00020\u00122\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\u0017H\u0016¢\u0006\u0004\b\u000e\u0010\u0014JA\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010'J\u000f\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010(J1\u0010 \u001a\u00020\u001b2\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010)J?\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00162\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010*J7\u0010$\u001a\u00020\u001b2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010+J\u0019\u0010\u0013\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u0013\u0010,J\u001f\u0010-\u001a\u00020\u00122\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0002¢\u0006\u0004\b-\u0010\u0014R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00100R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractorImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "p3", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "", "Lkotlin/Pair;", "", "p4", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "FlutterError", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "WakelockPlusApiCompanion", "(Ljava/util/List;)Ljava/util/List;", "ColorUtils", "", "(Ljava/util/List;)I", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/lang/Boolean;", "()I", "(Ljava/util/List;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;Ljava/util/List;)Ljava/util/List;", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "(Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "(Ljava/lang/String;)Z", "ToggleMessageCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsInteractorImpl implements QuestionsInteractor {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final QuestionsRepository IsEnabledMessage;
    private final QuestionsMapper FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;
    private final Logger IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = i8 | i;
        int i10 = (~(i7 | i8)) | (~(i7 | i)) | (~i9);
        int i11 = ~i;
        int i12 = (~(i3 | i11 | i5)) | (~(i7 | i11 | i8)) | (~(i9 | i5));
        int i13 = ~(i8 | i11 | i5);
        int i14 = i + i5 + i2 + ((-973178360) * i6) + (1542423572 * i4);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i) - 1073741824) + ((-187520530) * i5) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i2) + (1207959552 * i6) + ((-1275068416) * i4) + (196542464 * i15);
        int i17 = (i * (-490823948)) + 944362368 + (i5 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i2 * (-490822951)) + (i6 * 2145288392) + (i4 * 779328756) + (i15 * (-1138819072));
        int i18 = i16 + (i17 * i17 * 1440284672);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public QuestionsInteractorImpl(QuestionsRepository questionsRepository, QuestionsMapper questionsMapper, IReporter iReporter, Logger logger) {
        Intrinsics.checkNotNullParameter(questionsRepository, "");
        Intrinsics.checkNotNullParameter(questionsMapper, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(logger, "");
        this.IsEnabledMessage = questionsRepository;
        this.FlutterError = questionsMapper;
        this.ColorUtilsCompanion = iReporter;
        this.IsEnabledMessageCompanion = logger;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final Single<QuestionForm> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.FlutterError(this.IsEnabledMessage.ColorUtils());
            throw null;
        }
        Single<QuestionForm> singleFlutterError = this.FlutterError.FlutterError(this.IsEnabledMessage.ColorUtils());
        int i3 = WakelockPlusApiCompanion + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return singleFlutterError;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final void IsEnabledMessageCompanion(List<FormGroup> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessageCompanion(this.FlutterError.FlutterError(p0));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessageCompanion(this.FlutterError.FlutterError(p0));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final HierarchyState FlutterError(boolean p0, List<Question> p1, List<Pair<String, String>> p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        if (p1 != null) {
            Iterator<T> it = p1.iterator();
            if (it.hasNext()) {
                int i4 = WakelockPlusApiCompanion + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = WhenMappings.$EnumSwitchMapping$0[((Question) it.next()).getType().ordinal()];
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Question question = (Question) it.next();
                switch (WhenMappings.$EnumSwitchMapping$0[question.getType().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return ColorUtils();
                    case 5:
                        return ColorUtils(p2, p3);
                    case 6:
                        Object[] objArr = {question, p1, Boolean.valueOf(p0), p3, p4};
                        return (HierarchyState) FlutterError(1921455133, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), objArr, -1921455131, zzee.ColorUtils());
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        return HierarchyState.None;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final List<Question> WakelockPlusApiCompanion(List<Question> p0) {
        Question question;
        Object next;
        int i = 2 % 2;
        ArrayList arrayList = null;
        if (p0 != null) {
            int i2 = WakelockPlusApiCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                p0.iterator();
                throw null;
            }
            Iterator<T> it = p0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Question) next).getDependsOn() != null) {
                    break;
                }
            }
            question = (Question) next;
        } else {
            question = null;
        }
        if (p0 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : p0) {
                int i3 = ColorUtils + 65;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                List<Pair<String, String>> answers = ((Question) obj).getAnswers();
                if (answers instanceof Collection) {
                    int i5 = WakelockPlusApiCompanion + 17;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        answers.isEmpty();
                        throw null;
                    }
                    if (!answers.isEmpty()) {
                    }
                }
                Iterator<T> it2 = answers.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Boolean.parseBoolean((String) ((Pair) it2.next()).getSecond())) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
            arrayList = arrayList2;
        }
        return (List) FlutterError(2057870328, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{p0, question, arrayList}, -2057870327, zzee.ColorUtils());
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final List<Question> ColorUtils(List<Question> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 == null) {
            return null;
        }
        int i4 = i3 + 43;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return p0.subList(1, p0.size());
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final int FlutterError(List<Question> p0) {
        int i = 2 % 2;
        int size = 0;
        int iColorUtils = zzee.ColorUtils();
        FlutterError(-1590222042, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), new Object[]{p0}, 1590222042, zzee.ColorUtils());
        if (p0 != null) {
            int i2 = ColorUtils + 27;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            size = p0.size();
        }
        int i4 = ColorUtils + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        throw null;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final List<Question> IsEnabledMessageCompanion(List<Question> p0, List<Pair<String, String>> p1) {
        CharSequence charSequence;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List<Pair<String, String>> list = p1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Pair pair = (Pair) obj;
            CharSequence charSequence2 = (CharSequence) pair.getFirst();
            if (charSequence2 != null && charSequence2.length() != 0 && (charSequence = (CharSequence) pair.getSecond()) != null) {
                int i2 = WakelockPlusApiCompanion + 93;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    charSequence.length();
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                if (charSequence.length() == 0) {
                }
            }
            arrayList.add(obj);
            int i3 = ColorUtils + 77;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        List<Pair<String, String>> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (!mutableList.isEmpty()) {
            int i5 = WakelockPlusApiCompanion + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage(mutableList);
            return p0;
        }
        for (Question question : p0) {
            ArrayList arrayList2 = new ArrayList();
            int i7 = ColorUtils + 79;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((Pair) obj3).getFirst(), question.getId())) {
                    arrayList2.add(obj3);
                }
            }
            question.setAnswers(CollectionsKt.toMutableList((Collection) arrayList2));
        }
        return p0;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = ColorUtils + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iColorUtilsCompanion;
    }

    private static final CharSequence IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Object first = pair.getFirst();
        String strIsEnabledMessageCompanion = StringExtKt.IsEnabledMessageCompanion((String) pair.getSecond());
        StringBuilder sb = new StringBuilder("Question ID: ");
        sb.append(first);
        sb.append(", Answer: ");
        sb.append(strIsEnabledMessageCompanion);
        String string = sb.toString();
        int i2 = ColorUtils + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    public final void IsEnabledMessage(List<Pair<String, String>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strJoinToString$default = CollectionsKt.joinToString$default(p0, Global.NEWLINE, "[Activation][Validation] Invalid answers found while validating:\n", null, 0, null, new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CharSequence charSequenceFlutterError = QuestionsInteractorImpl.FlutterError((Pair) obj);
                int i5 = IsEnabledMessage + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return charSequenceFlutterError;
            }
        }, 28, null);
        StringBuilder sb = new StringBuilder("[Activation][Validation] Invalid answers found while validating\n");
        sb.append(strJoinToString$default);
        QuestionsInvalidException questionsInvalidException = new QuestionsInvalidException(sb.toString());
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(new StackTraceErrorEvent(strJoinToString$default, questionsInvalidException));
        this.ColorUtilsCompanion.FlutterError(questionsInvalidException);
        int i2 = ColorUtils + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 18 / 0;
        }
    }

    private static HierarchyState ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HierarchyState hierarchyState = HierarchyState.None;
        int i4 = ColorUtils + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return hierarchyState;
        }
        throw null;
    }

    private static HierarchyState ColorUtils(List<Pair<String, String>> p0, String p1) {
        Object next;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = p0.iterator();
        while (true) {
            if (!it.hasNext()) {
                int i4 = WakelockPlusApiCompanion + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                next = null;
                break;
            }
            int i6 = ColorUtils + 93;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.areEqual(((Pair) it.next()).getFirst(), p1);
                throw null;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Pair) next).getFirst(), p1)) {
                break;
            }
        }
        Pair pair = (Pair) next;
        String str = pair != null ? (String) pair.getSecond() : null;
        return IsEnabledMessageCompanion(str) ? Boolean.parseBoolean(str) ? HierarchyState.Full : HierarchyState.Normal : HierarchyState.None;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Question question = (Question) objArr[0];
        List list = (List) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        String str = (String) objArr[3];
        String str2 = (String) objArr[4];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0 ? question.getOptions().size() != 1 : question.getOptions().size() != 0) {
            HierarchyState hierarchyStateColorUtilsCompanion = ColorUtilsCompanion(list, zBooleanValue, str, str2);
            int i3 = ColorUtils + 33;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return hierarchyStateColorUtilsCompanion;
        }
        int i5 = ColorUtils + 29;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return HierarchyState.None;
        }
        HierarchyState hierarchyState = HierarchyState.None;
        throw null;
    }

    private static HierarchyState ColorUtilsCompanion(List<Question> p0, boolean p1, String p2, String p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            for (Question question : p0) {
                int i4 = WakelockPlusApiCompanion + 93;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                if (question.getDependsOn() != null) {
                    if (question != null) {
                        int i6 = ColorUtils + 39;
                        WakelockPlusApiCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        DependsOn dependsOn = question.getDependsOn();
                        if (Intrinsics.areEqual(dependsOn != null ? dependsOn.getQuestionId() : null, p2) && Intrinsics.areEqual(question.getDependsOn().getOptionId(), p3)) {
                            return p1 ? HierarchyState.Normal : HierarchyState.Full;
                        }
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return HierarchyState.None;
    }

    private static boolean IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        WakelockPlusApiCompanion = i2 % 128;
        boolean z = true;
        if (i2 % 2 != 0 ? !StringsKt.equals$default(p0, "true", false, 2, null) : !StringsKt.equals$default(p0, "true", true, 5, null)) {
            if (!StringsKt.equals$default(p0, "false", false, 2, null)) {
                z = false;
            }
        }
        int i3 = WakelockPlusApiCompanion + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 10 / 0;
        }
        return z;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 0;
        List list = (List) objArr[0];
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (list != null) {
            Iterator it = list.iterator();
            int i4 = ColorUtils + 43;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            while (it.hasNext()) {
                int i6 = WakelockPlusApiCompanion + 51;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    it.next();
                    obj.hashCode();
                    throw null;
                }
                Object next = it.next();
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Question question = (Question) next;
                if (i > 0) {
                    question.setAnswers(new ArrayList());
                }
                i++;
            }
        }
        return null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    @Override // br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean ColorUtilsCompanion(java.util.List<java.lang.Boolean> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r1 = r6 instanceof java.util.Collection
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L2e
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.WakelockPlusApiCompanion
            int r1 = r1 + 11
            int r4 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L25
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2e
            goto L64
        L25:
            java.util.Collection r6 = (java.util.Collection) r6
            r6.isEmpty()
            r3.hashCode()
            throw r3
        L2e:
            java.util.Iterator r6 = r6.iterator()
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.ColorUtils
            int r1 = r1 + 33
            int r4 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
        L3b:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L64
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.ColorUtils
            int r1 = r1 + 119
            int r4 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r6.next()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L3b
            r2 = 1
            goto L64
        L5a:
            java.lang.Object r6 = r6.next()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            throw r3
        L64:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractorImpl.ColorUtilsCompanion(java.util.List):java.lang.Boolean");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        List list;
        List list2 = (List) objArr[0];
        Question question = (Question) objArr[1];
        List list3 = (List) objArr[2];
        int i = 2 % 2;
        Object obj = null;
        if (question == null || (list = list3) == null || list.isEmpty()) {
            if (list2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((Question) obj2).getDependsOn() != null) {
                    int i2 = WakelockPlusApiCompanion + 79;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    if (!r4.getAnswers().isEmpty()) {
                    }
                }
                arrayList.add(obj2);
            }
            return arrayList;
        }
        int i4 = ColorUtils + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (list2 == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            Question question2 = (Question) obj3;
            if (question2.getDependsOn() != null) {
                String questionId = question2.getDependsOn().getQuestionId();
                DependsOn dependsOn = question.getDependsOn();
                if (!Intrinsics.areEqual(questionId, dependsOn != null ? dependsOn.getQuestionId() : null) || !Intrinsics.areEqual(question2.getDependsOn().getOptionId(), question.getDependsOn().getOptionId())) {
                }
            }
            arrayList2.add(obj3);
        }
        ArrayList arrayList3 = arrayList2;
        int i5 = ColorUtils + 43;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return arrayList3;
    }

    private static void ToggleMessageCompanion(List<Question> p0) {
        int iColorUtils = zzee.ColorUtils();
        FlutterError(-1590222042, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), new Object[]{p0}, 1590222042, zzee.ColorUtils());
    }

    private static HierarchyState FlutterError(Question p0, List<Question> p1, boolean p2, String p3, String p4) {
        Object[] objArr = {p0, p1, Boolean.valueOf(p2), p3, p4};
        return (HierarchyState) FlutterError(1921455133, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), objArr, -1921455131, zzee.ColorUtils());
    }

    private static List<Question> IsEnabledMessageCompanion(List<Question> p0, Question p1, List<Question> p2) {
        Object[] objArr = {p0, p1, p2};
        return (List) FlutterError(2057870328, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), objArr, -2057870327, zzee.ColorUtils());
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[QuestionType.values().length];
            try {
                iArr[QuestionType.TextField.ordinal()] = 1;
                int i = IsEnabledMessage + 59;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 5 % 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionType.CurrencyField.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuestionType.CNPJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuestionType.CPF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuestionType.Radio.ordinal()] = 5;
                int i4 = IsEnabledMessage + 27;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuestionType.Multi.ordinal()] = 6;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        int i = ToggleMessage + 113;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ CharSequence FlutterError(Pair pair) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(pair);
        }
        IsEnabledMessage(pair);
        throw null;
    }
}
