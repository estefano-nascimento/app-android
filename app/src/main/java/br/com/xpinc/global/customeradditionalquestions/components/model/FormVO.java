package br.com.xpinc.global.customeradditionalquestions.components.model;

import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 #2\u00020\u0001:\u0004$%&#B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00170\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0014\u0010 \u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\nR\u0014\u0010\"\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\n\u0082\u0001\u0003'()"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "", "<init>", "()V", "", "answer", "getOptionId", "(Ljava/lang/String;)Ljava/lang/String;", "getOptionValue", "getDefaultTextField", "()Ljava/lang/String;", "getId", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "getTitle", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "title", "getDescription", "description", "", "isRequired", "()Z", "", "Lkotlin/Pair;", "getAnswers", "()Ljava/util/List;", "answers", "", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "getOptions", "options", "getRequiredMessage", "requiredMessage", "getInvalidMessage", "invalidMessage", "Companion", "FormTextFieldVO", "FormRadioButtonGroupVO", "FormMultiSelectGroupVO", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormMultiSelectGroupVO;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormRadioButtonGroupVO;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormTextFieldVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FormVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String DEFAULT_TEXT = "";
    public static final String EMPTY_SPACE = " ";
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public abstract List<Pair<String, String>> getAnswers();

    public abstract Text getDescription();

    public abstract String getId();

    public abstract String getInvalidMessage();

    public abstract List<FormOptionVO> getOptions();

    public abstract String getRequiredMessage();

    public abstract Text getTitle();

    public abstract boolean isRequired();

    private FormVO() {
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\"\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0018J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0018J\u0012\u0010%\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b%\u0010&J\u009c\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b5\u0010\u001aR,\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b\u000b\u0010\u001fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b9\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b:\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b;\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b<\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b=\u0010\u0018R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010>\u001a\u0004\b?\u0010&"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormTextFieldVO;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "title", "description", "", "Lkotlin/Pair;", "answers", "", "isRequired", "", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "options", "requiredMessage", "invalidMessage", "symbol", "hint", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "type", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "component3", "component4", "()Ljava/util/List;", "component5", "()Z", "component6", "component7", "component8", "component9", "component10", "component11", "()Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormTextFieldVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "getTitle", "getDescription", "Ljava/util/List;", "getAnswers", "Z", "getOptions", "getRequiredMessage", "getInvalidMessage", "getSymbol", "getHint", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FormTextFieldVO extends FormVO {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final List<Pair<String, String>> answers;
        private final Text description;
        private final String hint;
        private final String id;
        private final String invalidMessage;
        private final boolean isRequired;
        private final List<FormOptionVO> options;
        private final String requiredMessage;
        private final String symbol;
        private final Text title;
        private final TypeField type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormTextFieldVO(String str, Text text, Text text2, List<Pair<String, String>> list, boolean z, List<FormOptionVO> list2, String str2, String str3, String str4, String str5, TypeField typeField) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(str5, "");
            this.id = str;
            this.title = text;
            this.description = text2;
            this.answers = list;
            this.isRequired = z;
            this.options = list2;
            this.requiredMessage = str2;
            this.invalidMessage = str3;
            this.symbol = str4;
            this.hint = str5;
            this.type = typeField;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            Text text = this.title;
            Text text2 = this.description;
            List<Pair<String, String>> list = this.answers;
            boolean z = this.isRequired;
            List<FormOptionVO> list2 = this.options;
            String str2 = this.requiredMessage;
            String str3 = this.invalidMessage;
            String str4 = this.symbol;
            String str5 = this.hint;
            TypeField typeField = this.type;
            StringBuilder sb = new StringBuilder("FormTextFieldVO(id=");
            sb.append(str);
            sb.append(", title=");
            sb.append(text);
            sb.append(", description=");
            sb.append(text2);
            sb.append(", answers=");
            sb.append(list);
            sb.append(", isRequired=");
            sb.append(z);
            sb.append(", options=");
            sb.append(list2);
            sb.append(", requiredMessage=");
            sb.append(str2);
            sb.append(", invalidMessage=");
            sb.append(str3);
            sb.append(", symbol=");
            sb.append(str4);
            sb.append(", hint=");
            sb.append(str5);
            sb.append(", type=");
            sb.append(typeField);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final boolean isRequired() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isRequired;
            int i5 = i2 + 75;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0038 A[PHI: r1 r3 r4
          0x0038: PHI (r1v28 int) = (r1v5 int), (r1v30 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0038: PHI (r3v7 br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text) = 
          (r3v0 br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text)
          (r3v9 br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text)
         binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0038: PHI (r4v5 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r1 r4
          0x0026: PHI (r1v6 int) = (r1v5 int), (r1v30 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0026: PHI (r4v1 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r12 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r1 = r1 + 77
                int r2 = r1 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L1b
                java.lang.String r1 = r12.id
                int r1 = r1.hashCode()
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r3 = r12.title
                r4 = 1
                if (r3 != 0) goto L38
                goto L26
            L1b:
                java.lang.String r1 = r12.id
                int r1 = r1.hashCode()
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r3 = r12.title
                r4 = r2
                if (r3 != 0) goto L38
            L26:
                int r3 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion
                int r3 = r3 + 63
                int r5 = r3 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion = r5
                int r3 = r3 % r0
                int r5 = r5 + 109
                int r3 = r5 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r3
                int r5 = r5 % r0
                r3 = r2
                goto L45
            L38:
                int r3 = r3.hashCode()
                int r5 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r5 = r5 + 99
                int r6 = r5 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r6
                int r5 = r5 % r0
            L45:
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r0 = r12.description
                if (r0 != 0) goto L4a
                goto L4e
            L4a:
                int r2 = r0.hashCode()
            L4e:
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r12.answers
                int r0 = r0.hashCode()
                boolean r5 = r12.isRequired
                int r5 = kotlin.UByte$$ExternalSyntheticBackport0.m(r5)
                java.util.List<br.com.xpinc.global.customeradditionalquestions.components.model.FormOptionVO> r6 = r12.options
                int r6 = r6.hashCode()
                java.lang.String r7 = r12.requiredMessage
                int r7 = r7.hashCode()
                java.lang.String r8 = r12.invalidMessage
                int r8 = r8.hashCode()
                java.lang.String r9 = r12.symbol
                int r9 = r9.hashCode()
                java.lang.String r10 = r12.hint
                int r10 = r10.hashCode()
                br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r11 = r12.type
                if (r11 == 0) goto L80
                int r4 = r11.hashCode()
            L80:
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r2
                int r1 = r1 * 31
                int r1 = r1 + r0
                int r1 = r1 * 31
                int r1 = r1 + r5
                int r1 = r1 * 31
                int r1 = r1 + r6
                int r1 = r1 * 31
                int r1 = r1 + r7
                int r1 = r1 * 31
                int r1 = r1 + r8
                int r1 = r1 * 31
                int r1 = r1 + r9
                int r1 = r1 * 31
                int r1 = r1 + r10
                int r1 = r1 * 31
                int r1 = r1 + r4
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.hashCode():int");
        }

        public final TypeField getType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            TypeField typeField = this.type;
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return typeField;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Text text = this.title;
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return text;
        }

        public final String getSymbol() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.symbol;
            int i5 = i2 + 99;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getRequiredMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.requiredMessage;
            int i4 = i2 + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<FormOptionVO> getOptions() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<FormOptionVO> list = this.options;
            int i5 = i2 + 49;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 57 / 0;
            }
            return list;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getInvalidMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 65;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.invalidMessage;
            int i4 = i2 + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 49;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getHint() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.hint;
            int i5 = i3 + 51;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Text text = this.description;
            int i5 = i2 + 61;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return text;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<Pair<String, String>> getAnswers() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<Pair<String, String>> list = this.answers;
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            return list;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        
            r6 = (br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.id, r6.id) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        
            r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion + 65;
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.answers, r6.answers) != false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
        
            if (r5.isRequired == r6.isRequired) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
        
            r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion + 89;
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.options, r6.options) != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0078, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.requiredMessage, r6.requiredMessage) != false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion + 93;
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008c, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.invalidMessage, r6.invalidMessage) != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.symbol, r6.symbol) != false) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        
            r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion + 103;
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
        
            if ((r6 % 2) == 0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.hint, r6.hint) != false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00b0, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
        
            if (r5.type == r6.type) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00b7, code lost:
        
            r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion + 73;
            br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c0, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00c1, code lost:
        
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
                int r1 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r1 = r1 + 63
                int r2 = r1 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                r1 = 68
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO$FormTextFieldVO r6 = (br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO) r6
                java.lang.String r1 = r5.id
                java.lang.String r4 = r6.id
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L2b
                return r3
            L2b:
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r1 = r5.title
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r4 = r6.title
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L3f
                int r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r6 = r6 + 65
                int r1 = r6 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return r3
            L3f:
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r1 = r5.description
                br.com.xpinc.global.customeradditionalquestions.features.domain.model.Text r4 = r6.description
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L4a
                return r3
            L4a:
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r5.answers
                java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r4 = r6.answers
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L55
                return r3
            L55:
                boolean r1 = r5.isRequired
                boolean r4 = r6.isRequired
                if (r1 == r4) goto L65
                int r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion
                int r6 = r6 + 89
                int r1 = r6 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r3
            L65:
                java.util.List<br.com.xpinc.global.customeradditionalquestions.components.model.FormOptionVO> r1 = r5.options
                java.util.List<br.com.xpinc.global.customeradditionalquestions.components.model.FormOptionVO> r4 = r6.options
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L70
                return r3
            L70:
                java.lang.String r1 = r5.requiredMessage
                java.lang.String r4 = r6.requiredMessage
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L84
                int r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r6 = r6 + 93
                int r1 = r6 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return r3
            L84:
                java.lang.String r1 = r5.invalidMessage
                java.lang.String r4 = r6.invalidMessage
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L8f
                return r3
            L8f:
                java.lang.String r1 = r5.symbol
                java.lang.String r4 = r6.symbol
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto La6
                int r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r6 = r6 + 103
                int r1 = r6 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 == 0) goto La5
                return r2
            La5:
                return r3
            La6:
                java.lang.String r1 = r5.hint
                java.lang.String r4 = r6.hint
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto Lb1
                return r3
            Lb1:
                br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r1 = r5.type
                br.com.xpinc.global.customeradditionalquestions.components.model.TypeField r6 = r6.type
                if (r1 == r6) goto Lc1
                int r6 = br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.ColorUtilsCompanion
                int r6 = r6 + 73
                int r1 = r6 % 128
                br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return r3
            Lc1:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.components.model.FormVO.FormTextFieldVO.equals(java.lang.Object):boolean");
        }

        public final FormTextFieldVO copy(String id, Text title, Text description, List<Pair<String, String>> answers, boolean isRequired, List<FormOptionVO> options, String requiredMessage, String invalidMessage, String symbol, String hint, TypeField type) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Intrinsics.checkNotNullParameter(answers, "");
            Intrinsics.checkNotNullParameter(options, "");
            Intrinsics.checkNotNullParameter(requiredMessage, "");
            Intrinsics.checkNotNullParameter(invalidMessage, "");
            Intrinsics.checkNotNullParameter(symbol, "");
            Intrinsics.checkNotNullParameter(hint, "");
            FormTextFieldVO formTextFieldVO = new FormTextFieldVO(id, title, description, answers, isRequired, options, requiredMessage, invalidMessage, symbol, hint, type);
            int i2 = IsEnabledMessageCompanion + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return formTextFieldVO;
            }
            throw null;
        }

        public final String component9() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.symbol;
            int i5 = i3 + 115;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component8() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.invalidMessage;
            int i5 = i3 + 23;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.requiredMessage;
            }
            throw null;
        }

        public final List<FormOptionVO> component6() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<FormOptionVO> list = this.options;
            int i5 = i2 + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 89 / 0;
            }
            return list;
        }

        public final boolean component5() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.isRequired;
            int i5 = i3 + 65;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final List<Pair<String, String>> component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<Pair<String, String>> list = this.answers;
            int i5 = i2 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final Text component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Text text = this.description;
            int i5 = i3 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 37 / 0;
            }
            return text;
        }

        public final Text component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.title;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final TypeField component11() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            TypeField typeField = this.type;
            int i5 = i3 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return typeField;
        }

        public final String component10() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.hint;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FormTextFieldVO copy$default(FormTextFieldVO formTextFieldVO, String str, Text text, Text text2, List list, boolean z, List list2, String str2, String str3, String str4, String str5, TypeField typeField, int i, Object obj) {
            Text text3;
            List list3;
            boolean z2;
            List list4;
            TypeField typeField2;
            int i2 = 2 % 2;
            String str6 = (i & 1) != 0 ? formTextFieldVO.id : str;
            Text text4 = (i & 2) != 0 ? formTextFieldVO.title : text;
            if ((i & 4) != 0) {
                text3 = formTextFieldVO.description;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            } else {
                text3 = text2;
            }
            Object obj2 = null;
            if ((i & 8) != 0) {
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    List<Pair<String, String>> list5 = formTextFieldVO.answers;
                    obj2.hashCode();
                    throw null;
                }
                list3 = formTextFieldVO.answers;
            } else {
                list3 = list;
            }
            if ((i & 16) != 0) {
                int i6 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    boolean z3 = formTextFieldVO.isRequired;
                    obj2.hashCode();
                    throw null;
                }
                z2 = formTextFieldVO.isRequired;
            } else {
                z2 = z;
            }
            if ((i & 32) != 0) {
                int i7 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    List<FormOptionVO> list6 = formTextFieldVO.options;
                    throw null;
                }
                list4 = formTextFieldVO.options;
            } else {
                list4 = list2;
            }
            String str7 = (i & 64) != 0 ? formTextFieldVO.requiredMessage : str2;
            String str8 = (i & 128) != 0 ? formTextFieldVO.invalidMessage : str3;
            String str9 = (i & 256) != 0 ? formTextFieldVO.symbol : str4;
            String str10 = (i & 512) != 0 ? formTextFieldVO.hint : str5;
            if ((i & 1024) != 0) {
                int i8 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                typeField2 = formTextFieldVO.type;
            } else {
                typeField2 = typeField;
            }
            return formTextFieldVO.copy(str6, text4, text3, list3, z2, list4, str7, str8, str9, str10, typeField2);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\"\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J|\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u0016R,\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b\u000b\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b1\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b2\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b3\u0010\u0014"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormRadioButtonGroupVO;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "title", "description", "", "Lkotlin/Pair;", "answers", "", "isRequired", "", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "options", "requiredMessage", "invalidMessage", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "component3", "component4", "()Ljava/util/List;", "component5", "()Z", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormRadioButtonGroupVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "getTitle", "getDescription", "Ljava/util/List;", "getAnswers", "Z", "getOptions", "getRequiredMessage", "getInvalidMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FormRadioButtonGroupVO extends FormVO {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final List<Pair<String, String>> answers;
        private final Text description;
        private final String id;
        private final String invalidMessage;
        private final boolean isRequired;
        private final List<FormOptionVO> options;
        private final String requiredMessage;
        private final Text title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormRadioButtonGroupVO(String str, Text text, Text text2, List<Pair<String, String>> list, boolean z, List<FormOptionVO> list2, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.id = str;
            this.title = text;
            this.description = text2;
            this.answers = list;
            this.isRequired = z;
            this.options = list2;
            this.requiredMessage = str2;
            this.invalidMessage = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            Text text = this.title;
            Text text2 = this.description;
            List<Pair<String, String>> list = this.answers;
            boolean z = this.isRequired;
            List<FormOptionVO> list2 = this.options;
            String str2 = this.requiredMessage;
            String str3 = this.invalidMessage;
            StringBuilder sb = new StringBuilder("FormRadioButtonGroupVO(id=");
            sb.append(str);
            sb.append(", title=");
            sb.append(text);
            sb.append(", description=");
            sb.append(text2);
            sb.append(", answers=");
            sb.append(list);
            sb.append(", isRequired=");
            sb.append(z);
            sb.append(", options=");
            sb.append(list2);
            sb.append(", requiredMessage=");
            sb.append(str2);
            sb.append(", invalidMessage=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final boolean isRequired() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 109;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isRequired;
            int i5 = i2 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.id.hashCode();
            Text text = this.title;
            if (text == null) {
                int i2 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = text.hashCode();
            }
            Text text2 = this.description;
            int iHashCode3 = (((((((((((((iHashCode2 * 31) + iHashCode) * 31) + (text2 != null ? text2.hashCode() : 0)) * 31) + this.answers.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isRequired)) * 31) + this.options.hashCode()) * 31) + this.requiredMessage.hashCode()) * 31) + this.invalidMessage.hashCode();
            int i4 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode3;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Text text = this.title;
            int i4 = i3 + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return text;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getRequiredMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.requiredMessage;
            int i5 = i2 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<FormOptionVO> getOptions() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<FormOptionVO> list = this.options;
            int i5 = i2 + 115;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 68 / 0;
            }
            return list;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getInvalidMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.invalidMessage;
            int i4 = i3 + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getId() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 17;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                str = this.id;
                int i4 = 70 / 0;
            } else {
                str = this.id;
            }
            int i5 = i3 + 111;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 20 / 0;
            }
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            Text text = this.description;
            int i4 = i3 + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return text;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<Pair<String, String>> getAnswers() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<Pair<String, String>> list = this.answers;
            if (i3 != 0) {
                int i4 = 63 / 0;
            }
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(!(other instanceof FormRadioButtonGroupVO))) {
                FormRadioButtonGroupVO formRadioButtonGroupVO = (FormRadioButtonGroupVO) other;
                if (!Intrinsics.areEqual(this.id, formRadioButtonGroupVO.id)) {
                    int i2 = IsEnabledMessageCompanion + 31;
                    ColorUtilsCompanion = i2 % 128;
                    return !(i2 % 2 == 0);
                }
                if (!Intrinsics.areEqual(this.title, formRadioButtonGroupVO.title) || !Intrinsics.areEqual(this.description, formRadioButtonGroupVO.description)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.answers, formRadioButtonGroupVO.answers)) {
                    int i3 = ColorUtilsCompanion + 35;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return false;
                }
                if (this.isRequired != formRadioButtonGroupVO.isRequired) {
                    int i5 = ColorUtilsCompanion + 85;
                    IsEnabledMessageCompanion = i5 % 128;
                    return i5 % 2 == 0;
                }
                if (Intrinsics.areEqual(this.options, formRadioButtonGroupVO.options)) {
                    if (!Intrinsics.areEqual(this.requiredMessage, formRadioButtonGroupVO.requiredMessage)) {
                        int i6 = ColorUtilsCompanion + 81;
                        IsEnabledMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        return false;
                    }
                    if (Intrinsics.areEqual(this.invalidMessage, formRadioButtonGroupVO.invalidMessage)) {
                        return true;
                    }
                    int i8 = IsEnabledMessageCompanion + 7;
                    ColorUtilsCompanion = i8 % 128;
                    return i8 % 2 != 0;
                }
            }
            return false;
        }

        public final FormRadioButtonGroupVO copy(String id, Text title, Text description, List<Pair<String, String>> answers, boolean isRequired, List<FormOptionVO> options, String requiredMessage, String invalidMessage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Intrinsics.checkNotNullParameter(answers, "");
            Intrinsics.checkNotNullParameter(options, "");
            Intrinsics.checkNotNullParameter(requiredMessage, "");
            Intrinsics.checkNotNullParameter(invalidMessage, "");
            FormRadioButtonGroupVO formRadioButtonGroupVO = new FormRadioButtonGroupVO(id, title, description, answers, isRequired, options, requiredMessage, invalidMessage);
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return formRadioButtonGroupVO;
        }

        public final String component8() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.invalidMessage;
            int i5 = i2 + 67;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.requiredMessage;
            int i5 = i3 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<FormOptionVO> component6() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 67;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            List<FormOptionVO> list = this.options;
            int i4 = i2 + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final boolean component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.isRequired;
            int i5 = i3 + 107;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final List<Pair<String, String>> component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            List<Pair<String, String>> list = this.answers;
            int i4 = i2 + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        public final Text component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Text text = this.description;
            int i5 = i3 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return text;
        }

        public final Text component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 1;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Text text = this.title;
            int i5 = i2 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return text;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 105;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FormRadioButtonGroupVO copy$default(FormRadioButtonGroupVO formRadioButtonGroupVO, String str, Text text, Text text2, List list, boolean z, List list2, String str2, String str3, int i, Object obj) {
            Text text3;
            List list3;
            List list4;
            String str4;
            String str5;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 97;
            ColorUtilsCompanion = i4 % 128;
            String str6 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : formRadioButtonGroupVO.id;
            Text text4 = (i & 2) != 0 ? formRadioButtonGroupVO.title : text;
            if ((i & 4) != 0) {
                int i5 = i3 + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                text3 = formRadioButtonGroupVO.description;
            } else {
                text3 = text2;
            }
            if ((i & 8) != 0) {
                list3 = formRadioButtonGroupVO.answers;
                int i7 = i3 + 73;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            } else {
                list3 = list;
            }
            boolean z2 = (i & 16) != 0 ? formRadioButtonGroupVO.isRequired : z;
            if ((i & 32) != 0) {
                int i9 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                list4 = formRadioButtonGroupVO.options;
            } else {
                list4 = list2;
            }
            if ((i & 64) != 0) {
                str4 = formRadioButtonGroupVO.requiredMessage;
                int i11 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
            } else {
                str4 = str2;
            }
            if ((i & 128) != 0) {
                int i13 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i13 % 128;
                if (i13 % 2 != 0) {
                    String str7 = formRadioButtonGroupVO.invalidMessage;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str5 = formRadioButtonGroupVO.invalidMessage;
            } else {
                str5 = str3;
            }
            return formRadioButtonGroupVO.copy(str6, text4, text3, list3, z2, list4, str4, str5);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\"\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J|\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u0016R,\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b\u000b\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b1\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b2\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b3\u0010\u0014"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormMultiSelectGroupVO;", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO;", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "title", "description", "", "Lkotlin/Pair;", "answers", "", "isRequired", "", "Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "options", "requiredMessage", "invalidMessage", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "component3", "component4", "()Ljava/util/List;", "component5", "()Z", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$FormMultiSelectGroupVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "getTitle", "getDescription", "Ljava/util/List;", "getAnswers", "Z", "getOptions", "getRequiredMessage", "getInvalidMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FormMultiSelectGroupVO extends FormVO {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final List<Pair<String, String>> answers;
        private final Text description;
        private final String id;
        private final String invalidMessage;
        private final boolean isRequired;
        private final List<FormOptionVO> options;
        private final String requiredMessage;
        private final Text title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormMultiSelectGroupVO(String str, Text text, Text text2, List<Pair<String, String>> list, boolean z, List<FormOptionVO> list2, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.id = str;
            this.title = text;
            this.description = text2;
            this.answers = list;
            this.isRequired = z;
            this.options = list2;
            this.requiredMessage = str2;
            this.invalidMessage = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            Text text = this.title;
            Text text2 = this.description;
            List<Pair<String, String>> list = this.answers;
            boolean z = this.isRequired;
            List<FormOptionVO> list2 = this.options;
            String str2 = this.requiredMessage;
            String str3 = this.invalidMessage;
            StringBuilder sb = new StringBuilder("FormMultiSelectGroupVO(id=");
            sb.append(str);
            sb.append(", title=");
            sb.append(text);
            sb.append(", description=");
            sb.append(text2);
            sb.append(", answers=");
            sb.append(list);
            sb.append(", isRequired=");
            sb.append(z);
            sb.append(", options=");
            sb.append(list2);
            sb.append(", requiredMessage=");
            sb.append(str2);
            sb.append(", invalidMessage=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final boolean isRequired() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            boolean z = this.isRequired;
            int i5 = i3 + 57;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int iHashCode = this.id.hashCode();
            Text text = this.title;
            if (text == null) {
                int i3 = IsEnabledMessage + 77;
                FlutterError = i3 % 128;
                i = i3 % 2 != 0 ? 1 : 0;
            } else {
                int iHashCode2 = text.hashCode();
                int i4 = FlutterError + 35;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                i = iHashCode2;
            }
            Text text2 = this.description;
            return (((((((((((((iHashCode * 31) + i) * 31) + (text2 != null ? text2.hashCode() : 0)) * 31) + this.answers.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isRequired)) * 31) + this.options.hashCode()) * 31) + this.requiredMessage.hashCode()) * 31) + this.invalidMessage.hashCode();
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getTitle() {
            Text text;
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                text = this.title;
                int i4 = 88 / 0;
            } else {
                text = this.title;
            }
            int i5 = i3 + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return text;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getRequiredMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.requiredMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<FormOptionVO> getOptions() {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            List<FormOptionVO> list = this.options;
            if (i3 == 0) {
                int i4 = 71 / 0;
            }
            return list;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getInvalidMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.invalidMessage;
            if (i3 != 0) {
                int i4 = 50 / 0;
            }
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final String getId() {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.id;
            if (i3 == 0) {
                int i4 = 85 / 0;
            }
            return str;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final Text getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Text text = this.description;
            int i4 = i3 + 115;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return text;
        }

        @Override // br.com.xpinc.global.customeradditionalquestions.components.model.FormVO
        public final List<Pair<String, String>> getAnswers() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            List<Pair<String, String>> list = this.answers;
            int i5 = i2 + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof FormMultiSelectGroupVO)) {
                return false;
            }
            FormMultiSelectGroupVO formMultiSelectGroupVO = (FormMultiSelectGroupVO) other;
            if (!Intrinsics.areEqual(this.id, formMultiSelectGroupVO.id)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.title, formMultiSelectGroupVO.title)) {
                int i2 = IsEnabledMessage + 27;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.description, formMultiSelectGroupVO.description)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.answers, formMultiSelectGroupVO.answers)) {
                int i4 = IsEnabledMessage + 121;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.isRequired != formMultiSelectGroupVO.isRequired) {
                int i6 = IsEnabledMessage + 13;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.options, formMultiSelectGroupVO.options)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.requiredMessage, formMultiSelectGroupVO.requiredMessage)) {
                int i8 = IsEnabledMessage + 29;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.invalidMessage, formMultiSelectGroupVO.invalidMessage)) {
                return false;
            }
            int i10 = FlutterError + 13;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            return true;
        }

        public final FormMultiSelectGroupVO copy(String id, Text title, Text description, List<Pair<String, String>> answers, boolean isRequired, List<FormOptionVO> options, String requiredMessage, String invalidMessage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Intrinsics.checkNotNullParameter(answers, "");
            Intrinsics.checkNotNullParameter(options, "");
            Intrinsics.checkNotNullParameter(requiredMessage, "");
            Intrinsics.checkNotNullParameter(invalidMessage, "");
            FormMultiSelectGroupVO formMultiSelectGroupVO = new FormMultiSelectGroupVO(id, title, description, answers, isRequired, options, requiredMessage, invalidMessage);
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 12 / 0;
            }
            return formMultiSelectGroupVO;
        }

        public final String component8() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.invalidMessage;
            int i5 = i3 + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component7() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.requiredMessage;
            int i5 = i3 + 53;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final List<FormOptionVO> component6() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            List<FormOptionVO> list = this.options;
            int i5 = i2 + 57;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isRequired;
            int i5 = i2 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            throw null;
        }

        public final List<Pair<String, String>> component4() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 15;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            List<Pair<String, String>> list = this.answers;
            int i5 = i2 + 83;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 96 / 0;
            }
            return list;
        }

        public final Text component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            Text text = this.description;
            int i4 = i3 + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return text;
            }
            obj.hashCode();
            throw null;
        }

        public final Text component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FormMultiSelectGroupVO copy$default(FormMultiSelectGroupVO formMultiSelectGroupVO, String str, Text text, Text text2, List list, boolean z, List list2, String str2, String str3, int i, Object obj) {
            Text text3;
            boolean z2;
            List list3;
            String str4;
            String str5;
            int i2 = 2 % 2;
            String str6 = (i & 1) != 0 ? formMultiSelectGroupVO.id : str;
            Text text4 = (i & 2) != 0 ? formMultiSelectGroupVO.title : text;
            if ((i & 4) != 0) {
                int i3 = FlutterError + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                text3 = formMultiSelectGroupVO.description;
            } else {
                text3 = text2;
            }
            List list4 = (i & 8) != 0 ? formMultiSelectGroupVO.answers : list;
            if ((i & 16) != 0) {
                int i5 = IsEnabledMessage + 49;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                z2 = formMultiSelectGroupVO.isRequired;
            } else {
                z2 = z;
            }
            if ((i & 32) != 0) {
                int i7 = FlutterError + 85;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    List<FormOptionVO> list5 = formMultiSelectGroupVO.options;
                    throw null;
                }
                list3 = formMultiSelectGroupVO.options;
            } else {
                list3 = list2;
            }
            if ((i & 64) != 0) {
                int i8 = IsEnabledMessage + 113;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                str4 = formMultiSelectGroupVO.requiredMessage;
            } else {
                str4 = str2;
            }
            if ((i & 128) != 0) {
                int i10 = IsEnabledMessage + 111;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                str5 = formMultiSelectGroupVO.invalidMessage;
            } else {
                str5 = str3;
            }
            return formMultiSelectGroupVO.copy(str6, text4, text3, list4, z2, list3, str4, str5);
        }
    }

    public final String getDefaultTextField() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(this, "");
        if (i3 == 0) {
            ((FormTextFieldVO) this).getType();
            TypeField typeField = TypeField.CURRENCY;
            throw null;
        }
        FormTextFieldVO formTextFieldVO = (FormTextFieldVO) this;
        if (formTextFieldVO.getType() != TypeField.CURRENCY) {
            return "";
        }
        String symbol = formTextFieldVO.getSymbol();
        StringBuilder sb = new StringBuilder();
        sb.append(symbol);
        sb.append(" ");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormVO$Companion;", "", "<init>", "()V", "", "EMPTY_SPACE", "Ljava/lang/String;", "DEFAULT_TEXT"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getOptionId(String answer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(answer, "");
        Iterator<T> it = getOptions().iterator();
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtils + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.areEqual(answer, ((FormOptionVO) it.next()).getText());
                throw null;
            }
            FormOptionVO formOptionVO = (FormOptionVO) it.next();
            if (Intrinsics.areEqual(answer, formOptionVO.getText())) {
                int i5 = IsEnabledMessage + 111;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return formOptionVO.getId();
                }
                int i6 = 59 / 0;
                return formOptionVO.getId();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final String getOptionValue(String answer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(answer, "");
        for (FormOptionVO formOptionVO : getOptions()) {
            if (!(!Intrinsics.areEqual(answer, formOptionVO.getText()))) {
                int i2 = ColorUtils + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                String value = formOptionVO.getValue();
                int i4 = IsEnabledMessage + 55;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 94 / 0;
                }
                return value;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public /* synthetic */ FormVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 67;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
