package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/Success;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/AdditionalQuestionsAnswersResponse;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Success extends AdditionalQuestionsAnswersResponse {
    public static final Success INSTANCE = new Success();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private Success() {
        super(null);
    }

    static {
        int i = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
