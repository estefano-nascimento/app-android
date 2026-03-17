package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.features.data.QuestionsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractorImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/AdditionalQuestionsInteractor;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "p0", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;)V", "IsEnabledMessage", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdditionalQuestionsInteractorImpl implements AdditionalQuestionsInteractor {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final QuestionsRepository ColorUtilsCompanion;

    @Inject
    public AdditionalQuestionsInteractorImpl(QuestionsRepository questionsRepository) {
        Intrinsics.checkNotNullParameter(questionsRepository, "");
        this.ColorUtilsCompanion = questionsRepository;
    }
}
