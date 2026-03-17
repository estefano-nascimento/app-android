package br.com.xpinc.mobile.commons.environment;

import br.com.topaz.g0.f;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\t\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\t\u0010\fR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironmentImpl;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "", "ColorUtils", "", "", "(Ljava/lang/String;)Z", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectedEnvironmentImpl implements SelectedEnvironment {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Environments IsEnabledMessage;

    @Inject
    public SelectedEnvironmentImpl(Environments environments) {
        Intrinsics.checkNotNullParameter(environments, "");
        this.IsEnabledMessage = environments;
    }

    @Override // br.com.xpinc.mobile.commons.environment.SelectedEnvironment
    public final boolean ColorUtils(String p0) {
        Object obj;
        int i = 2 % 2;
        String str = p0;
        if (str == null) {
            return false;
        }
        if (str.length() == 0) {
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Environments environments = this.IsEnabledMessage;
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{environments.IsEnabledMessage(), environments.ColorUtilsCompanion(), (String) Environments.ColorUtilsCompanion(96135778, f.ColorUtils(), new Object[]{environments}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -96135778)}).iterator();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        if (obj == null) {
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    @Override // br.com.xpinc.mobile.commons.environment.SelectedEnvironment
    public final Environments IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Environments environments = this.IsEnabledMessage;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return environments;
    }

    @Override // br.com.xpinc.mobile.commons.environment.SelectedEnvironment
    public final void ColorUtils(Environments p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0;
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
