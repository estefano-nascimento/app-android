package br.com.xpinc.mobile.facialbiometrics.di;

import br.com.xpinc.mobile.facialbiometrics.di.model.NotFoundInServiceLocatorException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;", "", "<init>", "()V", "T", "Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;", "p0", "Lkotlin/Lazy;", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;Lkotlin/Lazy;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;)Ljava/lang/Object;", "", "IsEnabledMessage", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialServiceLocator {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<FacialServiceLocatorIdentifier, Lazy<?>> ColorUtils = new LinkedHashMap();

    public final <T> void ColorUtilsCompanion(FacialServiceLocatorIdentifier p0, Lazy<? extends T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!(!this.ColorUtils.containsKey(p0))) {
            throw new IllegalStateException("Cannot inject 2 instance with same definition".toString());
        }
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.put(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.put(p0, p1);
        int i3 = FlutterError + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final <T> T IsEnabledMessageCompanion(FacialServiceLocatorIdentifier p0) throws NotFoundInServiceLocatorException {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.get(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Lazy<?> lazy = this.ColorUtils.get(p0);
        if (lazy == null) {
            throw new NotFoundInServiceLocatorException(p0);
        }
        int i3 = FlutterError + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        T t = (T) lazy.getValue();
        int i5 = FlutterError + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }
}
