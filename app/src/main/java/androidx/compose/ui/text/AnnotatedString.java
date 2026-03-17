package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0002 !B=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bB[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0005\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u0015\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0005\u0018\u00010\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\u001cR(\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0018"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "", "", "p0", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "p1", "Landroidx/compose/ui/text/ParagraphStyle;", "p2", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "p3", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "(II)Landroidx/compose/ui/text/AnnotatedString;", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;", "FlutterError", "IsEnabledMessage", "Ljava/lang/String;", "Builder", HttpHeaders.RANGE}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnnotatedString implements CharSequence {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final List<Range<ParagraphStyle>> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final List<Range<SpanStyle>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final List<Range<? extends Object>> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotatedString(String str, List<Range<SpanStyle>> list, List<Range<ParagraphStyle>> list2, List<? extends Range<? extends Object>> list3) {
        List listSortedWith;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = list;
        this.FlutterError = list2;
        this.ColorUtilsCompanion = list3;
        if (list2 == null || (listSortedWith = CollectionsKt.sortedWith(list2, new Comparator() { // from class: androidx.compose.ui.text.AnnotatedString$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((AnnotatedString.Range) t).getColorUtils()), Integer.valueOf(((AnnotatedString.Range) t2).getColorUtils()));
            }
        })) == null) {
            return;
        }
        int size = listSortedWith.size();
        int flutterError = -1;
        for (int i = 0; i < size; i++) {
            Range range = (Range) listSortedWith.get(i);
            if (range.getColorUtils() < flutterError) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
            }
            if (range.getFlutterError() > this.ColorUtils.length()) {
                StringBuilder sb = new StringBuilder("ParagraphStyle range [");
                sb.append(range.getColorUtils());
                sb.append(", ");
                sb.append(range.getFlutterError());
                sb.append(") is out of boundary");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            flutterError = range.getFlutterError();
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return this.ColorUtils.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.ColorUtils.length();
    }

    public /* synthetic */ AnnotatedString(String str, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3);
    }

    public /* synthetic */ AnnotatedString(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private AnnotatedString(String str, List<Range<SpanStyle>> list, List<Range<ParagraphStyle>> list2) {
        List<Range<SpanStyle>> list3 = list;
        List<Range<ParagraphStyle>> list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final AnnotatedString subSequence(int p0, int p1) {
        if (p0 > p1) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") should be less or equal to end (");
            sb.append(p1);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p0 == 0 && p1 == this.ColorUtils.length()) {
            return this;
        }
        String strSubstring = this.ColorUtils.substring(p0, p1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return new AnnotatedString(strSubstring, AnnotatedStringKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion, p0, p1), AnnotatedStringKt.ColorUtilsCompanion(this.FlutterError, p0, p1), AnnotatedStringKt.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, p1));
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) p0;
        return Intrinsics.areEqual(this.ColorUtils, annotatedString.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, annotatedString.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, annotatedString.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, annotatedString.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        List<Range<SpanStyle>> list = this.IsEnabledMessageCompanion;
        int iHashCode2 = list != null ? list.hashCode() : 0;
        List<Range<ParagraphStyle>> list2 = this.FlutterError;
        int iHashCode3 = list2 != null ? list2.hashCode() : 0;
        List<Range<? extends Object>> list3 = this.ColorUtilsCompanion;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (list3 != null ? list3.hashCode() : 0);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB'\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0015\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Range;", "T", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/Object;II)V", "", "p3", "(Ljava/lang/Object;IILjava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Range<T> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;
        public final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public final T IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final int ColorUtils;

        public Range(T t, int i, int i2, String str) {
            this.IsEnabledMessageCompanion = t;
            this.ColorUtils = i;
            this.FlutterError = i2;
            this.IsEnabledMessage = str;
            if (i > i2) {
                throw new IllegalArgumentException("Reversed range is not supported".toString());
            }
        }

        public Range(T t, int i, int i2) {
            this(t, i, i2, "");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Range(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            T t = this.IsEnabledMessageCompanion;
            return ((((((t == null ? 0 : t.hashCode()) * 31) + this.ColorUtils) * 31) + this.FlutterError) * 31) + this.IsEnabledMessage.hashCode();
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final String getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        public final T ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Range)) {
                return false;
            }
            Range range = (Range) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, range.IsEnabledMessageCompanion) && this.ColorUtils == range.ColorUtils && this.FlutterError == range.FlutterError && Intrinsics.areEqual(this.IsEnabledMessage, range.IsEnabledMessage);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u0006J\r\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0015\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;)V", "", "(I)V", "", "ColorUtils", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/AnnotatedString;", "", "Landroidx/compose/ui/text/AnnotatedString$Builder$MutableRange;", "", "IsEnabledMessage", "Ljava/util/List;", "Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/text/SpanStyle;", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/StringBuilder;", "Lkotlin/text/ColorUtils;", "Ljava/lang/StringBuilder;", "MutableRange"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder implements Appendable {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public final List<MutableRange<SpanStyle>> FlutterError;
        private final List<MutableRange<ParagraphStyle>> ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final StringBuilder IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<MutableRange<? extends Object>> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<MutableRange<? extends Object>> IsEnabledMessage;

        private Builder(int i) {
            this.IsEnabledMessageCompanion = new StringBuilder(i);
            this.FlutterError = new ArrayList();
            this.ColorUtilsCompanion = new ArrayList();
            this.ColorUtils = new ArrayList();
            this.IsEnabledMessage = new ArrayList();
        }

        public /* synthetic */ Builder(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 16 : i);
        }

        @Override // java.lang.Appendable
        public final /* bridge */ /* synthetic */ Appendable append(char c) {
            this.IsEnabledMessageCompanion.append(c);
            return this;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0015\u001a\u00028\u00008\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder$MutableRange;", "T", "", "p0", "", "p1", "p2", "", "p3", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/text/AnnotatedString$Range;", "FlutterError", "(I)Landroidx/compose/ui/text/AnnotatedString$Range;", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class MutableRange<T> {
            private final String ColorUtils;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final int FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            public int ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final T IsEnabledMessage;

            public MutableRange(T t, int i, int i2, String str) {
                this.IsEnabledMessage = t;
                this.FlutterError = i;
                this.ColorUtilsCompanion = i2;
                this.ColorUtils = str;
            }

            public /* synthetic */ MutableRange(Object obj, int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, (i3 & 8) != 0 ? "" : str);
            }

            public final Range<T> FlutterError(int p0) {
                int i = this.ColorUtilsCompanion;
                if (i != Integer.MIN_VALUE) {
                    p0 = i;
                }
                if (p0 == Integer.MIN_VALUE) {
                    throw new IllegalStateException("Item.end should be set first".toString());
                }
                return new Range<>(this.IsEnabledMessage, this.FlutterError, p0, this.ColorUtils);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("MutableRange(IsEnabledMessage=");
                sb.append(this.IsEnabledMessage);
                sb.append(", FlutterError=");
                sb.append(this.FlutterError);
                sb.append(", ColorUtilsCompanion=");
                sb.append(this.ColorUtilsCompanion);
                sb.append(", ColorUtils=");
                sb.append(this.ColorUtils);
                sb.append(')');
                return sb.toString();
            }

            public final int hashCode() {
                T t = this.IsEnabledMessage;
                return ((((((t == null ? 0 : t.hashCode()) * 31) + this.FlutterError) * 31) + this.ColorUtilsCompanion) * 31) + this.ColorUtils.hashCode();
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) p0;
                return Intrinsics.areEqual(this.IsEnabledMessage, mutableRange.IsEnabledMessage) && this.FlutterError == mutableRange.FlutterError && this.ColorUtilsCompanion == mutableRange.ColorUtilsCompanion && Intrinsics.areEqual(this.ColorUtils, mutableRange.ColorUtils);
            }
        }

        public Builder(AnnotatedString annotatedString) {
            this(0, 1, null);
            ColorUtils(annotatedString);
        }

        public final void ColorUtils(AnnotatedString p0) {
            int length = this.IsEnabledMessageCompanion.length();
            this.IsEnabledMessageCompanion.append(p0.getColorUtils());
            List<Range<SpanStyle>> listFlutterError = p0.FlutterError();
            if (listFlutterError != null) {
                int size = listFlutterError.size();
                for (int i = 0; i < size; i++) {
                    Range<SpanStyle> range = listFlutterError.get(i);
                    this.FlutterError.add(new MutableRange<>(range.ColorUtilsCompanion(), range.getColorUtils() + length, range.getFlutterError() + length, null, 8, null));
                }
            }
            List<Range<ParagraphStyle>> listColorUtilsCompanion = p0.ColorUtilsCompanion();
            if (listColorUtilsCompanion != null) {
                int size2 = listColorUtilsCompanion.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Range<ParagraphStyle> range2 = listColorUtilsCompanion.get(i2);
                    this.ColorUtilsCompanion.add(new MutableRange<>(range2.ColorUtilsCompanion(), range2.getColorUtils() + length, range2.getFlutterError() + length, null, 8, null));
                }
            }
            List<Range<? extends Object>> listColorUtils = p0.ColorUtils();
            if (listColorUtils != null) {
                int size3 = listColorUtils.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Range<? extends Object> range3 = listColorUtils.get(i3);
                    this.ColorUtils.add(new MutableRange<>(range3.ColorUtilsCompanion(), range3.getColorUtils() + length, range3.getFlutterError() + length, range3.getIsEnabledMessage()));
                }
            }
        }

        public final AnnotatedString ColorUtilsCompanion() {
            String string = this.IsEnabledMessageCompanion.toString();
            List<MutableRange<SpanStyle>> list = this.FlutterError;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).FlutterError(this.IsEnabledMessageCompanion.length()));
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            ArrayList arrayList3 = arrayList2;
            List<MutableRange<ParagraphStyle>> list2 = this.ColorUtilsCompanion;
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList4.add(list2.get(i2).FlutterError(this.IsEnabledMessageCompanion.length()));
            }
            ArrayList arrayList5 = arrayList4;
            if (arrayList5.isEmpty()) {
                arrayList5 = null;
            }
            ArrayList arrayList6 = arrayList5;
            List<MutableRange<? extends Object>> list3 = this.ColorUtils;
            ArrayList arrayList7 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList7.add(list3.get(i3).FlutterError(this.IsEnabledMessageCompanion.length()));
            }
            ArrayList arrayList8 = arrayList7;
            return new AnnotatedString(string, arrayList3, arrayList6, arrayList8.isEmpty() ? null : arrayList8);
        }

        @Override // java.lang.Appendable
        public final /* synthetic */ Appendable append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                ColorUtils((AnnotatedString) charSequence);
            } else {
                this.IsEnabledMessageCompanion.append(charSequence);
            }
            return this;
        }

        @Override // java.lang.Appendable
        public final /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
            if (charSequence instanceof AnnotatedString) {
                AnnotatedString annotatedString = (AnnotatedString) charSequence;
                int length = this.IsEnabledMessageCompanion.length();
                this.IsEnabledMessageCompanion.append((CharSequence) annotatedString.getColorUtils(), i, i2);
                List listColorUtils = AnnotatedStringKt.ColorUtils(annotatedString, i, i2);
                if (listColorUtils != null) {
                    int size = listColorUtils.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Range range = (Range) listColorUtils.get(i3);
                        this.FlutterError.add(new MutableRange<>((SpanStyle) range.ColorUtilsCompanion(), range.getColorUtils() + length, range.getFlutterError() + length, null, 8, null));
                    }
                }
                List listColorUtilsCompanion = AnnotatedStringKt.ColorUtilsCompanion(annotatedString, i, i2);
                if (listColorUtilsCompanion != null) {
                    int size2 = listColorUtilsCompanion.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        Range range2 = (Range) listColorUtilsCompanion.get(i4);
                        this.ColorUtilsCompanion.add(new MutableRange<>((ParagraphStyle) range2.ColorUtilsCompanion(), range2.getColorUtils() + length, range2.getFlutterError() + length, null, 8, null));
                    }
                }
                List listIsEnabledMessageCompanion = AnnotatedStringKt.IsEnabledMessageCompanion(annotatedString, i, i2);
                if (listIsEnabledMessageCompanion != null) {
                    int size3 = listIsEnabledMessageCompanion.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        Range range3 = (Range) listIsEnabledMessageCompanion.get(i5);
                        this.ColorUtils.add(new MutableRange<>(range3.ColorUtilsCompanion(), range3.getColorUtils() + length, range3.getFlutterError() + length, range3.getIsEnabledMessage()));
                    }
                }
            } else {
                this.IsEnabledMessageCompanion.append(charSequence, i, i2);
            }
            return this;
        }

        public Builder() {
            this(0, 1, null);
        }
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }

    public final List<Range<SpanStyle>> FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    public final List<Range<ParagraphStyle>> ColorUtilsCompanion() {
        return this.FlutterError;
    }

    public final List<Range<? extends Object>> ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
