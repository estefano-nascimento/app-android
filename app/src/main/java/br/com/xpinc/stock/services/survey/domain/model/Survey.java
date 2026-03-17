package br.com.xpinc.stock.services.survey.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "Landroid/os/Parcelable;", "", "Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "questions", "Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "footer", "<init>", "(Ljava/util/List;Lbr/com/xpinc/stock/services/survey/domain/model/Footer;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "copy", "(Ljava/util/List;Lbr/com/xpinc/stock/services/survey/domain/model/Footer;)Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getQuestions", "Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "getFooter"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Survey implements Parcelable {
    public static final Parcelable.Creator<Survey> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Footer footer;
    private final List<Question> questions;

    public Survey(List<Question> list, Footer footer) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(footer, "");
        this.questions = list;
        this.footer = footer;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            List<Question> list = this.questions;
            dest.writeInt(list.size());
            list.iterator();
            throw null;
        }
        List<Question> list2 = this.questions;
        dest.writeInt(list2.size());
        Iterator<Question> it = list2.iterator();
        while (!(!it.hasNext())) {
            int i4 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
        }
        this.footer.writeToParcel(dest, flags);
    }

    public final String toString() {
        int i = 2 % 2;
        List<Question> list = this.questions;
        Footer footer = this.footer;
        StringBuilder sb = new StringBuilder("Survey(questions=");
        sb.append(list);
        sb.append(", footer=");
        sb.append(footer);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.questions.hashCode() * 31) + this.footer.hashCode();
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Question> getQuestions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.questions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Footer getFooter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Footer footer = this.footer;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return footer;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Survey)) {
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Survey survey = (Survey) other;
        if (!Intrinsics.areEqual(this.questions, survey.questions)) {
            return false;
        }
        if (Intrinsics.areEqual(this.footer, survey.footer)) {
            return true;
        }
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Survey> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Survey[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 13;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessageCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Survey[] surveyArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return surveyArrIsEnabledMessageCompanion;
        }

        private static Survey[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 95;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            Survey[] surveyArr = new Survey[i];
            int i6 = i4 + 53;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 32 / 0;
            }
            return surveyArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Survey createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            Survey surveyIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = FlutterError + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return surveyIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static Survey IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = ColorUtilsCompanion + 27;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(Question.CREATOR.createFromParcel(parcel));
                    i3 += 97;
                } else {
                    arrayList.add(Question.CREATOR.createFromParcel(parcel));
                    i3++;
                }
            }
            Survey survey = new Survey(arrayList, Footer.CREATOR.createFromParcel(parcel));
            int i5 = FlutterError + 125;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return survey;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final Survey copy(List<Question> questions, Footer footer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questions, "");
        Intrinsics.checkNotNullParameter(footer, "");
        Survey survey = new Survey(questions, footer);
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 7 / 0;
        }
        return survey;
    }

    public final Footer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.footer;
        }
        throw null;
    }

    public final List<Question> component1() {
        List<Question> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.questions;
            int i4 = 87 / 0;
        } else {
            list = this.questions;
        }
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Survey copy$default(Survey survey, List list, Footer footer, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                List<Question> list2 = survey.questions;
                throw null;
            }
            list = survey.questions;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                footer = survey.footer;
                int i5 = 28 / 0;
            } else {
                footer = survey.footer;
            }
        }
        return survey.copy(list, footer);
    }

    static {
        int i = ColorUtilsCompanion + 33;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
