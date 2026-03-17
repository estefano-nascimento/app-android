package androidx.compose.ui.semantics;

import androidx.compose.ui.platform.JvmActuals_jvmKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0015H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001a\u001a\u00020\n8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001f\u001a\u00020\n8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010 R&\u0010\r\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsConfiguration;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "<init>", "()V", "T", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z", "FlutterError", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "equals", "(Ljava/lang/Object;)Z", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;", "", "hashCode", "()I", "", "iterator", "()Ljava/util/Iterator;", "p1", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyKey;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "", "IsEnabledMessage", "Ljava/util/Map;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsConfiguration implements SemanticsPropertyReceiver, Iterable<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Map<SemanticsPropertyKey<?>, Object> FlutterError = new LinkedHashMap();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean ColorUtils;

    public final <T> T FlutterError(SemanticsPropertyKey<T> p0) {
        T t = (T) this.FlutterError.get(p0);
        if (t != null) {
            return t;
        }
        StringBuilder sb = new StringBuilder("Key not present: ");
        sb.append(p0);
        sb.append(" - consider getOrElse or getOrNull");
        throw new IllegalStateException(sb.toString());
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> iterator() {
        return this.FlutterError.entrySet().iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.semantics.SemanticsPropertyReceiver
    public final <T> void ColorUtilsCompanion(SemanticsPropertyKey<T> p0, T p1) {
        if ((p1 instanceof AccessibilityAction) && this.FlutterError.containsKey(p0)) {
            Object obj = this.FlutterError.get(p0);
            Intrinsics.checkNotNull(obj, "");
            AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
            Map<SemanticsPropertyKey<?>, Object> map = this.FlutterError;
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) p1;
            String isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion == null) {
                isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion();
            }
            Function functionColorUtils = accessibilityAction2.ColorUtils();
            if (functionColorUtils == null) {
                functionColorUtils = accessibilityAction.ColorUtils();
            }
            map.put(p0, new AccessibilityAction(isEnabledMessageCompanion, functionColorUtils));
            return;
        }
        this.FlutterError.put(p0, p1);
    }

    public final <T> boolean IsEnabledMessageCompanion(SemanticsPropertyKey<T> p0) {
        return this.FlutterError.containsKey(p0);
    }

    public final SemanticsConfiguration FlutterError() {
        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        semanticsConfiguration.ColorUtils = this.ColorUtils;
        semanticsConfiguration.ColorUtilsCompanion = this.ColorUtilsCompanion;
        semanticsConfiguration.FlutterError.putAll(this.FlutterError);
        return semanticsConfiguration;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SemanticsConfiguration)) {
            return false;
        }
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) p0;
        return Intrinsics.areEqual(this.FlutterError, semanticsConfiguration.FlutterError) && this.ColorUtils == semanticsConfiguration.ColorUtils && this.ColorUtilsCompanion == semanticsConfiguration.ColorUtilsCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.ColorUtils) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.ColorUtilsCompanion) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry<SemanticsPropertyKey<?>, Object> entry : this.FlutterError.entrySet()) {
            SemanticsPropertyKey<?> key = entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(key.getIsEnabledMessage());
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(JvmActuals_jvmKt.ColorUtils(this));
        sb2.append("{ ");
        sb2.append((Object) sb);
        sb2.append(" }");
        return sb2.toString();
    }
}
