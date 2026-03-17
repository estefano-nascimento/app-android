package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\n\u0010\u0004\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\n\u0010\u0004\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019"}, d2 = {"Landroidx/compose/material3/DatePickerFormatterImpl;", "Landroidx/compose/material3/DatePickerFormatter;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "IsEnabledMessageCompanion", "(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;", "", "hashCode", "()I", "", "Ljava/util/Map;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DatePickerFormatterImpl implements DatePickerFormatter {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<String, Object> FlutterError = new LinkedHashMap();

    public DatePickerFormatterImpl(String str, String str2, String str3) {
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessage = str3;
    }

    @Override // androidx.compose.material3.DatePickerFormatter
    public final String IsEnabledMessage(Long p0, Locale p1) {
        if (p0 == null) {
            return null;
        }
        return CalendarModel_androidKt.IsEnabledMessageCompanion(p0.longValue(), this.IsEnabledMessageCompanion, p1, this.FlutterError);
    }

    @Override // androidx.compose.material3.DatePickerFormatter
    public final String IsEnabledMessageCompanion(Long p0, Locale p1, boolean p2) {
        if (p0 == null) {
            return null;
        }
        return CalendarModel_androidKt.IsEnabledMessageCompanion(p0.longValue(), p2 ? this.IsEnabledMessage : this.ColorUtilsCompanion, p1, this.FlutterError);
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof DatePickerFormatterImpl)) {
            return false;
        }
        DatePickerFormatterImpl datePickerFormatterImpl = (DatePickerFormatterImpl) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, datePickerFormatterImpl.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, datePickerFormatterImpl.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, datePickerFormatterImpl.IsEnabledMessage);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return (((iHashCode * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode();
    }
}
