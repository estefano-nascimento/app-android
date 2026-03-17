package br.com.xpinc.global.customeradditionalquestions.extensions;

import br.com.xpinc.global.customeradditionalquestions.components.model.FormOptionVO;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Option;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionType;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Validation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0005\u0010\u0010"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "", "FlutterError", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;)Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "IsEnabledMessage", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Option;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QuestionExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.global.customeradditionalquestions.components.model.FormVO IsEnabledMessageCompanion(br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question r14) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion(br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question):br.com.xpinc.global.customeradditionalquestions.components.model.FormVO");
    }

    private static final String FlutterError(Question question) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Validation validation = question.getValidation();
        if (validation != null) {
            int i4 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                validation.getInvalidMessage();
                throw null;
            }
            String invalidMessage = validation.getInvalidMessage();
            if (invalidMessage != null) {
                return invalidMessage;
            }
        }
        return "";
    }

    private static final String ColorUtilsCompanion(Question question) {
        String requiredMessage;
        int i = 2 % 2;
        Validation validation = question.getValidation();
        if (validation == null || (requiredMessage = validation.getRequiredMessage()) == null) {
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            requiredMessage = "";
        }
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return requiredMessage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r4 == 6) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        r4 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.ColorUtilsCompanion + 59;
        br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r4 = br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CURRENCY;
        r1 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.ColorUtilsCompanion + 71;
        br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.TEXT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CPF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CNPJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r4 != 5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r4 != 4) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (r4 == 5) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.global.customeradditionalquestions.components.model.TypeField IsEnabledMessage(br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionType r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 5
            java.lang.String r3 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L44
            goto L2d
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 4
            if (r4 == r1) goto L44
        L2d:
            if (r4 == r2) goto L41
            r1 = 6
            if (r4 == r1) goto L3e
            int r4 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.ColorUtilsCompanion
            int r4 = r4 + 59
            int r1 = r4 % 128
            br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r4 = br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.TEXT
            goto L4f
        L3e:
            br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r4 = br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CPF
            goto L4f
        L41:
            br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r4 = br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CNPJ
            goto L4f
        L44:
            br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r4 = br.com.xpinc.global.customeradditionalquestions.components.model.TypeField.CURRENCY
            int r1 = br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.ColorUtilsCompanion
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.extensions.QuestionExtKt.IsEnabledMessage(br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionType):br.com.xpinc.global.customeradditionalquestions.components.model.TypeField");
    }

    private static final List<FormOptionVO> FlutterError(List<Option> list) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (Option option : list) {
            arrayList.add(new FormOptionVO(option.getId(), option.getDescription(), option.getValue()));
            int i4 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return arrayList;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[QuestionType.values().length];
            try {
                iArr[QuestionType.Radio.ordinal()] = 1;
                int i = IsEnabledMessage + 61;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionType.Multi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuestionType.TextField.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuestionType.CurrencyField.ordinal()] = 4;
                int i4 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuestionType.CNPJ.ordinal()] = 5;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuestionType.CPF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
