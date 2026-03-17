package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/AnswersDTO;", "", "", "", "answers", "", UserMetadata.KEYDATA_FILENAME, "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "component1", "()Ljava/util/Map;", "component2", "()Ljava/util/List;", "copy", "(Ljava/util/Map;Ljava/util/List;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/AnswersDTO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getAnswers", "Ljava/util/List;", "getKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnswersDTO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Map<String, Object> answers;
    private final List<String> keys;

    public AnswersDTO(Map<String, ? extends Object> map, List<String> list) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.answers = map;
        this.keys = list;
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, Object> map = this.answers;
        List<String> list = this.keys;
        StringBuilder sb = new StringBuilder("AnswersDTO(answers=");
        sb.append(map);
        sb.append(", keys=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 11 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.answers.hashCode() * 31) + this.keys.hashCode();
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return iHashCode;
    }

    public final List<String> getKeys() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.keys;
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return list;
    }

    public final Map<String, Object> getAnswers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.answers;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO) == true) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.answers, r6.answers) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.ColorUtils + 125;
        br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if ((r6 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.keys, r6.keys) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 36
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO
            if (r1 == r2) goto L1e
            return r3
        L1e:
            br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO r6 = (br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO) r6
            java.util.Map<java.lang.String, java.lang.Object> r1 = r5.answers
            java.util.Map<java.lang.String, java.lang.Object> r4 = r6.answers
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L38
            int r6 = br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.ColorUtils
            int r6 = r6 + 125
            int r1 = r6 % 128
            br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L36
            goto L37
        L36:
            r2 = r3
        L37:
            return r2
        L38:
            java.util.List<java.lang.String> r0 = r5.keys
            java.util.List<java.lang.String> r6 = r6.keys
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L43
            return r3
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.data.model.AnswersDTO.equals(java.lang.Object):boolean");
    }

    public final AnswersDTO copy(Map<String, ? extends Object> answers, List<String> keys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(answers, "");
        Intrinsics.checkNotNullParameter(keys, "");
        AnswersDTO answersDTO = new AnswersDTO(answers, keys);
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return answersDTO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.keys;
        int i4 = i2 + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final Map<String, Object> component1() {
        Map<String, Object> map;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            map = this.answers;
            int i4 = 25 / 0;
        } else {
            map = this.answers;
        }
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnswersDTO copy$default(AnswersDTO answersDTO, Map map, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 1;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            map = answersDTO.answers;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 17;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            if (i5 % 2 == 0) {
                List<String> list2 = answersDTO.keys;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = answersDTO.keys;
            int i7 = i6 + 7;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return answersDTO.copy(map, list);
    }
}
