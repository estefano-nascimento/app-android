package br.com.xpinc.stock.services.survey.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/AnswerRequest;", "", "", "questionId", "", "answersIds", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/survey/data/model/AnswerRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getQuestionId", "Ljava/util/List;", "getAnswersIds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnswerRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<String> answersIds;
    private final String questionId;

    public AnswerRequest(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.questionId = str;
        this.answersIds = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.questionId;
        List<String> list = this.answersIds;
        StringBuilder sb = new StringBuilder("AnswerRequest(questionId=");
        sb.append(str);
        sb.append(", answersIds=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.questionId.hashCode();
        return i3 == 0 ? (iHashCode + 79) >> this.answersIds.hashCode() : (iHashCode * 31) + this.answersIds.hashCode();
    }

    public final String getQuestionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.questionId;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getAnswersIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.answersIds;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.services.survey.data.model.AnswerRequest) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r1 = r1 + 87;
        br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r6 = (br.com.xpinc.stock.services.survey.data.model.AnswerRequest) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.questionId, r6.questionId) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r6 = br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion + 97;
        br.com.xpinc.stock.services.survey.data.model.AnswerRequest.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if ((r6 % 2) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.answersIds, r6.answersIds) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r6 = br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion + 101;
        br.com.xpinc.stock.services.survey.data.model.AnswerRequest.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.data.model.AnswerRequest.FlutterError
            int r2 = r1 + 25
            int r3 = r2 % 128
            br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L15
            r2 = 3
            int r2 = r2 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r3
        L18:
            boolean r2 = r6 instanceof br.com.xpinc.stock.services.survey.data.model.AnswerRequest
            if (r2 != 0) goto L24
            int r1 = r1 + 87
            int r6 = r1 % 128
            br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r4
        L24:
            br.com.xpinc.stock.services.survey.data.model.AnswerRequest r6 = (br.com.xpinc.stock.services.survey.data.model.AnswerRequest) r6
            java.lang.String r1 = r5.questionId
            java.lang.String r2 = r6.questionId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3d
            int r6 = br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion
            int r6 = r6 + 97
            int r1 = r6 % 128
            br.com.xpinc.stock.services.survey.data.model.AnswerRequest.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L3c
            return r3
        L3c:
            return r4
        L3d:
            java.util.List<java.lang.String> r1 = r5.answersIds
            java.util.List<java.lang.String> r6 = r6.answersIds
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L51
            int r6 = br.com.xpinc.stock.services.survey.data.model.AnswerRequest.ColorUtilsCompanion
            int r6 = r6 + 101
            int r1 = r6 % 128
            br.com.xpinc.stock.services.survey.data.model.AnswerRequest.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L51:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.data.model.AnswerRequest.equals(java.lang.Object):boolean");
    }

    public final AnswerRequest copy(String questionId, List<String> answersIds) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questionId, "");
        Intrinsics.checkNotNullParameter(answersIds, "");
        AnswerRequest answerRequest = new AnswerRequest(questionId, answersIds);
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return answerRequest;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.answersIds;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.questionId;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnswerRequest copy$default(AnswerRequest answerRequest, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String str2 = answerRequest.questionId;
            int i6 = i3 + 111;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = str2;
        }
        if ((i & 2) != 0) {
            list = answerRequest.answersIds;
        }
        return answerRequest.copy(str, list);
    }
}
